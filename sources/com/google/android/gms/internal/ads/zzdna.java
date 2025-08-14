package com.google.android.gms.internal.ads;

import java.lang.ref.WeakReference;
import java.util.Map;

final class zzdna implements zzbir {
    final /* synthetic */ zzdnb zza;
    private final WeakReference zzb;
    private final String zzc;
    private final zzbir zzd;

    /* synthetic */ zzdna(zzdnb zzdnb, WeakReference weakReference, String str, zzbir zzbir, zzdmz zzdmz) {
        this.zza = zzdnb;
        this.zzb = weakReference;
        this.zzc = str;
        this.zzd = zzbir;
    }

    public final void zza(Object obj, Map map) {
        Object obj2 = this.zzb.get();
        if (obj2 == null) {
            this.zza.zzk(this.zzc, this);
        } else {
            this.zzd.zza(obj2, map);
        }
    }
}
