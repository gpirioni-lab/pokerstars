package com.google.android.gms.internal.ads;

import com.google.android.exoplayer2.util.MimeTypes;

public final class zzgxc extends zzgrq implements zzgtb {
    /* access modifiers changed from: private */
    public static final zzgxc zzb;
    private int zzd;
    private int zze;
    private String zzf = "";
    private zzgqi zzg;
    private zzgqi zzh;

    static {
        zzgxc zzgxc = new zzgxc();
        zzb = zzgxc;
        zzgrq.zzaU(zzgxc.class, zzgxc);
    }

    private zzgxc() {
        zzgqi zzgqi = zzgqi.zzb;
        this.zzg = zzgqi;
        this.zzh = zzgqi;
    }

    public static zzgxa zza() {
        return (zzgxa) zzb.zzaA();
    }

    static /* synthetic */ void zzd(zzgxc zzgxc, String str) {
        zzgxc.zzd |= 2;
        zzgxc.zzf = MimeTypes.IMAGE_PNG;
    }

    static /* synthetic */ void zze(zzgxc zzgxc, zzgqi zzgqi) {
        zzgqi.getClass();
        zzgxc.zzd |= 4;
        zzgxc.zzg = zzgqi;
    }

    static /* synthetic */ void zzf(zzgxc zzgxc, int i10) {
        zzgxc.zze = 1;
        zzgxc.zzd = 1 | zzgxc.zzd;
    }

    /* access modifiers changed from: protected */
    public final Object zzb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zzgrq.zzaR(zzb, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001᠌\u0000\u0002ဈ\u0001\u0003ည\u0002\u0004ည\u0003", new Object[]{"zzd", "zze", zzgxb.zza, "zzf", "zzg", "zzh"});
        } else if (i11 == 3) {
            return new zzgxc();
        } else {
            if (i11 == 4) {
                return new zzgxa((zzgvk) null);
            }
            if (i11 != 5) {
                return null;
            }
            return zzb;
        }
    }
}
