package com.google.android.gms.internal.gtm;

import java.util.List;

public final class zzy extends zzxj implements zzyv {
    /* access modifiers changed from: private */
    public static final zzy zza;
    private zzxr zzd = zzxj.zzah();
    private zzxr zze = zzxj.zzah();
    private zzxr zzf = zzxj.zzah();
    private byte zzg = 2;

    static {
        zzy zzy = new zzy();
        zza = zzy;
        zzxj.zzan(zzy.class, zzy);
    }

    private zzy() {
    }

    public static zzy zzc() {
        return zza;
    }

    /* access modifiers changed from: protected */
    public final Object zzb(int i10, Object obj, Object obj2) {
        Class<zzam> cls = zzam.class;
        int i11 = i10 - 1;
        if (i11 == 0) {
            return Byte.valueOf(this.zzg);
        }
        byte b10 = 1;
        if (i11 == 2) {
            return zzxj.zzak(zza, "\u0001\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0003\u0002\u0001Л\u0002Л\u0003\u001b", new Object[]{"zzd", cls, "zze", cls, "zzf", zzw.class});
        } else if (i11 == 3) {
            return new zzy();
        } else {
            if (i11 == 4) {
                return new zzx((zzn) null);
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

    public final List zzd() {
        return this.zzf;
    }

    public final List zze() {
        return this.zze;
    }

    public final List zzf() {
        return this.zzd;
    }
}
