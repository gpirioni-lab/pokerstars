package com.google.android.gms.internal.ads;

public final class zzapd extends zzgrq implements zzgtb {
    /* access modifiers changed from: private */
    public static final zzapd zzb;
    private int zzd;
    private String zze = "";

    static {
        zzapd zzapd = new zzapd();
        zzb = zzapd;
        zzgrq.zzaU(zzapd.class, zzapd);
    }

    private zzapd() {
    }

    /* access modifiers changed from: protected */
    public final Object zzb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zzgrq.zzaR(zzb, "\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001ဈ\u0000", new Object[]{"zzd", "zze"});
        } else if (i11 == 3) {
            return new zzapd();
        } else {
            if (i11 == 4) {
                return new zzapc((zzanu) null);
            }
            if (i11 != 5) {
                return null;
            }
            return zzb;
        }
    }
}
