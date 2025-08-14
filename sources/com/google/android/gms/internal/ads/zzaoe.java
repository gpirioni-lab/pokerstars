package com.google.android.gms.internal.ads;

public final class zzaoe extends zzgrq implements zzgtb {
    /* access modifiers changed from: private */
    public static final zzaoe zzb;
    private int zzd;
    private long zze = -1;
    private int zzf = 1000;
    private int zzg = 1000;

    static {
        zzaoe zzaoe = new zzaoe();
        zzb = zzaoe;
        zzgrq.zzaU(zzaoe.class, zzaoe);
    }

    private zzaoe() {
    }

    /* access modifiers changed from: protected */
    public final Object zzb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            zzgru zzgru = zzaoy.zza;
            return zzgrq.zzaR(zzb, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဂ\u0000\u0002᠌\u0001\u0003᠌\u0002", new Object[]{"zzd", "zze", "zzf", zzgru, "zzg", zzgru});
        } else if (i11 == 3) {
            return new zzaoe();
        } else {
            if (i11 == 4) {
                return new zzaod((zzanu) null);
            }
            if (i11 != 5) {
                return null;
            }
            return zzb;
        }
    }
}
