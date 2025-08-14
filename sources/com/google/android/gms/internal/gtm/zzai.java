package com.google.android.gms.internal.gtm;

public final class zzai extends zzxj implements zzyv {
    /* access modifiers changed from: private */
    public static final zzai zza;
    private int zzd;
    private String zze = "";
    private zzam zzf;
    private zzy zzg;
    private byte zzh = 2;

    static {
        zzai zzai = new zzai();
        zza = zzai;
        zzxj.zzan(zzai.class, zzai);
    }

    private zzai() {
    }

    public final zzy zza() {
        zzy zzy = this.zzg;
        return zzy == null ? zzy.zzc() : zzy;
    }

    /* access modifiers changed from: protected */
    public final Object zzb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return Byte.valueOf(this.zzh);
        }
        byte b10 = 1;
        if (i11 == 2) {
            return zzxj.zzak(zza, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0002\u0001ဈ\u0000\u0002ᐉ\u0001\u0003ᐉ\u0002", new Object[]{"zzd", "zze", "zzf", "zzg"});
        } else if (i11 == 3) {
            return new zzai();
        } else {
            if (i11 == 4) {
                return new zzah((zzn) null);
            }
            if (i11 == 5) {
                return zza;
            }
            if (obj == null) {
                b10 = 0;
            }
            this.zzh = b10;
            return null;
        }
    }

    public final String zzd() {
        return this.zze;
    }

    public final boolean zze() {
        return (this.zzd & 4) != 0;
    }

    public final boolean zzf() {
        return (this.zzd & 1) != 0;
    }
}
