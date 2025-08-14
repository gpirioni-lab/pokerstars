package com.google.android.gms.internal.ads;

import com.google.android.gms.ads.internal.client.zze;

public final /* synthetic */ class zzels implements Runnable {
    public final /* synthetic */ zzelt zza;
    public final /* synthetic */ zze zzb;

    public /* synthetic */ zzels(zzelt zzelt, zze zze) {
        this.zza = zzelt;
        this.zzb = zze;
    }

    public final void run() {
        zzelt zzelt = this.zza;
        zzelt.zze.zzd.zza().zzbF(this.zzb);
    }
}
