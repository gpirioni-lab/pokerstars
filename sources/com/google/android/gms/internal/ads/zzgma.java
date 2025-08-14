package com.google.android.gms.internal.ads;

public final class zzgma extends zzgrq implements zzgtb {
    /* access modifiers changed from: private */
    public static final zzgma zzb;

    static {
        zzgma zzgma = new zzgma();
        zzb = zzgma;
        zzgrq.zzaU(zzgma.class, zzgma);
    }

    private zzgma() {
    }

    public static zzgma zzc() {
        return zzb;
    }

    public static zzgma zzd(zzgqi zzgqi, zzgrc zzgrc) throws zzgsc {
        return (zzgma) zzgrq.zzaG(zzb, zzgqi, zzgrc);
    }

    /* access modifiers changed from: protected */
    public final Object zzb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zzgrq.zzaR(zzb, "\u0000\u0000", (Object[]) null);
        }
        if (i11 == 3) {
            return new zzgma();
        }
        if (i11 == 4) {
            return new zzglz((zzgly) null);
        }
        if (i11 != 5) {
            return null;
        }
        return zzb;
    }
}
