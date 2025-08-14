package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;

public final class zzbfy extends zzatv implements zzbga {
    zzbfy(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.formats.client.IOnCustomClickListener");
    }

    public final void zze(zzbfq zzbfq, String str) throws RemoteException {
        Parcel zza = zza();
        zzatx.zzf(zza, zzbfq);
        zza.writeString(str);
        zzbh(1, zza);
    }
}
