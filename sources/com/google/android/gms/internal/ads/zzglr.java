package com.google.android.gms.internal.ads;

public final class zzglr extends zzgrq implements zzgtb {
    /* access modifiers changed from: private */
    public static final zzglr zzb;
    /* access modifiers changed from: private */
    public int zzd;
    /* access modifiers changed from: private */
    public zzgqi zze = zzgqi.zzb;

    static {
        zzglr zzglr = new zzglr();
        zzb = zzglr;
        zzgrq.zzaU(zzglr.class, zzglr);
    }

    private zzglr() {
    }

    public static zzglq zzc() {
        return (zzglq) zzb.zzaA();
    }

    public static zzglr zze(zzgqi zzgqi, zzgrc zzgrc) throws zzgsc {
        return (zzglr) zzgrq.zzaG(zzb, zzgqi, zzgrc);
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
            return zzgrq.zzaR(zzb, "\u0000\u0002\u0000\u0000\u0001\u0003\u0002\u0000\u0000\u0000\u0001\u000b\u0003\n", new Object[]{"zzd", "zze"});
        } else if (i11 == 3) {
            return new zzglr();
        } else {
            if (i11 == 4) {
                return new zzglq((zzglp) null);
            }
            if (i11 != 5) {
                return null;
            }
            return zzb;
        }
    }

    public final zzgqi zzf() {
        return this.zze;
    }
}
