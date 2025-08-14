package com.google.android.gms.internal.ads;

import android.content.Context;
import android.view.View;
import android.webkit.WebView;
import androidx.annotation.Nullable;
import com.google.android.gms.ads.internal.client.zzba;
import com.google.android.gms.ads.internal.zzt;

public final class zzedf implements zzedg {
    static /* synthetic */ zzfip zzc(String str, String str2, String str3, zzedh zzedh, String str4, WebView webView, String str5, String str6, zzedi zzedi) {
        zzfiz zza = zzfiz.zza("Google", str2);
        zzfiy zzm = zzm("javascript");
        zzfiu zzk = zzk(zzedh.toString());
        zzfiy zzfiy = zzfiy.NONE;
        if (zzm == zzfiy) {
            zzcaa.zzj("Omid html session error; Unable to parse impression owner: javascript");
            return null;
        } else if (zzk == null) {
            zzcaa.zzj("Omid html session error; Unable to parse creative type: ".concat(String.valueOf(zzedh)));
            return null;
        } else {
            zzfiy zzm2 = zzm(str4);
            if (zzk == zzfiu.VIDEO && zzm2 == zzfiy) {
                zzcaa.zzj("Omid html session error; Video events owner unknown for video creative: ".concat(String.valueOf(str4)));
                return null;
            }
            return zzfip.zza(zzfiq.zza(zzk, zzl(zzedi.toString()), zzm, zzm2, true), zzfir.zzb(zza, webView, str5, ""));
        }
    }

    static /* synthetic */ zzfip zzd(String str, String str2, String str3, String str4, zzedh zzedh, WebView webView, String str5, String str6, zzedi zzedi) {
        zzfiz zza = zzfiz.zza(str, str2);
        zzfiy zzm = zzm("javascript");
        zzfiy zzm2 = zzm(str4);
        zzfiu zzk = zzk(zzedh.toString());
        zzfiy zzfiy = zzfiy.NONE;
        if (zzm == zzfiy) {
            zzcaa.zzj("Omid js session error; Unable to parse impression owner: javascript");
            return null;
        } else if (zzk == null) {
            zzcaa.zzj("Omid js session error; Unable to parse creative type: ".concat(String.valueOf(zzedh)));
            return null;
        } else if (zzk == zzfiu.VIDEO && zzm2 == zzfiy) {
            zzcaa.zzj("Omid js session error; Video events owner unknown for video creative: ".concat(String.valueOf(str4)));
            return null;
        } else {
            return zzfip.zza(zzfiq.zza(zzk, zzl(zzedi.toString()), zzm, zzm2, true), zzfir.zzc(zza, webView, str5, ""));
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:17:0x0037  */
    /* JADX WARNING: Removed duplicated region for block: B:24:0x0043  */
    @androidx.annotation.Nullable
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static com.google.android.gms.internal.ads.zzfiu zzk(java.lang.String r4) {
        /*
            int r0 = r4.hashCode()
            r1 = -382745961(0xffffffffe92fc297, float:-1.3280059E25)
            r2 = 2
            r3 = 1
            if (r0 == r1) goto L_0x002a
            r1 = 112202875(0x6b0147b, float:6.6233935E-35)
            if (r0 == r1) goto L_0x0020
            r1 = 714893483(0x2a9c68ab, float:2.7783795E-13)
            if (r0 == r1) goto L_0x0016
            goto L_0x0034
        L_0x0016:
            java.lang.String r0 = "nativeDisplay"
            boolean r4 = r4.equals(r0)
            if (r4 == 0) goto L_0x0034
            r4 = 1
            goto L_0x0035
        L_0x0020:
            java.lang.String r0 = "video"
            boolean r4 = r4.equals(r0)
            if (r4 == 0) goto L_0x0034
            r4 = 2
            goto L_0x0035
        L_0x002a:
            java.lang.String r0 = "htmlDisplay"
            boolean r4 = r4.equals(r0)
            if (r4 == 0) goto L_0x0034
            r4 = 0
            goto L_0x0035
        L_0x0034:
            r4 = -1
        L_0x0035:
            if (r4 == 0) goto L_0x0043
            if (r4 == r3) goto L_0x0040
            if (r4 == r2) goto L_0x003d
            r4 = 0
            return r4
        L_0x003d:
            com.google.android.gms.internal.ads.zzfiu r4 = com.google.android.gms.internal.ads.zzfiu.VIDEO
            return r4
        L_0x0040:
            com.google.android.gms.internal.ads.zzfiu r4 = com.google.android.gms.internal.ads.zzfiu.NATIVE_DISPLAY
            return r4
        L_0x0043:
            com.google.android.gms.internal.ads.zzfiu r4 = com.google.android.gms.internal.ads.zzfiu.HTML_DISPLAY
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzedf.zzk(java.lang.String):com.google.android.gms.internal.ads.zzfiu");
    }

    /* JADX WARNING: Removed duplicated region for block: B:17:0x0037  */
    /* JADX WARNING: Removed duplicated region for block: B:25:0x0044  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static com.google.android.gms.internal.ads.zzfix zzl(java.lang.String r4) {
        /*
            int r0 = r4.hashCode()
            r1 = -1104128070(0xffffffffbe3057ba, float:-0.17220965)
            r2 = 2
            r3 = 1
            if (r0 == r1) goto L_0x002a
            r1 = 1318088141(0x4e906dcd, float:1.2115575E9)
            if (r0 == r1) goto L_0x0020
            r1 = 1988248512(0x768243c0, float:1.3210405E33)
            if (r0 == r1) goto L_0x0016
            goto L_0x0034
        L_0x0016:
            java.lang.String r0 = "onePixel"
            boolean r4 = r4.equals(r0)
            if (r4 == 0) goto L_0x0034
            r4 = 2
            goto L_0x0035
        L_0x0020:
            java.lang.String r0 = "definedByJavascript"
            boolean r4 = r4.equals(r0)
            if (r4 == 0) goto L_0x0034
            r4 = 1
            goto L_0x0035
        L_0x002a:
            java.lang.String r0 = "beginToRender"
            boolean r4 = r4.equals(r0)
            if (r4 == 0) goto L_0x0034
            r4 = 0
            goto L_0x0035
        L_0x0034:
            r4 = -1
        L_0x0035:
            if (r4 == 0) goto L_0x0044
            if (r4 == r3) goto L_0x0041
            if (r4 == r2) goto L_0x003e
            com.google.android.gms.internal.ads.zzfix r4 = com.google.android.gms.internal.ads.zzfix.UNSPECIFIED
            return r4
        L_0x003e:
            com.google.android.gms.internal.ads.zzfix r4 = com.google.android.gms.internal.ads.zzfix.ONE_PIXEL
            return r4
        L_0x0041:
            com.google.android.gms.internal.ads.zzfix r4 = com.google.android.gms.internal.ads.zzfix.DEFINED_BY_JAVASCRIPT
            return r4
        L_0x0044:
            com.google.android.gms.internal.ads.zzfix r4 = com.google.android.gms.internal.ads.zzfix.BEGIN_TO_RENDER
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzedf.zzl(java.lang.String):com.google.android.gms.internal.ads.zzfix");
    }

    private static zzfiy zzm(@Nullable String str) {
        if ("native".equals(str)) {
            return zzfiy.NATIVE;
        }
        if ("javascript".equals(str)) {
            return zzfiy.JAVASCRIPT;
        }
        return zzfiy.NONE;
    }

    @Nullable
    private static final Object zzn(zzede zzede) {
        try {
            return zzede.zza();
        } catch (RuntimeException e10) {
            zzt.zzo().zzt(e10, "omid exception");
            return null;
        }
    }

    private static final void zzo(Runnable runnable) {
        try {
            runnable.run();
        } catch (RuntimeException e10) {
            zzt.zzo().zzt(e10, "omid exception");
        }
    }

    @Nullable
    public final zzfip zza(String str, WebView webView, String str2, String str3, @Nullable String str4, zzedi zzedi, zzedh zzedh, @Nullable String str5) {
        if (!((Boolean) zzba.zzc().zzb(zzbbr.zzeR)).booleanValue() || !zzfin.zzb()) {
            return null;
        }
        return (zzfip) zzn(new zzedb("Google", str, "javascript", zzedh, str4, webView, str5, "", zzedi));
    }

    @Nullable
    public final zzfip zzb(String str, WebView webView, String str2, String str3, @Nullable String str4, String str5, zzedi zzedi, zzedh zzedh, @Nullable String str6) {
        if (!((Boolean) zzba.zzc().zzb(zzbbr.zzeR)).booleanValue() || !zzfin.zzb()) {
            return null;
        }
        return (zzfip) zzn(new zzedc(str5, str, "javascript", str4, zzedh, webView, str6, "", zzedi));
    }

    @Nullable
    public final String zze(Context context) {
        if (!((Boolean) zzba.zzc().zzb(zzbbr.zzeR)).booleanValue()) {
            return null;
        }
        return (String) zzn(zzecy.zza);
    }

    public final void zzf(zzfip zzfip, View view) {
        zzo(new zzecx(zzfip, view));
    }

    public final void zzg(zzfip zzfip) {
        zzo(new zzeda(zzfip));
    }

    public final void zzh(zzfip zzfip, View view) {
        zzo(new zzecw(zzfip, view));
    }

    public final void zzi(zzfip zzfip) {
        if (((Boolean) zzba.zzc().zzb(zzbbr.zzeR)).booleanValue() && zzfin.zzb()) {
            zzfip.getClass();
            zzo(new zzecz(zzfip));
        }
    }

    public final boolean zzj(Context context) {
        if (!((Boolean) zzba.zzc().zzb(zzbbr.zzeR)).booleanValue()) {
            zzcaa.zzj("Omid flag is disabled");
            return false;
        }
        Boolean bool = (Boolean) zzn(new zzedd(context));
        if (bool == null || !bool.booleanValue()) {
            return false;
        }
        return true;
    }
}
