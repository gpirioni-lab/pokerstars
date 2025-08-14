package com.google.android.gms.internal.gtm;

public final class zzabf extends zzxj implements zzyv {
    /* access modifiers changed from: private */
    public static final zzabf zza;
    private int zzd;
    private boolean zze;
    private boolean zzf;

    static {
        zzabf zzabf = new zzabf();
        zza = zzabf;
        zzxj.zzan(zzabf.class, zzabf);
    }

    private zzabf() {
    }

    public static zzabf zze() {
        return zza;
    }

    /* access modifiers changed from: protected */
    public final Object zzb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zzxj.zzak(zza, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဇ\u0000\u0002ဇ\u0001", new Object[]{"zzd", "zze", "zzf"});
        } else if (i11 == 3) {
            return new zzabf();
        } else {
            if (i11 == 4) {
                return new zzabe((zzaaz) null);
            }
            if (i11 != 5) {
                return null;
            }
            return zza;
        }
    }
}
