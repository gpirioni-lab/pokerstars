package com.google.android.gms.internal.ads;

public final class zzgiz {
    public static final zzgiz zza = new zzgiz("SHA1");
    public static final zzgiz zzb = new zzgiz("SHA224");
    public static final zzgiz zzc = new zzgiz("SHA256");
    public static final zzgiz zzd = new zzgiz("SHA384");
    public static final zzgiz zze = new zzgiz("SHA512");
    private final String zzf;

    private zzgiz(String str) {
        this.zzf = str;
    }

    public final String toString() {
        return this.zzf;
    }
}
