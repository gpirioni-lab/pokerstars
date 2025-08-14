package com.google.android.gms.internal.gtm;

import android.content.ComponentName;
import android.content.Context;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.text.TextUtils;
import androidx.annotation.VisibleForTesting;
import com.google.android.exoplayer2.metadata.icy.IcyHeaders;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.HttpUtils;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.pokerstars.mpbba.impl.components.WebComponentsConstants;
import java.net.URI;
import java.net.URISyntaxException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

@VisibleForTesting
public final class zzfu {
    public static long zza(String str) {
        if (str == null) {
            return 0;
        }
        try {
            return Long.parseLong(str);
        } catch (NumberFormatException unused) {
            return 0;
        }
    }

    public static zzay zzb(zzfd zzfd, String str) {
        Preconditions.checkNotNull(zzfd);
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        new HashMap();
        try {
            Map<String, String> parse = HttpUtils.parse(new URI("?" + str), WebComponentsConstants.UTF_8);
            zzay zzay = new zzay();
            zzay.zzp(parse.get("utm_content"));
            zzay.zzu(parse.get("utm_medium"));
            zzay.zzv(parse.get("utm_campaign"));
            zzay.zzw(parse.get("utm_source"));
            zzay.zzt(parse.get("utm_term"));
            zzay.zzs(parse.get("utm_id"));
            zzay.zzo(parse.get("anid"));
            zzay.zzr(parse.get("gclid"));
            zzay.zzq(parse.get("dclid"));
            zzay.zzn(parse.get(FirebaseAnalytics.Param.ACLID));
            return zzay;
        } catch (URISyntaxException e10) {
            zzfd.zzR("No valid campaign data found", e10);
            return null;
        }
    }

    public static String zzc(boolean z10) {
        return true != z10 ? SessionDescription.SUPPORTED_SDP_VERSION : IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE;
    }

    public static String zzd(Locale locale) {
        if (locale == null) {
            return null;
        }
        String language = locale.getLanguage();
        if (TextUtils.isEmpty(language)) {
            return null;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(language.toLowerCase(locale));
        if (!TextUtils.isEmpty(locale.getCountry())) {
            sb2.append("-");
            sb2.append(locale.getCountry().toLowerCase(locale));
        }
        return sb2.toString();
    }

    public static MessageDigest zze(String str) {
        int i10 = 0;
        while (i10 < 2) {
            try {
                MessageDigest instance = MessageDigest.getInstance("MD5");
                if (instance != null) {
                    return instance;
                }
                i10++;
            } catch (NoSuchAlgorithmException unused) {
            }
        }
        return null;
    }

    public static Map zzf(String str) {
        String str2;
        HashMap hashMap = new HashMap();
        for (String split : str.split("&")) {
            String[] split2 = split.split("=", 3);
            int length = split2.length;
            String str3 = null;
            if (length > 1) {
                String str4 = split2[0];
                if (TextUtils.isEmpty(split2[1])) {
                    str2 = null;
                } else {
                    str2 = split2[1];
                }
                hashMap.put(str4, str2);
                if (length == 3 && !TextUtils.isEmpty(split2[1]) && !hashMap.containsKey(split2[1])) {
                    String str5 = split2[1];
                    if (!TextUtils.isEmpty(split2[2])) {
                        str3 = split2[2];
                    }
                    hashMap.put(str5, str3);
                }
            } else if (length == 1 && split2[0].length() != 0) {
                hashMap.put(split2[0], (Object) null);
            }
        }
        return hashMap;
    }

    public static void zzg(Map map, String str, String str2) {
        if (str2 != null && !map.containsKey(str)) {
            map.put(str, str2);
        }
    }

    public static void zzh(Map map, String str, Map map2) {
        zzg(map, str, (String) map2.get(str));
    }

    public static boolean zzi(Context context, String str, boolean z10) {
        try {
            ActivityInfo receiverInfo = context.getPackageManager().getReceiverInfo(new ComponentName(context, str), 0);
            if (receiverInfo == null || !receiverInfo.enabled || (z10 && !receiverInfo.exported)) {
                return false;
            }
            return true;
        } catch (PackageManager.NameNotFoundException unused) {
        }
    }

    public static boolean zzj(double d10, String str) {
        int i10;
        if (d10 > 0.0d && d10 < 100.0d) {
            if (!TextUtils.isEmpty(str)) {
                i10 = 0;
                for (int length = str.length() - 1; length >= 0; length--) {
                    char charAt = str.charAt(length);
                    i10 = ((i10 << 6) & 65535) + charAt + (charAt << 14);
                    int i11 = 266338304 & i10;
                    if (i11 != 0) {
                        i10 ^= i11 >> 21;
                    }
                }
            } else {
                i10 = 1;
            }
            if (((double) (i10 % 10000)) >= d10 * 100.0d) {
                return true;
            }
        }
        return false;
    }
}
