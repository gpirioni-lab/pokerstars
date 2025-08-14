package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;

public final class zzbfv extends zzatv implements zzbfx {
    zzbfv(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.formats.client.IOnContentAdLoadedListener");
    }

    public final void zze(zzbfn zzbfn) throws RemoteException {
        Parcel zza = zza();
        zzatx.zzf(zza, zzbfn);
        zzbh(1, zza);
    }
}
