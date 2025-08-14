package com.google.android.gms.internal.ads;

import com.google.android.gms.ads.internal.zzt;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.UUID;
import org.json.JSONObject;

public final class zzbnu implements zzfxl {
    private final zzbna zza;
    private final zzbnb zzb;
    private final String zzc = "google.afma.activeView.handleUpdate";
    private final ListenableFuture zzd;

    zzbnu(ListenableFuture listenableFuture, String str, zzbnb zzbnb, zzbna zzbna) {
        this.zzd = listenableFuture;
        this.zzb = zzbnb;
        this.zza = zzbna;
    }

    public final ListenableFuture zza(Object obj) throws Exception {
        return zzb(obj);
    }

    public final ListenableFuture zzb(Object obj) {
        return zzfye.zzn(this.zzd, new zzbns(this, obj), zzcan.zzf);
    }

    /* access modifiers changed from: package-private */
    public final /* synthetic */ ListenableFuture zzc(Object obj, zzbmv zzbmv) throws Exception {
        zzcas zzcas = new zzcas();
        zzt.zzp();
        String uuid = UUID.randomUUID().toString();
        zzbiq.zzo.zzc(uuid, new zzbnt(this, zzcas));
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(TtmlNode.ATTR_ID, uuid);
        jSONObject.put("args", (JSONObject) obj);
        zzbmv.zzl(this.zzc, jSONObject);
        return zzcas;
    }
}
