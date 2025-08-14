package com.google.android.gms.internal.ads;

import android.os.RemoteException;

public final /* synthetic */ class zzdma implements Runnable {
    public final /* synthetic */ zzdmc zza;

    public /* synthetic */ zzdma(zzdmc zzdmc) {
        this.zza = zzdmc;
    }

    public final void run() {
        try {
            this.zza.zzd();
        } catch (RemoteException e10) {
            zzcaa.zzl("#007 Could not call remote method.", e10);
        }
    }
}
