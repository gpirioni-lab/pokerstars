package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;

public final class zzbgb extends zzatv implements zzbgd {
    zzbgb(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.formats.client.IOnCustomTemplateAdLoadedListener");
    }

    public final void zze(zzbfq zzbfq) throws RemoteException {
        Parcel zza = zza();
        zzatx.zzf(zza, zzbfq);
        zzbh(1, zza);
    }
}
