package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;

public final class zzbcn extends zzatv implements zzbcp {
    zzbcn(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.customrenderedad.client.IOnCustomRenderedAdLoadedListener");
    }

    public final void zze(zzbcm zzbcm) throws RemoteException {
        Parcel zza = zza();
        zzatx.zzf(zza, zzbcm);
        zzbh(1, zza);
    }
}
