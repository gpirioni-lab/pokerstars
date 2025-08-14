package com.google.android.gms.internal.ads;

public final class zzaow extends zzgrq implements zzgtb {
    /* access modifiers changed from: private */
    public static final zzaow zzb;
    private int zzd;
    private zzgqi zze;
    private zzgqi zzf;
    private zzgqi zzg;
    private zzgqi zzh;

    static {
        zzaow zzaow = new zzaow();
        zzb = zzaow;
        zzgrq.zzaU(zzaow.class, zzaow);
    }

    private zzaow() {
        zzgqi zzgqi = zzgqi.zzb;
        this.zze = zzgqi;
        this.zzf = zzgqi;
        this.zzg = zzgqi;
        this.zzh = zzgqi;
    }

    public static zzaov zza() {
        return (zzaov) zzb.zzaA();
    }

    public static zzaow zzd(byte[] bArr, zzgrc zzgrc) throws zzgsc {
        return (zzaow) zzgrq.zzaI(zzb, bArr, zzgrc);
    }

    static /* synthetic */ void zzi(zzaow zzaow, zzgqi zzgqi) {
        zzaow.zzd |= 1;
        zzaow.zze = zzgqi;
    }

    static /* synthetic */ void zzj(zzaow zzaow, zzgqi zzgqi) {
        zzaow.zzd |= 2;
        zzaow.zzf = zzgqi;
    }

    static /* synthetic */ void zzk(zzaow zzaow, zzgqi zzgqi) {
        zzaow.zzd |= 4;
        zzaow.zzg = zzgqi;
    }

    static /* synthetic */ void zzl(zzaow zzaow, zzgqi zzgqi) {
        zzaow.zzd |= 8;
        zzaow.zzh = zzgqi;
    }

    /* access modifiers changed from: protected */
    public final Object zzb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zzgrq.zzaR(zzb, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001ည\u0000\u0002ည\u0001\u0003ည\u0002\u0004ည\u0003", new Object[]{"zzd", "zze", "zzf", "zzg", "zzh"});
        } else if (i11 == 3) {
            return new zzaow();
        } else {
            if (i11 == 4) {
                return new zzaov((zzanu) null);
            }
            if (i11 != 5) {
                return null;
            }
            return zzb;
        }
    }

    public final zzgqi zze() {
        return this.zze;
    }

    public final zzgqi zzf() {
        return this.zzf;
    }

    public final zzgqi zzg() {
        return this.zzh;
    }

    public final zzgqi zzh() {
        return this.zzg;
    }
}
