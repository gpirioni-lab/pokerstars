package com.google.android.gms.internal.gtm;

import java.io.IOException;
import java.io.InputStream;

public final class zzro extends zzxj implements zzyv {
    /* access modifiers changed from: private */
    public static final zzro zza;
    private int zzd;
    private long zze;
    private zzac zzf;
    private zzak zzg;
    private byte zzh = 2;

    static {
        zzro zzro = new zzro();
        zza = zzro;
        zzxj.zzan(zzro.class, zzro);
    }

    private zzro() {
    }

    public static zzrn zze() {
        return (zzrn) zza.zzY();
    }

    public static zzro zzg(InputStream inputStream, zzwt zzwt) throws IOException {
        return (zzro) zzxj.zzae(zza, inputStream, zzwt);
    }

    static /* synthetic */ void zzh(zzro zzro, long j10) {
        zzro.zzd |= 1;
        zzro.zze = j10;
    }

    static /* synthetic */ void zzi(zzro zzro, zzac zzac) {
        zzac.getClass();
        zzro.zzf = zzac;
        zzro.zzd |= 2;
    }

    static /* synthetic */ void zzj(zzro zzro, zzak zzak) {
        zzak.getClass();
        zzro.zzg = zzak;
        zzro.zzd |= 4;
    }

    public final long zza() {
        return this.zze;
    }

    /* access modifiers changed from: protected */
    public final Object zzb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return Byte.valueOf(this.zzh);
        }
        byte b10 = 1;
        if (i11 == 2) {
            return zzxj.zzak(zza, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0003\u0001ᔂ\u0000\u0002ᔉ\u0001\u0003ᐉ\u0002", new Object[]{"zzd", "zze", "zzf", "zzg"});
        } else if (i11 == 3) {
            return new zzro();
        } else {
            if (i11 == 4) {
                return new zzrn((zzrm) null);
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

    public final zzak zzd() {
        zzak zzak = this.zzg;
        return zzak == null ? zzak.zzf() : zzak;
    }

    public final boolean zzk() {
        return (this.zzd & 2) != 0;
    }

    public final boolean zzl() {
        return (this.zzd & 4) != 0;
    }
}
