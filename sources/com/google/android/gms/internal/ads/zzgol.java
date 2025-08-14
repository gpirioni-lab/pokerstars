package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import java.util.Arrays;

public final class zzgol implements zzfzi {
    private final zzgez zza;

    public zzgol(byte[] bArr) throws GeneralSecurityException {
        if (zzgfj.zza(2)) {
            this.zza = new zzgez(bArr, true);
            return;
        }
        throw new GeneralSecurityException("Can not use AES-GCM in FIPS-mode, as BoringCrypto module is not available.");
    }

    public final byte[] zza(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        return this.zza.zza(Arrays.copyOf(bArr, 12), bArr, bArr2);
    }
}
