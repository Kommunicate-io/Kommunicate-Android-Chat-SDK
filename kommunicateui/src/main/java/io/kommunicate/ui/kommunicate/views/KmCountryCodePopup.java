package io.kommunicate.ui.kommunicate.views;

import android.content.Context;
import android.graphics.Rect;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.WindowManager;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.PopupWindow;

import androidx.annotation.ColorInt;
import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import io.kommunicate.ui.R;
import io.kommunicate.ui.kommunicate.adapters.KmCountryCodeAdapter;
import io.kommunicate.ui.kommunicate.callbacks.KmClickHandler;
import io.kommunicate.ui.kommunicate.models.KmCountryCode;
import io.kommunicate.ui.kommunicate.utils.DimensionsUtils;
import io.kommunicate.ui.kommunicate.utils.KmCountryCodeHelper;

public class KmCountryCodePopup extends PopupWindow {
    private static final int MAX_HEIGHT_DP = 320;
    private static final int MIN_HEIGHT_DP = 160;
    private static final int ANCHOR_GAP_DP = 4;
    private static final int WINDOW_MARGIN_DP = 8;
    private static final int POPUP_ELEVATION_DP = 8;

    private final ViewTreeObserver.OnGlobalLayoutListener keepBelowAnchor = this::updatePosition;
    private View anchor;

    public KmCountryCodePopup(@NonNull Context context, KmCountryCode selectedCountry, @ColorInt int themeColor, @NonNull final KmClickHandler<KmCountryCode> kmClickHandler) {
        super(LayoutInflater.from(context).inflate(R.layout.km_country_code_picker_layout, null),
                ViewGroup.LayoutParams.WRAP_CONTENT, ViewGroup.LayoutParams.WRAP_CONTENT, true);
        setBackgroundDrawable(ContextCompat.getDrawable(context, R.drawable.km_country_code_popup_background));
        setElevation(DimensionsUtils.convertDpToPx(POPUP_ELEVATION_DP));
        setOutsideTouchable(true);
        setInputMethodMode(INPUT_METHOD_NEEDED);
        setSoftInputMode(WindowManager.LayoutParams.SOFT_INPUT_STATE_ALWAYS_HIDDEN);

        View view = getContentView();
        final KmCountryCodeAdapter adapter = new KmCountryCodeAdapter(context, KmCountryCodeHelper.getCountries(),
                selectedCountry != null ? selectedCountry.getIsoCode() : null, themeColor, (itemView, country) -> {
            dismiss();
            kmClickHandler.onItemClicked(itemView, country);
        });

        RecyclerView countryRecyclerView = view.findViewById(R.id.km_country_recycler_view);
        countryRecyclerView.setLayoutManager(new LinearLayoutManager(context));
        countryRecyclerView.setAdapter(adapter);
        countryRecyclerView.scrollToPosition(adapter.getSelectedPosition());

        EditText searchEditText = view.findViewById(R.id.km_country_search_et);
        searchEditText.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
            }

            @Override
            public void afterTextChanged(Editable s) {
                adapter.filter(s.toString());
                countryRecyclerView.scrollToPosition(0);
            }
        });
    }

    public void show(@NonNull View anchor) {
        this.anchor = anchor;
        InputMethodManager inputMethodManager = (InputMethodManager) anchor.getContext().getSystemService(Context.INPUT_METHOD_SERVICE);
        if (inputMethodManager != null) {
            inputMethodManager.hideSoftInputFromWindow(anchor.getWindowToken(), 0);
        }
        setWidth(anchor.getWidth());
        setHeight(getHeightBelowAnchor());
        showAsDropDown(anchor, 0, DimensionsUtils.convertDpToPx(ANCHOR_GAP_DP));
        anchor.getViewTreeObserver().addOnGlobalLayoutListener(keepBelowAnchor);
    }

    @Override
    public void dismiss() {
        if (anchor != null) {
            anchor.getViewTreeObserver().removeOnGlobalLayoutListener(keepBelowAnchor);
            anchor = null;
        }
        super.dismiss();
    }

    private void updatePosition() {
        if (isShowing() && anchor != null && anchor.isAttachedToWindow()) {
            update(anchor, 0, DimensionsUtils.convertDpToPx(ANCHOR_GAP_DP), anchor.getWidth(), getHeightBelowAnchor());
        }
    }

    private int getHeightBelowAnchor() {
        Rect visibleFrame = new Rect();
        anchor.getWindowVisibleDisplayFrame(visibleFrame);
        int[] anchorLocation = new int[2];
        anchor.getLocationOnScreen(anchorLocation);
        int spaceBelow = visibleFrame.bottom - (anchorLocation[1] + anchor.getHeight())
                - DimensionsUtils.convertDpToPx(ANCHOR_GAP_DP + WINDOW_MARGIN_DP);
        return Math.max(DimensionsUtils.convertDpToPx(MIN_HEIGHT_DP), Math.min(DimensionsUtils.convertDpToPx(MAX_HEIGHT_DP), spaceBelow));
    }
}
