package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;

public final /* synthetic */ class zzgcy implements zzggo {
    public static final /* synthetic */ zzgcy zza = new zzgcy();

    private /* synthetic */ zzgcy() {
    }

    public final zzghh zza(zzgah zzgah) {
        zzgnw zzgnw;
        zzgcx zzgcx = (zzgcx) zzgah;
        int i10 = zzgdc.zza;
        zzgmu zza2 = zzgmv.zza();
        zza2.zzb("type.googleapis.com/google.crypto.tink.AesGcmKey");
        zzgln zzd = zzglo.zzd();
        zzd.zza(zzgcx.zza());
        zza2.zzc(((zzglo) zzd.zzal()).zzau());
        zzgcv zzb = zzgcx.zzb();
        if (zzgcv.zza.equals(zzb)) {
            zzgnw = zzgnw.TINK;
        } else if (zzgcv.zzb.equals(zzb)) {
            zzgnw = zzgnw.CRUNCHY;
        } else if (zzgcv.zzc.equals(zzb)) {
            zzgnw = zzgnw.RAW;
        } else {
            throw new GeneralSecurityException("Unable to serialize variant: ".concat(String.valueOf(zzb)));
        }
        zza2.zza(zzgnw);
        return zzghd.zzb((zzgmv) zza2.zzal());
    }
}
