package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

final class zzgdw extends zzgfv {
    final /* synthetic */ zzgdx zza;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    zzgdw(zzgdx zzgdx, Class cls) {
        super(cls);
        this.zza = zzgdx;
    }

    public final /* bridge */ /* synthetic */ zzgta zza(zzgta zzgta) throws GeneralSecurityException {
        zzgma zzgma = (zzgma) zzgta;
        zzglw zzc = zzglx.zzc();
        zzc.zzb(0);
        byte[] zzb = zzghf.zzb(32);
        zzc.zza(zzgqi.zzv(zzb, 0, zzb.length));
        return (zzglx) zzc.zzal();
    }

    public final /* synthetic */ zzgta zzb(zzgqi zzgqi) throws zzgsc {
        return zzgma.zzd(zzgqi, zzgrc.zza());
    }

    public final Map zzc() throws GeneralSecurityException {
        HashMap hashMap = new HashMap();
        hashMap.put("CHACHA20_POLY1305", new zzgfu(zzgma.zzc(), 1));
        hashMap.put("CHACHA20_POLY1305_RAW", new zzgfu(zzgma.zzc(), 3));
        return Collections.unmodifiableMap(hashMap);
    }

    public final /* bridge */ /* synthetic */ void zzd(zzgta zzgta) throws GeneralSecurityException {
        zzgma zzgma = (zzgma) zzgta;
    }
}
