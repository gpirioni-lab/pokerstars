package com.google.android.gms.internal.ads;

import androidx.annotation.VisibleForTesting;
import com.google.android.exoplayer2.C;

@VisibleForTesting
public final class zztm extends zzcw {
    private final zzbp zzc;

    public zztm(zzbp zzbp) {
        this.zzc = zzbp;
    }

    public final int zza(Object obj) {
        return obj == zztl.zzd ? 0 : -1;
    }

    public final int zzb() {
        return 1;
    }

    public final int zzc() {
        return 1;
    }

    public final zzct zzd(int i10, zzct zzct, boolean z10) {
        Integer num;
        Object obj = null;
        if (z10) {
            num = 0;
        } else {
            num = null;
        }
        if (z10) {
            obj = zztl.zzd;
        }
        zzct.zzl(num, obj, 0, C.TIME_UNSET, 0, zzd.zza, true);
        return zzct;
    }

    public final zzcv zze(int i10, zzcv zzcv, long j10) {
        zzcv zzcv2 = zzcv;
        zzcv.zza(zzcv.zza, this.zzc, (Object) null, C.TIME_UNSET, C.TIME_UNSET, C.TIME_UNSET, false, true, (zzbf) null, 0, C.TIME_UNSET, 0, 0, 0);
        zzcv zzcv3 = zzcv;
        zzcv3.zzm = true;
        return zzcv3;
    }

    public final Object zzf(int i10) {
        return zztl.zzd;
    }
}
