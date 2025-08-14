package com.google.android.gms.internal.ads;

public final /* synthetic */ class zzbmr implements Runnable {
    public final /* synthetic */ zzbms zza;
    public final /* synthetic */ zzblp zzb;

    public /* synthetic */ zzbmr(zzbms zzbms, zzblp zzblp) {
        this.zza = zzbms;
        this.zzb = zzblp;
    }

    public final void run() {
        zzblp zzblp = this.zzb;
        zzblp.zzr("/result", zzbiq.zzo);
        zzblp.zzc();
    }
}
