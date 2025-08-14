package com.google.android.gms.internal.ads;

import java.io.InputStream;
import java.io.InputStreamReader;
import org.json.JSONObject;

public final /* synthetic */ class zzdym implements zzffh {
    public final /* synthetic */ JSONObject zza;
    public final /* synthetic */ zzbuq zzb;

    public /* synthetic */ zzdym(JSONObject jSONObject, zzbuq zzbuq) {
        this.zza = jSONObject;
        this.zzb = zzbuq;
    }

    public final Object zza(Object obj) {
        return new zzdzn(zzeab.zza(new InputStreamReader((InputStream) obj)), this.zza, this.zzb);
    }
}
