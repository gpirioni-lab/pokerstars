package com.google.android.gms.internal.ads;

import android.text.TextUtils;
import com.google.android.gms.ads.internal.util.zzbu;
import org.json.JSONException;
import org.json.JSONObject;

public final class zzevy implements zzesi {
    private final String zza;

    public zzevy(String str) {
        this.zza = str;
    }

    public final /* bridge */ /* synthetic */ void zzj(Object obj) {
        JSONObject jSONObject = (JSONObject) obj;
        try {
            if (!TextUtils.isEmpty(this.zza)) {
                zzbu.zzf(jSONObject, "pii").put("adsid", this.zza);
            }
        } catch (JSONException e10) {
            zzcaa.zzk("Failed putting trustless token.", e10);
        }
    }
}
