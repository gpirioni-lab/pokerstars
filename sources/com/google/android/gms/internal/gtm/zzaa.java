package com.google.android.gms.internal.gtm;

public final class zzaa extends zzxj implements zzyv {
    /* access modifiers changed from: private */
    public static final zzaa zza;
    private int zzd;
    private int zze;
    private int zzf;
    private byte zzg = 2;

    static {
        zzaa zzaa = new zzaa();
        zza = zzaa;
        zzxj.zzan(zzaa.class, zzaa);
    }

    private zzaa() {
    }

    public final int zza() {
        return this.zze;
    }

    /* access modifiers changed from: protected */
    public final Object zzb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return Byte.valueOf(this.zzg);
        }
        byte b10 = 1;
        if (i11 == 2) {
            return zzxj.zzak(zza, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0002\u0001ᔄ\u0000\u0002ᔄ\u0001", new Object[]{"zzd", "zze", "zzf"});
        } else if (i11 == 3) {
            return new zzaa();
        } else {
            if (i11 == 4) {
                return new zzz((zzn) null);
            }
            if (i11 == 5) {
                return zza;
            }
            if (obj == null) {
                b10 = 0;
            }
            this.zzg = b10;
            return null;
        }
    }

    public final int zzc() {
        return this.zzf;
    }
}
