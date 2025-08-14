package com.google.android.gms.internal.ads;

public final class zzgbj {
    public static final zzgbj zza = new zzgbj("SHA1");
    public static final zzgbj zzb = new zzgbj("SHA224");
    public static final zzgbj zzc = new zzgbj("SHA256");
    public static final zzgbj zzd = new zzgbj("SHA384");
    public static final zzgbj zze = new zzgbj("SHA512");
    private final String zzf;

    private zzgbj(String str) {
        this.zzf = str;
    }

    public final String toString() {
        return this.zzf;
    }
}
