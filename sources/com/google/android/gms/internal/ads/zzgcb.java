package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;

public final class zzgcb extends zzgfw {
    zzgcb() {
        super(zzglc.class, new zzgbz(zzfzi.class));
    }

    static /* bridge */ /* synthetic */ zzgfu zzg(int i10, int i11, int i12) {
        zzgle zzc = zzglf.zzc();
        zzc.zza(i10);
        zzglh zzc2 = zzgli.zzc();
        zzc2.zza(16);
        zzc.zzb((zzgli) zzc2.zzal());
        return new zzgfu((zzglf) zzc.zzal(), i12);
    }

    public final zzgfv zza() {
        return new zzgca(this, zzglf.class);
    }

    public final zzgmp zzb() {
        return zzgmp.SYMMETRIC;
    }

    public final /* synthetic */ zzgta zzc(zzgqi zzgqi) throws zzgsc {
        return zzglc.zze(zzgqi, zzgrc.zza());
    }

    public final String zzd() {
        return "type.googleapis.com/google.crypto.tink.AesEaxKey";
    }

    public final /* bridge */ /* synthetic */ void zze(zzgta zzgta) throws GeneralSecurityException {
        zzglc zzglc = (zzglc) zzgta;
        zzgpm.zzb(zzglc.zza(), 0);
        zzgpm.zza(zzglc.zzg().zzd());
        if (zzglc.zzf().zza() != 12 && zzglc.zzf().zza() != 16) {
            throw new GeneralSecurityException("invalid IV size; acceptable values have 12 or 16 bytes");
        }
    }
}
