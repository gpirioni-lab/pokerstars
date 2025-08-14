package com.google.android.gms.internal.ads;

import android.content.Context;
import com.google.android.gms.ads.internal.client.zze;

public final class zzfhd implements zzddf, zzcwy, zzddj {
    private final zzfhr zza;
    private final zzfhg zzb;

    zzfhd(Context context, zzfhr zzfhr) {
        this.zza = zzfhr;
        this.zzb = zzfhf.zza(context, 13);
    }

    public final void zza() {
    }

    public final void zzb() {
        if (((Boolean) zzbdd.zzd.zze()).booleanValue()) {
            zzfhr zzfhr = this.zza;
            zzfhg zzfhg = this.zzb;
            zzfhg.zzf(true);
            zzfhr.zza(zzfhg);
        }
    }

    public final void zzk() {
    }

    public final void zzl() {
        if (((Boolean) zzbdd.zzd.zze()).booleanValue()) {
            this.zzb.zzh();
        }
    }

    public final void zzp(zze zze) {
        if (((Boolean) zzbdd.zzd.zze()).booleanValue()) {
            zzfhr zzfhr = this.zza;
            zzfhg zzfhg = this.zzb;
            zzfhg.zzc(zze.zza().toString());
            zzfhg.zzf(false);
            zzfhr.zza(zzfhg);
        }
    }
}
