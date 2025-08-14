package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;

public final /* synthetic */ class zzgea implements zzggo {
    public static final /* synthetic */ zzgea zza = new zzgea();

    private /* synthetic */ zzgea() {
    }

    public final zzghh zza(zzgah zzgah) {
        zzgnw zzgnw;
        int i10 = zzgee.zza;
        zzgmu zza2 = zzgmv.zza();
        zza2.zzb("type.googleapis.com/google.crypto.tink.ChaCha20Poly1305Key");
        zza2.zzc(zzgma.zzc().zzau());
        zzgdy zza3 = ((zzgdz) zzgah).zza();
        if (zzgdy.zza.equals(zza3)) {
            zzgnw = zzgnw.TINK;
        } else if (zzgdy.zzb.equals(zza3)) {
            zzgnw = zzgnw.CRUNCHY;
        } else if (zzgdy.zzc.equals(zza3)) {
            zzgnw = zzgnw.RAW;
        } else {
            throw new GeneralSecurityException("Unable to serialize variant: ".concat(zza3.toString()));
        }
        zza2.zza(zzgnw);
        return zzghd.zzb((zzgmv) zza2.zzal());
    }
}
