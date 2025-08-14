package com.google.android.gms.analytics;

import android.net.Uri;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.google.android.exoplayer2.ExoPlayer;
import com.google.android.exoplayer2.metadata.icy.IcyHeaders;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.internal.gtm.zzbu;
import com.google.android.gms.internal.gtm.zzbx;
import com.google.android.gms.internal.gtm.zzfb;
import com.google.android.gms.internal.gtm.zzft;
import com.google.android.gms.internal.gtm.zzfu;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.pokerstars.mpsrv.mpsrvConstants;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Random;

@VisibleForTesting
public class Tracker extends zzbu {
    private boolean zza;
    private final Map zzb;
    private final Map zzc = new HashMap();
    /* access modifiers changed from: private */
    public final zzfb zzd;
    /* access modifiers changed from: private */
    public final zzv zze;
    @Nullable
    private ExceptionReporter zzf;
    /* access modifiers changed from: private */
    @Nullable
    public zzft zzg;

    Tracker(zzbx zzbx, @Nullable String str, @Nullable zzfb zzfb) {
        super(zzbx);
        HashMap hashMap = new HashMap();
        this.zzb = hashMap;
        if (str != null) {
            hashMap.put("&tid", str);
        }
        hashMap.put("useSecure", IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE);
        hashMap.put("&a", Integer.toString(new Random().nextInt(Integer.MAX_VALUE) + 1));
        this.zzd = new zzfb(60, ExoPlayer.DEFAULT_DETACH_SURFACE_TIMEOUT_MS, "tracking", zzC());
        this.zze = new zzv(this, zzbx);
    }

    private static void zzY(@Nullable Map map, Map map2) {
        Preconditions.checkNotNull(map2);
        if (map != null) {
            for (Map.Entry entry : map.entrySet()) {
                String zzn = zzn(entry);
                if (zzn != null) {
                    map2.put(zzn, (String) entry.getValue());
                }
            }
        }
    }

    @Nullable
    private static String zzn(Map.Entry entry) {
        String str = (String) entry.getKey();
        if (!str.startsWith("&") || str.length() < 2) {
            return null;
        }
        return ((String) entry.getKey()).substring(1);
    }

    public void enableAdvertisingIdCollection(boolean z10) {
        this.zza = z10;
    }

    public void enableAutoActivityTracking(boolean z10) {
        this.zze.zzc(z10);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:13:0x0033, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void enableExceptionReporting(boolean r3) {
        /*
            r2 = this;
            monitor-enter(r2)
            com.google.android.gms.analytics.ExceptionReporter r0 = r2.zzf     // Catch:{ all -> 0x0034 }
            if (r0 != 0) goto L_0x0007
            r1 = 0
            goto L_0x0008
        L_0x0007:
            r1 = 1
        L_0x0008:
            if (r1 != r3) goto L_0x000c
            monitor-exit(r2)     // Catch:{ all -> 0x0034 }
            return
        L_0x000c:
            if (r3 == 0) goto L_0x0026
            android.content.Context r3 = r2.zzo()     // Catch:{ all -> 0x0034 }
            java.lang.Thread$UncaughtExceptionHandler r0 = java.lang.Thread.getDefaultUncaughtExceptionHandler()     // Catch:{ all -> 0x0034 }
            com.google.android.gms.analytics.ExceptionReporter r1 = new com.google.android.gms.analytics.ExceptionReporter     // Catch:{ all -> 0x0034 }
            r1.<init>(r2, r0, r3)     // Catch:{ all -> 0x0034 }
            r2.zzf = r1     // Catch:{ all -> 0x0034 }
            java.lang.Thread.setDefaultUncaughtExceptionHandler(r1)     // Catch:{ all -> 0x0034 }
            java.lang.String r3 = "Uncaught exceptions will be reported to Google Analytics"
            r2.zzN(r3)     // Catch:{ all -> 0x0034 }
            goto L_0x0032
        L_0x0026:
            java.lang.Thread$UncaughtExceptionHandler r3 = r0.zza()     // Catch:{ all -> 0x0034 }
            java.lang.Thread.setDefaultUncaughtExceptionHandler(r3)     // Catch:{ all -> 0x0034 }
            java.lang.String r3 = "Uncaught exceptions will not be reported to Google Analytics"
            r2.zzN(r3)     // Catch:{ all -> 0x0034 }
        L_0x0032:
            monitor-exit(r2)     // Catch:{ all -> 0x0034 }
            return
        L_0x0034:
            r3 = move-exception
            monitor-exit(r2)     // Catch:{ all -> 0x0034 }
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.analytics.Tracker.enableExceptionReporting(boolean):void");
    }

    @Nullable
    public String get(@Nullable String str) {
        zzV();
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (this.zzb.containsKey(str)) {
            return (String) this.zzb.get(str);
        }
        if (str.equals("&ul")) {
            return zzfu.zzd(Locale.getDefault());
        }
        if (str.equals("&cid")) {
            return zzv().zzb();
        }
        if (str.equals("&sr")) {
            return zzx().zzb();
        }
        if (str.equals("&aid")) {
            return zzu().zza().zzd();
        }
        if (str.equals("&an")) {
            return zzu().zza().zzf();
        }
        if (str.equals("&av")) {
            return zzu().zza().zzg();
        }
        if (str.equals("&aiid")) {
            return zzu().zza().zze();
        }
        return null;
    }

    public void send(@NonNull Map<String, String> map) {
        boolean z10;
        long currentTimeMillis = zzC().currentTimeMillis();
        if (zzp().getAppOptOut()) {
            zzE("AppOptOut is set to true. Not sending Google Analytics hit");
            return;
        }
        boolean isDryRunEnabled = zzp().isDryRunEnabled();
        HashMap hashMap = new HashMap();
        zzY(this.zzb, hashMap);
        zzY(map, hashMap);
        String str = (String) this.zzb.get("useSecure");
        int i10 = 1;
        if (str == null || str.equalsIgnoreCase(mpsrvConstants.PYRC2LTrue) || str.equalsIgnoreCase(mpsrvConstants.PYRBEButtonNameYes) || str.equalsIgnoreCase(IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE) || (!str.equalsIgnoreCase(mpsrvConstants.PYRC2LFalse) && !str.equalsIgnoreCase(mpsrvConstants.PYRBEButtonNameNo) && !str.equalsIgnoreCase(SessionDescription.SUPPORTED_SDP_VERSION))) {
            z10 = true;
        } else {
            z10 = false;
        }
        Map map2 = this.zzc;
        Preconditions.checkNotNull(hashMap);
        for (Map.Entry entry : map2.entrySet()) {
            String zzn = zzn(entry);
            if (zzn != null && !hashMap.containsKey(zzn)) {
                hashMap.put(zzn, (String) entry.getValue());
            }
        }
        this.zzc.clear();
        String str2 = (String) hashMap.get("t");
        if (TextUtils.isEmpty(str2)) {
            zzz().zzc(hashMap, "Missing hit type parameter");
            return;
        }
        String str3 = (String) hashMap.get("tid");
        if (!TextUtils.isEmpty(str3)) {
            boolean z11 = this.zza;
            synchronized (this) {
                if ("screenview".equalsIgnoreCase(str2) || "pageview".equalsIgnoreCase(str2) || "appview".equalsIgnoreCase(str2) || TextUtils.isEmpty(str2)) {
                    String str4 = (String) this.zzb.get("&a");
                    Preconditions.checkNotNull(str4);
                    int parseInt = Integer.parseInt(str4) + 1;
                    if (parseInt < Integer.MAX_VALUE) {
                        i10 = parseInt;
                    }
                    this.zzb.put("&a", Integer.toString(i10));
                }
            }
            zzq().zzi(new zzu(this, hashMap, z11, str2, currentTimeMillis, isDryRunEnabled, z10, str3));
            return;
        }
        zzz().zzc(hashMap, "Missing tracking id parameter");
    }

    public void set(@NonNull String str, @Nullable String str2) {
        Preconditions.checkNotNull(str, "Key should be non-null");
        if (!TextUtils.isEmpty(str)) {
            this.zzb.put(str, str2);
        }
    }

    public void setAnonymizeIp(boolean z10) {
        set("&aip", zzfu.zzc(z10));
    }

    public void setAppId(@NonNull String str) {
        set("&aid", str);
    }

    public void setAppInstallerId(@NonNull String str) {
        set("&aiid", str);
    }

    public void setAppName(@NonNull String str) {
        set("&an", str);
    }

    public void setAppVersion(@NonNull String str) {
        set("&av", str);
    }

    public void setCampaignParamsOnNextHit(@Nullable Uri uri) {
        if (uri != null && !uri.isOpaque()) {
            String queryParameter = uri.getQueryParameter("referrer");
            if (!TextUtils.isEmpty(queryParameter)) {
                Uri parse = Uri.parse("http://hostname/?".concat(String.valueOf(queryParameter)));
                String queryParameter2 = parse.getQueryParameter("utm_id");
                if (queryParameter2 != null) {
                    this.zzc.put("&ci", queryParameter2);
                }
                String queryParameter3 = parse.getQueryParameter("anid");
                if (queryParameter3 != null) {
                    this.zzc.put("&anid", queryParameter3);
                }
                String queryParameter4 = parse.getQueryParameter("utm_campaign");
                if (queryParameter4 != null) {
                    this.zzc.put("&cn", queryParameter4);
                }
                String queryParameter5 = parse.getQueryParameter("utm_content");
                if (queryParameter5 != null) {
                    this.zzc.put("&cc", queryParameter5);
                }
                String queryParameter6 = parse.getQueryParameter("utm_medium");
                if (queryParameter6 != null) {
                    this.zzc.put("&cm", queryParameter6);
                }
                String queryParameter7 = parse.getQueryParameter("utm_source");
                if (queryParameter7 != null) {
                    this.zzc.put("&cs", queryParameter7);
                }
                String queryParameter8 = parse.getQueryParameter("utm_term");
                if (queryParameter8 != null) {
                    this.zzc.put("&ck", queryParameter8);
                }
                String queryParameter9 = parse.getQueryParameter("dclid");
                if (queryParameter9 != null) {
                    this.zzc.put("&dclid", queryParameter9);
                }
                String queryParameter10 = parse.getQueryParameter("gclid");
                if (queryParameter10 != null) {
                    this.zzc.put("&gclid", queryParameter10);
                }
                String queryParameter11 = parse.getQueryParameter(FirebaseAnalytics.Param.ACLID);
                if (queryParameter11 != null) {
                    this.zzc.put("&aclid", queryParameter11);
                }
            }
        }
    }

    public void setClientId(@NonNull String str) {
        set("&cid", str);
    }

    public void setEncoding(@NonNull String str) {
        set("&de", str);
    }

    public void setHostname(@NonNull String str) {
        set("&dh", str);
    }

    public void setLanguage(@NonNull String str) {
        set("&ul", str);
    }

    public void setLocation(@NonNull String str) {
        set("&dl", str);
    }

    public void setPage(@NonNull String str) {
        set("&dp", str);
    }

    public void setReferrer(@NonNull String str) {
        set("&dr", str);
    }

    public void setSampleRate(double d10) {
        set("&sf", Double.toString(d10));
    }

    public void setScreenColors(@NonNull String str) {
        set("&sd", str);
    }

    public void setScreenName(@Nullable String str) {
        set("&cd", str);
    }

    public void setScreenResolution(int i10, int i11) {
        if (i10 >= 0 || i11 >= 0) {
            set("&sr", i10 + "x" + i11);
            return;
        }
        zzQ("Invalid width or height. The values should be non-negative.");
    }

    public void setSessionTimeout(long j10) {
        this.zze.zze(j10 * 1000);
    }

    public void setTitle(@NonNull String str) {
        set("&dt", str);
    }

    public void setUseSecure(boolean z10) {
        set("useSecure", zzfu.zzc(z10));
    }

    public void setViewportSize(@NonNull String str) {
        set("&vp", str);
    }

    /* access modifiers changed from: protected */
    public final void zzd() {
        this.zze.zzW();
        String zza2 = zzB().zza();
        if (zza2 != null) {
            set("&an", zza2);
        }
        String zzb2 = zzB().zzb();
        if (zzb2 != null) {
            set("&av", zzb2);
        }
    }

    /* access modifiers changed from: package-private */
    public final void zzm(zzft zzft) {
        boolean z10;
        boolean z11;
        zzN("Loading Tracker config values");
        this.zzg = zzft;
        String str = zzft.zza;
        if (str != null) {
            set("&tid", str);
            zzO("trackingId loaded", str);
        }
        double d10 = zzft.zzb;
        if (d10 >= 0.0d) {
            String d11 = Double.toString(d10);
            set("&sf", d11);
            zzO("Sample frequency loaded", d11);
        }
        int i10 = zzft.zzc;
        if (i10 >= 0) {
            setSessionTimeout((long) i10);
            zzO("Session timeout loaded", Integer.valueOf(i10));
        }
        int i11 = zzft.zzd;
        boolean z12 = false;
        if (i11 != -1) {
            if (1 != i11) {
                z11 = false;
            } else {
                z11 = true;
            }
            enableAutoActivityTracking(z11);
            zzO("Auto activity tracking loaded", Boolean.valueOf(z11));
        }
        int i12 = zzft.zze;
        if (i12 != -1) {
            if (i12 != 0) {
                set("&aip", IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE);
            }
            if (1 != i12) {
                z10 = false;
            } else {
                z10 = true;
            }
            zzO("Anonymize ip loaded", Boolean.valueOf(z10));
        }
        if (zzft.zzf == 1) {
            z12 = true;
        }
        enableExceptionReporting(z12);
    }
}
