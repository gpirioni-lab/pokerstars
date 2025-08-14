package com.google.android.gms.internal.gtm;

public final class zzg extends zzxj implements zzyv {
    /* access modifiers changed from: private */
    public static final zzg zza;
    private int zzd;
    private zzxr zze = zzxj.zzah();
    private zzam zzf;
    private String zzg = "";
    private byte zzh = 2;

    static {
        zzg zzg2 = new zzg();
        zza = zzg2;
        zzxj.zzan(zzg.class, zzg2);
    }

    private zzg() {
    }

    /* access modifiers changed from: protected */
    public final Object zzb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return Byte.valueOf(this.zzh);
        }
        byte b10 = 1;
        if (i11 == 2) {
            return zzxj.zzak(zza, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0001\u0002\u0001Л\u0002ᐉ\u0000\u0003ဈ\u0001", new Object[]{"zzd", "zze", zzi.class, "zzf", "zzg"});
        } else if (i11 == 3) {
            return new zzg();
        } else {
            if (i11 == 4) {
                return new zzf((zzc) null);
            }
            if (i11 == 5) {
                return zza;
            }
            if (obj == null) {
                b10 = 0;
            }
            this.zzh = b10;
            return null;
        }
    }
}
