package com.google.android.gms.internal.ads;

public final class zzgvw extends zzgrq implements zzgtb {
    /* access modifiers changed from: private */
    public static final zzgvw zzb;
    private int zzd;
    private String zze = "";

    static {
        zzgvw zzgvw = new zzgvw();
        zzb = zzgvw;
        zzgrq.zzaU(zzgvw.class, zzgvw);
    }

    private zzgvw() {
    }

    public static zzgvv zza() {
        return (zzgvv) zzb.zzaA();
    }

    static /* synthetic */ void zzd(zzgvw zzgvw, String str) {
        zzgvw.zzd |= 1;
        zzgvw.zze = str;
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
            return new zzgvw();
        } else {
            if (i11 == 4) {
                return new zzgvv((zzgvk) null);
            }
            if (i11 != 5) {
                return null;
            }
            return zzb;
        }
    }
}
