package com.google.android.gms.internal.ads;

public final class zzfmd extends zzgrq implements zzgtb {
    /* access modifiers changed from: private */
    public static final zzfmd zzb;
    private int zzd;
    private int zze;
    private String zzf = "";
    private String zzg = "";
    private zzflz zzh;

    static {
        zzfmd zzfmd = new zzfmd();
        zzb = zzfmd;
        zzgrq.zzaU(zzfmd.class, zzfmd);
    }

    private zzfmd() {
    }

    public static zzfmb zza() {
        return (zzfmb) zzb.zzaA();
    }

    static /* synthetic */ void zzd(zzfmd zzfmd, String str) {
        str.getClass();
        zzfmd.zzd |= 2;
        zzfmd.zzf = str;
    }

    static /* synthetic */ void zze(zzfmd zzfmd, zzflz zzflz) {
        zzflz.getClass();
        zzfmd.zzh = zzflz;
        zzfmd.zzd |= 8;
    }

    static /* synthetic */ void zzf(zzfmd zzfmd, int i10) {
        zzfmd.zze = 1;
        zzfmd.zzd = 1 | zzfmd.zzd;
    }

    /* access modifiers changed from: protected */
    public final Object zzb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zzgrq.zzaR(zzb, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001᠌\u0000\u0002ဈ\u0001\u0003ဈ\u0002\u0004ဉ\u0003", new Object[]{"zzd", "zze", zzfmc.zza, "zzf", "zzg", "zzh"});
        } else if (i11 == 3) {
            return new zzfmd();
        } else {
            if (i11 == 4) {
                return new zzfmb((zzfma) null);
            }
            if (i11 != 5) {
                return null;
            }
            return zzb;
        }
    }
}
