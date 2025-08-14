package com.google.android.gms.internal.ads;

import android.os.Bundle;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.List;
import java.util.concurrent.Callable;
import org.json.JSONArray;
import org.json.JSONObject;

public final /* synthetic */ class zzerj implements Callable {
    public final /* synthetic */ List zza;
    public final /* synthetic */ Bundle zzb;

    public /* synthetic */ zzerj(List list, Bundle bundle) {
        this.zza = list;
        this.zzb = bundle;
    }

    public final Object call() {
        List<ListenableFuture> list = this.zza;
        Bundle bundle = this.zzb;
        JSONArray jSONArray = new JSONArray();
        for (ListenableFuture listenableFuture : list) {
            if (((JSONObject) listenableFuture.get()) != null) {
                jSONArray.put(listenableFuture.get());
            }
        }
        if (jSONArray.length() == 0) {
            return null;
        }
        return new zzerl(jSONArray.toString(), bundle);
    }
}
