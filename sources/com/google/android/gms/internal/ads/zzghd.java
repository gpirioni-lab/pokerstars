package com.google.android.gms.internal.ads;

import java.nio.charset.Charset;
import java.security.GeneralSecurityException;

public final class zzghd implements zzghh {
    private final zzgpo zza;
    private final zzgmv zzb;

    private zzghd(zzgmv zzgmv, zzgpo zzgpo) {
        this.zzb = zzgmv;
        this.zza = zzgpo;
    }

    public static zzghd zza(zzgmv zzgmv) throws GeneralSecurityException {
        String zzh = zzgmv.zzh();
        Charset charset = zzghq.zza;
        byte[] bArr = new byte[zzh.length()];
        for (int i10 = 0; i10 < zzh.length(); i10++) {
            char charAt = zzh.charAt(i10);
            if (charAt < '!' || charAt > '~') {
                throw new GeneralSecurityException("Not a printable ASCII character: " + charAt);
            }
            bArr[i10] = (byte) charAt;
        }
        return new zzghd(zzgmv, zzgpo.zzb(bArr));
    }

    public static zzghd zzb(zzgmv zzgmv) {
        return new zzghd(zzgmv, zzghq.zza(zzgmv.zzh()));
    }

    public final zzgmv zzc() {
        return this.zzb;
    }

    public final zzgpo zzd() {
        return this.zza;
    }
}
