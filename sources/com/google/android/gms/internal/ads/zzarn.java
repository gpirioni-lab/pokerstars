package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import java.lang.ref.WeakReference;

final class zzarn implements Application.ActivityLifecycleCallbacks {
    private final Application zza;
    private final WeakReference zzb;
    private boolean zzc = false;

    public zzarn(Application application, Application.ActivityLifecycleCallbacks activityLifecycleCallbacks) {
        this.zzb = new WeakReference(activityLifecycleCallbacks);
        this.zza = application;
    }

    public final void onActivityCreated(Activity activity, Bundle bundle) {
        zza(new zzarf(this, activity, bundle));
    }

    public final void onActivityDestroyed(Activity activity) {
        zza(new zzarl(this, activity));
    }

    public final void onActivityPaused(Activity activity) {
        zza(new zzari(this, activity));
    }

    public final void onActivityResumed(Activity activity) {
        zza(new zzarh(this, activity));
    }

    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        zza(new zzark(this, activity, bundle));
    }

    public final void onActivityStarted(Activity activity) {
        zza(new zzarg(this, activity));
    }

    public final void onActivityStopped(Activity activity) {
        zza(new zzarj(this, activity));
    }

    /* access modifiers changed from: protected */
    public final void zza(zzarm zzarm) {
        try {
            Application.ActivityLifecycleCallbacks activityLifecycleCallbacks = (Application.ActivityLifecycleCallbacks) this.zzb.get();
            if (activityLifecycleCallbacks != null) {
                zzarm.zza(activityLifecycleCallbacks);
            } else if (!this.zzc) {
                this.zza.unregisterActivityLifecycleCallbacks(this);
                this.zzc = true;
            }
        } catch (Exception unused) {
        }
    }
}
