package com.google.android.gms.internal.ads;

import android.os.Bundle;
import com.google.android.gms.ads.internal.client.zzay;
import org.json.JSONException;
import org.json.JSONObject;

public final /* synthetic */ class zzdyh implements zzfqw {
    public final /* synthetic */ zzdyi zza;
    public final /* synthetic */ zzbun zzb;

    public /* synthetic */ zzdyh(zzdyi zzdyi, zzbun zzbun) {
        this.zza = zzdyi;
        this.zzb = zzbun;
    }

    public final Object apply(Object obj) {
        JSONObject jSONObject = (JSONObject) obj;
        Bundle bundle = this.zzb.zza;
        if (bundle == null) {
            return jSONObject;
        }
        try {
            JSONObject zzh = zzay.zzb().zzh(bundle);
            try {
                zzay.zzb().zzk(jSONObject, zzh);
                return jSONObject;
            } catch (JSONException unused) {
                return zzh;
            }
        } catch (JSONException unused2) {
            return jSONObject;
        }
    }
}
