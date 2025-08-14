package com.google.android.gms.internal.ads;

import android.content.Context;
import java.util.concurrent.Callable;

public final /* synthetic */ class zzbya implements Callable {
    public final /* synthetic */ zzbyf zza;
    public final /* synthetic */ Context zzb;

    public /* synthetic */ zzbya(zzbyf zzbyf, Context context) {
        this.zza = zzbyf;
        this.zzb = context;
    }

    public final Object call() {
        return this.zza.zzg(this.zzb);
    }
}
