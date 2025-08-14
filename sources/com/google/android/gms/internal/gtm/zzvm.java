package com.google.android.gms.internal.gtm;

public final class zzvm extends zzxf {
    /* access modifiers changed from: private */
    public static final zzvm zzd;
    private int zze;
    private int zzf;
    private int zzg;
    private int zzh;
    private int zzi;
    private int zzj;
    private int zzk;
    private byte zzl = 2;

    static {
        zzvm zzvm = new zzvm();
        zzd = zzvm;
        zzxj.zzan(zzvm.class, zzvm);
    }

    private zzvm() {
    }

    /* access modifiers changed from: protected */
    public final Object zzb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return Byte.valueOf(this.zzl);
        }
        byte b10 = 1;
        if (i11 == 2) {
            return new zzzf(zzd, "\u0001\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0000\u0000\u0001᠌\u0000\u0002᠌\u0001\u0003᠌\u0002\u0004᠌\u0003\u0005᠌\u0004\u0006᠌\u0005", new Object[]{"zze", "zzf", zzuy.zza, "zzg", zzuv.zza, "zzh", zzvh.zza, "zzi", zzvk.zza, "zzj", zzve.zza, "zzk", zzvb.zza});
        } else if (i11 == 3) {
            return new zzvm();
        } else {
            if (i11 == 4) {
                return new zzut((zzus) null);
            }
            if (i11 == 5) {
                return zzd;
            }
            if (obj == null) {
                b10 = 0;
            }
            this.zzl = b10;
            return null;
        }
    }
}
