package com.google.android.gms.internal.ads;

public final class zzaxs extends zzgrq implements zzgtb {
    /* access modifiers changed from: private */
    public static final zzaxs zzb;
    private int zzd;
    private int zze;
    private zzaxw zzf;
    private zzaxy zzg;

    static {
        zzaxs zzaxs = new zzaxs();
        zzb = zzaxs;
        zzgrq.zzaU(zzaxs.class, zzaxs);
    }

    private zzaxs() {
    }

    public static zzaxr zza() {
        return (zzaxr) zzb.zzaA();
    }

    static /* synthetic */ void zzd(zzaxs zzaxs, zzaxw zzaxw) {
        zzaxw.getClass();
        zzaxs.zzf = zzaxw;
        zzaxs.zzd |= 2;
    }

    static /* synthetic */ void zze(zzaxs zzaxs, zzaxy zzaxy) {
        zzaxy.getClass();
        zzaxs.zzg = zzaxy;
        zzaxs.zzd |= 4;
    }

    static /* synthetic */ void zzf(zzaxs zzaxs, int i10) {
        zzaxs.zze = 1;
        zzaxs.zzd = 1 | zzaxs.zzd;
    }

    /* access modifiers changed from: protected */
    public final Object zzb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zzgrq.zzaR(zzb, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001᠌\u0000\u0002ဉ\u0001\u0003ဉ\u0002", new Object[]{"zzd", "zze", zzaxu.zza, "zzf", "zzg"});
        } else if (i11 == 3) {
            return new zzaxs();
        } else {
            if (i11 == 4) {
                return new zzaxr((zzaxl) null);
            }
            if (i11 != 5) {
                return null;
            }
            return zzb;
        }
    }
}
