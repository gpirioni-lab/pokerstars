package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

final class zzgdi extends zzgfv {
    final /* synthetic */ zzgdj zza;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    zzgdi(zzgdj zzgdj, Class cls) {
        super(cls);
        this.zza = zzgdj;
    }

    public final /* bridge */ /* synthetic */ zzgta zza(zzgta zzgta) throws GeneralSecurityException {
        zzglq zzc = zzglr.zzc();
        byte[] zzb = zzghf.zzb(((zzglu) zzgta).zza());
        zzc.zza(zzgqi.zzv(zzb, 0, zzb.length));
        zzc.zzb(0);
        return (zzglr) zzc.zzal();
    }

    public final /* synthetic */ zzgta zzb(zzgqi zzgqi) throws zzgsc {
        return zzglu.zzf(zzgqi, zzgrc.zza());
    }

    public final Map zzc() throws GeneralSecurityException {
        HashMap hashMap = new HashMap();
        hashMap.put("AES128_GCM_SIV", zzgdj.zzh(16, 1));
        hashMap.put("AES128_GCM_SIV_RAW", zzgdj.zzh(16, 3));
        hashMap.put("AES256_GCM_SIV", zzgdj.zzh(32, 1));
        hashMap.put("AES256_GCM_SIV_RAW", zzgdj.zzh(32, 3));
        return Collections.unmodifiableMap(hashMap);
    }

    public final /* synthetic */ void zzd(zzgta zzgta) throws GeneralSecurityException {
        zzgpm.zza(((zzglu) zzgta).zza());
    }
}
