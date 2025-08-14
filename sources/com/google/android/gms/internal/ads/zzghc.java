package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;

public final class zzghc implements zzghh {
    private final String zza;
    private final zzgpo zzb;
    private final zzgqi zzc;
    private final zzgmp zzd;
    private final zzgnw zze;
    private final Integer zzf;

    private zzghc(String str, zzgqi zzgqi, zzgmp zzgmp, zzgnw zzgnw, Integer num) {
        this.zza = str;
        this.zzb = zzghq.zza(str);
        this.zzc = zzgqi;
        this.zzd = zzgmp;
        this.zze = zzgnw;
        this.zzf = num;
    }

    public static zzghc zza(String str, zzgqi zzgqi, zzgmp zzgmp, zzgnw zzgnw, Integer num) throws GeneralSecurityException {
        if (zzgnw == zzgnw.RAW) {
            if (num != null) {
                throw new GeneralSecurityException("Keys with output prefix type raw should not have an id requirement.");
            }
        } else if (num == null) {
            throw new GeneralSecurityException("Keys with output prefix type different from raw should have an id requirement.");
        }
        return new zzghc(str, zzgqi, zzgmp, zzgnw, num);
    }

    public final zzgmp zzb() {
        return this.zzd;
    }

    public final zzgnw zzc() {
        return this.zze;
    }

    public final zzgpo zzd() {
        return this.zzb;
    }

    public final zzgqi zze() {
        return this.zzc;
    }

    public final Integer zzf() {
        return this.zzf;
    }

    public final String zzg() {
        return this.zza;
    }
}
