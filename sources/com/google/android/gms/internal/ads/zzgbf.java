package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

final class zzgbf extends zzgfv {
    final /* synthetic */ zzgbg zza;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    zzgbf(zzgbg zzgbg, Class cls) {
        super(cls);
        this.zza = zzgbg;
    }

    public final /* bridge */ /* synthetic */ zzgta zza(zzgta zzgta) throws GeneralSecurityException {
        zzgkq zzgkq = (zzgkq) zzgta;
        new zzgbu();
        zzgkt zzf = zzgbt.zzf(zzgkq.zze());
        zzgta zza2 = new zzgiw().zza().zza(zzgkq.zzf());
        zzgkm zzc = zzgkn.zzc();
        zzc.zza(zzf);
        zzc.zzb((zzgmf) zza2);
        zzc.zzc(0);
        return (zzgkn) zzc.zzal();
    }

    public final /* synthetic */ zzgta zzb(zzgqi zzgqi) throws zzgsc {
        return zzgkq.zzd(zzgqi, zzgrc.zza());
    }

    public final Map zzc() throws GeneralSecurityException {
        HashMap hashMap = new HashMap();
        hashMap.put("AES128_CTR_HMAC_SHA256", zzgbg.zzg(16, 16, 32, 16, 5, 1));
        hashMap.put("AES128_CTR_HMAC_SHA256_RAW", zzgbg.zzg(16, 16, 32, 16, 5, 3));
        hashMap.put("AES256_CTR_HMAC_SHA256", zzgbg.zzg(32, 16, 32, 32, 5, 1));
        hashMap.put("AES256_CTR_HMAC_SHA256_RAW", zzgbg.zzg(32, 16, 32, 32, 5, 3));
        return Collections.unmodifiableMap(hashMap);
    }

    public final /* bridge */ /* synthetic */ void zzd(zzgta zzgta) throws GeneralSecurityException {
        zzgkq zzgkq = (zzgkq) zzgta;
        ((zzgbt) new zzgbu().zza()).zzd(zzgkq.zze());
        new zzgiw().zza().zzd(zzgkq.zzf());
        zzgpm.zza(zzgkq.zze().zza());
    }
}
