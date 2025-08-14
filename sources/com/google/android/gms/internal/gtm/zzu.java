package com.google.android.gms.internal.gtm;

import java.util.List;

public final class zzu extends zzxj implements zzyv {
    /* access modifiers changed from: private */
    public static final zzu zza;
    private int zzd;
    private zzxo zze = zzxj.zzag();
    private int zzf;
    private int zzg;
    private boolean zzh;
    private boolean zzi;
    private byte zzj = 2;

    static {
        zzu zzu = new zzu();
        zza = zzu;
        zzxj.zzan(zzu.class, zzu);
    }

    private zzu() {
    }

    /* access modifiers changed from: protected */
    public final Object zzb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return Byte.valueOf(this.zzj);
        }
        byte b10 = 1;
        if (i11 == 2) {
            return zzxj.zzak(zza, "\u0001\u0005\u0000\u0001\u0001\u0006\u0005\u0000\u0001\u0001\u0001ဇ\u0003\u0002ᔄ\u0000\u0003\u0016\u0004င\u0001\u0006ဇ\u0002", new Object[]{"zzd", "zzi", "zzf", "zze", "zzg", "zzh"});
        } else if (i11 == 3) {
            return new zzu();
        } else {
            if (i11 == 4) {
                return new zzt((zzn) null);
            }
            if (i11 == 5) {
                return zza;
            }
            if (obj == null) {
                b10 = 0;
            }
            this.zzj = b10;
            return null;
        }
    }

    public final List zzc() {
        return this.zze;
    }
}
