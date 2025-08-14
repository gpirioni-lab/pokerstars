package com.google.android.gms.internal.ads;

import android.os.RemoteException;
import com.google.android.gms.ads.mediation.InitializationCompleteCallback;

final class zzboz implements InitializationCompleteCallback {
    final /* synthetic */ zzbks zza;

    zzboz(zzbpf zzbpf, zzbks zzbks) {
        this.zza = zzbks;
    }

    public final void onInitializationFailed(String str) {
        try {
            this.zza.zze(str);
        } catch (RemoteException e10) {
            zzcaa.zzh("", e10);
        }
    }

    public final void onInitializationSucceeded() {
        try {
            this.zza.zzf();
        } catch (RemoteException e10) {
            zzcaa.zzh("", e10);
        }
    }
}
