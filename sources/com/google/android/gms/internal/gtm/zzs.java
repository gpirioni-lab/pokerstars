package com.google.android.gms.internal.gtm;

public final class zzs extends zzxj implements zzyv {
    /* access modifiers changed from: private */
    public static final zzs zza;
    private int zzd;
    private int zze = 1;
    private int zzf;
    private int zzg;

    static {
        zzs zzs = new zzs();
        zza = zzs;
        zzxj.zzan(zzs.class, zzs);
    }

    private zzs() {
    }

    /* access modifiers changed from: protected */
    public final Object zzb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zzxj.zzak(zza, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001᠌\u0000\u0002င\u0001\u0003င\u0002", new Object[]{"zzd", "zze", zzq.zza, "zzf", "zzg"});
        } else if (i11 == 3) {
            return new zzs();
        } else {
            if (i11 == 4) {
                return new zzo((zzn) null);
            }
            if (i11 != 5) {
                return null;
            }
            return zza;
        }
    }
}
