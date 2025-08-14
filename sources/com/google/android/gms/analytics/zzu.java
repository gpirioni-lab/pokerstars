package com.google.android.gms.analytics;

import android.text.TextUtils;
import com.google.android.exoplayer2.metadata.icy.IcyHeaders;
import com.google.android.exoplayer2.upstream.CmcdConfiguration;
import com.google.android.exoplayer2.upstream.CmcdHeadersFactory;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.internal.gtm.zzax;
import com.google.android.gms.internal.gtm.zzbk;
import com.google.android.gms.internal.gtm.zzbv;
import com.google.android.gms.internal.gtm.zzbz;
import com.google.android.gms.internal.gtm.zzez;
import com.google.android.gms.internal.gtm.zzfu;
import com.pokerstars.mpbba.impl.components.WebComponentsConstants;
import java.util.HashMap;
import java.util.Map;

final class zzu implements Runnable {
    final /* synthetic */ Map zza;
    final /* synthetic */ boolean zzb;
    final /* synthetic */ String zzc;
    final /* synthetic */ long zzd;
    final /* synthetic */ boolean zze;
    final /* synthetic */ boolean zzf;
    final /* synthetic */ String zzg;
    final /* synthetic */ Tracker zzh;

    zzu(Tracker tracker, Map map, boolean z10, String str, long j10, boolean z11, boolean z12, String str2) {
        this.zzh = tracker;
        this.zza = map;
        this.zzb = z10;
        this.zzc = str;
        this.zzd = j10;
        this.zze = z11;
        this.zzf = z12;
        this.zzg = str2;
    }

    public final void run() {
        double d10;
        if (this.zzh.zze.zzf()) {
            this.zza.put("sc", TtmlNode.START);
        }
        Map map = this.zza;
        GoogleAnalytics zzp = this.zzh.zzp();
        Preconditions.checkNotMainThread("getClientId can not be called from the main thread");
        String zzb2 = zzp.zzb().zzi().zzb();
        if (zzb2 != null && TextUtils.isEmpty((CharSequence) map.get(CmcdConfiguration.KEY_CONTENT_ID))) {
            map.put(CmcdConfiguration.KEY_CONTENT_ID, zzb2);
        }
        String str = (String) this.zza.get(CmcdConfiguration.KEY_STREAMING_FORMAT);
        if (str != null) {
            try {
                d10 = Double.parseDouble(str);
            } catch (NumberFormatException unused) {
                d10 = 100.0d;
            }
            if (zzfu.zzj(d10, (String) this.zza.get(CmcdConfiguration.KEY_CONTENT_ID))) {
                this.zzh.zzF("Sampling enabled. Hit sampled out. sample rate", Double.valueOf(d10));
                return;
            }
        }
        zzbk zzb3 = this.zzh.zzr();
        if (this.zzb) {
            Map map2 = this.zza;
            boolean zzb4 = zzb3.zzb();
            if (!map2.containsKey("ate")) {
                map2.put("ate", true != zzb4 ? SessionDescription.SUPPORTED_SDP_VERSION : IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE);
            }
            zzfu.zzg(this.zza, "adid", zzb3.zza());
        } else {
            this.zza.remove("ate");
            this.zza.remove("adid");
        }
        zzax zza2 = this.zzh.zzu().zza();
        zzfu.zzg(this.zza, "an", zza2.zzf());
        zzfu.zzg(this.zza, CmcdHeadersFactory.OBJECT_TYPE_MUXED_AUDIO_AND_VIDEO, zza2.zzg());
        zzfu.zzg(this.zza, "aid", zza2.zzd());
        zzfu.zzg(this.zza, "aiid", zza2.zze());
        this.zza.put("v", IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE);
        this.zza.put("_v", zzbv.zzb);
        zzfu.zzg(this.zza, "ul", this.zzh.zzx().zza().zzd());
        zzfu.zzg(this.zza, "sr", this.zzh.zzx().zzb());
        if (this.zzc.equals(WebComponentsConstants.TRANSACTION) || this.zzc.equals("item") || this.zzh.zzd.zza()) {
            long zza3 = zzfu.zza((String) this.zza.get("ht"));
            if (zza3 == 0) {
                zza3 = this.zzd;
            }
            long j10 = zza3;
            if (this.zze) {
                this.zzh.zzz().zzM("Dry run enabled. Would have sent hit", new zzez(this.zzh, this.zza, j10, this.zzf));
                return;
            }
            String str2 = (String) this.zza.get(CmcdConfiguration.KEY_CONTENT_ID);
            HashMap hashMap = new HashMap();
            zzfu.zzh(hashMap, "uid", this.zza);
            zzfu.zzh(hashMap, "an", this.zza);
            zzfu.zzh(hashMap, "aid", this.zza);
            zzfu.zzh(hashMap, CmcdHeadersFactory.OBJECT_TYPE_MUXED_AUDIO_AND_VIDEO, this.zza);
            zzfu.zzh(hashMap, "aiid", this.zza);
            Preconditions.checkNotNull(str2);
            this.zza.put("_s", String.valueOf(this.zzh.zzs().zza(new zzbz(0, str2, this.zzg, !TextUtils.isEmpty((CharSequence) this.zza.get("adid")), 0, hashMap))));
            this.zzh.zzs().zzh(new zzez(this.zzh, this.zza, j10, this.zzf));
            return;
        }
        this.zzh.zzz().zzc(this.zza, "Too many hits sent too quickly, rate limiting invoked");
    }
}
