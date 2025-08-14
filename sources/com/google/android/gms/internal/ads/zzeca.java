package com.google.android.gms.internal.ads;

import java.util.concurrent.Callable;

public final /* synthetic */ class zzeca implements Callable {
    public final /* synthetic */ zzech zza;

    public /* synthetic */ zzeca(zzech zzech) {
        this.zza = zzech;
    }

    public final Object call() {
        return this.zza.getWritableDatabase();
    }
}
