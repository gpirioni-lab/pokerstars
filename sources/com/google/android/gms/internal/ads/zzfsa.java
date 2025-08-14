package com.google.android.gms.internal.ads;

final class zzfsa implements zzfry {
    private static final zzfry zza = zzfrz.zza;
    private volatile zzfry zzb;
    private Object zzc;

    zzfsa(zzfry zzfry) {
        this.zzb = zzfry;
    }

    public final String toString() {
        Object obj = this.zzb;
        if (obj == zza) {
            obj = "<supplier that returned " + String.valueOf(this.zzc) + ">";
        }
        return "Suppliers.memoize(" + String.valueOf(obj) + ")";
    }

    public final Object zza() {
        zzfry zzfry = this.zzb;
        zzfry zzfry2 = zza;
        if (zzfry != zzfry2) {
            synchronized (this) {
                if (this.zzb != zzfry2) {
                    Object zza2 = this.zzb.zza();
                    this.zzc = zza2;
                    this.zzb = zzfry2;
                    return zza2;
                }
            }
        }
        return this.zzc;
    }
}
