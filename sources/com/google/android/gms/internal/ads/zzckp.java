package com.google.android.gms.internal.ads;

import android.content.Context;
import com.google.android.gms.ads.internal.client.zzq;

final class zzckp implements zzezj {
    private final zzciz zza;
    private Context zzb;
    private String zzc;
    private zzq zzd;

    /* synthetic */ zzckp(zzciz zzciz, zzcko zzcko) {
        this.zza = zzciz;
    }

    public final /* synthetic */ zzezj zza(zzq zzq) {
        zzq.getClass();
        this.zzd = zzq;
        return this;
    }

    public final /* synthetic */ zzezj zzb(String str) {
        str.getClass();
        this.zzc = str;
        return this;
    }

    public final /* synthetic */ zzezj zzc(Context context) {
        context.getClass();
        this.zzb = context;
        return this;
    }

    public final zzezk zzd() {
        zzgzb.zzc(this.zzb, Context.class);
        zzgzb.zzc(this.zzc, String.class);
        zzgzb.zzc(this.zzd, zzq.class);
        return new zzckr(this.zza, this.zzb, this.zzc, this.zzd, (zzckq) null);
    }
}
