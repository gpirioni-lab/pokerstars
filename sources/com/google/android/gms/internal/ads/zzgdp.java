package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;

public final /* synthetic */ class zzgdp implements zzggo {
    public static final /* synthetic */ zzgdp zza = new zzgdp();

    private /* synthetic */ zzgdp() {
    }

    public final zzghh zza(zzgah zzgah) {
        zzgnw zzgnw;
        zzgdo zzgdo = (zzgdo) zzgah;
        int i10 = zzgdt.zza;
        zzgmu zza2 = zzgmv.zza();
        zza2.zzb("type.googleapis.com/google.crypto.tink.AesGcmSivKey");
        zzglt zzd = zzglu.zzd();
        zzd.zza(zzgdo.zza());
        zza2.zzc(((zzglu) zzd.zzal()).zzau());
        zzgdm zzb = zzgdo.zzb();
        if (zzgdm.zza.equals(zzb)) {
            zzgnw = zzgnw.TINK;
        } else if (zzgdm.zzb.equals(zzb)) {
            zzgnw = zzgnw.CRUNCHY;
        } else if (zzgdm.zzc.equals(zzb)) {
            zzgnw = zzgnw.RAW;
        } else {
            throw new GeneralSecurityException("Unable to serialize variant: ".concat(String.valueOf(zzb)));
        }
        zza2.zza(zzgnw);
        return zzghd.zzb((zzgmv) zza2.zzal());
    }
}
