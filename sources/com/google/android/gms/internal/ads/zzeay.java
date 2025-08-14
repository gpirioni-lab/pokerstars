package com.google.android.gms.internal.ads;

import java.util.concurrent.Callable;

public final /* synthetic */ class zzeay implements Callable {
    public final /* synthetic */ zzeaw zza;

    public /* synthetic */ zzeay(zzeaw zzeaw) {
        this.zza = zzeaw;
    }

    public final Object call() {
        return this.zza.getWritableDatabase();
    }
}
