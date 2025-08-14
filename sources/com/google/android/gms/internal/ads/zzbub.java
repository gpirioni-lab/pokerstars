package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;

public final class zzbub extends zzatv implements zzbud {
    zzbub(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.request.IAdsService");
    }

    public final void zze(zzbtv zzbtv, zzbug zzbug) throws RemoteException {
        Parcel zza = zza();
        zzatx.zzd(zza, zzbtv);
        zzatx.zzf(zza, zzbug);
        zzbh(3, zza);
    }

    public final void zzf(zzbtr zzbtr, zzbug zzbug) throws RemoteException {
        Parcel zza = zza();
        zzatx.zzd(zza, zzbtr);
        zzatx.zzf(zza, zzbug);
        zzbh(1, zza);
    }
}
