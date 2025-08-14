package com.google.android.gms.internal.consent_sdk;

public final class zzci<T> implements zzch<T> {
    private static final zzci<Object> zza = new zzci<>((Object) null);
    private final T zzb;

    private zzci(T t10) {
        this.zzb = t10;
    }

    public static <T> zzch<T> zza(T t10) {
        if (t10 != null) {
            return new zzci(t10);
        }
        throw new NullPointerException("instance cannot be null");
    }

    public final T zzb() {
        return this.zzb;
    }
}
