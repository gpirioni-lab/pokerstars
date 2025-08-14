package com.google.android.gms.internal.ads;

public final class zzgxi extends zzgrq implements zzgtb {
    /* access modifiers changed from: private */
    public static final zzgxi zzb;
    private int zzd;
    private int zze;
    private String zzf = "";
    private zzgwk zzg;
    private zzgwo zzh;
    private int zzi;
    private zzgrv zzj = zzgrq.zzaJ();
    private String zzk = "";
    private int zzl;
    private zzgrz zzm = zzgrq.zzaN();
    private byte zzn = 2;

    static {
        zzgxi zzgxi = new zzgxi();
        zzb = zzgxi;
        zzgrq.zzaU(zzgxi.class, zzgxi);
    }

    private zzgxi() {
    }

    public static zzgxh zzc() {
        return (zzgxh) zzb.zzaA();
    }

    static /* synthetic */ void zzf(zzgxi zzgxi, int i10) {
        zzgxi.zzd |= 1;
        zzgxi.zze = i10;
    }

    static /* synthetic */ void zzg(zzgxi zzgxi, String str) {
        str.getClass();
        zzgxi.zzd |= 2;
        zzgxi.zzf = str;
    }

    static /* synthetic */ void zzh(zzgxi zzgxi, zzgwk zzgwk) {
        zzgwk.getClass();
        zzgxi.zzg = zzgwk;
        zzgxi.zzd |= 4;
    }

    static /* synthetic */ void zzi(zzgxi zzgxi, String str) {
        str.getClass();
        zzgrz zzgrz = zzgxi.zzm;
        if (!zzgrz.zzc()) {
            zzgxi.zzm = zzgrq.zzaO(zzgrz);
        }
        zzgxi.zzm.add(str);
    }

    static /* synthetic */ void zzj(zzgxi zzgxi, int i10) {
        zzgxi.zzl = i10 - 1;
        zzgxi.zzd |= 64;
    }

    public final int zza() {
        return this.zzm.size();
    }

    /* access modifiers changed from: protected */
    public final Object zzb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return Byte.valueOf(this.zzn);
        }
        byte b10 = 1;
        if (i11 == 2) {
            return zzgrq.zzaR(zzb, "\u0001\t\u0000\u0001\u0001\t\t\u0000\u0002\u0003\u0001ᔄ\u0000\u0002ဈ\u0001\u0003ᐉ\u0002\u0004ᐉ\u0003\u0005င\u0004\u0006\u0016\u0007ဈ\u0005\b᠌\u0006\t\u001a", new Object[]{"zzd", "zze", "zzf", "zzg", "zzh", "zzi", "zzj", "zzk", "zzl", zzgxf.zza, "zzm"});
        } else if (i11 == 3) {
            return new zzgxi();
        } else {
            if (i11 == 4) {
                return new zzgxh((zzgvk) null);
            }
            if (i11 == 5) {
                return zzb;
            }
            if (obj == null) {
                b10 = 0;
            }
            this.zzn = b10;
            return null;
        }
    }

    public final String zze() {
        return this.zzf;
    }
}
