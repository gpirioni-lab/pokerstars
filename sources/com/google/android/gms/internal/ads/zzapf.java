package com.google.android.gms.internal.ads;

public final class zzapf extends zzgrq implements zzgtb {
    /* access modifiers changed from: private */
    public static final zzapf zzb;
    private int zzd;
    private zzgrz zze = zzgrq.zzaN();
    private zzgqi zzf = zzgqi.zzb;
    private int zzg = 1;
    private int zzh = 1;

    static {
        zzapf zzapf = new zzapf();
        zzb = zzapf;
        zzgrq.zzaU(zzapf.class, zzapf);
    }

    private zzapf() {
    }

    public static zzape zza() {
        return (zzape) zzb.zzaA();
    }

    static /* synthetic */ void zzd(zzapf zzapf, zzgqi zzgqi) {
        zzgrz zzgrz = zzapf.zze;
        if (!zzgrz.zzc()) {
            zzapf.zze = zzgrq.zzaO(zzgrz);
        }
        zzapf.zze.add(zzgqi);
    }

    static /* synthetic */ void zze(zzapf zzapf, zzgqi zzgqi) {
        zzapf.zzd |= 1;
        zzapf.zzf = zzgqi;
    }

    static /* synthetic */ void zzf(zzapf zzapf, int i10) {
        zzapf.zzh = 4;
        zzapf.zzd = 4 | zzapf.zzd;
    }

    /* access modifiers changed from: protected */
    public final Object zzb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zzgrq.zzaR(zzb, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0001\u0000\u0001\u001c\u0002ည\u0000\u0003᠌\u0001\u0004᠌\u0002", new Object[]{"zzd", "zze", "zzf", "zzg", zzaoz.zza, "zzh", zzaox.zza});
        } else if (i11 == 3) {
            return new zzapf();
        } else {
            if (i11 == 4) {
                return new zzape((zzanu) null);
            }
            if (i11 != 5) {
                return null;
            }
            return zzb;
        }
    }
}
