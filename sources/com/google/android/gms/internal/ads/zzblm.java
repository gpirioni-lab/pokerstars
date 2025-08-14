package com.google.android.gms.internal.ads;

import com.google.android.gms.ads.internal.client.zzay;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

public final /* synthetic */ class zzblm {
    public static void zza(zzbln zzbln, String str, Map map) {
        try {
            zzbln.zze(str, zzay.zzb().zzi(map));
        } catch (JSONException unused) {
            zzcaa.zzj("Could not convert parameters to JSON.");
        }
    }

    public static void zzb(zzbln zzbln, String str, JSONObject jSONObject) {
        String jSONObject2 = jSONObject.toString();
        StringBuilder sb2 = new StringBuilder();
        sb2.append("(window.AFMA_ReceiveMessage || function() {})('");
        sb2.append(str);
        sb2.append("',");
        sb2.append(jSONObject2);
        sb2.append(");");
        zzcaa.zze("Dispatching AFMA event: ".concat(sb2.toString()));
        zzbln.zza(sb2.toString());
    }

    public static void zzc(zzbln zzbln, String str, String str2) {
        zzbln.zza(str + "(" + str2 + ");");
    }

    public static void zzd(zzbln zzbln, String str, JSONObject jSONObject) {
        zzbln.zzb(str, jSONObject.toString());
    }
}
