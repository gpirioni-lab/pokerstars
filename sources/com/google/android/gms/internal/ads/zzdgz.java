package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.content.Context;
import android.graphics.Point;
import android.os.Bundle;
import android.os.RemoteException;
import android.util.DisplayMetrics;
import android.view.MotionEvent;
import android.view.View;
import android.view.WindowManager;
import android.widget.ImageView;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.google.android.gms.ads.internal.client.zzay;
import com.google.android.gms.ads.internal.client.zzba;
import com.google.android.gms.ads.internal.client.zzcs;
import com.google.android.gms.ads.internal.client.zzcw;
import com.google.android.gms.ads.internal.util.zzbx;
import com.google.android.gms.ads.internal.util.zzs;
import com.google.android.gms.ads.internal.zzt;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.Clock;
import com.google.android.gms.common.util.PlatformVersion;
import java.lang.ref.WeakReference;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

public final class zzdgz implements zzdik {
    private zzcs zzA;
    private final Context zza;
    private final zzdin zzb;
    private final JSONObject zzc;
    private final zzdnb zzd;
    private final zzdic zze;
    private final zzaqx zzf;
    /* access modifiers changed from: private */
    public final zzcxa zzg;
    /* access modifiers changed from: private */
    public final zzcwg zzh;
    /* access modifiers changed from: private */
    public final zzddu zzi;
    private final zzfbe zzj;
    private final zzcag zzk;
    private final zzfca zzl;
    private final zzcoy zzm;
    private final zzdjg zzn;
    private final Clock zzo;
    private final zzddq zzp;
    private final zzfik zzq;
    private final zzfhr zzr;
    private boolean zzs = false;
    private boolean zzt;
    private boolean zzu = false;
    private boolean zzv = false;
    private Point zzw = new Point();
    private Point zzx = new Point();
    private long zzy = 0;
    private long zzz = 0;

    public zzdgz(Context context, zzdin zzdin, JSONObject jSONObject, zzdnb zzdnb, zzdic zzdic, zzaqx zzaqx, zzcxa zzcxa, zzcwg zzcwg, zzddu zzddu, zzfbe zzfbe, zzcag zzcag, zzfca zzfca, zzcoy zzcoy, zzdjg zzdjg, Clock clock, zzddq zzddq, zzfik zzfik, zzfhr zzfhr) {
        this.zza = context;
        this.zzb = zzdin;
        this.zzc = jSONObject;
        this.zzd = zzdnb;
        this.zze = zzdic;
        this.zzf = zzaqx;
        this.zzg = zzcxa;
        this.zzh = zzcwg;
        this.zzi = zzddu;
        this.zzj = zzfbe;
        this.zzk = zzcag;
        this.zzl = zzfca;
        this.zzm = zzcoy;
        this.zzn = zzdjg;
        this.zzo = clock;
        this.zzp = zzddq;
        this.zzq = zzfik;
        this.zzr = zzfhr;
    }

    @Nullable
    private final String zzD(@Nullable View view, @Nullable Map map) {
        if (!(map == null || view == null)) {
            for (Map.Entry entry : map.entrySet()) {
                if (view.equals((View) ((WeakReference) entry.getValue()).get())) {
                    return (String) entry.getKey();
                }
            }
        }
        int zzc2 = this.zze.zzc();
        if (zzc2 == 1) {
            return "1099";
        }
        if (zzc2 == 2) {
            return "2099";
        }
        if (zzc2 != 6) {
            return null;
        }
        return "3099";
    }

    private final boolean zzE(String str) {
        JSONObject optJSONObject = this.zzc.optJSONObject("allow_pub_event_reporting");
        if (optJSONObject == null || !optJSONObject.optBoolean(str, false)) {
            return false;
        }
        return true;
    }

    private final boolean zzF() {
        return this.zzc.optBoolean("allow_custom_click_gesture", false);
    }

    private final boolean zzG(@Nullable JSONObject jSONObject, @Nullable JSONObject jSONObject2, @Nullable JSONObject jSONObject3, @Nullable JSONObject jSONObject4, @Nullable String str, @Nullable JSONObject jSONObject5, boolean z10) {
        Preconditions.checkMainThread("recordImpression must be called on the main UI thread.");
        try {
            JSONObject jSONObject6 = new JSONObject();
            jSONObject6.put("ad", this.zzc);
            jSONObject6.put("asset_view_signal", jSONObject2);
            jSONObject6.put("ad_view_signal", jSONObject);
            jSONObject6.put("scroll_view_signal", jSONObject3);
            jSONObject6.put("lock_screen_signal", jSONObject4);
            jSONObject6.put("provided_signals", jSONObject5);
            if (((Boolean) zzba.zzc().zzb(zzbbr.zzdl)).booleanValue()) {
                jSONObject6.put("view_signals", str);
            }
            jSONObject6.put("policy_validator_enabled", z10);
            Context context = this.zza;
            JSONObject jSONObject7 = new JSONObject();
            zzt.zzp();
            DisplayMetrics zzq2 = zzs.zzq((WindowManager) context.getSystemService("window"));
            try {
                jSONObject7.put("width", zzay.zzb().zzb(context, zzq2.widthPixels));
                jSONObject7.put("height", zzay.zzb().zzb(context, zzq2.heightPixels));
            } catch (JSONException unused) {
                jSONObject7 = null;
            }
            jSONObject6.put("screen", jSONObject7);
            if (((Boolean) zzba.zzc().zzb(zzbbr.zzif)).booleanValue()) {
                this.zzd.zzi("/clickRecorded", new zzdgw(this, (zzdgv) null));
            } else {
                this.zzd.zzi("/logScionEvent", new zzdgu(this, (zzdgt) null));
            }
            this.zzd.zzi("/nativeImpression", new zzdgy(this, (zzdgx) null));
            zzcaq.zza(this.zzd.zzd("google.afma.nativeAds.handleImpression", jSONObject6), "Error during performing handleImpression");
            if (this.zzs) {
                return true;
            }
            this.zzs = zzt.zzs().zzn(this.zza, this.zzk.zza, this.zzj.zzD.toString(), this.zzl.zzf);
            return true;
        } catch (JSONException e10) {
            zzcaa.zzh("Unable to create impression JSON.", e10);
            return false;
        }
    }

    public final boolean zzA() {
        if (zza() == 0) {
            return true;
        }
        if (!((Boolean) zzba.zzc().zzb(zzbbr.zzkm)).booleanValue()) {
            return true;
        }
        return this.zzl.zzi.zzj;
    }

    public final boolean zzB() {
        return zzF();
    }

    public final boolean zzC(Bundle bundle) {
        if (!zzE("impression_reporting")) {
            zzcaa.zzg("The ad slot cannot handle external impression events. You must be in the allow list to be able to report your impression events.");
            return false;
        }
        return zzG((JSONObject) null, (JSONObject) null, (JSONObject) null, (JSONObject) null, (String) null, zzay.zzb().zzj(bundle, (JSONObject) null), false);
    }

    public final int zza() {
        if (this.zzl.zzi == null) {
            return 0;
        }
        if (!((Boolean) zzba.zzc().zzb(zzbbr.zzkm)).booleanValue()) {
            return 0;
        }
        return this.zzl.zzi.zzi;
    }

    @Nullable
    public final JSONObject zze(@Nullable View view, @Nullable Map map, @Nullable Map map2, @Nullable ImageView.ScaleType scaleType) {
        JSONObject zzd2 = zzbx.zzd(this.zza, map, map2, view, scaleType);
        JSONObject zzg2 = zzbx.zzg(this.zza, view);
        JSONObject zzf2 = zzbx.zzf(view);
        JSONObject zze2 = zzbx.zze(this.zza, view);
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("asset_view_signal", zzd2);
            jSONObject.put("ad_view_signal", zzg2);
            jSONObject.put("scroll_view_signal", zzf2);
            jSONObject.put("lock_screen_signal", zze2);
            return jSONObject;
        } catch (JSONException e10) {
            zzcaa.zzh("Unable to create native ad view signals JSON.", e10);
            return null;
        }
    }

    @Nullable
    public final JSONObject zzf(@Nullable View view, @Nullable Map map, @Nullable Map map2, @Nullable ImageView.ScaleType scaleType) {
        JSONObject zze2 = zze(view, map, map2, scaleType);
        JSONObject jSONObject = new JSONObject();
        try {
            if (this.zzv && zzF()) {
                jSONObject.put("custom_click_gesture_eligible", true);
            }
            if (zze2 != null) {
                jSONObject.put("nas", zze2);
            }
        } catch (JSONException e10) {
            zzcaa.zzh("Unable to create native click meta data JSON.", e10);
        }
        return jSONObject;
    }

    public final void zzg() {
        try {
            zzcs zzcs = this.zzA;
            if (zzcs != null) {
                zzcs.zze();
            }
        } catch (RemoteException e10) {
            zzcaa.zzl("#007 Could not call remote method.", e10);
        }
    }

    public final void zzh() {
        if (this.zzc.optBoolean("custom_one_point_five_click_enabled", false)) {
            this.zzn.zzb();
        }
    }

    public final void zzi() {
        this.zzd.zzf();
    }

    public final void zzj(@Nullable zzcw zzcw) {
        try {
            if (!this.zzu) {
                if (zzcw == null) {
                    zzdic zzdic = this.zze;
                    if (zzdic.zzk() != null) {
                        this.zzu = true;
                        this.zzq.zzc(zzdic.zzk().zzf(), this.zzr);
                        zzg();
                        return;
                    }
                }
                this.zzu = true;
                this.zzq.zzc(zzcw.zzf(), this.zzr);
                zzg();
            }
        } catch (RemoteException e10) {
            zzcaa.zzl("#007 Could not call remote method.", e10);
        }
    }

    public final void zzk(View view, @Nullable View view2, @Nullable Map map, @Nullable Map map2, boolean z10, @Nullable ImageView.ScaleType scaleType) {
        View view3;
        View view4 = view2;
        Map map3 = map;
        JSONObject zzd2 = zzbx.zzd(this.zza, map, map2, view2, scaleType);
        JSONObject zzg2 = zzbx.zzg(this.zza, view2);
        JSONObject zzf2 = zzbx.zzf(view2);
        JSONObject zze2 = zzbx.zze(this.zza, view2);
        View view5 = view;
        String zzD = zzD(view, map);
        JSONObject zzc2 = zzbx.zzc(zzD, this.zza, this.zzx, this.zzw);
        if (true == ((Boolean) zzba.zzc().zzb(zzbbr.zzds)).booleanValue()) {
            view3 = view4;
        } else {
            view3 = view5;
        }
        zzn(view3, zzg2, zzd2, zzf2, zze2, zzD, zzc2, (JSONObject) null, z10, false);
    }

    public final void zzl(String str) {
        zzn((View) null, (JSONObject) null, (JSONObject) null, (JSONObject) null, (JSONObject) null, str, (JSONObject) null, (JSONObject) null, false, false);
    }

    public final void zzm(@Nullable Bundle bundle) {
        String str;
        if (bundle == null) {
            zzcaa.zze("Click data is null. No click is reported.");
        } else if (!zzE("click_reporting")) {
            zzcaa.zzg("The ad slot cannot handle external click events. You must be part of the allow list to be able to report your click events.");
        } else {
            Bundle bundle2 = bundle.getBundle("click_signal");
            if (bundle2 != null) {
                str = bundle2.getString("asset_id");
            } else {
                str = null;
            }
            zzn((View) null, (JSONObject) null, (JSONObject) null, (JSONObject) null, (JSONObject) null, str, (JSONObject) null, zzay.zzb().zzj(bundle, (JSONObject) null), false, false);
        }
    }

    /* access modifiers changed from: protected */
    @VisibleForTesting
    public final void zzn(@Nullable View view, @Nullable JSONObject jSONObject, @Nullable JSONObject jSONObject2, @Nullable JSONObject jSONObject3, @Nullable JSONObject jSONObject4, @Nullable String str, @Nullable JSONObject jSONObject5, @Nullable JSONObject jSONObject6, boolean z10, boolean z11) {
        boolean z12;
        boolean z13;
        boolean z14;
        String str2;
        Preconditions.checkMainThread("performClick must be called on the main UI thread.");
        try {
            JSONObject jSONObject7 = new JSONObject();
            jSONObject7.put("ad", this.zzc);
            jSONObject7.put("asset_view_signal", jSONObject2);
            jSONObject7.put("ad_view_signal", jSONObject);
            jSONObject7.put("click_signal", jSONObject5);
            jSONObject7.put("scroll_view_signal", jSONObject3);
            jSONObject7.put("lock_screen_signal", jSONObject4);
            boolean z15 = false;
            if (this.zzb.zzc(this.zze.zzA()) != null) {
                z12 = true;
            } else {
                z12 = false;
            }
            jSONObject7.put("has_custom_click_handler", z12);
            jSONObject7.put("provided_signals", jSONObject6);
            JSONObject jSONObject8 = new JSONObject();
            jSONObject8.put("asset_id", str);
            jSONObject8.put("template", this.zze.zzc());
            jSONObject8.put("view_aware_api_used", z10);
            zzbek zzbek = this.zzl.zzi;
            if (zzbek == null || !zzbek.zzg) {
                z13 = false;
            } else {
                z13 = true;
            }
            jSONObject8.put("custom_mute_requested", z13);
            if (this.zze.zzH().isEmpty() || this.zze.zzk() == null) {
                z14 = false;
            } else {
                z14 = true;
            }
            jSONObject8.put("custom_mute_enabled", z14);
            if (this.zzn.zza() != null && this.zzc.optBoolean("custom_one_point_five_click_enabled", false)) {
                jSONObject8.put("custom_one_point_five_click_eligible", true);
            }
            jSONObject8.put("timestamp", this.zzo.currentTimeMillis());
            if (this.zzv && zzF()) {
                jSONObject8.put("custom_click_gesture_eligible", true);
            }
            if (z11) {
                jSONObject8.put("is_custom_click_gesture", true);
            }
            if (this.zzb.zzc(this.zze.zzA()) != null) {
                z15 = true;
            }
            jSONObject8.put("has_custom_click_handler", z15);
            try {
                JSONObject optJSONObject = this.zzc.optJSONObject("tracking_urls_and_actions");
                if (optJSONObject == null) {
                    optJSONObject = new JSONObject();
                }
                str2 = this.zzf.zzc().zze(this.zza, optJSONObject.optString("click_string"), view);
            } catch (Exception e10) {
                zzcaa.zzh("Exception obtaining click signals", e10);
                str2 = null;
            }
            jSONObject8.put("click_signals", str2);
            if (((Boolean) zzba.zzc().zzb(zzbbr.zzeu)).booleanValue()) {
                jSONObject8.put("open_chrome_custom_tab", true);
            }
            if (((Boolean) zzba.zzc().zzb(zzbbr.zzij)).booleanValue() && PlatformVersion.isAtLeastR()) {
                jSONObject8.put("try_fallback_for_deep_link", true);
            }
            if (((Boolean) zzba.zzc().zzb(zzbbr.zzik)).booleanValue() && PlatformVersion.isAtLeastR()) {
                jSONObject8.put("in_app_link_handling_for_android_11_enabled", true);
            }
            jSONObject7.put("click", jSONObject8);
            JSONObject jSONObject9 = new JSONObject();
            long currentTimeMillis = this.zzo.currentTimeMillis();
            jSONObject9.put("time_from_last_touch_down", currentTimeMillis - this.zzy);
            jSONObject9.put("time_from_last_touch", currentTimeMillis - this.zzz);
            jSONObject7.put("touch_signal", jSONObject9);
            zzcaq.zza(this.zzd.zzd("google.afma.nativeAds.handleClick", jSONObject7), "Error during performing handleClick");
        } catch (JSONException e11) {
            zzcaa.zzh("Unable to create click JSON.", e11);
        }
    }

    public final void zzo(@Nullable View view, @Nullable View view2, @Nullable Map map, @Nullable Map map2, boolean z10, @Nullable ImageView.ScaleType scaleType, int i10) {
        JSONObject jSONObject;
        View view3 = view2;
        Map map3 = map;
        boolean z11 = false;
        if (this.zzc.optBoolean("allow_sdk_custom_click_gesture", false)) {
            if (((Boolean) zzba.zzc().zzb(zzbbr.zzkm)).booleanValue()) {
                z11 = true;
            }
        }
        if (!z11) {
            if (!this.zzv) {
                zzcaa.zze("Custom click reporting failed. enableCustomClickGesture is not set.");
                return;
            } else if (!zzF()) {
                zzcaa.zze("Custom click reporting failed. Ad unit id not in the allow list.");
                return;
            }
        }
        JSONObject zzd2 = zzbx.zzd(this.zza, map3, map2, view3, scaleType);
        JSONObject zzg2 = zzbx.zzg(this.zza, view3);
        JSONObject zzf2 = zzbx.zzf(view2);
        JSONObject zze2 = zzbx.zze(this.zza, view3);
        String zzD = zzD(view, map3);
        JSONObject zzc2 = zzbx.zzc(zzD, this.zza, this.zzx, this.zzw);
        if (z11) {
            try {
                JSONObject jSONObject2 = this.zzc;
                Point point = this.zzx;
                Point point2 = this.zzw;
                try {
                    jSONObject = new JSONObject();
                    try {
                        JSONObject jSONObject3 = new JSONObject();
                        JSONObject jSONObject4 = new JSONObject();
                        if (point != null) {
                            jSONObject3.put("x", point.x);
                            jSONObject3.put("y", point.y);
                        }
                        if (point2 != null) {
                            jSONObject4.put("x", point2.x);
                            jSONObject4.put("y", point2.y);
                        }
                        jSONObject.put("start_point", jSONObject3);
                        jSONObject.put("end_point", jSONObject4);
                        jSONObject.put("duration_ms", i10);
                    } catch (Exception e10) {
                        e = e10;
                        zzcaa.zzh("Error occurred while grabbing custom click gesture signals.", e);
                        jSONObject2.put("custom_click_gesture_signal", jSONObject);
                        zzn(view2, zzg2, zzd2, zzf2, zze2, zzD, zzc2, (JSONObject) null, z10, true);
                    }
                } catch (Exception e11) {
                    e = e11;
                    jSONObject = null;
                    zzcaa.zzh("Error occurred while grabbing custom click gesture signals.", e);
                    jSONObject2.put("custom_click_gesture_signal", jSONObject);
                    zzn(view2, zzg2, zzd2, zzf2, zze2, zzD, zzc2, (JSONObject) null, z10, true);
                }
                jSONObject2.put("custom_click_gesture_signal", jSONObject);
            } catch (JSONException e12) {
                zzcaa.zzh("Error occurred while adding CustomClickGestureSignals to adJson.", e12);
                zzt.zzo().zzu(e12, "FirstPartyNativeAdCore.performCustomClickGesture");
            }
        }
        zzn(view2, zzg2, zzd2, zzf2, zze2, zzD, zzc2, (JSONObject) null, z10, true);
    }

    public final void zzp() {
        Preconditions.checkMainThread("recordDownloadedImpression must be called on the main UI thread.");
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("ad", this.zzc);
            zzcaq.zza(this.zzd.zzd("google.afma.nativeAds.handleDownloadedImpression", jSONObject), "Error during performing handleDownloadedImpression");
        } catch (JSONException e10) {
            zzcaa.zzh("", e10);
        }
    }

    public final void zzq(@Nullable View view, @Nullable Map map, @Nullable Map map2, @Nullable ImageView.ScaleType scaleType) {
        String str;
        JSONObject zzd2 = zzbx.zzd(this.zza, map, map2, view, scaleType);
        JSONObject zzg2 = zzbx.zzg(this.zza, view);
        JSONObject zzf2 = zzbx.zzf(view);
        JSONObject zze2 = zzbx.zze(this.zza, view);
        if (((Boolean) zzba.zzc().zzb(zzbbr.zzdl)).booleanValue()) {
            try {
                str = this.zzf.zzc().zzh(this.zza, view, (Activity) null);
            } catch (Exception unused) {
                zzcaa.zzg("Exception getting data.");
            }
            zzG(zzg2, zzd2, zzf2, zze2, str, (JSONObject) null, zzbx.zzh(this.zza, this.zzj));
        }
        str = null;
        zzG(zzg2, zzd2, zzf2, zze2, str, (JSONObject) null, zzbx.zzh(this.zza, this.zzj));
    }

    public final void zzr() {
        zzG((JSONObject) null, (JSONObject) null, (JSONObject) null, (JSONObject) null, (String) null, (JSONObject) null, false);
    }

    public final void zzs(@Nullable View view, MotionEvent motionEvent, @Nullable View view2) {
        this.zzw = zzbx.zza(motionEvent, view2);
        long currentTimeMillis = this.zzo.currentTimeMillis();
        this.zzz = currentTimeMillis;
        if (motionEvent.getAction() == 0) {
            this.zzy = currentTimeMillis;
            this.zzx = this.zzw;
        }
        MotionEvent obtain = MotionEvent.obtain(motionEvent);
        Point point = this.zzw;
        obtain.setLocation((float) point.x, (float) point.y);
        this.zzf.zzd(obtain);
        obtain.recycle();
    }

    public final void zzt(@Nullable Bundle bundle) {
        if (bundle == null) {
            zzcaa.zze("Touch event data is null. No touch event is reported.");
        } else if (!zzE("touch_reporting")) {
            zzcaa.zzg("The ad slot cannot handle external touch events. You must be in the allow list to be able to report your touch events.");
        } else {
            int i10 = bundle.getInt("duration_ms");
            this.zzf.zzc().zzl((int) bundle.getFloat("x"), (int) bundle.getFloat("y"), i10);
        }
    }

    public final void zzu(View view) {
        if (!this.zzc.optBoolean("custom_one_point_five_click_enabled", false)) {
            zzcaa.zzj("setClickConfirmingView: Your account need to be in the allow list to use this feature.\nContact your account manager for more information.");
            return;
        }
        zzdjg zzdjg = this.zzn;
        if (view != null) {
            view.setOnClickListener(zzdjg);
            view.setClickable(true);
            zzdjg.zzc = new WeakReference(view);
        }
    }

    public final void zzv() {
        this.zzv = true;
    }

    public final void zzw(zzcs zzcs) {
        this.zzA = zzcs;
    }

    public final void zzx(zzbgq zzbgq) {
        if (!this.zzc.optBoolean("custom_one_point_five_click_enabled", false)) {
            zzcaa.zzj("setUnconfirmedClickListener: Your account need to be in the allow list to use this feature.\nContact your account manager for more information.");
        } else {
            this.zzn.zzc(zzbgq);
        }
    }

    public final void zzy(View view, @Nullable Map map, @Nullable Map map2, View.OnTouchListener onTouchListener, View.OnClickListener onClickListener) {
        this.zzw = new Point();
        this.zzx = new Point();
        if (!this.zzt) {
            this.zzp.zza(view);
            this.zzt = true;
        }
        view.setOnTouchListener(onTouchListener);
        view.setClickable(true);
        view.setOnClickListener(onClickListener);
        this.zzm.zzi(this);
        boolean zzi2 = zzbx.zzi(this.zzk.zzc);
        if (map != null) {
            for (Map.Entry value : map.entrySet()) {
                View view2 = (View) ((WeakReference) value.getValue()).get();
                if (view2 != null) {
                    if (zzi2) {
                        view2.setOnTouchListener(onTouchListener);
                    }
                    view2.setClickable(true);
                    view2.setOnClickListener(onClickListener);
                }
            }
        }
        if (map2 != null) {
            for (Map.Entry value2 : map2.entrySet()) {
                View view3 = (View) ((WeakReference) value2.getValue()).get();
                if (view3 != null) {
                    if (zzi2) {
                        view3.setOnTouchListener(onTouchListener);
                    }
                    view3.setClickable(false);
                }
            }
        }
    }

    public final void zzz(@Nullable View view, @Nullable Map map) {
        this.zzw = new Point();
        this.zzx = new Point();
        if (view != null) {
            this.zzp.zzb(view);
        }
        this.zzt = false;
    }
}
