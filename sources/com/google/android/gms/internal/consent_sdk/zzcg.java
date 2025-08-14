package com.google.android.gms.internal.consent_sdk;

public final class zzcg<T> implements zzcl<T> {
    private static final Object zza = new Object();
    private volatile zzcl<T> zzb;
    private volatile Object zzc = zza;

    private zzcg(zzcl<T> zzcl) {
        this.zzb = zzcl;
    }

    public static <P extends zzcl<T>, T> zzcl<T> zza(P p10) {
        p10.getClass();
        if (p10 instanceof zzcg) {
            return p10;
        }
        return new zzcg(p10);
    }

    public final T zzb() {
        T t10 = this.zzc;
        T t11 = zza;
        if (t10 == t11) {
            synchronized (this) {
                t10 = this.zzc;
                if (t10 == t11) {
                    t10 = this.zzb.zzb();
                    T t12 = this.zzc;
                    if (t12 != t11 && !(t12 instanceof zzcj)) {
                        if (t12 != t10) {
                            String valueOf = String.valueOf(t12);
                            String valueOf2 = String.valueOf(t10);
                            StringBuilder sb2 = new StringBuilder(valueOf.length() + 118 + valueOf2.length());
                            sb2.append("Scoped provider was invoked recursively returning different results: ");
                            sb2.append(valueOf);
                            sb2.append(" & ");
                            sb2.append(valueOf2);
                            sb2.append(". This is likely due to a circular dependency.");
                            throw new IllegalStateException(sb2.toString());
                        }
                    }
                    this.zzc = t10;
                    this.zzb = null;
                }
            }
        }
        return t10;
    }
}
