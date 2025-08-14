package com.google.android.gms.internal.ads;

import android.text.TextUtils;
import com.google.android.gms.ads.internal.client.zzba;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.ArrayList;
import org.json.JSONObject;

public final class zzdks {
    private final zzfyo zza;
    private final zzdlf zzb;
    private final zzdlk zzc;

    public zzdks(zzfyo zzfyo, zzdlf zzdlf, zzdlk zzdlk) {
        this.zza = zzfyo;
        this.zzb = zzdlf;
        this.zzc = zzdlk;
    }

    public final ListenableFuture zza(zzfbr zzfbr, zzfbe zzfbe, JSONObject jSONObject) {
        ListenableFuture zzn;
        zzfbr zzfbr2 = zzfbr;
        zzfbe zzfbe2 = zzfbe;
        JSONObject jSONObject2 = jSONObject;
        ListenableFuture zzb2 = this.zza.zzb(new zzdkq(this, zzfbr2, zzfbe2, jSONObject2));
        ListenableFuture zzf = this.zzb.zzf(jSONObject2, "images");
        ListenableFuture zzg = this.zzb.zzg(jSONObject2, "images", zzfbe2, zzfbr2.zzb.zzb);
        ListenableFuture zze = this.zzb.zze(jSONObject2, "secondary_image");
        ListenableFuture zze2 = this.zzb.zze(jSONObject2, "app_icon");
        ListenableFuture zzd = this.zzb.zzd(jSONObject2, "attribution");
        ListenableFuture zzh = this.zzb.zzh(jSONObject2, zzfbe2, zzfbr2.zzb.zzb);
        ListenableFuture zza2 = this.zzc.zza(jSONObject2, "custom_assets");
        zzdlf zzdlf = this.zzb;
        if (!jSONObject2.optBoolean("enable_omid")) {
            zzn = zzfye.zzh((Object) null);
        } else {
            JSONObject optJSONObject = jSONObject2.optJSONObject("omid_settings");
            if (optJSONObject == null) {
                zzn = zzfye.zzh((Object) null);
            } else {
                String optString = optJSONObject.optString("omid_html");
                if (TextUtils.isEmpty(optString)) {
                    zzn = zzfye.zzh((Object) null);
                } else {
                    zzn = zzfye.zzn(zzfye.zzh((Object) null), new zzdku(zzdlf, optString), zzcan.zze);
                }
            }
        }
        ListenableFuture listenableFuture = zzn;
        ArrayList arrayList = new ArrayList();
        arrayList.add(zzb2);
        arrayList.add(zzf);
        arrayList.add(zzg);
        arrayList.add(zze);
        arrayList.add(zze2);
        arrayList.add(zzd);
        arrayList.add(zzh);
        arrayList.add(zza2);
        if (!((Boolean) zzba.zzc().zzb(zzbbr.zzeX)).booleanValue()) {
            arrayList.add(listenableFuture);
        }
        return zzfye.zza(arrayList).zza(new zzdkr(this, zzb2, zzf, zze2, zze, zzd, jSONObject, zzh, zzg, listenableFuture, zza2), this.zza);
    }
}
