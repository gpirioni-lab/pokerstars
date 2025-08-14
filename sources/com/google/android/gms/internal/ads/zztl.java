package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;

final class zztl extends zztg {
    public static final Object zzd = new Object();
    @Nullable
    private final Object zze;
    /* access modifiers changed from: private */
    @Nullable
    public final Object zzf;

    private zztl(zzcw zzcw, @Nullable Object obj, @Nullable Object obj2) {
        super(zzcw);
        this.zze = obj;
        this.zzf = obj2;
    }

    public static zztl zzq(zzbp zzbp) {
        return new zztl(new zztm(zzbp), zzcv.zza, zzd);
    }

    public static zztl zzr(zzcw zzcw, @Nullable Object obj, @Nullable Object obj2) {
        return new zztl(zzcw, obj, obj2);
    }

    public final int zza(Object obj) {
        Object obj2;
        zzcw zzcw = this.zzc;
        if (zzd.equals(obj) && (obj2 = this.zzf) != null) {
            obj = obj2;
        }
        return zzcw.zza(obj);
    }

    public final zzct zzd(int i10, zzct zzct, boolean z10) {
        this.zzc.zzd(i10, zzct, z10);
        if (zzfk.zzD(zzct.zzc, this.zzf) && z10) {
            zzct.zzc = zzd;
        }
        return zzct;
    }

    public final zzcv zze(int i10, zzcv zzcv, long j10) {
        this.zzc.zze(i10, zzcv, j10);
        if (zzfk.zzD(zzcv.zzc, this.zze)) {
            zzcv.zzc = zzcv.zza;
        }
        return zzcv;
    }

    public final Object zzf(int i10) {
        Object zzf2 = this.zzc.zzf(i10);
        if (zzfk.zzD(zzf2, this.zzf)) {
            return zzd;
        }
        return zzf2;
    }

    public final zztl zzp(zzcw zzcw) {
        return new zztl(zzcw, this.zze, this.zzf);
    }
}
