package com.google.android.gms.internal.ads;

public final class zzglu extends zzgrq implements zzgtb {
    /* access modifiers changed from: private */
    public static final zzglu zzb;
    /* access modifiers changed from: private */
    public int zzd;
    private int zze;

    static {
        zzglu zzglu = new zzglu();
        zzb = zzglu;
        zzgrq.zzaU(zzglu.class, zzglu);
    }

    private zzglu() {
    }

    public static zzglt zzd() {
        return (zzglt) zzb.zzaA();
    }

    public static zzglu zzf(zzgqi zzgqi, zzgrc zzgrc) throws zzgsc {
        return (zzglu) zzgrq.zzaG(zzb, zzgqi, zzgrc);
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
            return zzgrq.zzaR(zzb, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\u000b\u0002\u000b", new Object[]{"zze", "zzd"});
        } else if (i11 == 3) {
            return new zzglu();
        } else {
            if (i11 == 4) {
                return new zzglt((zzgls) null);
            }
            if (i11 != 5) {
                return null;
            }
            return zzb;
        }
    }

    public final int zzc() {
        return this.zze;
    }
}
