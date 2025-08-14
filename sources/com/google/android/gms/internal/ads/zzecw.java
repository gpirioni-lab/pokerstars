package com.google.android.gms.internal.ads;

import android.view.View;
import com.google.android.gms.ads.internal.client.zzba;

public final /* synthetic */ class zzecw implements Runnable {
    public final /* synthetic */ zzfip zza;
    public final /* synthetic */ View zzb;

    public /* synthetic */ zzecw(zzfip zzfip, View view) {
        this.zza = zzfip;
        this.zzb = view;
    }

    public final void run() {
        zzfip zzfip = this.zza;
        View view = this.zzb;
        if (((Boolean) zzba.zzc().zzb(zzbbr.zzeR)).booleanValue() && zzfin.zzb()) {
            zzfip.zzd(view);
        }
    }
}
