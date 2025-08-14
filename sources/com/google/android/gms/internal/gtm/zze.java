package com.google.android.gms.internal.gtm;

public final class zze extends zzxj implements zzyv {
    public static final zzxh zza;
    /* access modifiers changed from: private */
    public static final zze zzd;
    private int zze;
    private zzm zzf;
    private zzg zzg;
    private byte zzh = 2;

    static {
        zze zze2 = new zze();
        zzd = zze2;
        zzxj.zzan(zze.class, zze2);
        zza = zzxj.zzab(zzam.zzj(), zze2, zze2, (zzxm) null, 47497405, zzaao.MESSAGE, zze.class);
    }

    private zze() {
    }

    /* access modifiers changed from: protected */
    public final Object zzb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return Byte.valueOf(this.zzh);
        }
        byte b10 = 1;
        if (i11 == 2) {
            return zzxj.zzak(zzd, "\u0001\u0002\u0000\u0001\u0001\u0003\u0002\u0000\u0000\u0002\u0001ᐉ\u0000\u0003ᐉ\u0001", new Object[]{"zze", "zzf", "zzg"});
        } else if (i11 == 3) {
            return new zze();
        } else {
            if (i11 == 4) {
                return new zzd((zzc) null);
            }
            if (i11 == 5) {
                return zzd;
            }
            if (obj == null) {
                b10 = 0;
            }
            this.zzh = b10;
            return null;
        }
    }
}
