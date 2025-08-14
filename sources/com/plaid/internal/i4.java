package com.plaid.internal;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import java.lang.ref.WeakReference;
import org.jetbrains.annotations.NotNull;

public final class i4 implements Application.ActivityLifecycleCallbacks {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public WeakReference<Activity> f22363a = new WeakReference<>((Object) null);

    public void onActivityCreated(@NotNull Activity activity, Bundle bundle) {
        if (s.W(activity.getClass().getName(), "com.plaid", false, 2, (Object) null)) {
            this.f22363a = new WeakReference<>(activity);
        }
    }

    public void onActivityDestroyed(@NotNull Activity activity) {
    }

    public void onActivityPaused(@NotNull Activity activity) {
    }

    public void onActivityResumed(@NotNull Activity activity) {
        if (s.W(activity.getClass().getName(), "com.plaid", false, 2, (Object) null)) {
            this.f22363a = new WeakReference<>(activity);
        }
    }

    public void onActivitySaveInstanceState(@NotNull Activity activity, @NotNull Bundle bundle) {
    }

    public void onActivityStarted(@NotNull Activity activity) {
        if (s.W(activity.getClass().getName(), "com.plaid", false, 2, (Object) null)) {
            this.f22363a = new WeakReference<>(activity);
        }
    }

    public void onActivityStopped(@NotNull Activity activity) {
    }
}
