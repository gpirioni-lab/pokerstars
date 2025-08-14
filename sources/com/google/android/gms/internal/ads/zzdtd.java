package com.google.android.gms.internal.ads;

import android.os.RemoteException;

public final /* synthetic */ class zzdtd implements Runnable {
    public final /* synthetic */ zzdtj zza;
    public final /* synthetic */ zzbkv zzb;

    public /* synthetic */ zzdtd(zzdtj zzdtj, zzbkv zzbkv) {
        this.zza = zzdtj;
        this.zzb = zzbkv;
    }

    public final void run() {
        zzdtj zzdtj = this.zza;
        try {
            this.zzb.zzb(zzdtj.zzg());
        } catch (RemoteException e10) {
            zzcaa.zzh("", e10);
        }
    }
}
