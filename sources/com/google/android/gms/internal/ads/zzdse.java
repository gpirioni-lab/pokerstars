package com.google.android.gms.internal.ads;

import android.content.Context;
import com.google.android.gms.ads.admanager.AppEventListener;
import com.google.android.gms.ads.internal.client.zza;
import com.google.android.gms.ads.internal.client.zze;
import com.google.android.gms.ads.internal.zzt;
import java.util.Collections;
import java.util.List;

public final class zzdse implements AppEventListener, zzczd, zza, zzcwi, zzcxc, zzcxd, zzcxw, zzcwl, zzfgf {
    private final List zza;
    private final zzdrs zzb;
    private long zzc;

    public zzdse(zzdrs zzdrs, zzchd zzchd) {
        this.zzb = zzdrs;
        this.zza = Collections.singletonList(zzchd);
    }

    private final void zzg(Class cls, String str, Object... objArr) {
        this.zzb.zza(this.zza, "Event-".concat(cls.getSimpleName()), str, objArr);
    }

    public final void onAdClicked() {
        zzg(zza.class, "onAdClicked", new Object[0]);
    }

    public final void onAppEvent(String str, String str2) {
        zzg(AppEventListener.class, "onAppEvent", str, str2);
    }

    public final void zza() {
        zzg(zzcwi.class, "onAdClosed", new Object[0]);
    }

    public final void zzb() {
        zzg(zzcwi.class, "onAdLeftApplication", new Object[0]);
    }

    public final void zzbF(zze zze) {
        zzg(zzcwl.class, "onAdFailedToLoad", Integer.valueOf(zze.zza), zze.zzb, zze.zzc);
    }

    public final void zzbG(zzffy zzffy, String str) {
        zzg(zzffx.class, "onTaskCreated", str);
    }

    public final void zzbH(zzffy zzffy, String str, Throwable th2) {
        zzg(zzffx.class, "onTaskFailed", str, th2.getClass().getSimpleName());
    }

    public final void zzbI(zzffy zzffy, String str) {
        zzg(zzffx.class, "onTaskStarted", str);
    }

    public final void zzbn(Context context) {
        zzg(zzcxd.class, "onDestroy", context);
    }

    public final void zzbp(Context context) {
        zzg(zzcxd.class, "onPause", context);
    }

    public final void zzbq(Context context) {
        zzg(zzcxd.class, "onResume", context);
    }

    public final void zzbr(zzbun zzbun) {
        this.zzc = zzt.zzB().elapsedRealtime();
        zzg(zzczd.class, "onAdRequest", new Object[0]);
    }

    public final void zzbs(zzfbr zzfbr) {
    }

    public final void zzbw(zzbvd zzbvd, String str, String str2) {
        zzg(zzcwi.class, "onRewarded", zzbvd, str, str2);
    }

    public final void zzc() {
        zzg(zzcwi.class, "onAdOpened", new Object[0]);
    }

    public final void zzd(zzffy zzffy, String str) {
        zzg(zzffx.class, "onTaskSucceeded", str);
    }

    public final void zze() {
        zzg(zzcwi.class, "onRewardedVideoCompleted", new Object[0]);
    }

    public final void zzf() {
        zzg(zzcwi.class, "onRewardedVideoStarted", new Object[0]);
    }

    public final void zzq() {
        zzg(zzcxc.class, "onAdImpression", new Object[0]);
    }

    public final void zzr() {
        long elapsedRealtime = zzt.zzB().elapsedRealtime() - this.zzc;
        com.google.android.gms.ads.internal.util.zze.zza("Ad Request Latency : " + elapsedRealtime);
        zzg(zzcxw.class, "onAdLoaded", new Object[0]);
    }
}
