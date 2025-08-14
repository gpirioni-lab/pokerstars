package com.google.android.gms.internal.ads;

import android.os.Build;
import android.webkit.WebView;
import androidx.annotation.NonNull;
import com.google.firebase.remoteconfig.RemoteConfigConstants;
import com.sumsub.sentry.a;
import com.sumsub.sentry.q;
import java.util.Date;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONObject;

public class zzfju {
    private zzfkw zza = new zzfkw((WebView) null);
    private long zzb;
    private int zzc;

    public zzfju() {
        zzb();
    }

    public final WebView zza() {
        return (WebView) this.zza.get();
    }

    public final void zzb() {
        this.zzb = System.nanoTime();
        this.zzc = 1;
    }

    public void zzc() {
        this.zza.clear();
    }

    public final void zzd(String str, long j10) {
        if (j10 >= this.zzb && this.zzc != 3) {
            this.zzc = 3;
            zzfjn.zza().zzg(zza(), str);
        }
    }

    public final void zze(@NonNull Date date) {
        if (date != null) {
            JSONObject jSONObject = new JSONObject();
            zzfjz.zze(jSONObject, "timestamp", Long.valueOf(date.getTime()));
            zzfjn.zza().zzf(zza(), jSONObject);
        }
    }

    public final void zzf(String str, long j10) {
        if (j10 >= this.zzb) {
            this.zzc = 2;
            zzfjn.zza().zzg(zza(), str);
        }
    }

    public void zzg(zzfit zzfit, zzfir zzfir) {
        zzh(zzfit, zzfir, (JSONObject) null);
    }

    /* access modifiers changed from: protected */
    public final void zzh(zzfit zzfit, zzfir zzfir, JSONObject jSONObject) {
        String zzh = zzfit.zzh();
        JSONObject jSONObject2 = new JSONObject();
        zzfjz.zze(jSONObject2, "environment", a.f32726h);
        zzfjz.zze(jSONObject2, "adSessionType", zzfir.zzd());
        JSONObject jSONObject3 = new JSONObject();
        String str = Build.MANUFACTURER;
        String str2 = Build.MODEL;
        zzfjz.zze(jSONObject3, "deviceType", str + "; " + str2);
        zzfjz.zze(jSONObject3, "osVersion", Integer.toString(Build.VERSION.SDK_INT));
        zzfjz.zze(jSONObject3, q.f32953g, "Android");
        zzfjz.zze(jSONObject2, "deviceInfo", jSONObject3);
        zzfjz.zze(jSONObject2, "deviceCategory", zzfjy.zza().toString());
        JSONArray jSONArray = new JSONArray();
        jSONArray.put("clid");
        jSONArray.put("vlid");
        zzfjz.zze(jSONObject2, "supports", jSONArray);
        JSONObject jSONObject4 = new JSONObject();
        zzfjz.zze(jSONObject4, "partnerName", zzfir.zze().zzb());
        zzfjz.zze(jSONObject4, "partnerVersion", zzfir.zze().zzc());
        zzfjz.zze(jSONObject2, "omidNativeInfo", jSONObject4);
        JSONObject jSONObject5 = new JSONObject();
        zzfjz.zze(jSONObject5, "libraryVersion", "1.4.6-google_20230720");
        zzfjz.zze(jSONObject5, RemoteConfigConstants.RequestFieldKey.APP_ID, zzfjl.zzb().zza().getApplicationContext().getPackageName());
        zzfjz.zze(jSONObject2, a.f32726h, jSONObject5);
        if (zzfir.zzf() != null) {
            zzfjz.zze(jSONObject2, "contentUrl", zzfir.zzf());
        }
        zzfjz.zze(jSONObject2, "customReferenceData", zzfir.zzg());
        JSONObject jSONObject6 = new JSONObject();
        Iterator it = zzfir.zzh().iterator();
        if (!it.hasNext()) {
            zzfjn.zza().zzh(zza(), zzh, jSONObject2, jSONObject6, jSONObject);
        } else {
            zzfja zzfja = (zzfja) it.next();
            throw null;
        }
    }

    public final void zzi(float f10) {
        zzfjn.zza().zze(zza(), f10);
    }

    /* access modifiers changed from: package-private */
    public final void zzj(WebView webView) {
        this.zza = new zzfkw(webView);
    }

    public void zzk() {
    }

    public final boolean zzl() {
        return this.zza.get() != null;
    }
}
