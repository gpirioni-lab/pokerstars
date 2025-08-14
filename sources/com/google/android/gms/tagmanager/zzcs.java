package com.google.android.gms.tagmanager;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.internal.gtm.zzau;
import com.google.android.gms.internal.gtm.zzaw;
import com.google.android.gms.internal.gtm.zzhl;
import com.google.android.gms.internal.gtm.zzhm;

public final class zzcs extends zzau implements zzcu {
    zzcs(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.tagmanager.ITagManagerServiceProvider");
    }

    public final zzhm getService(IObjectWrapper iObjectWrapper, zzco zzco, zzcf zzcf) throws RemoteException {
        Parcel zza = zza();
        zzaw.zze(zza, iObjectWrapper);
        zzaw.zze(zza, zzco);
        zzaw.zze(zza, zzcf);
        Parcel zzk = zzk(1, zza);
        zzhm zzb = zzhl.zzb(zzk.readStrongBinder());
        zzk.recycle();
        return zzb;
    }
}
