package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;

public final class zzgel extends zzgfw {
    zzgel() {
        super(zzgnr.class, new zzgej(zzfzi.class));
    }

    public final zzgfv zza() {
        return new zzgek(this, zzgnu.class);
    }

    public final zzgmp zzb() {
        return zzgmp.REMOTE;
    }

    public final /* synthetic */ zzgta zzc(zzgqi zzgqi) throws zzgsc {
        return zzgnr.zze(zzgqi, zzgrc.zza());
    }

    public final String zzd() {
        return "type.googleapis.com/google.crypto.tink.KmsEnvelopeAeadKey";
    }

    public final /* bridge */ /* synthetic */ void zze(zzgta zzgta) throws GeneralSecurityException {
        zzgnr zzgnr = (zzgnr) zzgta;
        zzgpm.zzb(zzgnr.zza(), 0);
        if (!zzgei.zzb(zzgnr.zzf().zza().zzh())) {
            String zzh = zzgnr.zzf().zza().zzh();
            throw new GeneralSecurityException("Unsupported DEK key type: " + zzh + ". Only Tink AEAD key types are supported.");
        }
    }
}
