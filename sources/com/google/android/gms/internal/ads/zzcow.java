package com.google.android.gms.internal.ads;

import org.json.JSONObject;

public final /* synthetic */ class zzcow implements Runnable {
    public final /* synthetic */ zzcfi zza;
    public final /* synthetic */ JSONObject zzb;

    public /* synthetic */ zzcow(zzcfi zzcfi, JSONObject jSONObject) {
        this.zza = zzcfi;
        this.zzb = jSONObject;
    }

    public final void run() {
        this.zza.zzl("AFMA_updateActiveView", this.zzb);
    }
}
