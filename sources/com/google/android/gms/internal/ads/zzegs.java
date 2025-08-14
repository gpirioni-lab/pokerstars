package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.text.TextUtils;
import com.google.ads.mediation.AbstractAdViewAdapter;
import com.google.android.gms.ads.internal.client.zzl;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.ArrayList;
import java.util.Iterator;

public abstract class zzegs implements zzedn {
    private static Bundle zzd(Bundle bundle) {
        return bundle == null ? new Bundle() : new Bundle(bundle);
    }

    public final ListenableFuture zza(zzfbr zzfbr, zzfbe zzfbe) {
        zzfbe zzfbe2 = zzfbe;
        String optString = zzfbe2.zzw.optString(AbstractAdViewAdapter.AD_UNIT_ID_PARAMETER, "");
        zzfca zzfca = zzfbr.zza.zza;
        zzfby zzfby = new zzfby();
        zzfby.zzp(zzfca);
        zzfby.zzs(optString);
        Bundle zzd = zzd(zzfca.zzd.zzm);
        Bundle zzd2 = zzd(zzd.getBundle("com.google.ads.mediation.admob.AdMobAdapter"));
        zzd2.putInt("gw", 1);
        String optString2 = zzfbe2.zzw.optString("mad_hac", (String) null);
        if (optString2 != null) {
            zzd2.putString("mad_hac", optString2);
        }
        String optString3 = zzfbe2.zzw.optString("adJson", (String) null);
        if (optString3 != null) {
            zzd2.putString("_ad", optString3);
        }
        zzd2.putBoolean("_noRefresh", true);
        Iterator<String> keys = zzfbe2.zzE.keys();
        while (keys.hasNext()) {
            String next = keys.next();
            String optString4 = zzfbe2.zzE.optString(next, (String) null);
            if (next != null) {
                zzd2.putString(next, optString4);
            }
        }
        zzd.putBundle("com.google.ads.mediation.admob.AdMobAdapter", zzd2);
        zzl zzl = zzfca.zzd;
        zzl zzl2 = r5;
        zzl zzl3 = new zzl(zzl.zza, zzl.zzb, zzd2, zzl.zzd, zzl.zze, zzl.zzf, zzl.zzg, zzl.zzh, zzl.zzi, zzl.zzj, zzl.zzk, zzl.zzl, zzd, zzl.zzn, zzl.zzo, zzl.zzp, zzl.zzq, zzl.zzr, zzl.zzs, zzl.zzt, zzl.zzu, zzl.zzv, zzl.zzw, zzl.zzx);
        zzfby.zzE(zzl2);
        zzfca zzG = zzfby.zzG();
        Bundle bundle = new Bundle();
        zzfbr zzfbr2 = zzfbr;
        zzfbi zzfbi = zzfbr2.zzb.zzb;
        Bundle bundle2 = new Bundle();
        bundle2.putStringArrayList("nofill_urls", new ArrayList(zzfbi.zza));
        bundle2.putInt("refresh_interval", zzfbi.zzc);
        bundle2.putString("gws_query_id", zzfbi.zzb);
        bundle.putBundle("parent_common_config", bundle2);
        String str = zzfbr2.zza.zza.zzf;
        Bundle bundle3 = new Bundle();
        bundle3.putString("initial_ad_unit_id", str);
        zzfbe zzfbe3 = zzfbe;
        bundle3.putString("allocation_id", zzfbe3.zzx);
        bundle3.putStringArrayList("click_urls", new ArrayList(zzfbe3.zzc));
        bundle3.putStringArrayList("imp_urls", new ArrayList(zzfbe3.zzd));
        bundle3.putStringArrayList("manual_tracking_urls", new ArrayList(zzfbe3.zzq));
        bundle3.putStringArrayList("fill_urls", new ArrayList(zzfbe3.zzn));
        bundle3.putStringArrayList("video_start_urls", new ArrayList(zzfbe3.zzh));
        bundle3.putStringArrayList("video_reward_urls", new ArrayList(zzfbe3.zzi));
        bundle3.putStringArrayList("video_complete_urls", new ArrayList(zzfbe3.zzj));
        bundle3.putString("transaction_id", zzfbe3.zzk);
        bundle3.putString("valid_from_timestamp", zzfbe3.zzl);
        bundle3.putBoolean("is_closable_area_disabled", zzfbe3.zzQ);
        bundle3.putString("recursive_server_response_data", zzfbe3.zzap);
        if (zzfbe3.zzm != null) {
            Bundle bundle4 = new Bundle();
            bundle4.putInt("rb_amount", zzfbe3.zzm.zzb);
            bundle4.putString("rb_type", zzfbe3.zzm.zza);
            bundle3.putParcelableArray("rewards", new Bundle[]{bundle4});
        }
        bundle.putBundle("parent_ad_config", bundle3);
        return zzc(zzG, bundle, zzfbe3, zzfbr2);
    }

    public final boolean zzb(zzfbr zzfbr, zzfbe zzfbe) {
        return !TextUtils.isEmpty(zzfbe.zzw.optString(AbstractAdViewAdapter.AD_UNIT_ID_PARAMETER, ""));
    }

    /* access modifiers changed from: protected */
    public abstract ListenableFuture zzc(zzfca zzfca, Bundle bundle, zzfbe zzfbe, zzfbr zzfbr);
}
