package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;

public final class zzbtx extends zzatv implements zzbtz {
    zzbtx(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.request.IAdRequestService");
    }

    public final void zze(zzbun zzbun, zzbuj zzbuj) throws RemoteException {
        Parcel zza = zza();
        zzatx.zzd(zza, zzbun);
        zzatx.zzf(zza, zzbuj);
        zzbh(6, zza);
    }

    public final void zzf(zzbun zzbun, zzbuj zzbuj) throws RemoteException {
        Parcel zza = zza();
        zzatx.zzd(zza, zzbun);
        zzatx.zzf(zza, zzbuj);
        zzbh(5, zza);
    }

    public final void zzg(zzbun zzbun, zzbuj zzbuj) throws RemoteException {
        Parcel zza = zza();
        zzatx.zzd(zza, zzbun);
        zzatx.zzf(zza, zzbuj);
        zzbh(4, zza);
    }

    public final void zzh(String str, zzbuj zzbuj) throws RemoteException {
        Parcel zza = zza();
        zza.writeString(str);
        zzatx.zzf(zza, zzbuj);
        zzbh(7, zza);
    }
}
