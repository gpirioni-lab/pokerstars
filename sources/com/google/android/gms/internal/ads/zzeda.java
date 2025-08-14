package com.google.android.gms.internal.ads;

import com.google.android.gms.ads.internal.client.zzba;

public final /* synthetic */ class zzeda implements Runnable {
    public final /* synthetic */ zzfip zza;

    public /* synthetic */ zzeda(zzfip zzfip) {
        this.zza = zzfip;
    }

    public final void run() {
        zzfip zzfip = this.zza;
        if (((Boolean) zzba.zzc().zzb(zzbbr.zzeR)).booleanValue() && zzfin.zzb()) {
            zzfip.zzc();
        }
    }
}
