package com.google.android.gms.internal.ads;

import android.content.Context;
import com.google.common.util.concurrent.ListenableFuture;

public final class zzdvn implements zzgyt {
    private final zzgzg zza;
    private final zzgzg zzb;
    private final zzgzg zzc;

    public zzdvn(zzgzg zzgzg, zzgzg zzgzg2, zzgzg zzgzg3) {
        this.zza = zzgzg;
        this.zzb = zzgzg2;
        this.zzc = zzgzg3;
    }

    public final /* bridge */ /* synthetic */ Object zzb() {
        Context zza2 = ((zzchj) this.zzb).zza();
        zzfyo zzfyo = zzcan.zza;
        zzgzb.zzb(zzfyo);
        ListenableFuture zzb2 = zzfyo.zzb(new zzdvk((zzaqx) this.zza.zzb(), zza2));
        zzgzb.zzb(zzb2);
        return zzb2;
    }
}
