package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Build;
import com.google.android.exoplayer2.metadata.icy.IcyHeaders;
import com.google.android.exoplayer2.upstream.CmcdHeadersFactory;
import com.google.android.gms.ads.internal.client.zzba;
import com.google.android.gms.ads.internal.util.zzs;
import com.google.android.gms.ads.internal.zzt;
import com.sumsub.sentry.Device;
import com.sumsub.sentry.a;
import com.sumsub.sentry.q;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.Future;

public final class zzbbx {
    private final String zza = ((String) zzbde.zzb.zze());
    private final Map zzb;
    private final Context zzc;
    private final String zzd;

    public zzbbx(Context context, String str) {
        String str2;
        this.zzc = context;
        this.zzd = str;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        this.zzb = linkedHashMap;
        linkedHashMap.put(CmcdHeadersFactory.STREAMING_FORMAT_SS, "gmob_sdk");
        linkedHashMap.put("v", "3");
        linkedHashMap.put(q.f32953g, Build.VERSION.RELEASE);
        linkedHashMap.put("api_v", Build.VERSION.SDK);
        zzt.zzp();
        linkedHashMap.put(Device.F, zzs.zzp());
        if (context.getApplicationContext() != null) {
            str2 = context.getApplicationContext().getPackageName();
        } else {
            str2 = context.getPackageName();
        }
        linkedHashMap.put(a.f32726h, str2);
        zzt.zzp();
        boolean zzB = zzs.zzB(context);
        String str3 = SessionDescription.SUPPORTED_SDP_VERSION;
        linkedHashMap.put("is_lite_sdk", true != zzB ? str3 : IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE);
        Future zzb2 = zzt.zzm().zzb(context);
        try {
            linkedHashMap.put("network_coarse", Integer.toString(((zzbus) zzb2.get()).zzk));
            linkedHashMap.put("network_fine", Integer.toString(((zzbus) zzb2.get()).zzl));
        } catch (Exception e10) {
            zzt.zzo().zzu(e10, "CsiConfiguration.CsiConfiguration");
        }
        if (((Boolean) zzba.zzc().zzb(zzbbr.zzkg)).booleanValue()) {
            Map map = this.zzb;
            zzt.zzp();
            map.put("is_bstar", true == zzs.zzy(context) ? IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE : str3);
        }
    }

    /* access modifiers changed from: package-private */
    public final Context zza() {
        return this.zzc;
    }

    /* access modifiers changed from: package-private */
    public final String zzb() {
        return this.zzd;
    }

    /* access modifiers changed from: package-private */
    public final String zzc() {
        return this.zza;
    }

    /* access modifiers changed from: package-private */
    public final Map zzd() {
        return this.zzb;
    }
}
