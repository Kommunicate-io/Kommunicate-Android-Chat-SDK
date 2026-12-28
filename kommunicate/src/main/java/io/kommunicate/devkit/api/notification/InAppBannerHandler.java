package io.kommunicate.devkit.api.notification;

import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;

import androidx.annotation.Nullable;

public interface InAppBannerHandler {

    boolean isBannerEnabled();

    void showBanner(BannerContent content, Runnable onNotShown);

    void dismissBanner();

    class BannerContent {
        public CharSequence title;
        public CharSequence text;
        public int smallIconResourceId;
        @Nullable
        public Integer iconColorResourceId;
        @Nullable
        public Bitmap largeIcon;
        @Nullable
        public Uri sound;
        public Intent openChatIntent;
    }
}
