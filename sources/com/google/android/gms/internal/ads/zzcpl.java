package com.google.android.gms.internal.ads;

import com.google.android.exoplayer2.upstream.CmcdHeadersFactory;
import com.google.android.gms.ads.internal.client.zzba;
import com.google.firebase.analytics.FirebaseAnalytics;

public final class zzcpl {
    private final zzfgo zza;
    private final zzdrh zzb;
    private final zzfbr zzc;

    public zzcpl(zzdrh zzdrh, zzfbr zzfbr, zzfgo zzfgo) {
        this.zza = zzfgo;
        this.zzb = zzdrh;
        this.zzc = zzfbr;
    }

    private static String zzb(int i10) {
        int i11 = i10 - 1;
        return i11 != 0 ? i11 != 1 ? i11 != 2 ? i11 != 3 ? i11 != 4 ? "u" : "ac" : "cb" : "cc" : "bb" : CmcdHeadersFactory.STREAMING_FORMAT_HLS;
    }

    public final void zza(long j10, int i10) {
        if (((Boolean) zzba.zzc().zzb(zzbbr.zzil)).booleanValue()) {
            zzfgo zzfgo = this.zza;
            zzfgn zzb2 = zzfgn.zzb("ad_closed");
            zzb2.zzg(this.zzc.zzb.zzb);
            zzb2.zza("show_time", String.valueOf(j10));
            zzb2.zza(FirebaseAnalytics.Param.AD_FORMAT, "app_open_ad");
            zzb2.zza("acr", zzb(i10));
            zzfgo.zzb(zzb2);
            return;
        }
        zzdrg zza2 = this.zzb.zza();
        zza2.zze(this.zzc.zzb.zzb);
        zza2.zzb("action", "ad_closed");
        zza2.zzb("show_time", String.valueOf(j10));
        zza2.zzb(FirebaseAnalytics.Param.AD_FORMAT, "app_open_ad");
        zza2.zzb("acr", zzb(i10));
        zza2.zzg();
    }
}
