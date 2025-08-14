package com.google.android.gms.internal.ads;

public final class zzgoc extends zzgrq implements zzgtb {
    /* access modifiers changed from: private */
    public static final zzgoc zzb;
    /* access modifiers changed from: private */
    public int zzd;
    /* access modifiers changed from: private */
    public zzgqi zze = zzgqi.zzb;

    static {
        zzgoc zzgoc = new zzgoc();
        zzb = zzgoc;
        zzgrq.zzaU(zzgoc.class, zzgoc);
    }

    private zzgoc() {
    }

    public static zzgob zzc() {
        return (zzgob) zzb.zzaA();
    }

    public static zzgoc zze(zzgqi zzgqi, zzgrc zzgrc) throws zzgsc {
        return (zzgoc) zzgrq.zzaG(zzb, zzgqi, zzgrc);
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
            return new zzgoc();
        } else {
            if (i11 == 4) {
                return new zzgob((zzgoa) null);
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
