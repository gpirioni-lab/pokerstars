package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

final class zzgiv extends zzgfv {
    final /* synthetic */ zzgiw zza;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    zzgiv(zzgiw zzgiw, Class cls) {
        super(cls);
        this.zza = zzgiw;
    }

    public final /* bridge */ /* synthetic */ zzgta zza(zzgta zzgta) throws GeneralSecurityException {
        zzgmi zzgmi = (zzgmi) zzgta;
        zzgme zzc = zzgmf.zzc();
        zzc.zzc(0);
        zzc.zzb(zzgmi.zzh());
        byte[] zzb = zzghf.zzb(zzgmi.zza());
        zzc.zza(zzgqi.zzv(zzb, 0, zzb.length));
        return (zzgmf) zzc.zzal();
    }

    public final /* synthetic */ zzgta zzb(zzgqi zzgqi) throws zzgsc {
        return zzgmi.zzg(zzgqi, zzgrc.zza());
    }

    public final Map zzc() throws GeneralSecurityException {
        HashMap hashMap = new HashMap();
        hashMap.put("HMAC_SHA256_128BITTAG", zzgiw.zzn(32, 16, 5, 1));
        hashMap.put("HMAC_SHA256_128BITTAG_RAW", zzgiw.zzn(32, 16, 5, 3));
        hashMap.put("HMAC_SHA256_256BITTAG", zzgiw.zzn(32, 32, 5, 1));
        hashMap.put("HMAC_SHA256_256BITTAG_RAW", zzgiw.zzn(32, 32, 5, 3));
        hashMap.put("HMAC_SHA512_128BITTAG", zzgiw.zzn(64, 16, 6, 1));
        hashMap.put("HMAC_SHA512_128BITTAG_RAW", zzgiw.zzn(64, 16, 6, 3));
        hashMap.put("HMAC_SHA512_256BITTAG", zzgiw.zzn(64, 32, 6, 1));
        hashMap.put("HMAC_SHA512_256BITTAG_RAW", zzgiw.zzn(64, 32, 6, 3));
        hashMap.put("HMAC_SHA512_512BITTAG", zzgiw.zzn(64, 64, 6, 1));
        hashMap.put("HMAC_SHA512_512BITTAG_RAW", zzgiw.zzn(64, 64, 6, 3));
        return Collections.unmodifiableMap(hashMap);
    }

    public final /* bridge */ /* synthetic */ void zzd(zzgta zzgta) throws GeneralSecurityException {
        zzgmi zzgmi = (zzgmi) zzgta;
        if (zzgmi.zza() >= 16) {
            zzgiw.zzo(zzgmi.zzh());
            return;
        }
        throw new GeneralSecurityException("key too short");
    }
}
