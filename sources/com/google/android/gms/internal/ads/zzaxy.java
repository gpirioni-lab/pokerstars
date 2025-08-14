package com.google.android.gms.internal.ads;

public final class zzaxy extends zzgrq implements zzgtb {
    /* access modifiers changed from: private */
    public static final zzaxy zzb;
    private int zzd;
    private boolean zze;
    private boolean zzf;
    private int zzg;

    static {
        zzaxy zzaxy = new zzaxy();
        zzb = zzaxy;
        zzgrq.zzaU(zzaxy.class, zzaxy);
    }

    private zzaxy() {
    }

    public static zzaxx zza() {
        return (zzaxx) zzb.zzaA();
    }

    static /* synthetic */ void zzd(zzaxy zzaxy, boolean z10) {
        zzaxy.zzd |= 1;
        zzaxy.zze = z10;
    }

    static /* synthetic */ void zze(zzaxy zzaxy, boolean z10) {
        zzaxy.zzd |= 2;
        zzaxy.zzf = z10;
    }

    static /* synthetic */ void zzf(zzaxy zzaxy, int i10) {
        zzaxy.zzd |= 4;
        zzaxy.zzg = i10;
    }

    /* access modifiers changed from: protected */
    public final Object zzb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zzgrq.zzaR(zzb, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဇ\u0000\u0002ဇ\u0001\u0003ဋ\u0002", new Object[]{"zzd", "zze", "zzf", "zzg"});
        } else if (i11 == 3) {
            return new zzaxy();
        } else {
            if (i11 == 4) {
                return new zzaxx((zzaxl) null);
            }
            if (i11 != 5) {
                return null;
            }
            return zzb;
        }
    }
}
