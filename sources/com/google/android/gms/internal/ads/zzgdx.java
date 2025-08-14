package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;

public final class zzgdx extends zzgfw {
    zzgdx() {
        super(zzglx.class, new zzgdv(zzfzi.class));
    }

    public final zzgfv zza() {
        return new zzgdw(this, zzgma.class);
    }

    public final zzgmp zzb() {
        return zzgmp.SYMMETRIC;
    }

    public final /* synthetic */ zzgta zzc(zzgqi zzgqi) throws zzgsc {
        return zzglx.zze(zzgqi, zzgrc.zza());
    }

    public final String zzd() {
        return "type.googleapis.com/google.crypto.tink.ChaCha20Poly1305Key";
    }

    public final /* bridge */ /* synthetic */ void zze(zzgta zzgta) throws GeneralSecurityException {
        zzglx zzglx = (zzglx) zzgta;
        zzgpm.zzb(zzglx.zza(), 0);
        if (zzglx.zzf().zzd() != 32) {
            throw new GeneralSecurityException("invalid ChaCha20Poly1305Key: incorrect key length");
        }
    }
}
