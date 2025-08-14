package com.google.android.gms.internal.gtm;

public final class zzwp extends zzxj implements zzyv {
    /* access modifiers changed from: private */
    public static final zzwp zza;
    private int zzd;
    private zzxr zze = zzze.zze();
    private String zzf = "";
    private long zzg;
    private long zzh;
    private double zzi;
    private zzud zzj = zzud.zzb;
    private String zzk = "";
    private byte zzl = 2;

    static {
        zzwp zzwp = new zzwp();
        zza = zzwp;
        zzxj.zzan(zzwp.class, zzwp);
    }

    private zzwp() {
    }

    /* access modifiers changed from: protected */
    public final Object zzb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return Byte.valueOf(this.zzl);
        }
        byte b10 = 1;
        if (i11 == 2) {
            return new zzzf(zza, "\u0001\u0007\u0000\u0001\u0002\b\u0007\u0000\u0001\u0001\u0002Л\u0003ဈ\u0000\u0004ဃ\u0001\u0005ဂ\u0002\u0006က\u0003\u0007ည\u0004\bဈ\u0005", new Object[]{"zzd", "zze", zzwo.class, "zzf", "zzg", "zzh", "zzi", "zzj", "zzk"});
        } else if (i11 == 3) {
            return new zzwp();
        } else {
            if (i11 == 4) {
                return new zzwm((zzus) null);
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
