package com.google.android.gms.tagmanager;

import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.internal.gtm.zzav;
import com.google.android.gms.internal.gtm.zzaw;

public abstract class zzck extends zzav implements zzcl {
    public zzck() {
        super("com.google.android.gms.tagmanager.IMeasurementInterceptor");
    }

    /* access modifiers changed from: protected */
    public final boolean zza(int i10, Parcel parcel, Parcel parcel2, int i11) throws RemoteException {
        if (i10 != 2) {
            return false;
        }
        long readLong = parcel.readLong();
        zzaw.zzc(parcel);
        zze(parcel.readString(), parcel.readString(), (Bundle) zzaw.zza(parcel, Bundle.CREATOR), readLong);
        parcel2.writeNoException();
        return true;
    }
}
