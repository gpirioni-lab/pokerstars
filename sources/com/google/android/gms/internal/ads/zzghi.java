package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import java.util.HashMap;
import java.util.Map;

public final class zzghi {
    /* access modifiers changed from: private */
    public final Map zza;
    /* access modifiers changed from: private */
    public final Map zzb;
    /* access modifiers changed from: private */
    public final Map zzc;
    /* access modifiers changed from: private */
    public final Map zzd;

    public zzghi() {
        this.zza = new HashMap();
        this.zzb = new HashMap();
        this.zzc = new HashMap();
        this.zzd = new HashMap();
    }

    public final zzghi zza(zzgfp zzgfp) throws GeneralSecurityException {
        zzghk zzghk = new zzghk(zzgfp.zzd(), zzgfp.zzc(), (zzghj) null);
        if (this.zzb.containsKey(zzghk)) {
            zzgfp zzgfp2 = (zzgfp) this.zzb.get(zzghk);
            if (!zzgfp2.equals(zzgfp) || !zzgfp.equals(zzgfp2)) {
                throw new GeneralSecurityException("Attempt to register non-equal parser for already existing object of type: ".concat(zzghk.toString()));
            }
        } else {
            this.zzb.put(zzghk, zzgfp);
        }
        return this;
    }

    public final zzghi zzb(zzgft zzgft) throws GeneralSecurityException {
        zzghm zzghm = new zzghm(zzgft.zzb(), zzgft.zzc(), (zzghl) null);
        if (this.zza.containsKey(zzghm)) {
            zzgft zzgft2 = (zzgft) this.zza.get(zzghm);
            if (!zzgft2.equals(zzgft) || !zzgft.equals(zzgft2)) {
                throw new GeneralSecurityException("Attempt to register non-equal serializer for already existing object of type: ".concat(zzghm.toString()));
            }
        } else {
            this.zza.put(zzghm, zzgft);
        }
        return this;
    }

    public final zzghi zzc(zzggm zzggm) throws GeneralSecurityException {
        zzghk zzghk = new zzghk(zzggm.zzd(), zzggm.zzc(), (zzghj) null);
        if (this.zzd.containsKey(zzghk)) {
            zzggm zzggm2 = (zzggm) this.zzd.get(zzghk);
            if (!zzggm2.equals(zzggm) || !zzggm.equals(zzggm2)) {
                throw new GeneralSecurityException("Attempt to register non-equal parser for already existing object of type: ".concat(zzghk.toString()));
            }
        } else {
            this.zzd.put(zzghk, zzggm);
        }
        return this;
    }

    public final zzghi zzd(zzggq zzggq) throws GeneralSecurityException {
        zzghm zzghm = new zzghm(zzggq.zzc(), zzggq.zzd(), (zzghl) null);
        if (this.zzc.containsKey(zzghm)) {
            zzggq zzggq2 = (zzggq) this.zzc.get(zzghm);
            if (!zzggq2.equals(zzggq) || !zzggq.equals(zzggq2)) {
                throw new GeneralSecurityException("Attempt to register non-equal serializer for already existing object of type: ".concat(zzghm.toString()));
            }
        } else {
            this.zzc.put(zzghm, zzggq);
        }
        return this;
    }

    public zzghi(zzgho zzgho) {
        this.zza = new HashMap(zzgho.zza);
        this.zzb = new HashMap(zzgho.zzb);
        this.zzc = new HashMap(zzgho.zzc);
        this.zzd = new HashMap(zzgho.zzd);
    }
}
