package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;

public final /* synthetic */ class zzges implements zzggo {
    public static final /* synthetic */ zzges zza = new zzges();

    private /* synthetic */ zzges() {
    }

    public final zzghh zza(zzgah zzgah) {
        zzgnw zzgnw;
        int i10 = zzgew.zza;
        zzgmu zza2 = zzgmv.zza();
        zza2.zzb("type.googleapis.com/google.crypto.tink.XChaCha20Poly1305Key");
        zza2.zzc(zzgof.zzd().zzau());
        zzgeq zza3 = ((zzger) zzgah).zza();
        if (zzgeq.zza.equals(zza3)) {
            zzgnw = zzgnw.TINK;
        } else if (zzgeq.zzb.equals(zza3)) {
            zzgnw = zzgnw.CRUNCHY;
        } else if (zzgeq.zzc.equals(zza3)) {
            zzgnw = zzgnw.RAW;
        } else {
            throw new GeneralSecurityException("Unable to serialize variant: ".concat(zza3.toString()));
        }
        zza2.zza(zzgnw);
        return zzghd.zzb((zzgmv) zza2.zzal());
    }
}
