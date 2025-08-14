package com.google.android.gms.internal.ads;

import com.google.android.gms.ads.internal.client.zzay;
import com.google.android.gms.ads.internal.client.zzba;
import org.json.JSONException;
import org.json.JSONObject;

final class zzdzm implements zzbnb {
    zzdzm() {
    }

    public final /* bridge */ /* synthetic */ JSONObject zzb(Object obj) throws JSONException {
        zzdzn zzdzn = (zzdzn) obj;
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        JSONObject jSONObject3 = new JSONObject();
        if (((Boolean) zzba.zzc().zzb(zzbbr.zziS)).booleanValue()) {
            jSONObject2.put("ad_request_url", zzdzn.zzd.zze());
            jSONObject2.put("ad_request_post_body", zzdzn.zzd.zzd());
        }
        jSONObject2.put("base_url", zzdzn.zzd.zzb());
        jSONObject2.put("signals", zzdzn.zzc);
        jSONObject3.put("body", zzdzn.zzb.zzc);
        jSONObject3.put("headers", zzay.zzb().zzi(zzdzn.zzb.zzb));
        jSONObject3.put("response_code", zzdzn.zzb.zza);
        jSONObject3.put("latency", zzdzn.zzb.zzd);
        jSONObject.put("request", jSONObject2);
        jSONObject.put("response", jSONObject3);
        jSONObject.put("flags", zzdzn.zzd.zzg());
        return jSONObject;
    }
}
