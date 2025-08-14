package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.metadata.icy.IcyHeaders;
import com.google.android.gms.ads.internal.client.zzba;
import com.google.android.gms.ads.nonagon.signalgeneration.zzf;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.pokerstars.mpsrv.mpsrvConstants;
import com.urbanairship.util.PlatformUtils;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Deprecated
public final class zzdrc {
    private final ConcurrentHashMap zza;
    private final zzbzn zzb;
    private final zzfca zzc;
    private final String zzd;
    private final String zze;

    public zzdrc(zzdrm zzdrm, zzbzn zzbzn, zzfca zzfca, String str, String str2) {
        ConcurrentHashMap zzc2 = zzdrm.zzc();
        this.zza = zzc2;
        this.zzb = zzbzn;
        this.zzc = zzfca;
        this.zzd = str;
        this.zze = str2;
        if (((Boolean) zzba.zzc().zzb(zzbbr.zzgS)).booleanValue()) {
            int zze2 = zzf.zze(zzfca);
            int i10 = zze2 - 1;
            if (i10 != 0) {
                if (i10 == 1) {
                    zzc2.put("se", "query_g");
                } else if (i10 == 2) {
                    zzc2.put("se", "r_adinfo");
                } else if (i10 != 3) {
                    zzc2.put("se", "r_both");
                } else {
                    zzc2.put("se", "r_adstring");
                }
                zzc2.put("scar", mpsrvConstants.PYRC2LTrue);
                if (((Boolean) zzba.zzc().zzb(zzbbr.zzhr)).booleanValue()) {
                    zzc2.put(FirebaseAnalytics.Param.AD_FORMAT, str2);
                }
                if (zze2 == 2) {
                    zzc2.put("rid", str);
                }
                zzd("ragent", zzfca.zzd.zzp);
                zzd("rtype", zzf.zza(zzf.zzb(zzfca.zzd)));
                return;
            }
            zzc2.put("scar", mpsrvConstants.PYRC2LFalse);
        }
    }

    private final void zzd(String str, @Nullable String str2) {
        if (!TextUtils.isEmpty(str2)) {
            this.zza.put(str, str2);
        }
    }

    public final Map zza() {
        return this.zza;
    }

    public final void zzb(zzfbr zzfbr) {
        String str;
        if (!zzfbr.zzb.zza.isEmpty()) {
            switch (((zzfbe) zzfbr.zzb.zza.get(0)).zzb) {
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
                    ConcurrentHashMap concurrentHashMap = this.zza;
                    if (true != this.zzb.zzm()) {
                        str = SessionDescription.SUPPORTED_SDP_VERSION;
                    } else {
                        str = IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE;
                    }
                    concurrentHashMap.put("as", str);
                    break;
                default:
                    this.zza.put(FirebaseAnalytics.Param.AD_FORMAT, PlatformUtils.UNKNOWN);
                    break;
            }
        }
        zzd("gqi", zzfbr.zzb.zzb.zzb);
    }

    public final void zzc(Bundle bundle) {
        if (bundle.containsKey("cnt")) {
            this.zza.put("network_coarse", Integer.toString(bundle.getInt("cnt")));
        }
        if (bundle.containsKey("gnt")) {
            this.zza.put("network_fine", Integer.toString(bundle.getInt("gnt")));
        }
    }
}
