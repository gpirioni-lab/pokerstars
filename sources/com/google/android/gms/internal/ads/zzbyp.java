package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.dynamic.IObjectWrapper;
import java.util.List;

public final class zzbyp extends zzatv implements zzbyr {
    zzbyp(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.signals.ISignalGenerator");
    }

    public final void zze(IObjectWrapper iObjectWrapper, zzbyv zzbyv, zzbyo zzbyo) throws RemoteException {
        Parcel zza = zza();
        zzatx.zzf(zza, iObjectWrapper);
        zzatx.zzd(zza, zzbyv);
        zzatx.zzf(zza, zzbyo);
        zzbh(1, zza);
    }

    public final void zzf(zzbta zzbta) throws RemoteException {
        Parcel zza = zza();
        zzatx.zzd(zza, zzbta);
        zzbh(7, zza);
    }

    public final void zzg(List list, IObjectWrapper iObjectWrapper, zzbsr zzbsr) throws RemoteException {
        Parcel zza = zza();
        zza.writeTypedList(list);
        zzatx.zzf(zza, iObjectWrapper);
        zzatx.zzf(zza, zzbsr);
        zzbh(10, zza);
    }

    public final void zzh(List list, IObjectWrapper iObjectWrapper, zzbsr zzbsr) throws RemoteException {
        Parcel zza = zza();
        zza.writeTypedList(list);
        zzatx.zzf(zza, iObjectWrapper);
        zzatx.zzf(zza, zzbsr);
        zzbh(9, zza);
    }

    public final void zzi(IObjectWrapper iObjectWrapper) throws RemoteException {
        Parcel zza = zza();
        zzatx.zzf(zza, iObjectWrapper);
        zzbh(8, zza);
    }

    public final void zzj(IObjectWrapper iObjectWrapper) throws RemoteException {
        Parcel zza = zza();
        zzatx.zzf(zza, iObjectWrapper);
        zzbh(2, zza);
    }

    public final void zzk(List list, IObjectWrapper iObjectWrapper, zzbsr zzbsr) throws RemoteException {
        Parcel zza = zza();
        zza.writeTypedList(list);
        zzatx.zzf(zza, iObjectWrapper);
        zzatx.zzf(zza, zzbsr);
        zzbh(6, zza);
    }

    public final void zzl(List list, IObjectWrapper iObjectWrapper, zzbsr zzbsr) throws RemoteException {
        Parcel zza = zza();
        zza.writeTypedList(list);
        zzatx.zzf(zza, iObjectWrapper);
        zzatx.zzf(zza, zzbsr);
        zzbh(5, zza);
    }
}
