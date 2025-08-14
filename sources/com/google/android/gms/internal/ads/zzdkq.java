package com.google.android.gms.internal.ads;

import com.google.android.gms.ads.internal.util.zzs;
import com.google.android.gms.ads.internal.zzt;
import java.util.concurrent.Callable;
import org.json.JSONObject;

public final /* synthetic */ class zzdkq implements Callable {
    public final /* synthetic */ zzdks zza;
    public final /* synthetic */ zzfbr zzb;
    public final /* synthetic */ zzfbe zzc;
    public final /* synthetic */ JSONObject zzd;

    public /* synthetic */ zzdkq(zzdks zzdks, zzfbr zzfbr, zzfbe zzfbe, JSONObject jSONObject) {
        this.zza = zzdks;
        this.zzb = zzfbr;
        this.zzc = zzfbe;
        this.zzd = jSONObject;
    }

    public final Object call() {
        String str;
        zzfbr zzfbr = this.zzb;
        zzfbe zzfbe = this.zzc;
        JSONObject jSONObject = this.zzd;
        zzdic zzdic = new zzdic();
        zzdic.zzaa(jSONObject.optInt("template_id", -1));
        zzdic.zzK(jSONObject.optString("custom_template_id"));
        JSONObject optJSONObject = jSONObject.optJSONObject("omid_settings");
        if (optJSONObject != null) {
            str = optJSONObject.optString("omid_partner_name");
        } else {
            str = null;
        }
        zzdic.zzV(str);
        zzfca zzfca = zzfbr.zza.zza;
        if (zzfca.zzg.contains(Integer.toString(zzdic.zzc()))) {
            if (zzdic.zzc() == 3) {
                if (zzdic.zzA() == null) {
                    throw new zzehf(1, "No custom template id for custom template ad response.");
                } else if (!zzfca.zzh.contains(zzdic.zzA())) {
                    throw new zzehf(1, "Unexpected custom template id in the response.");
                }
            }
            zzdic.zzY(jSONObject.optDouble("rating", -1.0d));
            String optString = jSONObject.optString("headline", (String) null);
            if (zzfbe.zzN) {
                zzt.zzp();
                optString = zzs.zzv() + " : " + optString;
            }
            zzdic.zzZ("headline", optString);
            zzdic.zzZ("body", jSONObject.optString("body", (String) null));
            zzdic.zzZ("call_to_action", jSONObject.optString("call_to_action", (String) null));
            zzdic.zzZ("store", jSONObject.optString("store", (String) null));
            zzdic.zzZ("price", jSONObject.optString("price", (String) null));
            zzdic.zzZ("advertiser", jSONObject.optString("advertiser", (String) null));
            return zzdic;
        }
        throw new zzehf(1, "Invalid template ID: " + zzdic.zzc());
    }
}
