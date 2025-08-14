package com.google.android.gms.internal.ads;

public final class zzgws extends zzgrq implements zzgtb {
    /* access modifiers changed from: private */
    public static final zzgws zzb;
    private int zzd;
    private int zze;
    private boolean zzf;
    private int zzg;

    static {
        zzgws zzgws = new zzgws();
        zzb = zzgws;
        zzgrq.zzaU(zzgws.class, zzgws);
    }

    private zzgws() {
    }

    /* access modifiers changed from: protected */
    public final Object zzb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            zzgru zzgru = zzgwq.zza;
            return zzgrq.zzaR(zzb, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001᠌\u0000\u0002ဇ\u0001\u0003᠌\u0002", new Object[]{"zzd", "zze", zzgru, "zzf", "zzg", zzgru});
        } else if (i11 == 3) {
            return new zzgws();
        } else {
            if (i11 == 4) {
                return new zzgwr((zzgvk) null);
            }
            if (i11 != 5) {
                return null;
            }
            return zzb;
        }
    }
}
