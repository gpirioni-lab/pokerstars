package com.google.android.gms.ads.nonagon.signalgeneration;

import android.util.JsonReader;
import com.google.android.gms.ads.internal.client.zzay;
import com.google.android.gms.internal.ads.zzbun;
import com.google.android.gms.internal.ads.zzfxl;
import com.google.android.gms.internal.ads.zzfye;
import com.google.common.util.concurrent.ListenableFuture;
import java.io.InputStream;
import java.io.InputStreamReader;
import org.json.JSONException;

public final /* synthetic */ class zzaj implements zzfxl {
    public final /* synthetic */ zzbun zza;

    public /* synthetic */ zzaj(zzbun zzbun) {
        this.zza = zzbun;
    }

    public final ListenableFuture zza(Object obj) {
        zzbun zzbun = this.zza;
        zzam zzam = new zzam(new JsonReader(new InputStreamReader((InputStream) obj)));
        try {
            zzam.zzb = zzay.zzb().zzh(zzbun.zza).toString();
        } catch (JSONException unused) {
            zzam.zzb = "{}";
        }
        return zzfye.zzh(zzam);
    }
}
