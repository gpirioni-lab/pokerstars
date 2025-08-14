package com.google.android.gms.internal.ads;

import com.google.common.util.concurrent.ListenableFuture;
import org.json.JSONObject;

public final /* synthetic */ class zzdmp implements zzfxl {
    public final /* synthetic */ zzdnb zza;
    public final /* synthetic */ String zzb;
    public final /* synthetic */ JSONObject zzc;

    public /* synthetic */ zzdmp(zzdnb zzdnb, String str, JSONObject jSONObject) {
        this.zza = zzdnb;
        this.zzb = str;
        this.zzc = jSONObject;
    }

    public final ListenableFuture zza(Object obj) {
        return this.zza.zzc(this.zzb, this.zzc, (zzcfi) obj);
    }
}
