package com.google.android.gms.internal.ads;

import java.util.concurrent.Callable;

public final /* synthetic */ class zzdwb implements Callable {
    public final /* synthetic */ zzdwd zza;
    public final /* synthetic */ zzbun zzb;

    public /* synthetic */ zzdwb(zzdwd zzdwd, zzbun zzbun) {
        this.zza = zzdwd;
        this.zzb = zzbun;
    }

    public final Object call() {
        return this.zza.zzc(this.zzb);
    }
}
