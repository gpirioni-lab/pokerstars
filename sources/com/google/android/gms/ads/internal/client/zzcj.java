package com.google.android.gms.ads.internal.client;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.internal.ads.zzatv;
import com.google.android.gms.internal.ads.zzatx;
import com.google.android.gms.internal.ads.zzboe;
import com.google.android.gms.internal.ads.zzbof;

public final class zzcj extends zzatv implements zzcl {
    zzcj(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.client.ILiteSdkInfo");
    }

    public final zzbof getAdapterCreator() throws RemoteException {
        Parcel zzbg = zzbg(2, zza());
        zzbof zzf = zzboe.zzf(zzbg.readStrongBinder());
        zzbg.recycle();
        return zzf;
    }

    public final zzen getLiteSdkVersion() throws RemoteException {
        Parcel zzbg = zzbg(1, zza());
        zzen zzen = (zzen) zzatx.zza(zzbg, zzen.CREATOR);
        zzbg.recycle();
        return zzen;
    }
}
