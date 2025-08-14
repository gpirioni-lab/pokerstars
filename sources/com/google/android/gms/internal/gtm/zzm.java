package com.google.android.gms.internal.gtm;

public final class zzm extends zzxj implements zzyv {
    /* access modifiers changed from: private */
    public static final zzm zza;
    private zzxr zzd = zzxj.zzah();
    private zzxr zze = zzxj.zzah();
    private byte zzf = 2;

    static {
        zzm zzm = new zzm();
        zza = zzm;
        zzxj.zzan(zzm.class, zzm);
    }

    private zzm() {
    }

    /* access modifiers changed from: protected */
    public final Object zzb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return Byte.valueOf(this.zzf);
        }
        byte b10 = 1;
        if (i11 == 2) {
            return zzxj.zzak(zza, "\u0001\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0002\u0002\u0001Л\u0002Л", new Object[]{"zzd", zzk.class, "zze", zzg.class});
        } else if (i11 == 3) {
            return new zzm();
        } else {
            if (i11 == 4) {
                return new zzl((zzc) null);
            }
            if (i11 == 5) {
                return zza;
            }
            if (obj == null) {
                b10 = 0;
            }
            this.zzf = b10;
            return null;
        }
    }
}
