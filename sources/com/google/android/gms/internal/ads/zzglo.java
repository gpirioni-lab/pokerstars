package com.google.android.gms.internal.ads;

public final class zzglo extends zzgrq implements zzgtb {
    /* access modifiers changed from: private */
    public static final zzglo zzb;
    /* access modifiers changed from: private */
    public int zzd;
    private int zze;

    static {
        zzglo zzglo = new zzglo();
        zzb = zzglo;
        zzgrq.zzaU(zzglo.class, zzglo);
    }

    private zzglo() {
    }

    public static zzgln zzd() {
        return (zzgln) zzb.zzaA();
    }

    public static zzglo zzf(zzgqi zzgqi, zzgrc zzgrc) throws zzgsc {
        return (zzglo) zzgrq.zzaG(zzb, zzgqi, zzgrc);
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
            return zzgrq.zzaR(zzb, "\u0000\u0002\u0000\u0000\u0002\u0003\u0002\u0000\u0000\u0000\u0002\u000b\u0003\u000b", new Object[]{"zzd", "zze"});
        } else if (i11 == 3) {
            return new zzglo();
        } else {
            if (i11 == 4) {
                return new zzgln((zzglm) null);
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
