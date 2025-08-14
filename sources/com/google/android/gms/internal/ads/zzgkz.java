package com.google.android.gms.internal.ads;

public final class zzgkz extends zzgrq implements zzgtb {
    /* access modifiers changed from: private */
    public static final zzgkz zzb;
    /* access modifiers changed from: private */
    public int zzd;

    static {
        zzgkz zzgkz = new zzgkz();
        zzb = zzgkz;
        zzgrq.zzaU(zzgkz.class, zzgkz);
    }

    private zzgkz() {
    }

    public static zzgky zzc() {
        return (zzgky) zzb.zzaA();
    }

    public static zzgkz zze() {
        return zzb;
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
            return new zzgkz();
        } else {
            if (i11 == 4) {
                return new zzgky((zzgkx) null);
            }
            if (i11 != 5) {
                return null;
            }
            return zzb;
        }
    }
}
