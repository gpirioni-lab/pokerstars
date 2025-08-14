package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

final class zzgeo extends zzgfv {
    final /* synthetic */ zzgep zza;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    zzgeo(zzgep zzgep, Class cls) {
        super(cls);
        this.zza = zzgep;
    }

    public final /* bridge */ /* synthetic */ zzgta zza(zzgta zzgta) throws GeneralSecurityException {
        zzgof zzgof = (zzgof) zzgta;
        zzgob zzc = zzgoc.zzc();
        zzc.zzb(0);
        byte[] zzb = zzghf.zzb(32);
        zzc.zza(zzgqi.zzv(zzb, 0, zzb.length));
        return (zzgoc) zzc.zzal();
    }

    public final /* synthetic */ zzgta zzb(zzgqi zzgqi) throws zzgsc {
        return zzgof.zze(zzgqi, zzgrc.zza());
    }

    public final Map zzc() throws GeneralSecurityException {
        HashMap hashMap = new HashMap();
        hashMap.put("XCHACHA20_POLY1305", new zzgfu(zzgof.zzd(), 1));
        hashMap.put("XCHACHA20_POLY1305_RAW", new zzgfu(zzgof.zzd(), 3));
        return Collections.unmodifiableMap(hashMap);
    }

    public final /* bridge */ /* synthetic */ void zzd(zzgta zzgta) throws GeneralSecurityException {
        zzgof zzgof = (zzgof) zzgta;
    }
}
