package com.google.android.gms.tagmanager;

import android.content.Intent;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.internal.gtm.zzau;
import com.google.android.gms.internal.gtm.zzaw;

public final class zzcp extends zzau implements zzcr {
    zzcp(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.tagmanager.ITagManagerApi");
    }

    public final void initialize(IObjectWrapper iObjectWrapper, zzco zzco, zzcf zzcf) throws RemoteException {
        Parcel zza = zza();
        zzaw.zze(zza, iObjectWrapper);
        zzaw.zze(zza, zzco);
        zzaw.zze(zza, zzcf);
        zzl(1, zza);
    }

    public final void preview(Intent intent, IObjectWrapper iObjectWrapper) throws RemoteException {
        throw null;
    }

    public final void previewIntent(Intent intent, IObjectWrapper iObjectWrapper, IObjectWrapper iObjectWrapper2, zzco zzco, zzcf zzcf) throws RemoteException {
        Parcel zza = zza();
        zzaw.zzd(zza, intent);
        zzaw.zze(zza, iObjectWrapper);
        zzaw.zze(zza, iObjectWrapper2);
        zzaw.zze(zza, zzco);
        zzaw.zze(zza, zzcf);
        zzl(3, zza);
    }
}
