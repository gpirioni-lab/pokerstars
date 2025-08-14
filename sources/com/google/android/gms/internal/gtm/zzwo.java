package com.google.android.gms.internal.gtm;

public final class zzwo extends zzxj implements zzyv {
    /* access modifiers changed from: private */
    public static final zzwo zza;
    private int zzd;
    private String zze = "";
    private boolean zzf;
    private byte zzg = 2;

    static {
        zzwo zzwo = new zzwo();
        zza = zzwo;
        zzxj.zzan(zzwo.class, zzwo);
    }

    private zzwo() {
    }

    /* access modifiers changed from: protected */
    public final Object zzb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return Byte.valueOf(this.zzg);
        }
        byte b10 = 1;
        if (i11 == 2) {
            return new zzzf(zza, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0002\u0001ᔈ\u0000\u0002ᔇ\u0001", new Object[]{"zzd", "zze", "zzf"});
        } else if (i11 == 3) {
            return new zzwo();
        } else {
            if (i11 == 4) {
                return new zzwn((zzus) null);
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
