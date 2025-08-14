package com.urbanairship.app;

import android.app.Activity;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class ForwardingActivityListener implements ActivityListener {

    /* renamed from: a  reason: collision with root package name */
    private final List<ActivityListener> f36560a = new ArrayList();

    public void addListener(@NonNull ActivityListener activityListener) {
        synchronized (this.f36560a) {
            this.f36560a.add(activityListener);
        }
    }

    public void onActivityCreated(@NonNull Activity activity, @Nullable Bundle bundle) {
        Iterator it = new ArrayList(this.f36560a).iterator();
        while (it.hasNext()) {
            ((ActivityListener) it.next()).onActivityCreated(activity, bundle);
        }
    }

    public void onActivityDestroyed(@NonNull Activity activity) {
        Iterator it = new ArrayList(this.f36560a).iterator();
        while (it.hasNext()) {
            ((ActivityListener) it.next()).onActivityDestroyed(activity);
        }
    }

    public void onActivityPaused(@NonNull Activity activity) {
        Iterator it = new ArrayList(this.f36560a).iterator();
        while (it.hasNext()) {
            ((ActivityListener) it.next()).onActivityPaused(activity);
        }
    }

    public void onActivityResumed(@NonNull Activity activity) {
        Iterator it = new ArrayList(this.f36560a).iterator();
        while (it.hasNext()) {
            ((ActivityListener) it.next()).onActivityResumed(activity);
        }
    }

    public void onActivitySaveInstanceState(@NonNull Activity activity, @Nullable Bundle bundle) {
        Iterator it = new ArrayList(this.f36560a).iterator();
        while (it.hasNext()) {
            ((ActivityListener) it.next()).onActivitySaveInstanceState(activity, bundle);
        }
    }

    public void onActivityStarted(@NonNull Activity activity) {
        Iterator it = new ArrayList(this.f36560a).iterator();
        while (it.hasNext()) {
            ((ActivityListener) it.next()).onActivityStarted(activity);
        }
    }

    public void onActivityStopped(@NonNull Activity activity) {
        Iterator it = new ArrayList(this.f36560a).iterator();
        while (it.hasNext()) {
            ((ActivityListener) it.next()).onActivityStopped(activity);
        }
    }

    public void removeListener(@NonNull ActivityListener activityListener) {
        synchronized (this.f36560a) {
            this.f36560a.remove(activityListener);
        }
    }
}
