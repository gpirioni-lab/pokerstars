package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.app.Application;

final class zzarl implements zzarm {
    final /* synthetic */ Activity zza;

    zzarl(zzarn zzarn, Activity activity) {
        this.zza = activity;
    }

    public final void zza(Application.ActivityLifecycleCallbacks activityLifecycleCallbacks) {
        activityLifecycleCallbacks.onActivityDestroyed(this.zza);
    }
}
