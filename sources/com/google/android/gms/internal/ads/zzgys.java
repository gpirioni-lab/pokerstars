package com.google.android.gms.internal.ads;

public final class zzgys implements zzgzg, zzgyn {
    private static final Object zza = new Object();
    private volatile zzgzg zzb;
    private volatile Object zzc = zza;

    private zzgys(zzgzg zzgzg) {
        this.zzb = zzgzg;
    }

    public static zzgyn zza(zzgzg zzgzg) {
        if (zzgzg instanceof zzgyn) {
            return (zzgyn) zzgzg;
        }
        zzgzg.getClass();
        return new zzgys(zzgzg);
    }

    public static zzgzg zzc(zzgzg zzgzg) {
        return zzgzg instanceof zzgys ? zzgzg : new zzgys(zzgzg);
    }

    public final Object zzb() {
        Object obj = this.zzc;
        Object obj2 = zza;
        if (obj == obj2) {
            synchronized (this) {
                obj = this.zzc;
                if (obj == obj2) {
                    obj = this.zzb.zzb();
                    Object obj3 = this.zzc;
                    if (obj3 != obj2) {
                        if (obj3 != obj) {
                            throw new IllegalStateException("Scoped provider was invoked recursively returning different results: " + obj3 + " & " + obj + ". This is likely due to a circular dependency.");
                        }
                    }
                    this.zzc = obj;
                    this.zzb = null;
                }
            }
        }
        return obj;
    }
}
