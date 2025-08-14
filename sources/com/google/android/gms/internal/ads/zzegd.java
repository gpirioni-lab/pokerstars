package com.google.android.gms.internal.ads;

import com.google.common.util.concurrent.ListenableFuture;
import org.json.JSONObject;

public final /* synthetic */ class zzegd implements zzfxl {
    public final /* synthetic */ zzegh zza;
    public final /* synthetic */ zzdnb zzb;

    public /* synthetic */ zzegd(zzegh zzegh, zzdnb zzdnb) {
        this.zza = zzegh;
        this.zzb = zzdnb;
    }

    public final ListenableFuture zza(Object obj) {
        return this.zza.zzd(this.zzb, (JSONObject) obj);
    }
}
