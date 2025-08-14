package com.google.android.gms.internal.ads;

import android.location.Location;
import android.os.Bundle;
import android.text.TextUtils;
import com.google.android.gms.ads.internal.client.zzl;
import com.google.android.gms.common.internal.ImagesContract;
import com.google.android.gms.common.internal.Preconditions;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public final class zzeme implements zzesi {
    final zzfca zza;
    private final long zzb;

    public zzeme(zzfca zzfca, long j10) {
        Preconditions.checkNotNull(zzfca, "the targeting must not be null");
        this.zza = zzfca;
        this.zzb = j10;
    }

    public final /* bridge */ /* synthetic */ void zzj(Object obj) {
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        boolean z14;
        boolean z15;
        Bundle bundle = (Bundle) obj;
        zzl zzl = this.zza.zzd;
        bundle.putInt("http_timeout_millis", zzl.zzw);
        bundle.putString("slotname", this.zza.zzf);
        int i10 = this.zza.zzo.zza;
        int i11 = i10 - 1;
        if (i10 != 0) {
            boolean z16 = true;
            if (i11 == 1) {
                bundle.putBoolean("is_new_rewarded", true);
            } else if (i11 == 2) {
                bundle.putBoolean("is_rewarded_interstitial", true);
            }
            bundle.putLong("start_signals_timestamp", this.zzb);
            String format = new SimpleDateFormat("yyyyMMdd", Locale.US).format(new Date(zzl.zzb));
            if (zzl.zzb != -1) {
                z10 = true;
            } else {
                z10 = false;
            }
            zzfcm.zzf(bundle, "cust_age", format, z10);
            zzfcm.zzb(bundle, "extras", zzl.zzc);
            int i12 = zzl.zzd;
            if (i12 != -1) {
                z11 = true;
            } else {
                z11 = false;
            }
            zzfcm.zze(bundle, "cust_gender", i12, z11);
            zzfcm.zzd(bundle, "kw", zzl.zze);
            int i13 = zzl.zzg;
            if (i13 != -1) {
                z12 = true;
            } else {
                z12 = false;
            }
            zzfcm.zze(bundle, "tag_for_child_directed_treatment", i13, z12);
            if (zzl.zzf) {
                bundle.putBoolean("test_request", true);
            }
            if (zzl.zza < 2 || !zzl.zzh) {
                z13 = false;
            } else {
                z13 = true;
            }
            zzfcm.zze(bundle, "d_imp_hdr", 1, z13);
            String str = zzl.zzi;
            if (zzl.zza < 2 || TextUtils.isEmpty(str)) {
                z14 = false;
            } else {
                z14 = true;
            }
            zzfcm.zzf(bundle, "ppid", str, z14);
            Location location = zzl.zzk;
            if (location != null) {
                Bundle bundle2 = new Bundle();
                bundle2.putFloat("radius", location.getAccuracy() * 1000.0f);
                bundle2.putLong("lat", (long) (location.getLatitude() * 1.0E7d));
                bundle2.putLong("long", (long) (1.0E7d * location.getLongitude()));
                bundle2.putLong("time", location.getTime() * 1000);
                bundle.putBundle("uule", bundle2);
            }
            zzfcm.zzc(bundle, ImagesContract.URL, zzl.zzl);
            zzfcm.zzd(bundle, "neighboring_content_urls", zzl.zzv);
            zzfcm.zzb(bundle, "custom_targeting", zzl.zzn);
            zzfcm.zzd(bundle, "category_exclusions", zzl.zzo);
            zzfcm.zzc(bundle, "request_agent", zzl.zzp);
            zzfcm.zzc(bundle, "request_pkg", zzl.zzq);
            boolean z17 = zzl.zzr;
            if (zzl.zza >= 7) {
                z15 = true;
            } else {
                z15 = false;
            }
            zzfcm.zzg(bundle, "is_designed_for_families", z17, z15);
            if (zzl.zza >= 8) {
                int i14 = zzl.zzt;
                if (i14 == -1) {
                    z16 = false;
                }
                zzfcm.zze(bundle, "tag_for_under_age_of_consent", i14, z16);
                zzfcm.zzc(bundle, "max_ad_content_rating", zzl.zzu);
                return;
            }
            return;
        }
        throw null;
    }
}
