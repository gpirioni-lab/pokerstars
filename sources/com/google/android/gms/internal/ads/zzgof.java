package com.google.android.gms.internal.ads;

public final class zzgof extends zzgrq implements zzgtb {
    /* access modifiers changed from: private */
    public static final zzgof zzb;
    private int zzd;

    static {
        zzgof zzgof = new zzgof();
        zzb = zzgof;
        zzgrq.zzaU(zzgof.class, zzgof);
    }

    private zzgof() {
    }

    public static zzgof zzd() {
        return zzb;
    }

    public static zzgof zze(zzgqi zzgqi, zzgrc zzgrc) throws zzgsc {
        return (zzgof) zzgrq.zzaG(zzb, zzgqi, zzgrc);
    }

    public final int zza() {
        return this.zzd;
    }

    /* access modifiers changed from: protected */
    public final Object zzb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zzgrq.zzaR(zzb, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001\u000b", new Object[]{"zzd"});
        } else if (i11 == 3) {
            return new zzgof();
        } else {
            if (i11 == 4) {
                return new zzgoe((zzgod) null);
            }
            if (i11 != 5) {
                return null;
            }
            return zzb;
        }
    }
}
