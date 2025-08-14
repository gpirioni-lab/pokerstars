package com.google.android.gms.internal.ads;

import java.util.Map;

public final /* synthetic */ class zzces implements Runnable {
    public final /* synthetic */ zzccj zza;
    public final /* synthetic */ Map zzb;

    public /* synthetic */ zzces(zzccj zzccj, Map map) {
        this.zza = zzccj;
        this.zzb = map;
    }

    public final void run() {
        zzccj zzccj = this.zza;
        Map map = this.zzb;
        int i10 = zzcev.zza;
        zzccj.zzd("onGcacheInfoEvent", map);
    }
}
