package io.kommunicate.ui.notification;

import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Color;
import android.graphics.PorterDuff;
import android.graphics.drawable.AdaptiveIconDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.media.AudioAttributes;
import android.media.Ringtone;
import android.media.RingtoneManager;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.core.content.ContextCompat;
import androidx.core.graphics.ColorUtils;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.List;

import io.kommunicate.commons.commons.core.utils.Utils;
import io.kommunicate.commons.file.FileUtils;
import io.kommunicate.commons.json.GsonUtils;
import io.kommunicate.devkit.api.account.user.MobiComUserPreference;
import io.kommunicate.devkit.api.notification.InAppBannerHandler;
import io.kommunicate.ui.CustomizationSettings;
import io.kommunicate.ui.R;
import io.kommunicate.ui.utils.InsetHelper;
import io.kommunicate.utils.KmAppSettingPreferences;
import io.kommunicate.utils.KmAppStateTracker;

public class KmInAppBanner implements InAppBannerHandler {

    private static final String TAG = "KmInAppBanner";
    private static final long DISPLAY_TIME_MS = 5000;
    private static final int EXPANDED_MAX_LINES = 8;
    private static final int ARROW_CIRCLE_ALPHA = 0x20;
    private static final double LIGHT_BACKGROUND_LUMINANCE = 0.4;

    private final Context context;
    private final Handler mainHandler = new Handler(Looper.getMainLooper());
    private final Runnable hideBanner = this::hide;
    private View bannerView;
    private Ringtone ringtone;

    public KmInAppBanner(Context context) {
        this.context = context;
    }

    @Override
    public boolean isBannerEnabled() {
        return loadColors() != null;
    }

    @Override
    public void showBanner(BannerContent content, Runnable onNotShown) {
        BannerColors colors = loadColors();
        mainHandler.post(() -> {
            try {
                Activity activity = KmAppStateTracker.getResumedActivity();
                if (colors != null && activity != null && !activity.isFinishing()) {
                    if (!KmAppSettingPreferences.isInAppNotificationEnable() || !MobiComUserPreference.getInstance(context).isLoggedIn()) {
                        return;
                    }
                    show(activity, content, colors);
                    playSound(content.sound);
                    return;
                }
            } catch (Exception e) {
                Utils.printLog(context, TAG, "Unable to show in-app banner: " + e);
                hide();
            }
            new Thread(onNotShown).start();
        });
    }

    @Override
    public void dismissBanner() {
        mainHandler.removeCallbacksAndMessages(null);
        mainHandler.post(hideBanner);
    }

    private BannerColors loadColors() {
        String settingsJson = FileUtils.loadSettingsJsonFile(context);
        if (TextUtils.isEmpty(settingsJson)) {
            return null;
        }
        CustomizationSettings settings = (CustomizationSettings) GsonUtils.getObjectFromJson(settingsJson, CustomizationSettings.class);
        if (settings == null) {
            return null;
        }

        boolean isDarkMode = isDarkMode(settings);
        Integer background = parseColor(settings.getInAppNotificationBackgroundColor(), isDarkMode);
        Integer title = parseColor(settings.getInAppNotificationTitleColor(), isDarkMode);
        Integer content = parseColor(settings.getInAppNotificationContentColor(), isDarkMode);
        if (background == null && title == null && content == null) {
            return null;
        }

        BannerColors colors = new BannerColors();
        colors.background = background != null ? background
                : getColor(isDarkMode ? R.color.km_in_app_banner_background_dark : R.color.km_in_app_banner_background_light);
        boolean isLightBackground = ColorUtils.calculateLuminance(colors.background) > LIGHT_BACKGROUND_LUMINANCE;
        colors.title = title != null ? title
                : getColor(isLightBackground ? R.color.km_in_app_banner_title_on_light : R.color.km_in_app_banner_title_on_dark);
        colors.content = content != null ? content
                : getColor(isLightBackground ? R.color.km_in_app_banner_content_on_light : R.color.km_in_app_banner_content_on_dark);
        return colors;
    }

    private boolean isDarkMode(CustomizationSettings settings) {
        int nightMode = context.getResources().getConfiguration().uiMode & Configuration.UI_MODE_NIGHT_MASK;
        return settings.getUseDarkMode() && nightMode == Configuration.UI_MODE_NIGHT_YES;
    }

    private Integer parseColor(List<String> lightAndDarkColors, boolean isDarkMode) {
        try {
            return Color.parseColor(lightAndDarkColors.get(isDarkMode ? 1 : 0));
        } catch (Exception e) {
            return null;
        }
    }

    private int getColor(int colorResource) {
        return ContextCompat.getColor(context, colorResource);
    }

    private void show(Activity activity, BannerContent content, BannerColors colors) {
        hide();

        ViewGroup decorView = (ViewGroup) activity.getWindow().getDecorView();
        View banner = LayoutInflater.from(activity).inflate(R.layout.km_in_app_banner, decorView, false);
        banner.setBackground(createRoundedBackground(colors.background, R.dimen.km_in_app_banner_corner_radius));

        TextView titleView = banner.findViewById(R.id.km_in_app_banner_title);
        titleView.setText(content.title);
        titleView.setTextColor(colors.title);

        TextView timeView = banner.findViewById(R.id.km_in_app_banner_time);
        timeView.setTextColor(colors.content);

        TextView contentView = banner.findViewById(R.id.km_in_app_banner_content);
        contentView.setText(content.text);
        contentView.setTextColor(colors.content);

        setUpExpandArrow(banner, contentView, colors);
        showSmallIcon(banner.findViewById(R.id.km_in_app_banner_icon), content, colors);

        ImageView photoView = banner.findViewById(R.id.km_in_app_banner_photo);
        if (content.largeIcon != null) {
            photoView.setImageBitmap(content.largeIcon);
            photoView.setBackground(createRoundedBackground(Color.TRANSPARENT, R.dimen.km_in_app_banner_photo_corner_radius));
            photoView.setClipToOutline(true);
        } else {
            photoView.setVisibility(View.GONE);
        }

        banner.setOnClickListener(view -> {
            hide();
            activity.startActivity(content.openChatIntent);
        });

        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) banner.getLayoutParams();
        Insets insets = getSystemInsets(decorView);
        layoutParams.topMargin += insets.top;
        layoutParams.leftMargin += insets.left;
        layoutParams.rightMargin += insets.right;

        bannerView = banner;
        decorView.addView(banner);
        mainHandler.postDelayed(hideBanner, DISPLAY_TIME_MS);
    }

    private void setUpExpandArrow(View banner, TextView contentView, BannerColors colors) {
        ImageView arrowView = banner.findViewById(R.id.km_in_app_banner_arrow);
        arrowView.setBackground(createCircle(ColorUtils.setAlphaComponent(colors.title, ARROW_CIRCLE_ALPHA)));
        arrowView.setColorFilter(colors.title, PorterDuff.Mode.SRC_IN);

        banner.findViewById(R.id.km_in_app_banner_expand).setOnClickListener(view -> {
            boolean expand = contentView.getMaxLines() == 1;
            contentView.setMaxLines(expand ? EXPANDED_MAX_LINES : 1);
            arrowView.setRotation(expand ? 180 : 0);
            mainHandler.removeCallbacks(hideBanner);
            mainHandler.postDelayed(hideBanner, DISPLAY_TIME_MS);
        });
    }

    private void showSmallIcon(ImageView iconView, BannerContent content, BannerColors colors) {
        Drawable icon = ContextCompat.getDrawable(context, content.smallIconResourceId);
        iconView.setImageDrawable(icon);
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O && icon instanceof AdaptiveIconDrawable) {
            return;
        }

        iconView.setBackground(createCircle(content.iconColorResourceId != null ? getColor(content.iconColorResourceId) : colors.title));
        int padding = context.getResources().getDimensionPixelSize(R.dimen.km_in_app_banner_icon_padding);
        iconView.setPadding(padding, padding, padding, padding);
        iconView.setColorFilter(colors.background, PorterDuff.Mode.SRC_IN);
    }

    private GradientDrawable createCircle(int color) {
        GradientDrawable circle = new GradientDrawable();
        circle.setShape(GradientDrawable.OVAL);
        circle.setColor(color);
        return circle;
    }

    private GradientDrawable createRoundedBackground(int color, int radiusResource) {
        GradientDrawable background = new GradientDrawable();
        background.setColor(color);
        background.setCornerRadius(context.getResources().getDimension(radiusResource));
        return background;
    }

    private void playSound(Uri sound) {
        if (sound == null) {
            return;
        }
        try {
            ringtone = RingtoneManager.getRingtone(context, sound);
            if (ringtone != null) {
                ringtone.setAudioAttributes(new AudioAttributes.Builder()
                        .setContentType(AudioAttributes.CONTENT_TYPE_SONIFICATION)
                        .setUsage(AudioAttributes.USAGE_NOTIFICATION).build());
                ringtone.play();
            }
        } catch (Exception e) {
            Utils.printLog(context, TAG, "Unable to play in-app banner sound: " + e);
        }
    }

    private Insets getSystemInsets(View decorView) {
        if (InsetHelper.isPlatformInsetsApiUsable()) {
            WindowInsetsCompat windowInsets = ViewCompat.getRootWindowInsets(decorView);
            if (windowInsets != null) {
                return windowInsets.getInsets(InsetHelper.systemTypeMask | InsetHelper.cameraTypeMask);
            }
        }
        return Insets.NONE;
    }

    private void hide() {
        mainHandler.removeCallbacks(hideBanner);
        if (bannerView != null && bannerView.getParent() instanceof ViewGroup) {
            ((ViewGroup) bannerView.getParent()).removeView(bannerView);
        }
        bannerView = null;
        if (ringtone != null) {
            ringtone.stop();
            ringtone = null;
        }
    }

    private static class BannerColors {
        int background;
        int title;
        int content;
    }
}
