package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;

public final class zzgcs extends zzgfw {
    zzgcs() {
        super(zzgll.class, new zzgcq(zzfzi.class));
    }

    static /* bridge */ /* synthetic */ zzgfu zzg(int i10, int i11) {
        zzgln zzd = zzglo.zzd();
        zzd.zza(i10);
        return new zzgfu((zzglo) zzd.zzal(), i11);
    }

    public final zzgfv zza() {
        return new zzgcr(this, zzglo.class);
    }

    public final zzgmp zzb() {
        return zzgmp.SYMMETRIC;
    }

    public final /* synthetic */ zzgta zzc(zzgqi zzgqi) throws zzgsc {
        return zzgll.zze(zzgqi, zzgrc.zza());
    }

    public final String zzd() {
        return "type.googleapis.com/google.crypto.tink.AesGcmKey";
    }

    public final /* bridge */ /* synthetic */ void zze(zzgta zzgta) throws GeneralSecurityException {
        zzgll zzgll = (zzgll) zzgta;
        zzgpm.zzb(zzgll.zza(), 0);
        zzgpm.zza(zzgll.zzf().zzd());
    }

    public final int zzf() {
        return 2;
    }
}
