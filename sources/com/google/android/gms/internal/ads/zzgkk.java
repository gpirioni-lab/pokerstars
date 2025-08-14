package com.google.android.gms.internal.ads;

public final class zzgkk extends zzgrq implements zzgtb {
    /* access modifiers changed from: private */
    public static final zzgkk zzb;
    /* access modifiers changed from: private */
    public int zzd;

    static {
        zzgkk zzgkk = new zzgkk();
        zzb = zzgkk;
        zzgrq.zzaU(zzgkk.class, zzgkk);
    }

    private zzgkk() {
    }

    public static zzgkj zzc() {
        return (zzgkj) zzb.zzaA();
    }

    public static zzgkk zze() {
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
            return new zzgkk();
        } else {
            if (i11 == 4) {
                return new zzgkj((zzgki) null);
            }
            if (i11 != 5) {
                return null;
            }
            return zzb;
        }
    }
}
