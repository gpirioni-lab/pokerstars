package com.google.android.gms.internal.ads;

import android.text.TextUtils;
import com.google.android.gms.ads.internal.client.zzba;
import com.google.common.net.HttpHeaders;
import com.pokerstars.mpsrv.impl.SrvAppDelegateImpl;
import java.util.HashMap;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public final class zzeaf implements zzffh {
    private static final Pattern zza = Pattern.compile("([^;]+=[^;]+)(;\\s|$)", 2);
    private final String zzb;
    private final zzfhg zzc;
    private final zzfhr zzd;

    public zzeaf(String str, zzfhr zzfhr, zzfhg zzfhg) {
        this.zzb = str;
        this.zzd = zzfhr;
        this.zzc = zzfhg;
    }

    public final /* bridge */ /* synthetic */ Object zza(Object obj) throws Exception {
        zzdve zzdve;
        String str;
        zzeae zzeae = (zzeae) obj;
        int optInt = zzeae.zza.optInt("http_timeout_millis", SrvAppDelegateImpl.MILLIS_IN_MINUTE);
        zzbuq zza2 = zzeae.zzb;
        String str2 = "";
        if (zza2.zza() == -2) {
            HashMap hashMap = new HashMap();
            if (zzeae.zzb.zzh() && !TextUtils.isEmpty(this.zzb)) {
                if (((Boolean) zzba.zzc().zzb(zzbbr.zzaM)).booleanValue()) {
                    String str3 = this.zzb;
                    if (TextUtils.isEmpty(str3)) {
                        str = str2;
                    } else {
                        Matcher matcher = zza.matcher(str3);
                        str = str2;
                        while (matcher.find()) {
                            String group = matcher.group(1);
                            if (group != null) {
                                Locale locale = Locale.ROOT;
                                if (group.toLowerCase(locale).startsWith("id=") || group.toLowerCase(locale).startsWith("ide=")) {
                                    if (!TextUtils.isEmpty(str)) {
                                        str = str.concat("; ");
                                    }
                                    str = str.concat(group);
                                }
                            }
                        }
                    }
                    if (!TextUtils.isEmpty(str)) {
                        hashMap.put(HttpHeaders.COOKIE, str);
                    }
                } else {
                    hashMap.put(HttpHeaders.COOKIE, this.zzb);
                }
            }
            if (zzeae.zzb.zzi()) {
                zzeag.zza(hashMap, zzeae.zza);
            }
            if (zzeae.zzb != null && !TextUtils.isEmpty(zzeae.zzb.zzd())) {
                str2 = zzeae.zzb.zzd();
            }
            zzfhr zzfhr = this.zzd;
            zzfhg zzfhg = this.zzc;
            zzfhg.zzf(true);
            zzfhr.zza(zzfhg);
            return new zzeaa(zzeae.zzb.zze(), optInt, hashMap, str2.getBytes(zzfqu.zzc), "", zzeae.zzb.zzi());
        }
        if (zza2.zza() == 1) {
            if (zza2.zzf() != null) {
                str2 = TextUtils.join(", ", zza2.zzf());
                zzcaa.zzg(str2);
            }
            zzdve = new zzdve(2, "Error building request URL: ".concat(String.valueOf(str2)));
        } else {
            zzdve = new zzdve(1);
        }
        zzfhr zzfhr2 = this.zzd;
        zzfhg zzfhg2 = this.zzc;
        zzfhg2.zzg(zzdve);
        zzfhg2.zzf(false);
        zzfhr2.zza(zzfhg2);
        throw zzdve;
    }
}
