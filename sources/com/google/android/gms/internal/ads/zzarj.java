package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.app.Application;

final class zzarj implements zzarm {
    final /* synthetic */ Activity zza;

    zzarj(zzarn zzarn, Activity activity) {
        this.zza = activity;
    }

    public final void zza(Application.ActivityLifecycleCallbacks activityLifecycleCallbacks) {
        activityLifecycleCallbacks.onActivityStopped(this.zza);
    }
}
