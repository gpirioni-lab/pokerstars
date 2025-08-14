package com.google.android.gms.ads.nonagon.signalgeneration;

import com.google.android.gms.internal.ads.zzdnb;

public final /* synthetic */ class zzl implements Runnable {
    public final /* synthetic */ zzaa zza;
    public final /* synthetic */ zzdnb[] zzb;

    public /* synthetic */ zzl(zzaa zzaa, zzdnb[] zzdnbArr) {
        this.zza = zzaa;
        this.zzb = zzdnbArr;
    }

    public final void run() {
        this.zza.zzH(this.zzb);
    }
}
