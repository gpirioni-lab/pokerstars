package com.google.android.gms.internal.ads;

import android.content.Context;

final class zzcjh implements zzewe {
    private final zzciz zza;
    private Context zzb;
    private String zzc;

    /* synthetic */ zzcjh(zzciz zzciz, zzcjg zzcjg) {
        this.zza = zzciz;
    }

    public final /* synthetic */ zzewe zza(String str) {
        str.getClass();
        this.zzc = str;
        return this;
    }

    public final /* synthetic */ zzewe zzb(Context context) {
        context.getClass();
        this.zzb = context;
        return this;
    }

    public final zzewf zzc() {
        zzgzb.zzc(this.zzb, Context.class);
        zzgzb.zzc(this.zzc, String.class);
        return new zzcjj(this.zza, this.zzb, this.zzc, (zzcji) null);
    }
}
