package com.google.android.gms.internal.ads;

import java.util.NoSuchElementException;

final class zzgtm extends zzgqa {
    final zzgtq zza;
    zzgqc zzb = zzb();
    final /* synthetic */ zzgts zzc;

    zzgtm(zzgts zzgts) {
        this.zzc = zzgts;
        this.zza = new zzgtq(zzgts, (zzgtp) null);
    }

    private final zzgqc zzb() {
        zzgtq zzgtq = this.zza;
        if (zzgtq.hasNext()) {
            return zzgtq.next().iterator();
        }
        return null;
    }

    public final boolean hasNext() {
        return this.zzb != null;
    }

    public final byte zza() {
        zzgqc zzgqc = this.zzb;
        if (zzgqc != null) {
            byte zza2 = zzgqc.zza();
            if (!this.zzb.hasNext()) {
                this.zzb = zzb();
            }
            return zza2;
        }
        throw new NoSuchElementException();
    }
}
