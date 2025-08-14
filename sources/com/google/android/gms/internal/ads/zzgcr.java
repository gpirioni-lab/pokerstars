package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

final class zzgcr extends zzgfv {
    final /* synthetic */ zzgcs zza;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    zzgcr(zzgcs zzgcs, Class cls) {
        super(cls);
        this.zza = zzgcs;
    }

    public final /* bridge */ /* synthetic */ zzgta zza(zzgta zzgta) throws GeneralSecurityException {
        zzglk zzc = zzgll.zzc();
        byte[] zzb = zzghf.zzb(((zzglo) zzgta).zza());
        zzc.zza(zzgqi.zzv(zzb, 0, zzb.length));
        zzc.zzb(0);
        return (zzgll) zzc.zzal();
    }

    public final /* synthetic */ zzgta zzb(zzgqi zzgqi) throws zzgsc {
        return zzglo.zzf(zzgqi, zzgrc.zza());
    }

    public final Map zzc() throws GeneralSecurityException {
        HashMap hashMap = new HashMap();
        hashMap.put("AES128_GCM", zzgcs.zzg(16, 1));
        hashMap.put("AES128_GCM_RAW", zzgcs.zzg(16, 3));
        hashMap.put("AES256_GCM", zzgcs.zzg(32, 1));
        hashMap.put("AES256_GCM_RAW", zzgcs.zzg(32, 3));
        return Collections.unmodifiableMap(hashMap);
    }

    public final /* synthetic */ void zzd(zzgta zzgta) throws GeneralSecurityException {
        zzgpm.zza(((zzglo) zzgta).zza());
    }
}
