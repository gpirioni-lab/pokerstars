package com.google.android.gms.ads.nonagon.signalgeneration;

import android.annotation.TargetApi;
import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Pair;
import android.view.MotionEvent;
import android.webkit.CookieManager;
import android.webkit.JavascriptInterface;
import android.webkit.WebView;
import com.google.ads.mediation.admob.AdMobAdapter;
import com.google.android.gms.ads.AdFormat;
import com.google.android.gms.ads.AdRequest;
import com.google.android.gms.ads.internal.client.zzba;
import com.google.android.gms.ads.internal.zzt;
import com.google.android.gms.ads.query.QueryInfo;
import com.google.android.gms.ads.query.QueryInfoGenerationCallback;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.internal.ads.zzaqx;
import com.google.android.gms.internal.ads.zzaqy;
import com.google.android.gms.internal.ads.zzbbr;
import com.google.android.gms.internal.ads.zzcaa;
import com.google.android.gms.internal.ads.zzcan;
import com.google.android.gms.internal.ads.zzdrc;
import com.google.android.gms.internal.ads.zzdrm;
import com.google.android.gms.internal.ads.zzfhr;
import com.google.android.gms.internal.ads.zzfik;
import com.google.android.gms.internal.ads.zzfyo;
import java.util.UUID;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import org.json.JSONException;
import org.json.JSONObject;

final class TaggingLibraryJsInterface {
    private final Context zza;
    /* access modifiers changed from: private */
    public final WebView zzb;
    private final zzaqx zzc;
    private final int zzd;
    private final zzdrm zze;
    private final boolean zzf;
    private final zzfyo zzg = zzcan.zze;
    private final zzfik zzh;

    TaggingLibraryJsInterface(WebView webView, zzaqx zzaqx, zzdrm zzdrm, zzfik zzfik) {
        this.zzb = webView;
        Context context = webView.getContext();
        this.zza = context;
        this.zzc = zzaqx;
        this.zze = zzdrm;
        zzbbr.zza(context);
        this.zzd = ((Integer) zzba.zzc().zzb(zzbbr.zzjc)).intValue();
        this.zzf = ((Boolean) zzba.zzc().zzb(zzbbr.zzjd)).booleanValue();
        this.zzh = zzfik;
    }

    @JavascriptInterface
    @TargetApi(21)
    @KeepForSdk
    public String getClickSignals(String str) {
        try {
            long currentTimeMillis = zzt.zzB().currentTimeMillis();
            String zze2 = this.zzc.zzc().zze(this.zza, str, this.zzb);
            if (this.zzf) {
                long currentTimeMillis2 = zzt.zzB().currentTimeMillis() - currentTimeMillis;
                zzf.zzc(this.zze, (zzdrc) null, "csg", new Pair("clat", String.valueOf(currentTimeMillis2)));
            }
            return zze2;
        } catch (RuntimeException e10) {
            zzcaa.zzh("Exception getting click signals. ", e10);
            zzt.zzo().zzu(e10, "TaggingLibraryJsInterface.getClickSignals");
            return "";
        }
    }

    @JavascriptInterface
    @TargetApi(21)
    @KeepForSdk
    public String getClickSignalsWithTimeout(String str, int i10) {
        if (i10 <= 0) {
            zzcaa.zzg("Invalid timeout for getting click signals. Timeout=" + i10);
            return "";
        }
        int min = Math.min(i10, this.zzd);
        try {
            return (String) zzcan.zza.zzb(new zzaq(this, str)).get((long) min, TimeUnit.MILLISECONDS);
        } catch (InterruptedException | ExecutionException | TimeoutException e10) {
            zzcaa.zzh("Exception getting click signals with timeout. ", e10);
            zzt.zzo().zzu(e10, "TaggingLibraryJsInterface.getClickSignalsWithTimeout");
            if (e10 instanceof TimeoutException) {
                return "17";
            }
            return "";
        }
    }

    @JavascriptInterface
    @TargetApi(21)
    @KeepForSdk
    public String getQueryInfo() {
        zzt.zzp();
        String uuid = UUID.randomUUID().toString();
        Bundle bundle = new Bundle();
        bundle.putString("query_info_type", "requester_type_6");
        zzar zzar = new zzar(this, uuid);
        if (((Boolean) zzba.zzc().zzb(zzbbr.zzjf)).booleanValue()) {
            this.zzg.execute(new zzao(this, bundle, zzar));
        } else {
            Context context = this.zza;
            AdFormat adFormat = AdFormat.BANNER;
            AdRequest.Builder builder = new AdRequest.Builder();
            builder.addNetworkExtrasBundle(AdMobAdapter.class, bundle);
            QueryInfo.generate(context, adFormat, builder.build(), zzar);
        }
        return uuid;
    }

    @JavascriptInterface
    @TargetApi(21)
    @KeepForSdk
    public String getViewSignals() {
        try {
            long currentTimeMillis = zzt.zzB().currentTimeMillis();
            String zzh2 = this.zzc.zzc().zzh(this.zza, this.zzb, (Activity) null);
            if (this.zzf) {
                long currentTimeMillis2 = zzt.zzB().currentTimeMillis() - currentTimeMillis;
                zzf.zzc(this.zze, (zzdrc) null, "vsg", new Pair("vlat", String.valueOf(currentTimeMillis2)));
            }
            return zzh2;
        } catch (RuntimeException e10) {
            zzcaa.zzh("Exception getting view signals. ", e10);
            zzt.zzo().zzu(e10, "TaggingLibraryJsInterface.getViewSignals");
            return "";
        }
    }

    @JavascriptInterface
    @TargetApi(21)
    @KeepForSdk
    public String getViewSignalsWithTimeout(int i10) {
        if (i10 <= 0) {
            zzcaa.zzg("Invalid timeout for getting view signals. Timeout=" + i10);
            return "";
        }
        int min = Math.min(i10, this.zzd);
        try {
            return (String) zzcan.zza.zzb(new zzap(this)).get((long) min, TimeUnit.MILLISECONDS);
        } catch (InterruptedException | ExecutionException | TimeoutException e10) {
            zzcaa.zzh("Exception getting view signals with timeout. ", e10);
            zzt.zzo().zzu(e10, "TaggingLibraryJsInterface.getViewSignalsWithTimeout");
            if (e10 instanceof TimeoutException) {
                return "17";
            }
            return "";
        }
    }

    @JavascriptInterface
    @TargetApi(21)
    @KeepForSdk
    public void recordClick(String str) {
        if (((Boolean) zzba.zzc().zzb(zzbbr.zzjh)).booleanValue() && !TextUtils.isEmpty(str)) {
            zzcan.zza.execute(new zzan(this, str));
        }
    }

    @JavascriptInterface
    @TargetApi(21)
    @KeepForSdk
    public void reportTouchEvent(String str) {
        int i10;
        try {
            JSONObject jSONObject = new JSONObject(str);
            int i11 = jSONObject.getInt("x");
            int i12 = jSONObject.getInt("y");
            int i13 = jSONObject.getInt("duration_ms");
            float f10 = (float) jSONObject.getDouble("force");
            int i14 = jSONObject.getInt(SessionDescription.ATTR_TYPE);
            if (i14 == 0) {
                i10 = 0;
            } else if (i14 == 1) {
                i10 = 1;
            } else if (i14 == 2) {
                i10 = 2;
            } else if (i14 != 3) {
                i10 = -1;
            } else {
                i10 = 3;
            }
            try {
                this.zzc.zzd(MotionEvent.obtain(0, (long) i13, i10, (float) i11, (float) i12, f10, 1.0f, 0, 1.0f, 1.0f, 0, 0));
            } catch (RuntimeException | JSONException e10) {
                e = e10;
                zzcaa.zzh("Failed to parse the touch string. ", e);
                zzt.zzo().zzu(e, "TaggingLibraryJsInterface.reportTouchEvent");
            }
        } catch (RuntimeException | JSONException e11) {
            e = e11;
            zzcaa.zzh("Failed to parse the touch string. ", e);
            zzt.zzo().zzu(e, "TaggingLibraryJsInterface.reportTouchEvent");
        }
    }

    /* access modifiers changed from: package-private */
    public final /* synthetic */ void zzb(Bundle bundle, QueryInfoGenerationCallback queryInfoGenerationCallback) {
        boolean z10;
        CookieManager zzb2 = zzt.zzq().zzb(this.zza);
        if (zzb2 != null) {
            z10 = zzb2.acceptThirdPartyCookies(this.zzb);
        } else {
            z10 = false;
        }
        bundle.putBoolean("accept_3p_cookie", z10);
        Context context = this.zza;
        AdFormat adFormat = AdFormat.BANNER;
        AdRequest.Builder builder = new AdRequest.Builder();
        builder.addNetworkExtrasBundle(AdMobAdapter.class, bundle);
        QueryInfo.generate(context, adFormat, builder.build(), queryInfoGenerationCallback);
    }

    /* access modifiers changed from: package-private */
    public final /* synthetic */ void zzc(String str) {
        Uri parse = Uri.parse(str);
        try {
            parse = this.zzc.zza(parse, this.zza, this.zzb, (Activity) null);
        } catch (zzaqy e10) {
            zzcaa.zzf("Failed to append the click signal to URL: ", e10);
            zzt.zzo().zzu(e10, "TaggingLibraryJsInterface.recordClick");
        }
        this.zzh.zzc(parse.toString(), (zzfhr) null);
    }
}
