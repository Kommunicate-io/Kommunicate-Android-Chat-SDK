package io.kommunicate.ui.conversation.richmessaging.form;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import io.kommunicate.ui.CustomizationSettings;
import io.kommunicate.ui.conversation.richmessaging.helpers.KmFormStyleHelper;
import io.kommunicate.ui.conversation.richmessaging.models.v2.KmFormPayloadModel;
import io.kommunicate.ui.kommunicate.utils.KmThemeHelper;

import java.util.List;

public class KmDropdownItemAdapter extends ArrayAdapter<KmFormPayloadModel.Options> {

    private Context context;
    private CustomizationSettings customizationSettings;
    private KmFormStyleHelper styleHelper;

    public KmDropdownItemAdapter(@NonNull Context context, CustomizationSettings customizationSettings, int textViewResourceId, List<KmFormPayloadModel.Options> itemList) {
        super(context, textViewResourceId, itemList);
        this.context = context;
        this.customizationSettings = customizationSettings;
        this.styleHelper = new KmFormStyleHelper(context, customizationSettings);
    }

    @NonNull
    @Override
    public View getView(int position, @Nullable View convertView, @NonNull ViewGroup parent) {
        TextView label = (TextView) super.getView(position, convertView, parent);
        label.setTextColor(styleHelper.getTextColor());
        label.setText(getItem(position).getLabel());
        return label;
    }

    @Override
    public View getDropDownView(int position, @Nullable View convertView, @NonNull ViewGroup parent) {
        TextView label = (TextView) super.getDropDownView(position, convertView, parent);
        label.setTextColor(styleHelper.getTextColor());
        if (KmThemeHelper.getInstance(context, customizationSettings).isDarkModeEnabledForSDK()) {
            label.setBackgroundColor(styleHelper.getFieldBackgroundColor());
        }
        label.setText(getItem(position).getLabel());
        return label;
    }
}
