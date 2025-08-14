package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;

final class zzgek extends zzgfv {
    final /* synthetic */ zzgel zza;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    zzgek(zzgel zzgel, Class cls) {
        super(cls);
        this.zza = zzgel;
    }

    public final /* bridge */ /* synthetic */ zzgta zza(zzgta zzgta) throws GeneralSecurityException {
        zzgnq zzc = zzgnr.zzc();
        zzc.zza((zzgnu) zzgta);
        zzc.zzb(0);
        return (zzgnr) zzc.zzal();
    }

    public final /* synthetic */ zzgta zzb(zzgqi zzgqi) throws zzgsc {
        return zzgnu.zze(zzgqi, zzgrc.zza());
    }

    public final /* bridge */ /* synthetic */ void zzd(zzgta zzgta) throws GeneralSecurityException {
        zzgnu zzgnu = (zzgnu) zzgta;
        if (!zzgei.zzb(zzgnu.zza().zzh())) {
            String zzh = zzgnu.zza().zzh();
            throw new GeneralSecurityException("Unsupported DEK key type: " + zzh + ". Only Tink AEAD key types are supported.");
        } else if (zzgnu.zzf().isEmpty() || !zzgnu.zzg()) {
            throw new GeneralSecurityException("invalid key format: missing KEK URI or DEK template");
        }
    }
}
