package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;

public final class zzbee extends zzatv {
    zzbee(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.flags.IFlagRetrieverSupplierProxy");
    }

    public final void zze(zzbtm zzbtm) throws RemoteException {
        Parcel zza = zza();
        zzatx.zzf(zza, zzbtm);
        zzbh(1, zza);
    }
}
