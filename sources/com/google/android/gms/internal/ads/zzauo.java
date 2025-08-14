package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.app.Application;

final class zzauo implements zzaur {
    final /* synthetic */ Activity zza;

    zzauo(zzaus zzaus, Activity activity) {
        this.zza = activity;
    }

    public final void zza(Application.ActivityLifecycleCallbacks activityLifecycleCallbacks) {
        activityLifecycleCallbacks.onActivityStopped(this.zza);
    }
}
