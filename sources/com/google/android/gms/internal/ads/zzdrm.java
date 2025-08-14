package com.google.android.gms.internal.ads;

import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Executor;

@Deprecated
public final class zzdrm extends zzdro {
    private final zzfgw zzf;

    public zzdrm(Executor executor, zzcaf zzcaf, zzfgw zzfgw, zzfgy zzfgy) {
        super(executor, zzcaf, zzfgy);
        this.zzf = zzfgw;
        zzfgw.zza(this.zzb);
    }

    public final Map zza() {
        return new HashMap(this.zzb);
    }
}
