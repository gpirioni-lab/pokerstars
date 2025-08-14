package com.google.android.gms.internal.ads;

public final class zzgmi extends zzgrq implements zzgtb {
    /* access modifiers changed from: private */
    public static final zzgmi zzb;
    private int zzd;
    private zzgml zze;
    /* access modifiers changed from: private */
    public int zzf;
    private int zzg;

    static {
        zzgmi zzgmi = new zzgmi();
        zzb = zzgmi;
        zzgrq.zzaU(zzgmi.class, zzgmi);
    }

    private zzgmi() {
    }

    public static zzgmh zzd() {
        return (zzgmh) zzb.zzaA();
    }

    public static zzgmi zzf() {
        return zzb;
    }

    public static zzgmi zzg(zzgqi zzgqi, zzgrc zzgrc) throws zzgsc {
        return (zzgmi) zzgrq.zzaG(zzb, zzgqi, zzgrc);
    }

    static /* synthetic */ void zzi(zzgmi zzgmi, zzgml zzgml) {
        zzgml.getClass();
        zzgmi.zze = zzgml;
        zzgmi.zzd |= 1;
    }

    public final int zza() {
        return this.zzf;
    }

    /* access modifiers changed from: protected */
    public final Object zzb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zzgrq.zzaR(zzb, "\u0000\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဉ\u0000\u0002\u000b\u0003\u000b", new Object[]{"zzd", "zze", "zzf", "zzg"});
        } else if (i11 == 3) {
            return new zzgmi();
        } else {
            if (i11 == 4) {
                return new zzgmh((zzgmg) null);
            }
            if (i11 != 5) {
                return null;
            }
            return zzb;
        }
    }

    public final int zzc() {
        return this.zzg;
    }

    public final zzgml zzh() {
        zzgml zzgml = this.zze;
        return zzgml == null ? zzgml.zze() : zzgml;
    }
}
