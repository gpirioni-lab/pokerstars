package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;

public final class zzbwe extends zzatv {
    zzbwe(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.rewarded.client.IRewardedAdSkuListener");
    }

    public final void zze(zzbvt zzbvt, String str, String str2) throws RemoteException {
        Parcel zza = zza();
        zzatx.zzf(zza, zzbvt);
        zza.writeString(str);
        zza.writeString(str2);
        zzbh(2, zza);
    }
}
