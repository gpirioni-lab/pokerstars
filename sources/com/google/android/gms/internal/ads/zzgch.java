package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;

public final /* synthetic */ class zzgch implements zzggo {
    public static final /* synthetic */ zzgch zza = new zzgch();

    private /* synthetic */ zzgch() {
    }

    public final zzghh zza(zzgah zzgah) {
        zzgnw zzgnw;
        zzgcg zzgcg = (zzgcg) zzgah;
        int i10 = zzgcl.zza;
        zzgmu zza2 = zzgmv.zza();
        zza2.zzb("type.googleapis.com/google.crypto.tink.AesEaxKey");
        zzgle zzc = zzglf.zzc();
        zzglh zzc2 = zzgli.zzc();
        zzc2.zza(zzgcg.zza());
        zzc.zzb((zzgli) zzc2.zzal());
        zzc.zza(zzgcg.zzb());
        zza2.zzc(((zzglf) zzc.zzal()).zzau());
        zzgce zzc3 = zzgcg.zzc();
        if (zzgce.zza.equals(zzc3)) {
            zzgnw = zzgnw.TINK;
        } else if (zzgce.zzb.equals(zzc3)) {
            zzgnw = zzgnw.CRUNCHY;
        } else if (zzgce.zzc.equals(zzc3)) {
            zzgnw = zzgnw.RAW;
        } else {
            throw new GeneralSecurityException("Unable to serialize variant: ".concat(String.valueOf(zzc3)));
        }
        zza2.zza(zzgnw);
        return zzghd.zzb((zzgmv) zza2.zzal());
    }
}
