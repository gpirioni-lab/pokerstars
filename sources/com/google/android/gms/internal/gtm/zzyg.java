package com.google.android.gms.internal.gtm;

import java.util.List;

final class zzyg extends zzyi {
    private zzyg() {
        super((zzyh) null);
    }

    /* synthetic */ zzyg(zzyf zzyf) {
        super((zzyh) null);
    }

    /* access modifiers changed from: package-private */
    public final List zza(Object obj, long j10) {
        int i10;
        zzxr zzxr = (zzxr) zzaai.zzf(obj, j10);
        if (zzxr.zzc()) {
            return zzxr;
        }
        int size = zzxr.size();
        if (size == 0) {
            i10 = 10;
        } else {
            i10 = size + size;
        }
        zzxr zzd = zzxr.zzd(i10);
        zzaai.zzs(obj, j10, zzd);
        return zzd;
    }

    /* access modifiers changed from: package-private */
    public final void zzb(Object obj, long j10) {
        ((zzxr) zzaai.zzf(obj, j10)).zzb();
    }

    /* access modifiers changed from: package-private */
    public final void zzc(Object obj, Object obj2, long j10) {
        zzxr zzxr = (zzxr) zzaai.zzf(obj, j10);
        zzxr zzxr2 = (zzxr) zzaai.zzf(obj2, j10);
        int size = zzxr.size();
        int size2 = zzxr2.size();
        if (size > 0 && size2 > 0) {
            if (!zzxr.zzc()) {
                zzxr = zzxr.zzd(size2 + size);
            }
            zzxr.addAll(zzxr2);
        }
        if (size > 0) {
            zzxr2 = zzxr;
        }
        zzaai.zzs(obj, j10, zzxr2);
    }
}
