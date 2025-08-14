package com.google.android.gms.internal.ads;

import java.util.Comparator;

final class zzftp extends zzfts {
    zzftp() {
        super((zzftr) null);
    }

    static final zzfts zzf(int i10) {
        return i10 < 0 ? zzfts.zzb : i10 > 0 ? zzfts.zzc : zzfts.zza;
    }

    public final int zza() {
        return 0;
    }

    public final zzfts zzb(int i10, int i11) {
        return zzf(i10 < i11 ? -1 : i10 > i11 ? 1 : 0);
    }

    public final zzfts zzc(Object obj, Object obj2, Comparator comparator) {
        return zzf(comparator.compare(obj, obj2));
    }

    public final zzfts zzd(boolean z10, boolean z11) {
        return zzf(zzfwk.zza(z10, z11));
    }

    public final zzfts zze(boolean z10, boolean z11) {
        return zzf(zzfwk.zza(false, false));
    }
}
