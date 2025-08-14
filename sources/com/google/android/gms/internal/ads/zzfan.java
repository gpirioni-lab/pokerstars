package com.google.android.gms.internal.ads;

import com.google.android.gms.ads.internal.client.zze;

public final /* synthetic */ class zzfan implements Runnable {
    public final /* synthetic */ zzfao zza;
    public final /* synthetic */ zze zzb;

    public /* synthetic */ zzfan(zzfao zzfao, zze zze) {
        this.zza = zzfao;
        this.zzb = zze;
    }

    public final void run() {
        zzfao zzfao = this.zza;
        zzfao.zze.zzd.zzbF(this.zzb);
    }
}
