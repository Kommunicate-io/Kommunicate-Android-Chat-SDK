package io.kommunicate.ui.conversation.richmessaging.helpers;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.StateListDrawable;

import androidx.annotation.ColorInt;
import androidx.annotation.ColorRes;
import androidx.core.content.ContextCompat;

import io.kommunicate.ui.CustomizationSettings;
import io.kommunicate.ui.R;
import io.kommunicate.ui.kommunicate.utils.DimensionsUtils;
import io.kommunicate.ui.kommunicate.utils.KmThemeHelper;

/**
 * Resolves the colors and field background used by the form rich message,
 * based on whether dark mode is enabled for the SDK.
 */
public class KmFormStyleHelper {

    private static final int FIELD_CORNER_RADIUS_DP = 8;
    private static final int FIELD_STROKE_DP = 1;
    private static final int FIELD_STROKE_FOCUSED_DP = 2;

    private final Context context;
    private final boolean isDarkMode;
    private final int themeColor;

    public KmFormStyleHelper(Context context, CustomizationSettings customizationSettings) {
        this(context, KmThemeHelper.getInstance(context, customizationSettings).isDarkModeEnabledForSDK(),
                KmThemeHelper.getInstance(context, customizationSettings).getRichMessageThemeColor());
    }

    public KmFormStyleHelper(Context context, boolean isDarkMode, @ColorInt int themeColor) {
        this.context = context;
        this.isDarkMode = isDarkMode;
        this.themeColor = themeColor;
    }

    public boolean isDarkMode() {
        return isDarkMode;
    }

    @ColorInt
    public int getThemeColor() {
        return themeColor;
    }

    @ColorInt
    public int getTextColor() {
        return getColor(R.color.km_form_text, R.color.km_form_text_night);
    }

    @ColorInt
    public int getHintColor() {
        return getColor(R.color.km_form_hint, R.color.km_form_hint_night);
    }

    @ColorInt
    public int getLabelColor() {
        return getColor(R.color.km_form_label, R.color.km_form_label_night);
    }

    @ColorInt
    public int getErrorColor() {
        return getColor(R.color.km_form_error, R.color.km_form_error_night);
    }

    @ColorInt
    public int getFieldBackgroundColor() {
        return getColor(R.color.km_form_field_background, R.color.km_form_field_background_night);
    }

    @ColorInt
    public int getBorderColor() {
        return getColor(R.color.km_form_field_border, R.color.km_form_field_border_night);
    }

    /**
     * Rounded field background: error border when activated, theme colored border when focused.
     * A new instance is returned on every call, so it is safe to set on multiple views.
     */
    public Drawable createFieldBackground() {
        float cornerRadius = DimensionsUtils.convertDpToPx(FIELD_CORNER_RADIUS_DP);
        StateListDrawable background = new StateListDrawable();
        background.addState(new int[]{android.R.attr.state_activated}, createShape(getErrorColor(), FIELD_STROKE_DP, cornerRadius));
        background.addState(new int[]{android.R.attr.state_focused, android.R.attr.state_window_focused}, createShape(themeColor, FIELD_STROKE_FOCUSED_DP, cornerRadius));
        background.addState(new int[]{}, createShape(getBorderColor(), FIELD_STROKE_DP, cornerRadius));
        return background;
    }

    public Drawable createFieldShape(float cornerRadius) {
        return createShape(getBorderColor(), FIELD_STROKE_DP, cornerRadius);
    }

    private GradientDrawable createShape(@ColorInt int strokeColor, int strokeWidthDp, float cornerRadius) {
        GradientDrawable shape = new GradientDrawable();
        shape.setShape(GradientDrawable.RECTANGLE);
        shape.setColor(getFieldBackgroundColor());
        shape.setCornerRadius(cornerRadius);
        shape.setStroke(DimensionsUtils.convertDpToPx(strokeWidthDp), strokeColor);
        return shape;
    }

    @ColorInt
    private int getColor(@ColorRes int lightColor, @ColorRes int nightColor) {
        return ContextCompat.getColor(context, isDarkMode ? nightColor : lightColor);
    }
}
