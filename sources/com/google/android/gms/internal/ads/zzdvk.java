package com.google.android.gms.internal.ads;

import android.content.Context;
import java.util.concurrent.Callable;

public final /* synthetic */ class zzdvk implements Callable {
    public final /* synthetic */ zzaqx zza;
    public final /* synthetic */ Context zzb;

    public /* synthetic */ zzdvk(zzaqx zzaqx, Context context) {
        this.zza = zzaqx;
        this.zzb = context;
    }

    public final Object call() {
        zzaqx zzaqx = this.zza;
        return zzaqx.zzc().zzg(this.zzb);
    }
}
