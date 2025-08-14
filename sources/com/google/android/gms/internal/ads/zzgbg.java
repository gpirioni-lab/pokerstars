package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;

public final class zzgbg extends zzgfw {
    zzgbg() {
        super(zzgkn.class, new zzgbe(zzfzi.class));
    }

    static /* bridge */ /* synthetic */ zzgfu zzg(int i10, int i11, int i12, int i13, int i14, int i15) {
        zzgkv zzc = zzgkw.zzc();
        zzgky zzc2 = zzgkz.zzc();
        zzc2.zza(16);
        zzc.zzb((zzgkz) zzc2.zzal());
        zzc.zza(i10);
        zzgmh zzd = zzgmi.zzd();
        zzgmk zzc3 = zzgml.zzc();
        zzc3.zzb(5);
        zzc3.zza(i13);
        zzd.zzb((zzgml) zzc3.zzal());
        zzd.zza(32);
        zzgkp zza = zzgkq.zza();
        zza.zza((zzgkw) zzc.zzal());
        zza.zzb((zzgmi) zzd.zzal());
        return new zzgfu((zzgkq) zza.zzal(), i15);
    }

    public final zzgfv zza() {
        return new zzgbf(this, zzgkq.class);
    }

    public final zzgmp zzb() {
        return zzgmp.SYMMETRIC;
    }

    public final /* synthetic */ zzgta zzc(zzgqi zzgqi) throws zzgsc {
        return zzgkn.zze(zzgqi, zzgrc.zza());
    }

    public final String zzd() {
        return "type.googleapis.com/google.crypto.tink.AesCtrHmacAeadKey";
    }

    public final /* bridge */ /* synthetic */ void zze(zzgta zzgta) throws GeneralSecurityException {
        zzgkn zzgkn = (zzgkn) zzgta;
        zzgpm.zzb(zzgkn.zza(), 0);
        new zzgbu();
        zzgbu.zzh(zzgkn.zzf());
        new zzgiw();
        zzgiw.zzm(zzgkn.zzg());
    }

    public final int zzf() {
        return 2;
    }
}
