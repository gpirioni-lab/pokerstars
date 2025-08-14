package com.google.android.gms.internal.ads;

public final class zzflz extends zzgrq implements zzgtb {
    private static final zzgrw zzb = new zzflw();
    /* access modifiers changed from: private */
    public static final zzflz zzd;
    private int zze;
    private zzgrv zzf = zzgrq.zzaJ();
    private String zzg = "";
    private String zzh = "";
    private String zzi = "";

    static {
        zzflz zzflz = new zzflz();
        zzd = zzflz;
        zzgrq.zzaU(zzflz.class, zzflz);
    }

    private zzflz() {
    }

    public static zzfly zza() {
        return (zzfly) zzd.zzaA();
    }

    static /* synthetic */ void zzd(zzflz zzflz, String str) {
        str.getClass();
        zzflz.zze |= 1;
        zzflz.zzg = str;
    }

    static /* synthetic */ void zze(zzflz zzflz, int i10) {
        zzgrv zzgrv = zzflz.zzf;
        if (!zzgrv.zzc()) {
            zzflz.zzf = zzgrq.zzaK(zzgrv);
        }
        zzflz.zzf.zzh(2);
    }

    /* access modifiers changed from: protected */
    public final Object zzb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zzgrq.zzaR(zzd, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0001\u0000\u0001ࠞ\u0002ဈ\u0000\u0003ဈ\u0001\u0004ဈ\u0002", new Object[]{"zze", "zzf", zzflx.zza, "zzg", "zzh", "zzi"});
        } else if (i11 == 3) {
            return new zzflz();
        } else {
            if (i11 == 4) {
                return new zzfly((zzflw) null);
            }
            if (i11 != 5) {
                return null;
            }
            return zzd;
        }
    }
}
