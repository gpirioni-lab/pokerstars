package com.google.android.gms.internal.gtm;

public final class zzw extends zzxj implements zzyv {
    /* access modifiers changed from: private */
    public static final zzw zza;
    private int zzd;
    private String zze = "";
    private long zzf;
    private long zzg = 2147483647L;
    private boolean zzh;
    private long zzi;

    static {
        zzw zzw = new zzw();
        zza = zzw;
        zzxj.zzan(zzw.class, zzw);
    }

    private zzw() {
    }

    public final long zza() {
        return this.zzi;
    }

    /* access modifiers changed from: protected */
    public final Object zzb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zzxj.zzak(zza, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဂ\u0001\u0003ဂ\u0002\u0004ဇ\u0003\u0005ဂ\u0004", new Object[]{"zzd", "zze", "zzf", "zzg", "zzh", "zzi"});
        } else if (i11 == 3) {
            return new zzw();
        } else {
            if (i11 == 4) {
                return new zzv((zzn) null);
            }
            if (i11 != 5) {
                return null;
            }
            return zza;
        }
    }

    public final long zzc() {
        return this.zzg;
    }

    public final long zzd() {
        return this.zzf;
    }

    public final String zzf() {
        return this.zze;
    }

    public final boolean zzg() {
        return this.zzh;
    }

    public final boolean zzh() {
        return (this.zzd & 1) != 0;
    }
}
