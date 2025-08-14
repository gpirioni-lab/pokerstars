package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.app.Application;

final class zzarg implements zzarm {
    final /* synthetic */ Activity zza;

    zzarg(zzarn zzarn, Activity activity) {
        this.zza = activity;
    }

    public final void zza(Application.ActivityLifecycleCallbacks activityLifecycleCallbacks) {
        activityLifecycleCallbacks.onActivityStarted(this.zza);
    }
}
