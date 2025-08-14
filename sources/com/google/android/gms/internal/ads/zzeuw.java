package com.google.android.gms.internal.ads;

import com.google.android.gms.ads.internal.client.zzba;
import com.google.common.util.concurrent.ListenableFuture;

public final class zzeuw implements zzesj {
    final zzfyo zza;
    final String zzb;
    final zzbyx zzc;

    public zzeuw(zzbyx zzbyx, zzfyo zzfyo, String str) {
        this.zzc = zzbyx;
        this.zza = zzfyo;
        this.zzb = str;
    }

    public final int zza() {
        return 47;
    }

    public final ListenableFuture zzb() {
        ListenableFuture zzh = zzfye.zzh((Object) null);
        if (((Boolean) zzba.zzc().zzb(zzbbr.zzfH)).booleanValue()) {
            zzh = zzfye.zzh((Object) null);
        }
        ListenableFuture zzh2 = zzfye.zzh((Object) null);
        return zzfye.zzc(zzh, zzh2).zza(new zzeuv(zzh, zzh2), zzcan.zza);
    }
}
