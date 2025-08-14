package com.google.android.gms.internal.gtm;

import com.pokerstars.mpbba.impl.components.WebComponentsConstants;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;

public final class zzqb {
    private final String zza = "https://www.google-analytics.com";

    private static final String zzb(String str) {
        try {
            return URLEncoder.encode(str, WebComponentsConstants.UTF_8).replaceAll("\\+", "%20");
        } catch (UnsupportedEncodingException unused) {
            zzho.zza("Cannot encode the string: ".concat(String.valueOf(str)));
            return "";
        }
    }

    public final String zza(zzph zzph) {
        String str;
        String str2;
        String str3 = this.zza;
        if (zzph.zzg()) {
            str = zzph.zza();
        } else {
            if (!zzph.zze().trim().isEmpty()) {
                str2 = zzph.zze().trim();
            } else {
                str2 = "-1";
            }
            StringBuilder sb2 = new StringBuilder();
            if (zzph.zzf() != null) {
                sb2.append(zzph.zzf());
            } else {
                sb2.append(TtmlNode.ATTR_ID);
            }
            sb2.append("=");
            sb2.append(zzb(zzph.zzb()));
            sb2.append("&pv=");
            sb2.append(zzb(str2));
            sb2.append("&rv=5.0");
            if (zzph.zzg()) {
                sb2.append("&gtm_debug=x");
            }
            str = sb2.toString();
        }
        return str3 + "/gtm/android?" + str;
    }
}
