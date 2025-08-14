package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import com.google.common.net.HttpHeaders;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;

public final class zzamm {
    public static long zza(String str) {
        try {
            return zzd("EEE, dd MMM yyyy HH:mm:ss zzz").parse(str).getTime();
        } catch (ParseException e10) {
            if (SessionDescription.SUPPORTED_SDP_VERSION.equals(str) || "-1".equals(str)) {
                zzamb.zzd("Unable to parse dateStr: %s, falling back to 0", str);
                return 0;
            }
            zzamb.zzc(e10, "Unable to parse dateStr: %s, falling back to 0", str);
            return 0;
        }
    }

    @Nullable
    public static zzaky zzb(zzall zzall) {
        long j10;
        long j11;
        long j12;
        boolean z10;
        long j13;
        long j14;
        long j15;
        long j16;
        long j17;
        zzall zzall2 = zzall;
        long currentTimeMillis = System.currentTimeMillis();
        Map map = zzall2.zzc;
        if (map == null) {
            return null;
        }
        String str = (String) map.get("Date");
        if (str != null) {
            j10 = zza(str);
        } else {
            j10 = 0;
        }
        String str2 = (String) map.get("Cache-Control");
        int i10 = 0;
        if (str2 != null) {
            String[] split = str2.split(",", 0);
            int i11 = 0;
            j12 = 0;
            j11 = 0;
            while (i10 < split.length) {
                String trim = split[i10].trim();
                if (trim.equals("no-cache") || trim.equals("no-store")) {
                    return null;
                }
                if (trim.startsWith("max-age=")) {
                    try {
                        j11 = Long.parseLong(trim.substring(8));
                    } catch (Exception unused) {
                    }
                } else if (trim.startsWith("stale-while-revalidate=")) {
                    j12 = Long.parseLong(trim.substring(23));
                } else if (trim.equals("must-revalidate") || trim.equals("proxy-revalidate")) {
                    i11 = 1;
                }
                i10++;
            }
            i10 = i11;
            z10 = true;
        } else {
            z10 = false;
            j12 = 0;
            j11 = 0;
        }
        String str3 = (String) map.get("Expires");
        if (str3 != null) {
            j13 = zza(str3);
        } else {
            j13 = 0;
        }
        String str4 = (String) map.get(HttpHeaders.LAST_MODIFIED);
        if (str4 != null) {
            j14 = zza(str4);
        } else {
            j14 = 0;
        }
        String str5 = (String) map.get(HttpHeaders.ETAG);
        if (z10) {
            j16 = currentTimeMillis + (j11 * 1000);
            if (i10 != 0) {
                j17 = j16;
            } else {
                Long.signum(j12);
                j17 = (j12 * 1000) + j16;
            }
            j15 = j17;
        } else {
            j15 = 0;
            if (j10 <= 0 || j13 < j10) {
                j16 = 0;
            } else {
                j16 = currentTimeMillis + (j13 - j10);
                j15 = j16;
            }
        }
        zzaky zzaky = new zzaky();
        zzaky.zza = zzall2.zzb;
        zzaky.zzb = str5;
        zzaky.zzf = j16;
        zzaky.zze = j15;
        zzaky.zzc = j10;
        zzaky.zzd = j14;
        zzaky.zzg = map;
        zzaky.zzh = zzall2.zzd;
        return zzaky;
    }

    static String zzc(long j10) {
        return zzd("EEE, dd MMM yyyy HH:mm:ss 'GMT'").format(new Date(j10));
    }

    private static SimpleDateFormat zzd(String str) {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat(str, Locale.US);
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("GMT"));
        return simpleDateFormat;
    }
}
