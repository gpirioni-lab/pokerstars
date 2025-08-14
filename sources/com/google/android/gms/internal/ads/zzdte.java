package com.google.android.gms.internal.ads;

import java.util.List;

public final /* synthetic */ class zzdte implements Runnable {
    public final /* synthetic */ zzdtj zza;
    public final /* synthetic */ zzfcw zzb;
    public final /* synthetic */ zzbks zzc;
    public final /* synthetic */ List zzd;
    public final /* synthetic */ String zze;

    public /* synthetic */ zzdte(zzdtj zzdtj, zzfcw zzfcw, zzbks zzbks, List list, String str) {
        this.zza = zzdtj;
        this.zzb = zzfcw;
        this.zzc = zzbks;
        this.zzd = list;
        this.zze = str;
    }

    public final void run() {
        this.zza.zzn(this.zzb, this.zzc, this.zzd, this.zze);
    }
}
