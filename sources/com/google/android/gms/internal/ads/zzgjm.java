package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;

public final /* synthetic */ class zzgjm implements zzggo {
    public static final /* synthetic */ zzgjm zza = new zzgjm();

    private /* synthetic */ zzgjm() {
    }

    public final zzghh zza(zzgah zzgah) {
        int i10;
        zzgnw zzgnw;
        zzgjc zzgjc = (zzgjc) zzgah;
        int i11 = zzgjq.zza;
        zzgmu zza2 = zzgmv.zza();
        zza2.zzb("type.googleapis.com/google.crypto.tink.HmacKey");
        zzgmh zzd = zzgmi.zzd();
        zzgmk zzc = zzgml.zzc();
        zzc.zza(zzgjc.zza());
        zzgiz zze = zzgjc.zze();
        if (zzgiz.zza.equals(zze)) {
            i10 = 3;
        } else if (zzgiz.zzb.equals(zze)) {
            i10 = 7;
        } else if (zzgiz.zzc.equals(zze)) {
            i10 = 5;
        } else if (zzgiz.zzd.equals(zze)) {
            i10 = 4;
        } else if (zzgiz.zze.equals(zze)) {
            i10 = 6;
        } else {
            throw new GeneralSecurityException("Unable to serialize HashType ".concat(String.valueOf(zze)));
        }
        zzc.zzb(i10);
        zzd.zzb((zzgml) zzc.zzal());
        zzd.zza(zzgjc.zzb());
        zza2.zzc(((zzgmi) zzd.zzal()).zzau());
        zzgja zzf = zzgjc.zzf();
        if (zzgja.zza.equals(zzf)) {
            zzgnw = zzgnw.TINK;
        } else if (zzgja.zzb.equals(zzf)) {
            zzgnw = zzgnw.CRUNCHY;
        } else if (zzgja.zzd.equals(zzf)) {
            zzgnw = zzgnw.RAW;
        } else if (zzgja.zzc.equals(zzf)) {
            zzgnw = zzgnw.LEGACY;
        } else {
            throw new GeneralSecurityException("Unable to serialize variant: ".concat(String.valueOf(zzf)));
        }
        zza2.zza(zzgnw);
        return zzghd.zzb((zzgmv) zza2.zzal());
    }
}
