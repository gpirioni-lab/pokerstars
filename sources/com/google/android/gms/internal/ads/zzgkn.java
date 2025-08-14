package com.google.android.gms.internal.ads;

public final class zzgkn extends zzgrq implements zzgtb {
    /* access modifiers changed from: private */
    public static final zzgkn zzb;
    private int zzd;
    /* access modifiers changed from: private */
    public int zze;
    private zzgkt zzf;
    private zzgmf zzg;

    static {
        zzgkn zzgkn = new zzgkn();
        zzb = zzgkn;
        zzgrq.zzaU(zzgkn.class, zzgkn);
    }

    private zzgkn() {
    }

    public static zzgkm zzc() {
        return (zzgkm) zzb.zzaA();
    }

    public static zzgkn zze(zzgqi zzgqi, zzgrc zzgrc) throws zzgsc {
        return (zzgkn) zzgrq.zzaG(zzb, zzgqi, zzgrc);
    }

    static /* synthetic */ void zzi(zzgkn zzgkn, zzgkt zzgkt) {
        zzgkt.getClass();
        zzgkn.zzf = zzgkt;
        zzgkn.zzd |= 1;
    }

    static /* synthetic */ void zzj(zzgkn zzgkn, zzgmf zzgmf) {
        zzgmf.getClass();
        zzgkn.zzg = zzgmf;
        zzgkn.zzd |= 2;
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
            return zzgrq.zzaR(zzb, "\u0000\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001\u000b\u0002ဉ\u0000\u0003ဉ\u0001", new Object[]{"zzd", "zze", "zzf", "zzg"});
        } else if (i11 == 3) {
            return new zzgkn();
        } else {
            if (i11 == 4) {
                return new zzgkm((zzgkl) null);
            }
            if (i11 != 5) {
                return null;
            }
            return zzb;
        }
    }

    public final zzgkt zzf() {
        zzgkt zzgkt = this.zzf;
        return zzgkt == null ? zzgkt.zze() : zzgkt;
    }

    public final zzgmf zzg() {
        zzgmf zzgmf = this.zzg;
        return zzgmf == null ? zzgmf.zze() : zzgmf;
    }
}
