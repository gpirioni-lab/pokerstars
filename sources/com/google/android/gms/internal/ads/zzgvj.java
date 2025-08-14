package com.google.android.gms.internal.ads;

public final class zzgvj extends zzgrq implements zzgtb {
    /* access modifiers changed from: private */
    public static final zzgvj zzb;
    private zzgrz zzd = zzgrq.zzaN();

    static {
        zzgvj zzgvj = new zzgvj();
        zzb = zzgvj;
        zzgrq.zzaU(zzgvj.class, zzgvj);
    }

    private zzgvj() {
    }

    public static zzgvi zza() {
        return (zzgvi) zzb.zzaA();
    }

    static /* synthetic */ void zzd(zzgvj zzgvj, zzgvh zzgvh) {
        zzgvh.getClass();
        zzgrz zzgrz = zzgvj.zzd;
        if (!zzgrz.zzc()) {
            zzgvj.zzd = zzgrq.zzaO(zzgrz);
        }
        zzgvj.zzd.add(zzgvh);
    }

    /* access modifiers changed from: protected */
    public final Object zzb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zzgrq.zzaR(zzb, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"zzd", zzgvh.class});
        } else if (i11 == 3) {
            return new zzgvj();
        } else {
            if (i11 == 4) {
                return new zzgvi((zzgvf) null);
            }
            if (i11 != 5) {
                return null;
            }
            return zzb;
        }
    }
}
