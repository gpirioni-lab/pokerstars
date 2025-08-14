package com.google.android.gms.internal.ads;

import java.util.concurrent.Callable;

public final /* synthetic */ class zzdtb implements Callable {
    public final /* synthetic */ zzdtj zza;
    public final /* synthetic */ zzfhg zzb;

    public /* synthetic */ zzdtb(zzdtj zzdtj, zzfhg zzfhg) {
        this.zza = zzdtj;
        this.zzb = zzfhg;
    }

    public final Object call() {
        this.zza.zzf(this.zzb);
        return null;
    }
}
