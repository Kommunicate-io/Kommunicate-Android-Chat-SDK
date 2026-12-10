package io.kommunicate.ui.conversation.activity;

import android.content.Intent;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.StateListDrawable;
import android.media.ExifInterface;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.AtomicFile;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.activity.OnBackPressedCallback;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.WindowInsetsControllerCompat;

import java.io.File;
import java.io.FileOutputStream;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

import io.kommunicate.commons.file.FileUtils;
import io.kommunicate.commons.json.GsonUtils;
import io.kommunicate.ui.CustomizationSettings;
import io.kommunicate.ui.R;
import io.kommunicate.ui.kommunicate.utils.KmThemeHelper;
import io.kommunicate.ui.kommunicate.views.KmToast;

/**
 * Full screen preview shown right after a photo is taken with the camera.
 * Step 1: rotate / accept / discard the photo. Step 2: add a caption and send
 * (the crop / edit icon returns to step 1).
 * Returns {@link #EXTRA_CAPTION} with RESULT_OK; the image file at {@link #EXTRA_IMAGE_PATH}
 * is rewritten in place when the user rotated it.
 */
public class KmCameraPreviewActivity extends AppCompatActivity {

    public static final String EXTRA_IMAGE_PATH = "km.preview.imagePath";
    public static final String EXTRA_CAPTION = "km.preview.caption";
    private static final String STATE_ROTATION = "km.preview.rotation";
    private static final String STATE_CAPTION_STEP = "km.preview.captionStep";
    private static final int MAX_PREVIEW_SIZE = 2048;

    private final ExecutorService executor = Executors.newSingleThreadExecutor();
    private String imagePath;
    private Bitmap baseBitmap;
    private int rotation;
    private boolean captionStep;
    private ImageView reviewImage;
    private ImageView captionImage;
    private View reviewPanel;
    private View captionPanel;
    private EditText captionEditText;
    private boolean darkMode;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.km_camera_preview_activity);

        imagePath = getIntent().getStringExtra(EXTRA_IMAGE_PATH);
        if (imagePath == null || !new File(imagePath).exists()) {
            setResult(RESULT_CANCELED);
            finish();
            return;
        }

        // Draw edge to edge: the photo goes under the system bars, the controls are padded clear of them
        // and the message sheet always sits right above the keyboard.
        WindowCompat.setDecorFitsSystemWindows(getWindow(), false);
        final View topBar = findViewById(R.id.km_preview_caption_top_bar);
        final View inputBar = findViewById(R.id.km_preview_input_bar);
        final View reviewActions = findViewById(R.id.km_preview_review_actions);
        final int topBarPadding = topBar.getPaddingTop();
        final int inputBarPadding = inputBar.getPaddingBottom();
        final int reviewActionsPadding = reviewActions.getPaddingBottom();
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.km_preview_root), (view, windowInsets) -> {
            Insets bars = windowInsets.getInsets(WindowInsetsCompat.Type.systemBars() | WindowInsetsCompat.Type.displayCutout());
            Insets ime = windowInsets.getInsets(WindowInsetsCompat.Type.ime());
            view.setPadding(bars.left, 0, bars.right, 0);
            topBar.setPadding(topBar.getPaddingLeft(), topBarPadding + bars.top, topBar.getPaddingRight(), topBar.getPaddingBottom());
            inputBar.setPadding(inputBar.getPaddingLeft(), inputBar.getPaddingTop(), inputBar.getPaddingRight(),
                    inputBarPadding + Math.max(bars.bottom, ime.bottom));
            reviewActions.setPadding(reviewActions.getPaddingLeft(), reviewActions.getPaddingTop(), reviewActions.getPaddingRight(),
                    reviewActionsPadding + bars.bottom);
            return WindowInsetsCompat.CONSUMED;
        });

        reviewPanel = findViewById(R.id.km_preview_review_panel);
        captionPanel = findViewById(R.id.km_preview_caption_panel);
        reviewImage = findViewById(R.id.km_preview_review_image);
        captionImage = findViewById(R.id.km_preview_caption_image);
        captionEditText = findViewById(R.id.km_preview_caption);
        applyCaptionTheme();

        if (savedInstanceState != null) {
            rotation = savedInstanceState.getInt(STATE_ROTATION, 0);
            captionStep = savedInstanceState.getBoolean(STATE_CAPTION_STEP, false);
        }

        findViewById(R.id.km_preview_rotate).setOnClickListener(v -> {
            rotation = (rotation + 270) % 360;
            showBitmap();
        });
        findViewById(R.id.km_preview_confirm).setOnClickListener(v -> showCaptionStep(true));
        findViewById(R.id.km_preview_discard).setOnClickListener(v -> cancel());
        findViewById(R.id.km_preview_caption_close).setOnClickListener(v -> cancel());
        findViewById(R.id.km_preview_crop).setOnClickListener(v -> showCaptionStep(false));
        findViewById(R.id.km_preview_send_btn).setOnClickListener(v -> send());

        getOnBackPressedDispatcher().addCallback(this, new OnBackPressedCallback(true) {
            @Override
            public void handleOnBackPressed() {
                cancel();
            }
        });

        showCaptionStep(captionStep);
        executor.execute(() -> {
            Bitmap bitmap = decode(imagePath, MAX_PREVIEW_SIZE, 0);
            runOnUiThread(() -> {
                if (isFinishing() || isDestroyed()) {
                    return;
                }
                if (bitmap == null) {
                    KmToast.error(this, R.string.km_preview_save_failed, Toast.LENGTH_SHORT).show();
                    cancel();
                    return;
                }
                baseBitmap = bitmap;
                showBitmap();
            });
        });
    }

    @Override
    protected void onSaveInstanceState(Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putInt(STATE_ROTATION, rotation);
        outState.putBoolean(STATE_CAPTION_STEP, captionStep);
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        executor.shutdown();
    }

    /**
     * Applies light / dark colors to the message sheet and tints the action buttons with the brand color.
     */
    private void applyCaptionTheme() {
        CustomizationSettings settings = null;
        try {
            String json = FileUtils.loadSettingsJsonFile(getApplicationContext());
            if (!TextUtils.isEmpty(json)) {
                settings = (CustomizationSettings) GsonUtils.getObjectFromJson(json, CustomizationSettings.class);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        if (settings == null) {
            settings = new CustomizationSettings();
        }
        KmThemeHelper themeHelper = KmThemeHelper.getInstance(this, settings);
        darkMode = themeHelper.isDarkModeEnabledForSDK();
        int accent = themeHelper.getSendButtonBackgroundColor();
        float density = getResources().getDisplayMetrics().density;

        GradientDrawable sheet = new GradientDrawable();
        float sheetRadius = 24 * density;
        sheet.setCornerRadii(new float[]{sheetRadius, sheetRadius, sheetRadius, sheetRadius, 0, 0, 0, 0});
        sheet.setColor(color(R.color.km_preview_sheet_background, R.color.km_preview_sheet_background_dark));
        findViewById(R.id.km_preview_input_bar).setBackground(sheet);

        // Pill shaped field, outlined with the brand color while typing.
        StateListDrawable field = new StateListDrawable();
        field.addState(new int[]{android.R.attr.state_focused}, fieldBackground(accent, 1.5f * density));
        field.addState(new int[]{}, fieldBackground(color(R.color.km_preview_field_stroke, R.color.km_preview_field_stroke_dark), density));
        captionEditText.setBackground(field);
        captionEditText.setTextColor(color(R.color.km_preview_input_text, R.color.km_preview_input_text_dark));
        captionEditText.setHintTextColor(color(R.color.km_preview_input_hint, R.color.km_preview_input_hint_dark));

        ColorStateList accentTint = ColorStateList.valueOf(accent);
        findViewById(R.id.km_preview_send_btn).setBackgroundTintList(accentTint);
        findViewById(R.id.km_preview_confirm).setBackgroundTintList(accentTint);
    }

    private GradientDrawable fieldBackground(int strokeColor, float strokeWidth) {
        GradientDrawable drawable = new GradientDrawable();
        drawable.setCornerRadius(23 * getResources().getDisplayMetrics().density);
        drawable.setColor(color(R.color.km_preview_field_background, R.color.km_preview_field_background_dark));
        drawable.setStroke(Math.round(strokeWidth), strokeColor);
        return drawable;
    }

    private int color(int lightColor, int darkColor) {
        return ContextCompat.getColor(this, darkMode ? darkColor : lightColor);
    }

    /**
     * Light system bar icons over the photo; dark navigation icons over the light message sheet.
     */
    private void updateSystemBarIcons() {
        WindowInsetsControllerCompat controller = WindowCompat.getInsetsController(getWindow(), getWindow().getDecorView());
        controller.setAppearanceLightStatusBars(false);
        controller.setAppearanceLightNavigationBars(captionStep && !darkMode);
    }

    private void showCaptionStep(boolean show) {
        captionStep = show;
        reviewPanel.setVisibility(show ? View.GONE : View.VISIBLE);
        captionPanel.setVisibility(show ? View.VISIBLE : View.GONE);
        updateSystemBarIcons();
        if (show) {
            captionEditText.requestFocus();
            InputMethodManager imm = (InputMethodManager) getSystemService(INPUT_METHOD_SERVICE);
            if (imm != null) {
                captionEditText.post(() -> imm.showSoftInput(captionEditText, InputMethodManager.SHOW_IMPLICIT));
            }
        }
    }

    private void showBitmap() {
        if (baseBitmap == null) {
            return;
        }
        Bitmap shown = baseBitmap;
        if (rotation != 0) {
            Matrix matrix = new Matrix();
            matrix.postRotate(rotation);
            shown = Bitmap.createBitmap(baseBitmap, 0, 0, baseBitmap.getWidth(), baseBitmap.getHeight(), matrix, true);
        }
        reviewImage.setImageBitmap(shown);
        captionImage.setImageBitmap(shown);
    }

    private void cancel() {
        setResult(RESULT_CANCELED);
        finish();
    }

    private void send() {
        findViewById(R.id.km_preview_send_btn).setEnabled(false);
        final String caption = captionEditText.getText().toString().trim();
        executor.execute(() -> {
            boolean saved = rotation == 0 || saveRotatedImage();
            runOnUiThread(() -> {
                if (!saved) {
                    findViewById(R.id.km_preview_send_btn).setEnabled(true);
                    KmToast.error(this, R.string.km_preview_save_failed, Toast.LENGTH_SHORT).show();
                    return;
                }
                setResult(RESULT_OK, new Intent()
                        .putExtra(EXTRA_IMAGE_PATH, imagePath)
                        .putExtra(EXTRA_CAPTION, caption));
                finish();
            });
        });
    }

    /**
     * Bakes the chosen rotation into the original (full resolution) file.
     */
    private boolean saveRotatedImage() {
        Bitmap full = decode(imagePath, 0, rotation);
        if (full == null) {
            return false;
        }
        // Write atomically so the original capture stays intact if encoding fails.
        AtomicFile atomicFile = new AtomicFile(new File(imagePath));
        FileOutputStream out = null;
        try {
            out = atomicFile.startWrite();
            if (!full.compress(Bitmap.CompressFormat.JPEG, 95, out)) {
                atomicFile.failWrite(out);
                return false;
            }
            atomicFile.finishWrite(out);
            return true;
        } catch (Exception e) {
            if (out != null) {
                atomicFile.failWrite(out);
            }
            e.printStackTrace();
            return false;
        } finally {
            full.recycle();
        }
    }

    /**
     * Decodes the file, applying its EXIF orientation plus an extra rotation.
     *
     * @param maxSize longest side to downsample to, or 0 for full resolution
     */
    private static Bitmap decode(String path, int maxSize, int extraRotation) {
        try {
            BitmapFactory.Options options = new BitmapFactory.Options();
            if (maxSize > 0) {
                options.inJustDecodeBounds = true;
                BitmapFactory.decodeFile(path, options);
                int sample = 1;
                while (Math.max(options.outWidth, options.outHeight) / sample > maxSize) {
                    sample *= 2;
                }
                options = new BitmapFactory.Options();
                options.inSampleSize = sample;
            }
            Bitmap bitmap = BitmapFactory.decodeFile(path, options);
            if (bitmap == null) {
                return null;
            }
            int degrees = extraRotation;
            switch (new ExifInterface(path).getAttributeInt(ExifInterface.TAG_ORIENTATION, ExifInterface.ORIENTATION_NORMAL)) {
                case ExifInterface.ORIENTATION_ROTATE_90:
                    degrees += 90;
                    break;
                case ExifInterface.ORIENTATION_ROTATE_180:
                    degrees += 180;
                    break;
                case ExifInterface.ORIENTATION_ROTATE_270:
                    degrees += 270;
                    break;
                default:
                    break;
            }
            degrees %= 360;
            if (degrees == 0) {
                return bitmap;
            }
            Matrix matrix = new Matrix();
            matrix.postRotate(degrees);
            Bitmap rotated = Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, true);
            if (rotated != bitmap) {
                bitmap.recycle();
            }
            return rotated;
        } catch (Exception | OutOfMemoryError e) {
            e.printStackTrace();
            return null;
        }
    }
}
