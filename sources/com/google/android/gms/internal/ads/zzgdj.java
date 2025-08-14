package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import java.security.NoSuchAlgorithmException;
import javax.crypto.Cipher;
import javax.crypto.NoSuchPaddingException;

public final class zzgdj extends zzgfw {
    zzgdj() {
        super(zzglr.class, new zzgdh(zzfzi.class));
    }

    public static void zzg(boolean z10) throws GeneralSecurityException {
        if (zzm()) {
            zzgar.zze(new zzgdj(), true);
            int i10 = zzgdt.zza;
            zzgdt.zzc(zzggi.zzc());
        }
    }

    static /* bridge */ /* synthetic */ zzgfu zzh(int i10, int i11) {
        zzglt zzd = zzglu.zzd();
        zzd.zza(i10);
        return new zzgfu((zzglu) zzd.zzal(), i11);
    }

    private static boolean zzm() {
        try {
            Cipher.getInstance("AES/GCM-SIV/NoPadding");
            return true;
        } catch (NoSuchAlgorithmException | NoSuchPaddingException unused) {
            return false;
        }
    }

    public final zzgfv zza() {
        return new zzgdi(this, zzglu.class);
    }

    public final zzgmp zzb() {
        return zzgmp.SYMMETRIC;
    }

    public final /* synthetic */ zzgta zzc(zzgqi zzgqi) throws zzgsc {
        return zzglr.zze(zzgqi, zzgrc.zza());
    }

    public final String zzd() {
        return "type.googleapis.com/google.crypto.tink.AesGcmSivKey";
    }

    public final /* bridge */ /* synthetic */ void zze(zzgta zzgta) throws GeneralSecurityException {
        zzglr zzglr = (zzglr) zzgta;
        zzgpm.zzb(zzglr.zza(), 0);
        zzgpm.zza(zzglr.zzf().zzd());
    }
}
