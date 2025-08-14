package com.google.android.gms.internal.ads;

import com.google.android.gms.security.ProviderInstaller;
import java.security.GeneralSecurityException;
import java.security.Provider;

final class zzgoq implements zzgov {
    private final zzgpe zza;

    /* synthetic */ zzgoq(zzgpe zzgpe, zzgop zzgop) {
        this.zza = zzgpe;
    }

    public final Object zza(String str) throws GeneralSecurityException {
        for (Provider zza2 : zzgow.zzb(ProviderInstaller.PROVIDER_NAME, "AndroidOpenSSL")) {
            try {
                return this.zza.zza(str, zza2);
            } catch (Exception unused) {
            }
        }
        return this.zza.zza(str, (Provider) null);
    }
}
