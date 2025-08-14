package com.google.android.gms.internal.ads;

import com.google.android.gms.common.GooglePlayServicesUtilLight;
import org.json.JSONException;
import org.json.JSONObject;

public final /* synthetic */ class zzevr implements zzesi {
    public static final /* synthetic */ zzevr zza = new zzevr();

    private /* synthetic */ zzevr() {
    }

    public final void zzj(Object obj) {
        try {
            ((JSONObject) obj).getJSONObject("sdk_env").put("container_version", GooglePlayServicesUtilLight.GOOGLE_PLAY_SERVICES_VERSION_CODE);
        } catch (JSONException unused) {
        }
    }
}
