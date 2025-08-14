package com.google.android.gms.internal.gtm;

public final class zzwl extends zzxf {
    /* access modifiers changed from: private */
    public static final zzwl zzd;
    private int zze;
    private boolean zzf;
    private boolean zzg;
    private boolean zzh;
    private boolean zzi;
    private String zzj = "";
    private boolean zzk;
    private zzvm zzl;
    private zzxr zzm = zzze.zze();
    private byte zzn = 2;

    static {
        zzwl zzwl = new zzwl();
        zzd = zzwl;
        zzxj.zzan(zzwl.class, zzwl);
    }

    private zzwl() {
    }

    public static zzwl zze() {
        return zzd;
    }

    /* access modifiers changed from: protected */
    public final Object zzb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return Byte.valueOf(this.zzn);
        }
        byte b10 = 1;
        if (i11 == 2) {
            return new zzzf(zzd, "\u0001\b\u0000\u0001\u0001ϧ\b\u0000\u0001\u0002\u0001ဇ\u0000\u0002ဇ\u0001\u0003ဇ\u0002\u0007ဇ\u0003\nဈ\u0004\u000bဇ\u0005\fᐉ\u0006ϧЛ", new Object[]{"zze", "zzf", "zzg", "zzh", "zzi", "zzj", "zzk", "zzl", "zzm", zzwp.class});
        } else if (i11 == 3) {
            return new zzwl();
        } else {
            if (i11 == 4) {
                return new zzwk((zzus) null);
            }
            if (i11 == 5) {
                return zzd;
            }
            if (obj == null) {
                b10 = 0;
            }
            this.zzn = b10;
            return null;
        }
    }
}
