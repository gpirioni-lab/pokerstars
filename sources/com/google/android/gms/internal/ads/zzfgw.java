package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import com.google.android.exoplayer2.metadata.icy.IcyHeaders;
import com.google.android.exoplayer2.upstream.CmcdHeadersFactory;
import com.google.android.gms.ads.internal.client.zzba;
import com.google.android.gms.ads.internal.util.zzs;
import com.google.android.gms.ads.internal.zzt;
import com.google.firebase.remoteconfig.RemoteConfigConstants;
import com.sumsub.sentry.Device;
import com.sumsub.sentry.a;
import com.sumsub.sentry.q;
import java.util.List;
import java.util.Map;

public final class zzfgw {
    private final Context zza;
    private final String zzb;
    private final String zzc;

    public zzfgw(Context context, zzcag zzcag) {
        this.zza = context;
        this.zzb = context.getPackageName();
        this.zzc = zzcag.zza;
    }

    public final void zza(Map map) {
        map.put(CmcdHeadersFactory.STREAMING_FORMAT_SS, "gmob_sdk");
        map.put("v", "3");
        map.put(q.f32953g, Build.VERSION.RELEASE);
        map.put("api_v", Build.VERSION.SDK);
        zzt.zzp();
        map.put(Device.F, zzs.zzp());
        map.put(a.f32726h, this.zzb);
        zzt.zzp();
        boolean zzB = zzs.zzB(this.zza);
        String str = SessionDescription.SUPPORTED_SDP_VERSION;
        map.put("is_lite_sdk", true != zzB ? str : IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE);
        zzbbj zzbbj = zzbbr.zza;
        List zzb2 = zzba.zza().zzb();
        if (((Boolean) zzba.zzc().zzb(zzbbr.zzgM)).booleanValue()) {
            zzb2.addAll(zzt.zzo().zzh().zzh().zzd());
        }
        map.put("e", TextUtils.join(",", zzb2));
        map.put(RemoteConfigConstants.RequestFieldKey.SDK_VERSION, this.zzc);
        if (((Boolean) zzba.zzc().zzb(zzbbr.zzkg)).booleanValue()) {
            zzt.zzp();
            if (true == zzs.zzy(this.zza)) {
                str = IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE;
            }
            map.put("is_bstar", str);
        }
    }
}
