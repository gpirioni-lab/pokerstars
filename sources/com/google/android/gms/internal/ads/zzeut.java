package com.google.android.gms.internal.ads;

import android.content.Context;
import com.google.android.gms.ads.internal.util.zze;
import com.google.common.util.concurrent.ListenableFuture;
import org.json.JSONException;
import org.json.JSONObject;

final class zzeut implements zzesj {
    private final JSONObject zza;

    zzeut(Context context) {
        this.zza = zzbux.zzc(context);
    }

    public final int zza() {
        return 46;
    }

    public final ListenableFuture zzb() {
        return zzfye.zzh(new zzeus(this));
    }

    /* access modifiers changed from: package-private */
    public final /* synthetic */ void zzc(JSONObject jSONObject) {
        try {
            jSONObject.put("gms_sdk_env", this.zza);
        } catch (JSONException unused) {
            zze.zza("Failed putting version constants.");
        }
    }
}
