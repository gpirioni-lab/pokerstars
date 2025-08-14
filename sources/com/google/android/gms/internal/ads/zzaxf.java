package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.RemoteException;
import com.google.android.gms.ads.internal.client.zzba;
import com.google.android.gms.dynamic.ObjectWrapper;

public final /* synthetic */ class zzaxf implements Runnable {
    public final /* synthetic */ zzaxk zza;
    public final /* synthetic */ Context zzb;

    public /* synthetic */ zzaxf(zzaxk zzaxk, Context context) {
        this.zza = zzaxk;
        this.zzb = context;
    }

    public final void run() {
        zzaxk zzaxk = this.zza;
        Context context = this.zzb;
        if (((Boolean) zzba.zzc().zzb(zzbbr.zzeL)).booleanValue()) {
            try {
                zzaxk.zza = (zzaua) zzcae.zzb(context, "com.google.android.gms.ads.clearcut.DynamiteClearcutLogger", zzaxg.zza);
                zzaxk.zza.zze(ObjectWrapper.wrap(context), "GMA_SDK");
                zzaxk.zzb = true;
            } catch (RemoteException | zzcad | NullPointerException unused) {
                zzcaa.zze("Cannot dynamite load clearcut");
            }
        }
    }
}
