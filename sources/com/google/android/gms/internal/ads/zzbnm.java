package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import com.google.android.gms.ads.internal.zzt;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.UUID;
import org.json.JSONObject;

public final class zzbnm implements zzbmy {
    /* access modifiers changed from: private */
    public final zzbna zza;
    private final zzbnb zzb;
    private final zzbmu zzc;
    private final String zzd;

    zzbnm(zzbmu zzbmu, String str, zzbnb zzbnb, zzbna zzbna) {
        this.zzc = zzbmu;
        this.zzd = str;
        this.zzb = zzbnb;
        this.zza = zzbna;
    }

    static /* bridge */ /* synthetic */ void zzd(zzbnm zzbnm, zzbmo zzbmo, zzbmv zzbmv, Object obj, zzcas zzcas) {
        try {
            zzt.zzp();
            String uuid = UUID.randomUUID().toString();
            zzbiq.zzo.zzc(uuid, new zzbnl(zzbnm, zzbmo, zzcas));
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(TtmlNode.ATTR_ID, uuid);
            jSONObject.put("args", zzbnm.zzb.zzb(obj));
            zzbmv.zzl(zzbnm.zzd, jSONObject);
        } catch (Exception e10) {
            zzcas.zzd(e10);
            zzcaa.zzh("Unable to invokeJavascript", e10);
            zzbmo.zzb();
        } catch (Throwable th2) {
            zzbmo.zzb();
            throw th2;
        }
    }

    public final ListenableFuture zza(@Nullable Object obj) throws Exception {
        return zzb(obj);
    }

    public final ListenableFuture zzb(Object obj) {
        zzcas zzcas = new zzcas();
        zzbmo zzb2 = this.zzc.zzb((zzaqx) null);
        zzb2.zzi(new zzbnj(this, zzb2, obj, zzcas), new zzbnk(this, zzcas, zzb2));
        return zzcas;
    }
}
