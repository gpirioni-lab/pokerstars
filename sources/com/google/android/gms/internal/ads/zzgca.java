package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

final class zzgca extends zzgfv {
    final /* synthetic */ zzgcb zza;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    zzgca(zzgcb zzgcb, Class cls) {
        super(cls);
        this.zza = zzgcb;
    }

    public final /* bridge */ /* synthetic */ zzgta zza(zzgta zzgta) throws GeneralSecurityException {
        zzglf zzglf = (zzglf) zzgta;
        zzglb zzc = zzglc.zzc();
        byte[] zzb = zzghf.zzb(zzglf.zza());
        zzc.zza(zzgqi.zzv(zzb, 0, zzb.length));
        zzc.zzb(zzglf.zzf());
        zzc.zzc(0);
        return (zzglc) zzc.zzal();
    }

    public final /* synthetic */ zzgta zzb(zzgqi zzgqi) throws zzgsc {
        return zzglf.zze(zzgqi, zzgrc.zza());
    }

    public final Map zzc() throws GeneralSecurityException {
        HashMap hashMap = new HashMap();
        hashMap.put("AES128_EAX", zzgcb.zzg(16, 16, 1));
        hashMap.put("AES128_EAX_RAW", zzgcb.zzg(16, 16, 3));
        hashMap.put("AES256_EAX", zzgcb.zzg(32, 16, 1));
        hashMap.put("AES256_EAX_RAW", zzgcb.zzg(32, 16, 3));
        return Collections.unmodifiableMap(hashMap);
    }

    public final /* bridge */ /* synthetic */ void zzd(zzgta zzgta) throws GeneralSecurityException {
        zzglf zzglf = (zzglf) zzgta;
        zzgpm.zza(zzglf.zza());
        if (zzglf.zzf().zza() != 12 && zzglf.zzf().zza() != 16) {
            throw new GeneralSecurityException("invalid IV size; acceptable values have 12 or 16 bytes");
        }
    }
}
