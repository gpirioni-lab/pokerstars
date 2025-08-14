package com.google.android.gms.internal.gtm;

import android.content.ComponentName;

final class zzcc implements Runnable {
    final /* synthetic */ ComponentName zza;
    final /* synthetic */ zzcd zzb;

    zzcc(zzcd zzcd, ComponentName componentName) {
        this.zzb = zzcd;
        this.zza = componentName;
    }

    public final void run() {
        zzce.zzb(this.zzb.zza, this.zza);
    }
}
