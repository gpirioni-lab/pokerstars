package com.google.android.gms.internal.gtm;

public final class zzabu extends zzxj implements zzyv {
    /* access modifiers changed from: private */
    public static final zzabu zza;
    private zzxr zzd = zzxj.zzah();
    private byte zze = 2;

    static {
        zzabu zzabu = new zzabu();
        zza = zzabu;
        zzxj.zzan(zzabu.class, zzabu);
    }

    private zzabu() {
    }

    public static zzabu zze() {
        return zza;
    }

    /* access modifiers changed from: protected */
    public final Object zzb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return Byte.valueOf(this.zze);
        }
        byte b10 = 1;
        if (i11 == 2) {
            return zzxj.zzak(zza, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0001\u0001Л", new Object[]{"zzd", zzabt.class});
        } else if (i11 == 3) {
            return new zzabu();
        } else {
            if (i11 == 4) {
                return new zzabr((zzabo) null);
            }
            if (i11 == 5) {
                return zza;
            }
            if (obj == null) {
                b10 = 0;
            }
            this.zze = b10;
            return null;
        }
    }
}
