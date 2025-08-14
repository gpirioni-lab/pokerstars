package com.google.android.gms.internal.ads;

public final class zzgmf extends zzgrq implements zzgtb {
    /* access modifiers changed from: private */
    public static final zzgmf zzb;
    private int zzd;
    /* access modifiers changed from: private */
    public int zze;
    private zzgml zzf;
    /* access modifiers changed from: private */
    public zzgqi zzg = zzgqi.zzb;

    static {
        zzgmf zzgmf = new zzgmf();
        zzb = zzgmf;
        zzgrq.zzaU(zzgmf.class, zzgmf);
    }

    private zzgmf() {
    }

    public static zzgme zzc() {
        return (zzgme) zzb.zzaA();
    }

    public static zzgmf zze() {
        return zzb;
    }

    public static zzgmf zzf(zzgqi zzgqi, zzgrc zzgrc) throws zzgsc {
        return (zzgmf) zzgrq.zzaG(zzb, zzgqi, zzgrc);
    }

    static /* synthetic */ void zzj(zzgmf zzgmf, zzgml zzgml) {
        zzgml.getClass();
        zzgmf.zzf = zzgml;
        zzgmf.zzd |= 1;
    }

    public final int zza() {
        return this.zze;
    }

    /* access modifiers changed from: protected */
    public final Object zzb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zzgrq.zzaR(zzb, "\u0000\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001\u000b\u0002ဉ\u0000\u0003\n", new Object[]{"zzd", "zze", "zzf", "zzg"});
        } else if (i11 == 3) {
            return new zzgmf();
        } else {
            if (i11 == 4) {
                return new zzgme((zzgmd) null);
            }
            if (i11 != 5) {
                return null;
            }
            return zzb;
        }
    }

    public final zzgml zzg() {
        zzgml zzgml = this.zzf;
        return zzgml == null ? zzgml.zze() : zzgml;
    }

    public final zzgqi zzh() {
        return this.zzg;
    }
}
