package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;

public final class zzxm {
    public final int zza;
    public final zzlq[] zzb;
    public final zzxf[] zzc;
    public final zzdh zzd;
    @Nullable
    public final Object zze;

    public zzxm(zzlq[] zzlqArr, zzxf[] zzxfArr, zzdh zzdh, @Nullable Object obj) {
        this.zzb = zzlqArr;
        this.zzc = (zzxf[]) zzxfArr.clone();
        this.zzd = zzdh;
        this.zze = obj;
        this.zza = zzlqArr.length;
    }

    public final boolean zza(@Nullable zzxm zzxm, int i10) {
        if (zzxm != null && zzfk.zzD(this.zzb[i10], zzxm.zzb[i10]) && zzfk.zzD(this.zzc[i10], zzxm.zzc[i10])) {
            return true;
        }
        return false;
    }

    public final boolean zzb(int i10) {
        return this.zzb[i10] != null;
    }
}
