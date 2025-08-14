package com.google.android.gms.internal.ads;

public final class zzgzf implements zzgzg {
    private static final Object zza = new Object();
    private volatile zzgzg zzb;
    private volatile Object zzc = zza;

    private zzgzf(zzgzg zzgzg) {
        this.zzb = zzgzg;
    }

    public static zzgzg zza(zzgzg zzgzg) {
        return ((zzgzg instanceof zzgzf) || (zzgzg instanceof zzgys)) ? zzgzg : new zzgzf(zzgzg);
    }

    public final Object zzb() {
        Object obj = this.zzc;
        if (obj != zza) {
            return obj;
        }
        zzgzg zzgzg = this.zzb;
        if (zzgzg == null) {
            return this.zzc;
        }
        Object zzb2 = zzgzg.zzb();
        this.zzc = zzb2;
        this.zzb = null;
        return zzb2;
    }
}
