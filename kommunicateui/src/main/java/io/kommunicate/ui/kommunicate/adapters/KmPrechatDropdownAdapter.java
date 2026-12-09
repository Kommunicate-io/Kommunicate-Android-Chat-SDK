package io.kommunicate.ui.kommunicate.adapters;

import android.content.Context;
import android.graphics.Color;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.TextView;


import java.util.List;

import androidx.annotation.ColorInt;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import io.kommunicate.models.KmPrechatInputModel;

/**
 * Adapter class to handle prechat dropdown option
 */

public class KmPrechatDropdownAdapter extends ArrayAdapter<String> {
    private KmPrechatInputModel prechatInputModel;
    @ColorInt
    private final int textColor;
    @ColorInt
    private final int placeholderColor;

    public  KmPrechatDropdownAdapter(@NonNull Context context, int textViewResourceId, KmPrechatInputModel inputModel, List<String> data) {
        this(context, textViewResourceId, inputModel, data, Color.BLACK, Color.GRAY);
    }

    public KmPrechatDropdownAdapter(@NonNull Context context, int textViewResourceId, KmPrechatInputModel inputModel, List<String> data, @ColorInt int textColor, @ColorInt int placeholderColor) {
        super(context, textViewResourceId, data);
        this.prechatInputModel = inputModel;
        this.textColor = textColor;
        this.placeholderColor = placeholderColor;
    }

    @NonNull
    @Override
    public View getView(int position, @Nullable View convertView, @NonNull ViewGroup parent) {
        return applyTextColor(position, super.getDropDownView(position, convertView, parent));
    }

    @Override
    public View getDropDownView(int position, @Nullable View convertView, @NonNull ViewGroup parent) {
        return applyTextColor(position, super.getDropDownView(position, convertView, parent));
    }

    private View applyTextColor(int position, View view) {
        boolean isPlaceholder = position == 0 && prechatInputModel.getPlaceholder() != null;
        ((TextView) view).setTextColor(isPlaceholder ? placeholderColor : textColor);
        return view;
    }

    @Override
    public boolean isEnabled(int position) {
        return position != 0;
    }
}
