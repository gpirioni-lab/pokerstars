package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

final class zzghy extends zzgfv {
    zzghy(zzghz zzghz, Class cls) {
        super(cls);
    }

    public final /* bridge */ /* synthetic */ zzgta zza(zzgta zzgta) throws GeneralSecurityException {
        zzgkh zzgkh = (zzgkh) zzgta;
        zzgkd zzc = zzgke.zzc();
        zzc.zzc(0);
        byte[] zzb = zzghf.zzb(zzgkh.zza());
        zzc.zza(zzgqi.zzv(zzb, 0, zzb.length));
        zzc.zzb(zzgkh.zzf());
        return (zzgke) zzc.zzal();
    }

    public final /* synthetic */ zzgta zzb(zzgqi zzgqi) throws zzgsc {
        return zzgkh.zze(zzgqi, zzgrc.zza());
    }

    public final Map zzc() throws GeneralSecurityException {
        HashMap hashMap = new HashMap();
        zzgkg zzc = zzgkh.zzc();
        zzc.zza(32);
        zzgkj zzc2 = zzgkk.zzc();
        zzc2.zza(16);
        zzc.zzb((zzgkk) zzc2.zzal());
        hashMap.put("AES_CMAC", new zzgfu((zzgkh) zzc.zzal(), 1));
        zzgkg zzc3 = zzgkh.zzc();
        zzc3.zza(32);
        zzgkj zzc4 = zzgkk.zzc();
        zzc4.zza(16);
        zzc3.zzb((zzgkk) zzc4.zzal());
        hashMap.put("AES256_CMAC", new zzgfu((zzgkh) zzc3.zzal(), 1));
        zzgkg zzc5 = zzgkh.zzc();
        zzc5.zza(32);
        zzgkj zzc6 = zzgkk.zzc();
        zzc6.zza(16);
        zzc5.zzb((zzgkk) zzc6.zzal());
        hashMap.put("AES256_CMAC_RAW", new zzgfu((zzgkh) zzc5.zzal(), 3));
        return Collections.unmodifiableMap(hashMap);
    }

    public final /* bridge */ /* synthetic */ void zzd(zzgta zzgta) throws GeneralSecurityException {
        zzgkh zzgkh = (zzgkh) zzgta;
        zzghz.zzn(zzgkh.zzf());
        zzghz.zzo(zzgkh.zza());
    }
}
