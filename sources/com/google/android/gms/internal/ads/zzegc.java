package com.google.android.gms.internal.ads;

import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.Callable;
import org.json.JSONObject;

public final /* synthetic */ class zzegc implements Callable {
    public final /* synthetic */ zzegh zza;
    public final /* synthetic */ ListenableFuture zzb;
    public final /* synthetic */ ListenableFuture zzc;
    public final /* synthetic */ zzfbr zzd;
    public final /* synthetic */ zzfbe zze;
    public final /* synthetic */ JSONObject zzf;

    public /* synthetic */ zzegc(zzegh zzegh, ListenableFuture listenableFuture, ListenableFuture listenableFuture2, zzfbr zzfbr, zzfbe zzfbe, JSONObject jSONObject) {
        this.zza = zzegh;
        this.zzb = listenableFuture;
        this.zzc = listenableFuture2;
        this.zzd = zzfbr;
        this.zze = zzfbe;
        this.zzf = jSONObject;
    }

    public final Object call() {
        return this.zza.zzc(this.zzb, this.zzc, this.zzd, this.zze, this.zzf);
    }
}
