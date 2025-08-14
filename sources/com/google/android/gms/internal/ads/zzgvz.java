package com.google.android.gms.internal.ads;

public final class zzgvz extends zzgrq implements zzgtb {
    /* access modifiers changed from: private */
    public static final zzgvz zzb;
    private int zzd;
    private zzgqi zze = zzgqi.zzb;

    static {
        zzgvz zzgvz = new zzgvz();
        zzb = zzgvz;
        zzgrq.zzaU(zzgvz.class, zzgvz);
    }

    private zzgvz() {
    }

    /* access modifiers changed from: protected */
    public final Object zzb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zzgrq.zzaR(zzb, "\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001ည\u0000", new Object[]{"zzd", "zze"});
        } else if (i11 == 3) {
            return new zzgvz();
        } else {
            if (i11 == 4) {
                return new zzgvy((zzgvk) null);
            }
            if (i11 != 5) {
                return null;
            }
            return zzb;
        }
    }
}
