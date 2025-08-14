package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.metadata.icy.IcyHeaders;
import com.google.android.gms.ads.internal.zzt;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.urbanairship.util.PlatformUtils;
import java.util.HashMap;
import java.util.Map;

public final class zzfgn {
    private final HashMap zza;
    private final zzfgt zzb = new zzfgt(zzt.zzB());

    private zzfgn() {
        HashMap hashMap = new HashMap();
        this.zza = hashMap;
        hashMap.put("new_csi", IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE);
    }

    public static zzfgn zzb(String str) {
        zzfgn zzfgn = new zzfgn();
        zzfgn.zza.put("action", str);
        return zzfgn;
    }

    public static zzfgn zzc(String str) {
        zzfgn zzfgn = new zzfgn();
        zzfgn.zza.put("request_id", str);
        return zzfgn;
    }

    public final zzfgn zza(@NonNull String str, @NonNull String str2) {
        this.zza.put(str, str2);
        return this;
    }

    public final zzfgn zzd(@NonNull String str) {
        this.zzb.zzb(str);
        return this;
    }

    public final zzfgn zze(@NonNull String str, @NonNull String str2) {
        this.zzb.zzc(str, str2);
        return this;
    }

    public final zzfgn zzf(zzfbe zzfbe) {
        this.zza.put("aai", zzfbe.zzx);
        return this;
    }

    public final zzfgn zzg(zzfbi zzfbi) {
        if (!TextUtils.isEmpty(zzfbi.zzb)) {
            this.zza.put("gqi", zzfbi.zzb);
        }
        return this;
    }

    public final zzfgn zzh(zzfbr zzfbr, @Nullable zzbzn zzbzn) {
        String str;
        zzfbq zzfbq = zzfbr.zzb;
        zzg(zzfbq.zzb);
        if (!zzfbq.zza.isEmpty()) {
            switch (((zzfbe) zzfbq.zza.get(0)).zzb) {
                case 1:
                    this.zza.put(FirebaseAnalytics.Param.AD_FORMAT, "banner");
                    break;
                case 2:
                    this.zza.put(FirebaseAnalytics.Param.AD_FORMAT, "interstitial");
                    break;
                case 3:
                    this.zza.put(FirebaseAnalytics.Param.AD_FORMAT, "native_express");
                    break;
                case 4:
                    this.zza.put(FirebaseAnalytics.Param.AD_FORMAT, "native_advanced");
                    break;
                case 5:
                    this.zza.put(FirebaseAnalytics.Param.AD_FORMAT, "rewarded");
                    break;
                case 6:
                    this.zza.put(FirebaseAnalytics.Param.AD_FORMAT, "app_open_ad");
                    if (zzbzn != null) {
                        HashMap hashMap = this.zza;
                        if (true != zzbzn.zzm()) {
                            str = SessionDescription.SUPPORTED_SDP_VERSION;
                        } else {
                            str = IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE;
                        }
                        hashMap.put("as", str);
                        break;
                    }
                    break;
                default:
                    this.zza.put(FirebaseAnalytics.Param.AD_FORMAT, PlatformUtils.UNKNOWN);
                    break;
            }
        }
        return this;
    }

    public final zzfgn zzi(Bundle bundle) {
        if (bundle.containsKey("cnt")) {
            this.zza.put("network_coarse", Integer.toString(bundle.getInt("cnt")));
        }
        if (bundle.containsKey("gnt")) {
            this.zza.put("network_fine", Integer.toString(bundle.getInt("gnt")));
        }
        return this;
    }

    public final Map zzj() {
        HashMap hashMap = new HashMap(this.zza);
        for (zzfgs zzfgs : this.zzb.zza()) {
            hashMap.put(zzfgs.zza, zzfgs.zzb);
        }
        return hashMap;
    }
}
