package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import com.google.android.gms.ads.internal.client.zzba;
import com.google.android.gms.tagmanager.DataLayer;
import org.json.JSONException;
import org.json.JSONObject;

final class zzdsk {
    /* access modifiers changed from: private */
    @Nullable
    public Long zza;
    private final String zzb;
    /* access modifiers changed from: private */
    @Nullable
    public String zzc;
    /* access modifiers changed from: private */
    @Nullable
    public Integer zzd;
    /* access modifiers changed from: private */
    @Nullable
    public String zze;
    /* access modifiers changed from: private */
    @Nullable
    public Integer zzf;

    /* synthetic */ zzdsk(String str, zzdsj zzdsj) {
        this.zzb = str;
    }

    static /* bridge */ /* synthetic */ String zza(zzdsk zzdsk) {
        String str = (String) zzba.zzc().zzb(zzbbr.zzjl);
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.putOpt("objectId", zzdsk.zza);
            jSONObject.put("eventCategory", zzdsk.zzb);
            jSONObject.putOpt(DataLayer.EVENT_KEY, zzdsk.zzc);
            jSONObject.putOpt("errorCode", zzdsk.zzd);
            jSONObject.putOpt("rewardType", zzdsk.zze);
            jSONObject.putOpt("rewardAmount", zzdsk.zzf);
        } catch (JSONException unused) {
            zzcaa.zzj("Could not convert parameters to JSON.");
        }
        String jSONObject2 = jSONObject.toString();
        return str + "(\"h5adsEvent\"," + jSONObject2 + ");";
    }
}
