package com.google.android.gms.ads.internal.client;

import android.os.RemoteException;
import com.google.android.gms.internal.ads.zzbwd;
import com.google.android.gms.internal.ads.zzcaa;

public final /* synthetic */ class zzfb implements Runnable {
    public final /* synthetic */ zzbwd zza;

    public /* synthetic */ zzfb(zzbwd zzbwd) {
        this.zza = zzbwd;
    }

    public final void run() {
        zzbwd zzbwd = this.zza;
        if (zzbwd != null) {
            try {
                zzbwd.zze(1);
            } catch (RemoteException e10) {
                zzcaa.zzl("#007 Could not call remote method.", e10);
            }
        }
    }
}
