package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;

public final class zzgbu extends zzgfw {
    zzgbu() {
        super(zzgkt.class, new zzgbs(zzgpg.class));
    }

    public static final void zzh(zzgkt zzgkt) throws GeneralSecurityException {
        zzgpm.zzb(zzgkt.zza(), 0);
        zzgpm.zza(zzgkt.zzh().zzd());
        zzm(zzgkt.zzg());
    }

    /* access modifiers changed from: private */
    public static final void zzm(zzgkz zzgkz) throws GeneralSecurityException {
        if (zzgkz.zza() < 12 || zzgkz.zza() > 16) {
            throw new GeneralSecurityException("invalid IV size");
        }
    }

    public final zzgfv zza() {
        return new zzgbt(this, zzgkw.class);
    }

    public final zzgmp zzb() {
        return zzgmp.SYMMETRIC;
    }

    public final /* synthetic */ zzgta zzc(zzgqi zzgqi) throws zzgsc {
        return zzgkt.zzf(zzgqi, zzgrc.zza());
    }

    public final String zzd() {
        return "type.googleapis.com/google.crypto.tink.AesCtrKey";
    }

    public final /* bridge */ /* synthetic */ void zze(zzgta zzgta) throws GeneralSecurityException {
        zzh((zzgkt) zzgta);
    }
}
