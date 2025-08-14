package com.google.android.gms.internal.ads;

import java.util.concurrent.Callable;

public final /* synthetic */ class zzefe implements Callable {
    public final /* synthetic */ zzefh zza;
    public final /* synthetic */ zzfbr zzb;
    public final /* synthetic */ zzfbe zzc;

    public /* synthetic */ zzefe(zzefh zzefh, zzfbr zzfbr, zzfbe zzfbe) {
        this.zza = zzefh;
        this.zzb = zzfbr;
        this.zzc = zzfbe;
    }

    public final Object call() {
        return this.zza.zzc(this.zzb, this.zzc);
    }
}
