package com.google.android.gms.internal.ads;

import com.google.common.util.concurrent.ListenableFuture;
import org.json.JSONObject;

public final /* synthetic */ class zzdlo implements zzfxl {
    public final /* synthetic */ zzdlx zza;
    public final /* synthetic */ JSONObject zzb;

    public /* synthetic */ zzdlo(zzdlx zzdlx, JSONObject jSONObject) {
        this.zza = zzdlx;
        this.zzb = jSONObject;
    }

    public final ListenableFuture zza(Object obj) {
        return this.zza.zzc(this.zzb, (zzcfi) obj);
    }
}
