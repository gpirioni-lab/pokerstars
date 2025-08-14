package com.google.android.gms.internal.ads;

import com.google.android.gms.ads.internal.util.zzs;
import com.google.android.gms.ads.internal.zzt;
import com.google.common.util.concurrent.ListenableFuture;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import org.json.JSONException;
import org.json.JSONObject;

public final /* synthetic */ class zzdyc implements zzfxl {
    public static final /* synthetic */ zzdyc zza = new zzdyc();

    private /* synthetic */ zzdyc() {
    }

    public final ListenableFuture zza(Object obj) {
        InputStream inputStream = (InputStream) obj;
        JSONObject jSONObject = new JSONObject();
        if (inputStream == null) {
            return zzfye.zzh(jSONObject);
        }
        try {
            zzt.zzp();
            jSONObject = new JSONObject(zzs.zzK(new InputStreamReader(inputStream)));
        } catch (IOException | JSONException e10) {
            zzt.zzo().zzu(e10, "AdsServiceSignalTask.startAdsServiceSignalTask");
        }
        return zzfye.zzh(jSONObject);
    }
}
