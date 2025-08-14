package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;

public final class zzaws extends zzatv {
    zzaws(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.cache.ICacheService");
    }

    public final long zze(zzawq zzawq) throws RemoteException {
        Parcel zza = zza();
        zzatx.zzd(zza, zzawq);
        Parcel zzbg = zzbg(3, zza);
        long readLong = zzbg.readLong();
        zzbg.recycle();
        return readLong;
    }

    public final zzawn zzf(zzawq zzawq) throws RemoteException {
        Parcel zza = zza();
        zzatx.zzd(zza, zzawq);
        Parcel zzbg = zzbg(1, zza);
        zzawn zzawn = (zzawn) zzatx.zza(zzbg, zzawn.CREATOR);
        zzbg.recycle();
        return zzawn;
    }

    public final zzawn zzg(zzawq zzawq) throws RemoteException {
        Parcel zza = zza();
        zzatx.zzd(zza, zzawq);
        Parcel zzbg = zzbg(2, zza);
        zzawn zzawn = (zzawn) zzatx.zza(zzbg, zzawn.CREATOR);
        zzbg.recycle();
        return zzawn;
    }
}
