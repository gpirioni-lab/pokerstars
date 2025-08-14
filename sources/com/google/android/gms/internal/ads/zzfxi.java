package com.google.android.gms.internal.ads;

import java.util.Set;

final class zzfxi extends zzfxf {
    private zzfxi() {
        super((zzfxe) null);
    }

    /* synthetic */ zzfxi(zzfxh zzfxh) {
        super((zzfxe) null);
    }

    /* access modifiers changed from: package-private */
    public final int zza(zzfxj zzfxj) {
        int zzz;
        synchronized (zzfxj) {
            zzz = zzfxj.remaining - 1;
            zzfxj.remaining = zzz;
        }
        return zzz;
    }

    /* access modifiers changed from: package-private */
    public final void zzb(zzfxj zzfxj, Set set, Set set2) {
        synchronized (zzfxj) {
            if (zzfxj.seenExceptions == null) {
                zzfxj.seenExceptions = set2;
            }
        }
    }
}
