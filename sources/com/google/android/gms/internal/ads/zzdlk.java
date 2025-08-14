package com.google.android.gms.internal.ads;

import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.ArrayList;
import java.util.Collections;
import java.util.concurrent.Executor;
import org.json.JSONArray;
import org.json.JSONObject;

public final class zzdlk {
    private final Executor zza;
    private final zzdlf zzb;

    public zzdlk(Executor executor, zzdlf zzdlf) {
        this.zza = executor;
        this.zzb = zzdlf;
    }

    public final ListenableFuture zza(JSONObject jSONObject, String str) {
        ListenableFuture listenableFuture;
        JSONArray optJSONArray = jSONObject.optJSONArray("custom_assets");
        if (optJSONArray == null) {
            return zzfye.zzh(Collections.emptyList());
        }
        ArrayList arrayList = new ArrayList();
        int length = optJSONArray.length();
        for (int i10 = 0; i10 < length; i10++) {
            JSONObject optJSONObject = optJSONArray.optJSONObject(i10);
            if (optJSONObject == null) {
                listenableFuture = zzfye.zzh((Object) null);
            } else {
                String optString = optJSONObject.optString(AppMeasurementSdk.ConditionalUserProperty.NAME);
                if (optString == null) {
                    listenableFuture = zzfye.zzh((Object) null);
                } else {
                    String optString2 = optJSONObject.optString(SessionDescription.ATTR_TYPE);
                    if ("string".equals(optString2)) {
                        listenableFuture = zzfye.zzh(new zzdlj(optString, optJSONObject.optString("string_value")));
                    } else if ("image".equals(optString2)) {
                        listenableFuture = zzfye.zzm(this.zzb.zze(optJSONObject, "image_value"), new zzdlh(optString), this.zza);
                    } else {
                        listenableFuture = zzfye.zzh((Object) null);
                    }
                }
            }
            arrayList.add(listenableFuture);
        }
        return zzfye.zzm(zzfye.zzd(arrayList), zzdli.zza, this.zza);
    }
}
