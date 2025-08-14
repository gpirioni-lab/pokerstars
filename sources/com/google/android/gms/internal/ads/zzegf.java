package com.google.android.gms.internal.ads;

import com.google.common.util.concurrent.ListenableFuture;
import org.json.JSONArray;

public final /* synthetic */ class zzegf implements zzfxl {
    public final /* synthetic */ zzegh zza;
    public final /* synthetic */ zzfbr zzb;
    public final /* synthetic */ zzfbe zzc;

    public /* synthetic */ zzegf(zzegh zzegh, zzfbr zzfbr, zzfbe zzfbe) {
        this.zza = zzegh;
        this.zzb = zzfbr;
        this.zzc = zzfbe;
    }

    public final ListenableFuture zza(Object obj) {
        return this.zza.zzf(this.zzb, this.zzc, (JSONArray) obj);
    }
}
