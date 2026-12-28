package io.kommunicate.utils;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import java.lang.ref.WeakReference;

public final class KmAppStateTracker implements Application.ActivityLifecycleCallbacks {

    private static final KmAppStateTracker INSTANCE = new KmAppStateTracker();

    private volatile boolean registered;
    private volatile int startedActivityCount;
    private volatile WeakReference<Activity> resumedActivity = new WeakReference<>(null);

    private KmAppStateTracker() {
    }

    public static synchronized void register(Application application) {
        if (application != null && !INSTANCE.registered) {
            application.registerActivityLifecycleCallbacks(INSTANCE);
            INSTANCE.registered = true;
        }
    }

    public static boolean isRegistered() {
        return INSTANCE.registered;
    }

    public static boolean isAppInForeground() {
        return INSTANCE.startedActivityCount > 0;
    }

    @Nullable
    public static Activity getResumedActivity() {
        return INSTANCE.resumedActivity.get();
    }

    @Override
    public void onActivityStarted(@NonNull Activity activity) {
        startedActivityCount++;
    }

    @Override
    public void onActivityResumed(@NonNull Activity activity) {
        resumedActivity = new WeakReference<>(activity);
    }

    @Override
    public void onActivityPaused(@NonNull Activity activity) {
        if (resumedActivity.get() == activity) {
            resumedActivity = new WeakReference<>(null);
        }
    }

    @Override
    public void onActivityStopped(@NonNull Activity activity) {
        startedActivityCount = Math.max(0, startedActivityCount - 1);
    }

    @Override
    public void onActivityCreated(@NonNull Activity activity, @Nullable Bundle savedInstanceState) {
    }

    @Override
    public void onActivitySaveInstanceState(@NonNull Activity activity, @NonNull Bundle outState) {
    }

    @Override
    public void onActivityDestroyed(@NonNull Activity activity) {
    }
}
