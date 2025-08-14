package com.google.android.gms.internal.gtm;

public final class zzwe extends zzxj implements zzyv {
    /* access modifiers changed from: private */
    public static final zzwe zza;
    private int zzd;
    private String zze = "";
    private String zzf = "";

    static {
        zzwe zzwe = new zzwe();
        zza = zzwe;
        zzxj.zzan(zzwe.class, zzwe);
    }

    private zzwe() {
    }

    /* access modifiers changed from: protected */
    public final Object zzb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return new zzzf(zza, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001", new Object[]{"zzd", "zze", "zzf"});
        } else if (i11 == 3) {
            return new zzwe();
        } else {
            if (i11 == 4) {
                return new zzwd((zzus) null);
            }
            if (i11 != 5) {
                return null;
            }
            return zza;
        }
    }
}
