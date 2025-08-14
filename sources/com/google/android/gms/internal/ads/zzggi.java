package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import java.util.concurrent.atomic.AtomicReference;

public final class zzggi {
    private static final zzggi zza;
    private final AtomicReference zzb = new AtomicReference(new zzgho(new zzghi(), (zzghn) null));

    static {
        try {
            zzggi zzggi = new zzggi();
            Class<zzgfy> cls = zzgfy.class;
            zzggi.zzf(new zzgfq(cls, zzghc.class, zzggh.zza));
            zza = zzggi;
        } catch (Exception e10) {
            throw new zzghp((Throwable) e10);
        }
    }

    public static zzggi zzc() {
        return zza;
    }

    public final zzfzp zza(zzghc zzghc, zzgas zzgas) throws GeneralSecurityException {
        if (!((zzgho) this.zzb.get()).zzh(zzghc)) {
            return new zzgfy(zzghc, zzgas);
        }
        return ((zzgho) this.zzb.get()).zza(zzghc, zzgas);
    }

    public final zzgah zzb(zzghh zzghh) throws GeneralSecurityException {
        return ((zzgho) this.zzb.get()).zzb(zzghh);
    }

    public final zzghh zzd(zzgah zzgah, Class cls) throws GeneralSecurityException {
        return ((zzgho) this.zzb.get()).zzc(zzgah, cls);
    }

    public final synchronized void zze(zzgfp zzgfp) throws GeneralSecurityException {
        zzghi zzghi = new zzghi((zzgho) this.zzb.get());
        zzghi.zza(zzgfp);
        this.zzb.set(new zzgho(zzghi, (zzghn) null));
    }

    public final synchronized void zzf(zzgft zzgft) throws GeneralSecurityException {
        zzghi zzghi = new zzghi((zzgho) this.zzb.get());
        zzghi.zzb(zzgft);
        this.zzb.set(new zzgho(zzghi, (zzghn) null));
    }

    public final synchronized void zzg(zzggm zzggm) throws GeneralSecurityException {
        zzghi zzghi = new zzghi((zzgho) this.zzb.get());
        zzghi.zzc(zzggm);
        this.zzb.set(new zzgho(zzghi, (zzghn) null));
    }

    public final synchronized void zzh(zzggq zzggq) throws GeneralSecurityException {
        zzghi zzghi = new zzghi((zzgho) this.zzb.get());
        zzghi.zzd(zzggq);
        this.zzb.set(new zzgho(zzghi, (zzghn) null));
    }

    public final boolean zzi(zzghh zzghh) {
        return ((zzgho) this.zzb.get()).zzi(zzghh);
    }
}
