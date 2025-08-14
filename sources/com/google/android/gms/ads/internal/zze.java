package com.google.android.gms.ads.internal;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.google.android.gms.ads.internal.client.zzba;
import com.google.android.gms.common.wrappers.Wrappers;
import com.google.android.gms.internal.ads.zzbbj;
import com.google.android.gms.internal.ads.zzbbr;
import com.google.android.gms.internal.ads.zzbmy;
import com.google.android.gms.internal.ads.zzbnc;
import com.google.android.gms.internal.ads.zzbnf;
import com.google.android.gms.internal.ads.zzbni;
import com.google.android.gms.internal.ads.zzbzd;
import com.google.android.gms.internal.ads.zzcaa;
import com.google.android.gms.internal.ads.zzcag;
import com.google.android.gms.internal.ads.zzcan;
import com.google.android.gms.internal.ads.zzcaq;
import com.google.android.gms.internal.ads.zzfhf;
import com.google.android.gms.internal.ads.zzfhg;
import com.google.android.gms.internal.ads.zzfhu;
import com.google.android.gms.internal.ads.zzfye;
import com.google.android.gms.internal.ads.zzfyo;
import com.google.common.util.concurrent.ListenableFuture;
import com.urbanairship.json.matchers.VersionMatcher;
import org.json.JSONObject;

public final class zze {
    private Context zza;
    private long zzb = 0;

    public final void zza(Context context, zzcag zzcag, String str, @Nullable Runnable runnable, zzfhu zzfhu) {
        zzb(context, zzcag, true, (zzbzd) null, str, (String) null, runnable, zzfhu);
    }

    /* access modifiers changed from: package-private */
    @VisibleForTesting
    public final void zzb(Context context, zzcag zzcag, boolean z10, @Nullable zzbzd zzbzd, String str, @Nullable String str2, @Nullable Runnable runnable, zzfhu zzfhu) {
        PackageInfo packageInfo;
        if (zzt.zzB().elapsedRealtime() - this.zzb < 5000) {
            zzcaa.zzj("Not retrying to fetch app settings");
            return;
        }
        this.zzb = zzt.zzB().elapsedRealtime();
        if (zzbzd != null && !TextUtils.isEmpty(zzbzd.zzc())) {
            if (zzt.zzB().currentTimeMillis() - zzbzd.zza() <= ((Long) zzba.zzc().zzb(zzbbr.zzdT)).longValue() && zzbzd.zzi()) {
                return;
            }
        }
        if (context == null) {
            zzcaa.zzj("Context not provided to fetch application settings");
        } else if (!TextUtils.isEmpty(str) || !TextUtils.isEmpty(str2)) {
            Context applicationContext = context.getApplicationContext();
            if (applicationContext == null) {
                applicationContext = context;
            }
            this.zza = applicationContext;
            zzfhg zza2 = zzfhf.zza(context, 4);
            zza2.zzh();
            zzbni zza3 = zzt.zzf().zza(this.zza, zzcag, zzfhu);
            zzbnc zzbnc = zzbnf.zza;
            zzbmy zza4 = zza3.zza("google.afma.config.fetchAppSettings", zzbnc, zzbnc);
            try {
                JSONObject jSONObject = new JSONObject();
                if (!TextUtils.isEmpty(str)) {
                    jSONObject.put("app_id", str);
                } else if (!TextUtils.isEmpty(str2)) {
                    jSONObject.put("ad_unit_id", str2);
                }
                jSONObject.put("is_init", z10);
                jSONObject.put("pn", context.getPackageName());
                zzbbj zzbbj = zzbbr.zza;
                jSONObject.put("experiment_ids", TextUtils.join(",", zzba.zza().zza()));
                jSONObject.put("js", zzcag.zza);
                try {
                    ApplicationInfo applicationInfo = this.zza.getApplicationInfo();
                    if (!(applicationInfo == null || (packageInfo = Wrappers.packageManager(context).getPackageInfo(applicationInfo.packageName, 0)) == null)) {
                        jSONObject.put(VersionMatcher.ALTERNATE_VERSION_KEY, packageInfo.versionCode);
                    }
                } catch (PackageManager.NameNotFoundException unused) {
                    com.google.android.gms.ads.internal.util.zze.zza("Error fetching PackageInfo.");
                }
                ListenableFuture zzb2 = zza4.zzb(jSONObject);
                zzd zzd = new zzd(zzfhu, zza2);
                zzfyo zzfyo = zzcan.zzf;
                ListenableFuture zzn = zzfye.zzn(zzb2, zzd, zzfyo);
                if (runnable != null) {
                    zzb2.addListener(runnable, zzfyo);
                }
                zzcaq.zza(zzn, "ConfigLoader.maybeFetchNewAppSettings");
            } catch (Exception e10) {
                zzcaa.zzh("Error requesting application settings", e10);
                zza2.zzg(e10);
                zza2.zzf(false);
                zzfhu.zzb(zza2.zzl());
            }
        } else {
            zzcaa.zzj("App settings could not be fetched. Required parameters missing");
        }
    }

    public final void zzc(Context context, zzcag zzcag, String str, zzbzd zzbzd, zzfhu zzfhu) {
        zzb(context, zzcag, false, zzbzd, zzbzd != null ? zzbzd.zzb() : null, str, (Runnable) null, zzfhu);
    }
}
