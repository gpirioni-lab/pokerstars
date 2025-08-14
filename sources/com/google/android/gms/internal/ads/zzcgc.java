package com.google.android.gms.internal.ads;

import java.util.Map;

public final /* synthetic */ class zzcgc implements Runnable {
    public final /* synthetic */ zzcge zza;
    public final /* synthetic */ Map zzb;

    public /* synthetic */ zzcgc(zzcge zzcge, Map map) {
        this.zza = zzcge;
        this.zzb = map;
    }

    public final void run() {
        this.zza.zzr(this.zzb);
    }
}
