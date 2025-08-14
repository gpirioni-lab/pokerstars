package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;

public final class zzbgi extends zzatv implements zzbgk {
    zzbgi(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.formats.client.IOnUnifiedNativeAdLoadedListener");
    }

    public final void zze(zzbgt zzbgt) throws RemoteException {
        Parcel zza = zza();
        zzatx.zzf(zza, zzbgt);
        zzbh(1, zza);
    }
}
