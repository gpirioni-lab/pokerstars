package com.google.android.gms.internal.ads;

import com.google.android.gms.ads.internal.client.zzba;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.Map;

public final class zzdxe implements zzdxg {
    private final Map zza;
    private final zzfyo zzb;
    /* access modifiers changed from: private */
    public final zzczb zzc;

    public zzdxe(Map map, zzfyo zzfyo, zzczb zzczb) {
        this.zza = map;
        this.zzb = zzfyo;
        this.zzc = zzczb;
    }

    public final ListenableFuture zzb(zzbun zzbun) {
        this.zzc.zzbr(zzbun);
        ListenableFuture zzg = zzfye.zzg(new zzdve(3));
        for (String trim : ((String) zzba.zzc().zzb(zzbbr.zzhR)).split(",")) {
            zzgzg zzgzg = (zzgzg) this.zza.get(trim.trim());
            if (zzgzg != null) {
                zzg = zzfye.zzf(zzg, zzdve.class, new zzdxc(zzgzg, zzbun), this.zzb);
            }
        }
        zzfye.zzr(zzg, new zzdxd(this), zzcan.zzf);
        return zzg;
    }
}
