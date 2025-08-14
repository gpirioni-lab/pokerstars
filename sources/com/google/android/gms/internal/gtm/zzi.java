package com.google.android.gms.internal.gtm;

public final class zzi extends zzxj implements zzyv {
    /* access modifiers changed from: private */
    public static final zzi zza;
    private int zzd;
    private String zze = "";
    private zzam zzf;
    private byte zzg = 2;

    static {
        zzi zzi = new zzi();
        zza = zzi;
        zzxj.zzan(zzi.class, zzi);
    }

    private zzi() {
    }

    /* access modifiers changed from: protected */
    public final Object zzb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return Byte.valueOf(this.zzg);
        }
        byte b10 = 1;
        if (i11 == 2) {
            return zzxj.zzak(zza, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0001\u0001ဈ\u0000\u0002ᐉ\u0001", new Object[]{"zzd", "zze", "zzf"});
        } else if (i11 == 3) {
            return new zzi();
        } else {
            if (i11 == 4) {
                return new zzh((zzc) null);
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
}
