package com.google.android.gms.internal.ads;

public final class zzgkt extends zzgrq implements zzgtb {
    /* access modifiers changed from: private */
    public static final zzgkt zzb;
    private int zzd;
    /* access modifiers changed from: private */
    public int zze;
    private zzgkz zzf;
    /* access modifiers changed from: private */
    public zzgqi zzg = zzgqi.zzb;

    static {
        zzgkt zzgkt = new zzgkt();
        zzb = zzgkt;
        zzgrq.zzaU(zzgkt.class, zzgkt);
    }

    private zzgkt() {
    }

    public static zzgks zzc() {
        return (zzgks) zzb.zzaA();
    }

    public static zzgkt zze() {
        return zzb;
    }

    public static zzgkt zzf(zzgqi zzgqi, zzgrc zzgrc) throws zzgsc {
        return (zzgkt) zzgrq.zzaG(zzb, zzgqi, zzgrc);
    }

    static /* synthetic */ void zzj(zzgkt zzgkt, zzgkz zzgkz) {
        zzgkz.getClass();
        zzgkt.zzf = zzgkz;
        zzgkt.zzd |= 1;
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
            return new zzgkt();
        } else {
            if (i11 == 4) {
                return new zzgks((zzgkr) null);
            }
            if (i11 != 5) {
                return null;
            }
            return zzb;
        }
    }

    public final zzgkz zzg() {
        zzgkz zzgkz = this.zzf;
        return zzgkz == null ? zzgkz.zze() : zzgkz;
    }

    public final zzgqi zzh() {
        return this.zzg;
    }
}
