package com.google.android.gms.internal.gtm;

public final class zzk extends zzxj implements zzyv {
    /* access modifiers changed from: private */
    public static final zzk zza;
    private int zzd;
    private zzxr zze = zzxj.zzah();
    private zzxr zzf = zzxj.zzah();
    private zzxr zzg = zzxj.zzah();
    private zzxr zzh = zzxj.zzah();
    private zzxr zzi = zzxj.zzah();
    private zzxr zzj = zzxj.zzah();
    private zzam zzk;
    private byte zzl = 2;

    static {
        zzk zzk2 = new zzk();
        zza = zzk2;
        zzxj.zzan(zzk.class, zzk2);
    }

    private zzk() {
    }

    /* access modifiers changed from: protected */
    public final Object zzb(int i10, Object obj, Object obj2) {
        Class<zzg> cls = zzg.class;
        int i11 = i10 - 1;
        if (i11 == 0) {
            return Byte.valueOf(this.zzl);
        }
        byte b10 = 1;
        if (i11 == 2) {
            return zzxj.zzak(zza, "\u0001\u0007\u0000\u0001\u0001\u0007\u0007\u0000\u0006\u0007\u0001Л\u0002Л\u0003Л\u0004Л\u0005Л\u0006Л\u0007ᐉ\u0000", new Object[]{"zzd", "zze", cls, "zzf", cls, "zzg", cls, "zzh", cls, "zzi", cls, "zzj", cls, "zzk"});
        } else if (i11 == 3) {
            return new zzk();
        } else {
            if (i11 == 4) {
                return new zzj((zzc) null);
            }
            if (i11 == 5) {
                return zza;
            }
            if (obj == null) {
                b10 = 0;
            }
            this.zzl = b10;
            return null;
        }
    }
}
