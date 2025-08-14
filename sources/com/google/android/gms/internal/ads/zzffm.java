package com.google.android.gms.internal.ads;

import com.google.common.util.concurrent.ListenableFuture;
import java.util.List;
import java.util.concurrent.Callable;

public final class zzffm {
    final /* synthetic */ zzffw zza;
    private final Object zzb;
    private final List zzc;

    /* synthetic */ zzffm(zzffw zzffw, Object obj, List list, zzffl zzffl) {
        this.zza = zzffw;
        this.zzb = obj;
        this.zzc = list;
    }

    public final zzffv zza(Callable callable) {
        zzfyd zzb2 = zzfye.zzb(this.zzc);
        ListenableFuture zza2 = zzb2.zza(zzffk.zza, zzcan.zzf);
        zzffw zzffw = this.zza;
        return new zzffv(zzffw, this.zzb, (String) null, zza2, this.zzc, zzb2.zza(callable, zzffw.zzb), (zzffu) null);
    }
}
