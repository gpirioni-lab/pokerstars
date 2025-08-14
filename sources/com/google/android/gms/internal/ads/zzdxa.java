package com.google.android.gms.internal.ads;

import android.content.Context;
import android.text.TextUtils;

final class zzdxa implements zzczd {
    private final Context zza;
    private final zzbyf zzb;

    zzdxa(Context context, zzbyf zzbyf) {
        this.zza = context;
        this.zzb = zzbyf;
    }

    public final void zzbr(zzbun zzbun) {
    }

    public final void zzbs(zzfbr zzfbr) {
        if (!TextUtils.isEmpty(zzfbr.zzb.zzb.zzd)) {
            this.zzb.zzp(this.zza, zzfbr.zza.zza.zzd);
            this.zzb.zzl(this.zza, zzfbr.zzb.zzb.zzd);
        }
    }
}
