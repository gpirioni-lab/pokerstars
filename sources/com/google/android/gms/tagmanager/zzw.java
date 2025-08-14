package com.google.android.gms.tagmanager;

import com.google.android.gms.tagmanager.Container;
import java.util.Map;

final class zzw implements zzap {
    final /* synthetic */ Container zza;

    /* synthetic */ zzw(Container container, zzv zzv) {
        this.zza = container;
    }

    public final Object zza(String str, Map map) {
        Container.FunctionCallTagCallback zzb = this.zza.zzb(str);
        if (zzb != null) {
            zzb.execute(str, map);
        }
        return zzfu.zzl();
    }
}
