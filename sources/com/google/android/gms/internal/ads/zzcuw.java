package com.google.android.gms.internal.ads;

import android.content.Context;
import com.google.android.gms.ads.internal.client.zzba;
import com.google.android.gms.ads.internal.util.zzg;
import com.google.android.gms.ads.internal.zzt;

public final class zzcuw implements zzczd {
    private final Context zza;
    private final zzfca zzb;
    private final zzcag zzc;
    private final zzg zzd;
    private final zzdtj zze;
    private final zzfhu zzf;

    public zzcuw(Context context, zzfca zzfca, zzcag zzcag, zzg zzg, zzdtj zzdtj, zzfhu zzfhu) {
        this.zza = context;
        this.zzb = zzfca;
        this.zzc = zzcag;
        this.zzd = zzg;
        this.zze = zzdtj;
        this.zzf = zzfhu;
    }

    public final void zzbr(zzbun zzbun) {
        if (((Boolean) zzba.zzc().zzb(zzbbr.zzdM)).booleanValue()) {
            zzt.zza().zzc(this.zza, this.zzc, this.zzb.zzf, this.zzd.zzh(), this.zzf);
        }
        this.zze.zzr();
    }

    public final void zzbs(zzfbr zzfbr) {
    }
}
