package com.google.android.gms.internal.ads;

import android.content.Context;
import com.google.android.gms.ads.internal.client.zzq;

final class zzcjr implements zzexs {
    private final zzciz zza;
    private Context zzb;
    private String zzc;
    private zzq zzd;

    /* synthetic */ zzcjr(zzciz zzciz, zzcjq zzcjq) {
        this.zza = zzciz;
    }

    public final /* synthetic */ zzexs zza(zzq zzq) {
        zzq.getClass();
        this.zzd = zzq;
        return this;
    }

    public final /* synthetic */ zzexs zzb(String str) {
        str.getClass();
        this.zzc = str;
        return this;
    }

    public final /* synthetic */ zzexs zzc(Context context) {
        context.getClass();
        this.zzb = context;
        return this;
    }

    public final zzext zzd() {
        zzgzb.zzc(this.zzb, Context.class);
        zzgzb.zzc(this.zzc, String.class);
        zzgzb.zzc(this.zzd, zzq.class);
        return new zzcjt(this.zza, this.zzb, this.zzc, this.zzd, (zzcjs) null);
    }
}
