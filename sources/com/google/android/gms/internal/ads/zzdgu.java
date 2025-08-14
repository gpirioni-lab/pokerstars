package com.google.android.gms.internal.ads;

import android.text.TextUtils;
import com.google.android.gms.ads.internal.client.zzba;
import java.lang.ref.WeakReference;
import java.util.Map;

final class zzdgu implements zzbir {
    private final WeakReference zza;

    /* synthetic */ zzdgu(zzdgz zzdgz, zzdgt zzdgt) {
        this.zza = new WeakReference(zzdgz);
    }

    public final void zza(Object obj, Map map) {
        zzdgz zzdgz = (zzdgz) this.zza.get();
        if (zzdgz != null && "_ac".equals((String) map.get("eventName"))) {
            zzdgz.zzh.onAdClicked();
            if (((Boolean) zzba.zzc().zzb(zzbbr.zzjL)).booleanValue()) {
                zzdgz.zzi.zzbK();
                if (!TextUtils.isEmpty((CharSequence) map.get("sccg"))) {
                    zzdgz.zzi.zzs();
                }
            }
        }
    }
}
