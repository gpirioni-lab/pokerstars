package com.google.android.gms.internal.gtm;

import java.util.List;

public final class zzak extends zzxj implements zzyv {
    /* access modifiers changed from: private */
    public static final zzak zza;
    private int zzd;
    /* access modifiers changed from: private */
    public zzxr zze = zzxj.zzah();
    private zzac zzf;
    private String zzg = "";
    private byte zzh = 2;

    static {
        zzak zzak = new zzak();
        zza = zzak;
        zzxj.zzan(zzak.class, zzak);
    }

    private zzak() {
    }

    public static zzaj zzd() {
        return (zzaj) zza.zzY();
    }

    public static zzak zzf() {
        return zza;
    }

    public static zzak zzg(byte[] bArr, zzwt zzwt) throws zzxu {
        return (zzak) zzxj.zzaf(zza, bArr, zzwt);
    }

    static /* synthetic */ void zzk(zzak zzak, zzac zzac) {
        zzac.getClass();
        zzak.zzf = zzac;
        zzak.zzd |= 1;
    }

    static /* synthetic */ void zzl(zzak zzak, String str) {
        str.getClass();
        zzak.zzd |= 2;
        zzak.zzg = str;
    }

    public final int zza() {
        return this.zze.size();
    }

    /* access modifiers changed from: protected */
    public final Object zzb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return Byte.valueOf(this.zzh);
        }
        byte b10 = 1;
        if (i11 == 2) {
            return zzxj.zzak(zza, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0001\u0002\u0001Л\u0002ᐉ\u0000\u0003ဈ\u0001", new Object[]{"zzd", "zze", zzai.class, "zzf", "zzg"});
        } else if (i11 == 3) {
            return new zzak();
        } else {
            if (i11 == 4) {
                return new zzaj((zzn) null);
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

    public final zzac zzc() {
        zzac zzac = this.zzf;
        return zzac == null ? zzac.zzk() : zzac;
    }

    public final String zzh() {
        return this.zzg;
    }

    public final List zzi() {
        return this.zze;
    }

    public final boolean zzm() {
        return (this.zzd & 1) != 0;
    }
}
