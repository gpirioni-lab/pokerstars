package com.google.android.gms.internal.ads;

import com.google.common.util.concurrent.ListenableFuture;
import java.io.ByteArrayInputStream;
import java.nio.charset.StandardCharsets;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public final /* synthetic */ class zzdzs implements zzfxl {
    public static final /* synthetic */ zzdzs zza = new zzdzs();

    private /* synthetic */ zzdzs() {
    }

    public final ListenableFuture zza(Object obj) {
        zzeab zzeab = (zzeab) obj;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("response", zzeab.zza);
            JSONObject jSONObject2 = new JSONObject();
            for (String str : zzeab.zzb.keySet()) {
                if (str != null) {
                    JSONArray jSONArray = new JSONArray();
                    for (String str2 : (List) zzeab.zzb.get(str)) {
                        if (str2 != null) {
                            jSONArray.put(str2);
                        }
                    }
                    jSONObject2.put(str, jSONArray);
                }
            }
            jSONObject.put("headers", jSONObject2);
            String str3 = zzeab.zzc;
            if (str3 != null) {
                jSONObject.put("body", str3);
            }
            jSONObject.put("latency", zzeab.zzd);
            return zzfye.zzh(new ByteArrayInputStream(jSONObject.toString().getBytes(StandardCharsets.UTF_8)));
        } catch (JSONException e10) {
            zzcaa.zzj("Error converting response to JSONObject: ".concat(String.valueOf(e10.getMessage())));
            throw new JSONException("Parsing HTTP Response: ".concat(String.valueOf(e10.getCause())));
        }
    }
}
