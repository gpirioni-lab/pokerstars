package com.google.android.gms.internal.ads;

import java.util.List;
import org.json.JSONObject;

public final /* synthetic */ class zzdkw implements zzfqw {
    public final /* synthetic */ zzdlf zza;
    public final /* synthetic */ JSONObject zzb;

    public /* synthetic */ zzdkw(zzdlf zzdlf, JSONObject jSONObject) {
        this.zza = zzdlf;
        this.zzb = jSONObject;
    }

    public final Object apply(Object obj) {
        return this.zza.zza(this.zzb, (List) obj);
    }
}
