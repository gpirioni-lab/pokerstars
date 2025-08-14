package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;

public final /* synthetic */ class zzgbn implements zzggo {
    public static final /* synthetic */ zzgbn zza = new zzgbn();

    private /* synthetic */ zzgbn() {
    }

    public final zzghh zza(zzgah zzgah) {
        int i10;
        zzgnw zzgnw;
        zzgbm zzgbm = (zzgbm) zzgah;
        int i11 = zzgbr.zza;
        zzgmu zza2 = zzgmv.zza();
        zza2.zzb("type.googleapis.com/google.crypto.tink.AesCtrHmacAeadKey");
        zzgkp zza3 = zzgkq.zza();
        zzgkv zzc = zzgkw.zzc();
        zzgky zzc2 = zzgkz.zzc();
        zzc2.zza(zzgbm.zzc());
        zzc.zzb((zzgkz) zzc2.zzal());
        zzc.zza(zzgbm.zza());
        zza3.zza((zzgkw) zzc.zzal());
        zzgmh zzd = zzgmi.zzd();
        zzgmk zzc3 = zzgml.zzc();
        zzc3.zza(zzgbm.zzd());
        zzgbj zze = zzgbm.zze();
        if (zzgbj.zza.equals(zze)) {
            i10 = 3;
        } else if (zzgbj.zzb.equals(zze)) {
            i10 = 7;
        } else if (zzgbj.zzc.equals(zze)) {
            i10 = 5;
        } else if (zzgbj.zzd.equals(zze)) {
            i10 = 4;
        } else if (zzgbj.zze.equals(zze)) {
            i10 = 6;
        } else {
            throw new GeneralSecurityException("Unable to serialize HashType ".concat(String.valueOf(zze)));
        }
        zzc3.zzb(i10);
        zzd.zzb((zzgml) zzc3.zzal());
        zzd.zza(zzgbm.zzb());
        zza3.zzb((zzgmi) zzd.zzal());
        zza2.zzc(((zzgkq) zza3.zzal()).zzau());
        zzgbk zzf = zzgbm.zzf();
        if (zzgbk.zza.equals(zzf)) {
            zzgnw = zzgnw.TINK;
        } else if (zzgbk.zzb.equals(zzf)) {
            zzgnw = zzgnw.CRUNCHY;
        } else if (zzgbk.zzc.equals(zzf)) {
            zzgnw = zzgnw.RAW;
        } else {
            throw new GeneralSecurityException("Unable to serialize variant: ".concat(String.valueOf(zzf)));
        }
        zza2.zza(zzgnw);
        return zzghd.zzb((zzgmv) zza2.zzal());
    }
}
