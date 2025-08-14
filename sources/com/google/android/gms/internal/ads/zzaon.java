package com.google.android.gms.internal.ads;

public final class zzaon extends zzgrq implements zzgtb {
    /* access modifiers changed from: private */
    public static final zzaon zzb;
    private int zzd;
    private long zze = -1;
    private int zzf = 1000;

    static {
        zzaon zzaon = new zzaon();
        zzb = zzaon;
        zzgrq.zzaU(zzaon.class, zzaon);
    }

    private zzaon() {
    }

    /* access modifiers changed from: protected */
    public final Object zzb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zzgrq.zzaR(zzb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဂ\u0000\u0002᠌\u0001", new Object[]{"zzd", "zze", "zzf", zzaoy.zza});
        } else if (i11 == 3) {
            return new zzaon();
        } else {
            if (i11 == 4) {
                return new zzaom((zzanu) null);
            }
            if (i11 != 5) {
                return null;
            }
            return zzb;
        }
    }
}
