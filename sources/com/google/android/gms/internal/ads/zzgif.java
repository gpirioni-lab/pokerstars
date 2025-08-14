package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;

public final /* synthetic */ class zzgif implements zzggo {
    public static final /* synthetic */ zzgif zza = new zzgif();

    private /* synthetic */ zzgif() {
    }

    public final zzghh zza(zzgah zzgah) {
        zzgnw zzgnw;
        zzgie zzgie = (zzgie) zzgah;
        int i10 = zzgij.zza;
        zzgmu zza2 = zzgmv.zza();
        zza2.zzb("type.googleapis.com/google.crypto.tink.AesCmacKey");
        zzgkg zzc = zzgkh.zzc();
        zzgkj zzc2 = zzgkk.zzc();
        zzc2.zza(zzgie.zza());
        zzc.zzb((zzgkk) zzc2.zzal());
        zzc.zza(zzgie.zzb());
        zza2.zzc(((zzgkh) zzc.zzal()).zzau());
        zzgic zzd = zzgie.zzd();
        if (zzgic.zza.equals(zzd)) {
            zzgnw = zzgnw.TINK;
        } else if (zzgic.zzb.equals(zzd)) {
            zzgnw = zzgnw.CRUNCHY;
        } else if (zzgic.zzd.equals(zzd)) {
            zzgnw = zzgnw.RAW;
        } else if (zzgic.zzc.equals(zzd)) {
            zzgnw = zzgnw.LEGACY;
        } else {
            throw new GeneralSecurityException("Unable to serialize variant: ".concat(String.valueOf(zzd)));
        }
        zza2.zza(zzgnw);
        return zzghd.zzb((zzgmv) zza2.zzal());
    }
}
