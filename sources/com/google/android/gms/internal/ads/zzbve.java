package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;

public final class zzbve extends zzatv {
    zzbve(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.reward.client.IRewardedAdSkuListener");
    }

    public final void zze(zzbvd zzbvd, String str, String str2) throws RemoteException {
        Parcel zza = zza();
        zzatx.zzf(zza, zzbvd);
        zza.writeString(str);
        zza.writeString(str2);
        zzbh(2, zza);
    }
}
