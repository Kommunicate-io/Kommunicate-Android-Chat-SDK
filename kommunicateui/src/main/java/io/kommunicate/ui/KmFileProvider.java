package io.kommunicate.ui;

import android.app.Application;
import android.content.Context;

import androidx.core.content.FileProvider;

import io.kommunicate.devkit.api.notification.NotificationService;
import io.kommunicate.ui.notification.KmInAppBanner;
import io.kommunicate.utils.KmAppStateTracker;

/**
 * Created by ashish on 20/04/18.
 */

public class KmFileProvider extends FileProvider {

    @Override
    public boolean onCreate() {
        Context context = getContext();
        Context appContext = context != null ? context.getApplicationContext() : null;
        if (appContext instanceof Application) {
            KmAppStateTracker.register((Application) appContext);
            NotificationService.setInAppBannerHandler(new KmInAppBanner(appContext));
        }
        return super.onCreate();
    }
}
