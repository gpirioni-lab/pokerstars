package com.google.android.gms.internal.ads;

public final class zzazi extends zzgrq implements zzgtb {
    /* access modifiers changed from: private */
    public static final zzazi zzb;
    private int zzd;
    private int zze;
    private int zzf;

    static {
        zzazi zzazi = new zzazi();
        zzb = zzazi;
        zzgrq.zzaU(zzazi.class, zzazi);
    }

    private zzazi() {
    }

    public static zzazb zza() {
        return (zzazb) zzb.zzaA();
    }

    public static zzazi zzd() {
        return zzb;
    }

    static /* synthetic */ void zzi(zzazi zzazi, int i10) {
        zzazi.zze = i10 - 1;
        zzazi.zzd |= 1;
    }

    static /* synthetic */ void zzj(zzazi zzazi, int i10) {
        zzazi.zzf = i10 - 1;
        zzazi.zzd |= 2;
    }

    /* access modifiers changed from: protected */
    public final Object zzb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zzgrq.zzaR(zzb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001᠌\u0000\u0002᠌\u0001", new Object[]{"zzd", "zze", zzazg.zza, "zzf", zzazd.zza});
        } else if (i11 == 3) {
            return new zzazi();
        } else {
            if (i11 == 4) {
                return new zzazb((zzaxl) null);
            }
            if (i11 != 5) {
                return null;
            }
            return zzb;
        }
    }

    public final boolean zze() {
        return (this.zzd & 2) != 0;
    }

    public final boolean zzf() {
        return (this.zzd & 1) != 0;
    }

    public final int zzg() {
        int zza = zzaze.zza(this.zzf);
        if (zza == 0) {
            return 1;
        }
        return zza;
    }

    public final int zzh() {
        int zza = zzazh.zza(this.zze);
        if (zza == 0) {
            return 1;
        }
        return zza;
    }
}
