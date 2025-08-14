package com.google.android.gms.internal.ads;

import com.google.android.gms.ads.internal.zzt;
import java.util.concurrent.Callable;

public final /* synthetic */ class zzeok implements Callable {
    public final /* synthetic */ zzeol zza;

    public /* synthetic */ zzeok(zzeol zzeol) {
        this.zza = zzeol;
    }

    public final Object call() {
        return new zzeom(Long.valueOf(zzt.zzB().currentTimeMillis() - zzt.zzo().zzh().zzh().zza()).longValue());
    }
}
