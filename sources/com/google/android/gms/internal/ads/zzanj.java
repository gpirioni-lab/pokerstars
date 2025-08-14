package com.google.android.gms.internal.ads;

public final class zzanj extends zzgrq implements zzgtb {
    /* access modifiers changed from: private */
    public static final zzanj zzb;
    private int zzd;
    private String zze = "";
    private String zzf = "";

    static {
        zzanj zzanj = new zzanj();
        zzb = zzanj;
        zzgrq.zzaU(zzanj.class, zzanj);
    }

    private zzanj() {
    }

    /* access modifiers changed from: protected */
    public final Object zzb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zzgrq.zzaR(zzb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001", new Object[]{"zzd", "zze", "zzf"});
        } else if (i11 == 3) {
            return new zzanj();
        } else {
            if (i11 == 4) {
                return new zzani((zzang) null);
            }
            if (i11 != 5) {
                return null;
            }
            return zzb;
        }
    }
}
