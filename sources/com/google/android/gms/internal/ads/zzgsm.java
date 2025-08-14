package com.google.android.gms.internal.ads;

import java.util.List;

final class zzgsm extends zzgso {
    private zzgsm() {
        super((zzgsn) null);
    }

    /* synthetic */ zzgsm(zzgsl zzgsl) {
        super((zzgsn) null);
    }

    /* access modifiers changed from: package-private */
    public final List zza(Object obj, long j10) {
        int i10;
        zzgrz zzgrz = (zzgrz) zzguu.zzh(obj, j10);
        if (zzgrz.zzc()) {
            return zzgrz;
        }
        int size = zzgrz.size();
        if (size == 0) {
            i10 = 10;
        } else {
            i10 = size + size;
        }
        zzgrz zzd = zzgrz.zzd(i10);
        zzguu.zzv(obj, j10, zzd);
        return zzd;
    }

    /* access modifiers changed from: package-private */
    public final void zzb(Object obj, long j10) {
        ((zzgrz) zzguu.zzh(obj, j10)).zzb();
    }

    /* access modifiers changed from: package-private */
    public final void zzc(Object obj, Object obj2, long j10) {
        zzgrz zzgrz = (zzgrz) zzguu.zzh(obj, j10);
        zzgrz zzgrz2 = (zzgrz) zzguu.zzh(obj2, j10);
        int size = zzgrz.size();
        int size2 = zzgrz2.size();
        if (size > 0 && size2 > 0) {
            if (!zzgrz.zzc()) {
                zzgrz = zzgrz.zzd(size2 + size);
            }
            zzgrz.addAll(zzgrz2);
        }
        if (size > 0) {
            zzgrz2 = zzgrz;
        }
        zzguu.zzv(obj, j10, zzgrz2);
    }
}
