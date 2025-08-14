package com.google.android.gms.internal.ads;

import org.json.JSONObject;

public final /* synthetic */ class zzcph implements Runnable {
    public final /* synthetic */ zzcpi zza;
    public final /* synthetic */ JSONObject zzb;

    public /* synthetic */ zzcph(zzcpi zzcpi, JSONObject jSONObject) {
        this.zza = zzcpi;
        this.zzb = jSONObject;
    }

    public final void run() {
        this.zza.zzd(this.zzb);
    }
}
