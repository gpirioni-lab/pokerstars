package com.google.android.gms.internal.ads;

import android.content.Context;

final class zzckf implements zzdsp {
    private final zzciz zza;
    private Context zzb;
    private zzbjp zzc;

    /* synthetic */ zzckf(zzciz zzciz, zzcke zzcke) {
        this.zza = zzciz;
    }

    public final /* synthetic */ zzdsp zza(zzbjp zzbjp) {
        zzbjp.getClass();
        this.zzc = zzbjp;
        return this;
    }

    public final /* synthetic */ zzdsp zzb(Context context) {
        context.getClass();
        this.zzb = context;
        return this;
    }

    public final zzdsq zzc() {
        zzgzb.zzc(this.zzb, Context.class);
        zzgzb.zzc(this.zzc, zzbjp.class);
        return new zzckh(this.zza, this.zzb, this.zzc, (zzckg) null);
    }
}
