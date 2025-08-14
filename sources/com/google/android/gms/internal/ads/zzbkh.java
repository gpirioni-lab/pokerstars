package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;

public final class zzbkh extends zzatv {
    zzbkh(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.httpcache.IHttpAssetsCacheService");
    }

    public final void zze(zzbkb zzbkb, zzbkg zzbkg) throws RemoteException {
        Parcel zza = zza();
        zzatx.zzd(zza, zzbkb);
        zzatx.zzf(zza, zzbkg);
        zzbi(2, zza);
    }
}
