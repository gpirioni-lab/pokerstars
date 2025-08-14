package com.google.android.gms.internal.ads;

import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import androidx.annotation.VisibleForTesting;
import com.appsflyer.AppsFlyerProperties;
import com.google.android.exoplayer2.metadata.icy.IcyHeaders;
import com.google.android.gms.ads.internal.client.zzba;
import com.google.android.gms.common.GoogleApiAvailabilityLight;
import com.google.android.gms.common.wrappers.Wrappers;
import com.pokerstars.mpbba.impl.styler.StyleConstants;
import com.sumsub.sentry.Device;
import com.sumsub.sentry.q;
import com.urbanairship.util.PlatformUtils;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.WeakHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public final class zzbtf implements zzbth {
    @VisibleForTesting
    static zzbth zza;
    @VisibleForTesting
    static zzbth zzb;
    private static final Object zzc = new Object();
    private final Object zzd = new Object();
    private final Context zze;
    private final WeakHashMap zzf = new WeakHashMap();
    private final ExecutorService zzg;
    private final zzcag zzh;

    protected zzbtf(Context context, zzcag zzcag) {
        zzfod.zza();
        this.zzg = Executors.unconfigurableExecutorService(Executors.newCachedThreadPool());
        this.zze = context.getApplicationContext() != null ? context.getApplicationContext() : context;
        this.zzh = zzcag;
    }

    public static zzbth zza(Context context) {
        synchronized (zzc) {
            if (zza == null) {
                if (((Boolean) zzbds.zze.zze()).booleanValue()) {
                    if (!((Boolean) zzba.zzc().zzb(zzbbr.zzhv)).booleanValue()) {
                        zza = new zzbtf(context, zzcag.zza());
                    }
                }
                zza = new zzbtg();
            }
        }
        return zza;
    }

    public static zzbth zzb(Context context, zzcag zzcag) {
        synchronized (zzc) {
            if (zzb == null) {
                if (((Boolean) zzbds.zze.zze()).booleanValue()) {
                    if (!((Boolean) zzba.zzc().zzb(zzbbr.zzhv)).booleanValue()) {
                        zzbtf zzbtf = new zzbtf(context, zzcag);
                        Thread thread = Looper.getMainLooper().getThread();
                        if (thread != null) {
                            synchronized (zzbtf.zzd) {
                                zzbtf.zzf.put(thread, Boolean.TRUE);
                            }
                            thread.setUncaughtExceptionHandler(new zzbte(zzbtf, thread.getUncaughtExceptionHandler()));
                        }
                        Thread.setDefaultUncaughtExceptionHandler(new zzbtd(zzbtf, Thread.getDefaultUncaughtExceptionHandler()));
                        zzb = zzbtf;
                    }
                }
                zzb = new zzbtg();
            }
        }
        return zzb;
    }

    public static String zzc(Throwable th2) {
        StringWriter stringWriter = new StringWriter();
        th2.printStackTrace(new PrintWriter(stringWriter));
        return stringWriter.toString();
    }

    public static String zzd(Throwable th2) {
        return zzfrx.zzc(zzbzt.zzf(zzc(th2)));
    }

    /* access modifiers changed from: protected */
    public final void zze(Thread thread, Throwable th2) {
        if (th2 != null) {
            boolean z10 = false;
            boolean z11 = false;
            for (Throwable th3 = th2; th3 != null; th3 = th3.getCause()) {
                for (StackTraceElement stackTraceElement : th3.getStackTrace()) {
                    z10 |= zzbzt.zzo(stackTraceElement.getClassName());
                    z11 |= zzbtf.class.getName().equals(stackTraceElement.getClassName());
                }
            }
            if (z10 && !z11) {
                zzg(th2, "", 1.0f);
            }
        }
    }

    public final void zzf(Throwable th2, String str) {
        zzg(th2, str, 1.0f);
    }

    public final void zzg(Throwable th2, String str, float f10) {
        Throwable th3;
        String str2;
        int i10;
        String str3;
        String str4;
        Throwable th4;
        float f11 = f10;
        Handler handler = zzbzt.zza;
        boolean z10 = false;
        if (((Boolean) zzbds.zzf.zze()).booleanValue()) {
            th3 = th2;
        } else {
            LinkedList linkedList = new LinkedList();
            for (Throwable th5 = th2; th5 != null; th5 = th5.getCause()) {
                linkedList.push(th5);
            }
            th3 = null;
            while (!linkedList.isEmpty()) {
                Throwable th6 = (Throwable) linkedList.pop();
                StackTraceElement[] stackTrace = th6.getStackTrace();
                ArrayList arrayList = new ArrayList();
                arrayList.add(new StackTraceElement(th6.getClass().getName(), "<filtered>", "<filtered>", 1));
                boolean z11 = false;
                for (StackTraceElement stackTraceElement : stackTrace) {
                    if (zzbzt.zzo(stackTraceElement.getClassName())) {
                        arrayList.add(stackTraceElement);
                        z11 = true;
                    } else {
                        String className = stackTraceElement.getClassName();
                        if (!TextUtils.isEmpty(className) && (className.startsWith("android.") || className.startsWith("java."))) {
                            arrayList.add(stackTraceElement);
                        } else {
                            arrayList.add(new StackTraceElement("<filtered>", "<filtered>", "<filtered>", 1));
                        }
                    }
                }
                if (z11) {
                    if (th3 == null) {
                        th4 = new Throwable(th6.getMessage());
                    } else {
                        th4 = new Throwable(th6.getMessage(), th3);
                    }
                    th3 = th4;
                    th3.setStackTrace((StackTraceElement[]) arrayList.toArray(new StackTraceElement[0]));
                }
            }
        }
        if (th3 != null) {
            String name = th2.getClass().getName();
            String zzc2 = zzc(th2);
            if (((Boolean) zzba.zzc().zzb(zzbbr.zziu)).booleanValue()) {
                str2 = zzd(th2);
            } else {
                str2 = "";
            }
            double d10 = (double) f11;
            int i11 = (f11 > 0.0f ? 1 : (f11 == 0.0f ? 0 : -1));
            double random = Math.random();
            if (i11 > 0) {
                i10 = (int) (1.0f / f11);
            } else {
                i10 = 1;
            }
            if (random < d10) {
                ArrayList<String> arrayList2 = new ArrayList<>();
                try {
                    z10 = Wrappers.packageManager(this.zze).isCallerInstantApp();
                } catch (Throwable th7) {
                    zzcaa.zzh("Error fetching instant app info", th7);
                }
                try {
                    str3 = this.zze.getPackageName();
                } catch (Throwable unused) {
                    zzcaa.zzj("Cannot obtain package name, proceeding.");
                    str3 = PlatformUtils.UNKNOWN;
                }
                Uri.Builder appendQueryParameter = new Uri.Builder().scheme("https").path("//pagead2.googlesyndication.com/pagead/gen_204").appendQueryParameter("is_aia", Boolean.toString(z10)).appendQueryParameter(TtmlNode.ATTR_ID, "gmob-apps-report-exception").appendQueryParameter(q.f32953g, Build.VERSION.RELEASE).appendQueryParameter("api", String.valueOf(Build.VERSION.SDK_INT));
                String str5 = Build.MANUFACTURER;
                String str6 = Build.MODEL;
                if (!str6.startsWith(str5)) {
                    str6 = str5 + StyleConstants.SpecialSymbols.STRING_ARRAY_DELIM_REGEX + str6;
                }
                Uri.Builder appendQueryParameter2 = appendQueryParameter.appendQueryParameter(Device.F, str6).appendQueryParameter("js", this.zzh.zza).appendQueryParameter(AppsFlyerProperties.APP_ID, str3).appendQueryParameter("exceptiontype", name).appendQueryParameter("stacktrace", zzc2).appendQueryParameter("eids", TextUtils.join(",", zzba.zza().zza())).appendQueryParameter("exceptionkey", str).appendQueryParameter("cl", "559203513").appendQueryParameter("rc", "dev").appendQueryParameter("sampling_rate", Integer.toString(i10)).appendQueryParameter("pb_tm", String.valueOf(zzbds.zzc.zze())).appendQueryParameter("gmscv", String.valueOf(GoogleApiAvailabilityLight.getInstance().getApkVersion(this.zze)));
                if (true != this.zzh.zze) {
                    str4 = SessionDescription.SUPPORTED_SDP_VERSION;
                } else {
                    str4 = IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE;
                }
                Uri.Builder appendQueryParameter3 = appendQueryParameter2.appendQueryParameter("lite", str4);
                if (!TextUtils.isEmpty(str2)) {
                    appendQueryParameter3.appendQueryParameter("hash", str2);
                }
                arrayList2.add(appendQueryParameter3.toString());
                for (String zzbtc : arrayList2) {
                    this.zzg.execute(new zzbtc(new zzcaf((String) null), zzbtc));
                }
            }
        }
    }
}
