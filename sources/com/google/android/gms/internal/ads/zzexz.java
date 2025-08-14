package com.google.android.gms.internal.ads;

import com.google.common.util.concurrent.ListenableFuture;

final class zzexz implements zzfeh {
    private final zzeyv zza;

    public zzexz(zzeyv zzeyv) {
        this.zza = zzeyv;
    }

    public final ListenableFuture zza(zzfei zzfei) {
        zzeya zzeya = (zzeya) zzfei;
        return ((zzexw) this.zza).zzb(zzeya.zzb, zzeya.zza, (zzcvp) null);
    }

    public final void zzb(zzfdw zzfdw) {
        zzfdw.zza = ((zzexw) this.zza).zza();
    }
}
