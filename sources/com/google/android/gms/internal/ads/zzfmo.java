package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;

public final class zzfmo extends zzatv {
    zzfmo(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.gass.internal.IGassService");
    }

    public final zzfmm zze(zzfmk zzfmk) throws RemoteException {
        Parcel zza = zza();
        zzatx.zzd(zza, zzfmk);
        Parcel zzbg = zzbg(1, zza);
        zzfmm zzfmm = (zzfmm) zzatx.zza(zzbg, zzfmm.CREATOR);
        zzbg.recycle();
        return zzfmm;
    }

    public final zzfmv zzf(zzfmt zzfmt) throws RemoteException {
        Parcel zza = zza();
        zzatx.zzd(zza, zzfmt);
        Parcel zzbg = zzbg(3, zza);
        zzfmv zzfmv = (zzfmv) zzatx.zza(zzbg, zzfmv.CREATOR);
        zzbg.recycle();
        return zzfmv;
    }

    public final void zzg(zzfmh zzfmh) throws RemoteException {
        Parcel zza = zza();
        zzatx.zzd(zza, zzfmh);
        zzbh(2, zza);
    }
}
