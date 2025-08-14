package com.urbanairship.app;

import android.app.Activity;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.urbanairship.Predicate;

public class FilteredActivityListener implements ActivityListener {

    /* renamed from: a  reason: collision with root package name */
    private final ActivityListener f36558a;

    /* renamed from: b  reason: collision with root package name */
    private final Predicate<Activity> f36559b;

    public FilteredActivityListener(@NonNull ActivityListener activityListener, @NonNull Predicate<Activity> predicate) {
        this.f36558a = activityListener;
        this.f36559b = predicate;
    }

    public void onActivityCreated(@NonNull Activity activity, @Nullable Bundle bundle) {
        if (this.f36559b.apply(activity)) {
            this.f36558a.onActivityCreated(activity, bundle);
        }
    }

    public void onActivityDestroyed(@NonNull Activity activity) {
        if (this.f36559b.apply(activity)) {
            this.f36558a.onActivityDestroyed(activity);
        }
    }

    public void onActivityPaused(@NonNull Activity activity) {
        if (this.f36559b.apply(activity)) {
            this.f36558a.onActivityPaused(activity);
        }
    }

    public void onActivityResumed(@NonNull Activity activity) {
        if (this.f36559b.apply(activity)) {
            this.f36558a.onActivityResumed(activity);
        }
    }

    public void onActivitySaveInstanceState(@NonNull Activity activity, @NonNull Bundle bundle) {
        if (this.f36559b.apply(activity)) {
            this.f36558a.onActivitySaveInstanceState(activity, bundle);
        }
    }

    public void onActivityStarted(@NonNull Activity activity) {
        if (this.f36559b.apply(activity)) {
            this.f36558a.onActivityStarted(activity);
        }
    }

    public void onActivityStopped(@NonNull Activity activity) {
        if (this.f36559b.apply(activity)) {
            this.f36558a.onActivityStopped(activity);
        }
    }
}
