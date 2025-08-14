package com.google.android.gms.ads.internal.client;

import com.google.android.gms.internal.ads.zzbbk;
import com.google.android.gms.internal.ads.zzbbl;
import com.google.android.gms.internal.ads.zzbbp;

public final class zzba {
    private static final zzba zza = new zzba();
    private final zzbbk zzb;
    private final zzbbl zzc;
    private final zzbbp zzd;

    protected zzba() {
        zzbbk zzbbk = new zzbbk();
        zzbbl zzbbl = new zzbbl();
        zzbbp zzbbp = new zzbbp();
        this.zzb = zzbbk;
        this.zzc = zzbbl;
        this.zzd = zzbbp;
    }

    public static zzbbk zza() {
        return zza.zzb;
    }

    public static zzbbl zzb() {
        return zza.zzc;
    }

    public static zzbbp zzc() {
        return zza.zzd;
    }
}
