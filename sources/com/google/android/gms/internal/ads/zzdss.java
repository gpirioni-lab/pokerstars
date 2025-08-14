package com.google.android.gms.internal.ads;

import android.content.Context;
import com.google.android.gms.ads.internal.client.zzl;
import com.google.android.gms.ads.internal.client.zzq;
import com.google.android.gms.dynamic.ObjectWrapper;

public final class zzdss implements zzdsg {
    /* access modifiers changed from: private */
    public final long zza;
    private final zzelf zzb;

    zzdss(long j10, Context context, zzdsl zzdsl, zzchd zzchd, String str) {
        this.zza = j10;
        zzezj zzu = zzchd.zzu();
        zzu.zzc(context);
        zzu.zza(new zzq());
        zzu.zzb(str);
        zzelf zza2 = zzu.zzd().zza();
        this.zzb = zza2;
        zza2.zzD(new zzdsr(this, zzdsl));
    }

    public final void zza() {
        this.zzb.zzx();
    }

    public final void zzb(zzl zzl) {
        this.zzb.zzaa(zzl);
    }

    public final void zzc() {
        this.zzb.zzW(ObjectWrapper.wrap(null));
    }
}
