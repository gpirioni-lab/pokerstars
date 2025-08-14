package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;

public final class zzgep extends zzgfw {
    zzgep() {
        super(zzgoc.class, new zzgen(zzfzi.class));
    }

    public final zzgfv zza() {
        return new zzgeo(this, zzgof.class);
    }

    public final zzgmp zzb() {
        return zzgmp.SYMMETRIC;
    }

    public final /* synthetic */ zzgta zzc(zzgqi zzgqi) throws zzgsc {
        return zzgoc.zze(zzgqi, zzgrc.zza());
    }

    public final String zzd() {
        return "type.googleapis.com/google.crypto.tink.XChaCha20Poly1305Key";
    }

    public final /* bridge */ /* synthetic */ void zze(zzgta zzgta) throws GeneralSecurityException {
        zzgoc zzgoc = (zzgoc) zzgta;
        zzgpm.zzb(zzgoc.zza(), 0);
        if (zzgoc.zzf().zzd() != 32) {
            throw new GeneralSecurityException("invalid XChaCha20Poly1305Key: incorrect key length");
        }
    }
}
