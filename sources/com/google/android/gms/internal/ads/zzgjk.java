package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;

public final class zzgjk implements zzgik {
    private final zzghu zza;

    public zzgjk(zzghu zzghu) throws GeneralSecurityException {
        if (zzgfj.zza(1)) {
            this.zza = zzghu;
            return;
        }
        throw new GeneralSecurityException("Can not use AES-CMAC in FIPS-mode.");
    }
}
