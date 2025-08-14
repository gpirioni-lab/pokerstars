package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import java.util.HashMap;
import java.util.Map;

public final class zzgho {
    /* access modifiers changed from: private */
    public final Map zza;
    /* access modifiers changed from: private */
    public final Map zzb;
    /* access modifiers changed from: private */
    public final Map zzc;
    /* access modifiers changed from: private */
    public final Map zzd;

    /* synthetic */ zzgho(zzghi zzghi, zzghn zzghn) {
        this.zza = new HashMap(zzghi.zza);
        this.zzb = new HashMap(zzghi.zzb);
        this.zzc = new HashMap(zzghi.zzc);
        this.zzd = new HashMap(zzghi.zzd);
    }

    public final zzfzp zza(zzghh zzghh, zzgas zzgas) throws GeneralSecurityException {
        zzghk zzghk = new zzghk(zzghh.getClass(), zzghh.zzd(), (zzghj) null);
        if (this.zzb.containsKey(zzghk)) {
            return ((zzgfp) this.zzb.get(zzghk)).zza(zzghh, zzgas);
        }
        String obj = zzghk.toString();
        throw new GeneralSecurityException("No Key Parser for requested key type " + obj + " available");
    }

    public final zzgah zzb(zzghh zzghh) throws GeneralSecurityException {
        zzghk zzghk = new zzghk(zzghh.getClass(), zzghh.zzd(), (zzghj) null);
        if (this.zzd.containsKey(zzghk)) {
            return ((zzggm) this.zzd.get(zzghk)).zza(zzghh);
        }
        String obj = zzghk.toString();
        throw new GeneralSecurityException("No Parameters Parser for requested key type " + obj + " available");
    }

    public final zzghh zzc(zzgah zzgah, Class cls) throws GeneralSecurityException {
        zzghm zzghm = new zzghm(zzgah.getClass(), cls, (zzghl) null);
        if (this.zzc.containsKey(zzghm)) {
            return ((zzggq) this.zzc.get(zzghm)).zza(zzgah);
        }
        String obj = zzghm.toString();
        throw new GeneralSecurityException("No Key Format serializer for " + obj + " available");
    }

    public final boolean zzh(zzghh zzghh) {
        return this.zzb.containsKey(new zzghk(zzghh.getClass(), zzghh.zzd(), (zzghj) null));
    }

    public final boolean zzi(zzghh zzghh) {
        return this.zzd.containsKey(new zzghk(zzghh.getClass(), zzghh.zzd(), (zzghj) null));
    }
}
