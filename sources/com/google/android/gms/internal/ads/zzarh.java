package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.app.Application;

final class zzarh implements zzarm {
    final /* synthetic */ Activity zza;

    zzarh(zzarn zzarn, Activity activity) {
        this.zza = activity;
    }

    public final void zza(Application.ActivityLifecycleCallbacks activityLifecycleCallbacks) {
        activityLifecycleCallbacks.onActivityResumed(this.zza);
    }
}
