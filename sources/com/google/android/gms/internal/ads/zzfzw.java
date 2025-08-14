package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;

public final class zzfzw {
    public static zzfzv zza(String str) throws GeneralSecurityException {
        zzfzv zzfzv = (zzfzv) zzgar.zzd().get("AES128_GCM");
        if (zzfzv != null) {
            return zzfzv;
        }
        throw new GeneralSecurityException("cannot find key template: AES128_GCM");
    }
}
