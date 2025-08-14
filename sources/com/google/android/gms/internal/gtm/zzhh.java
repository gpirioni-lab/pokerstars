package com.google.android.gms.internal.gtm;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;

public final class zzhh extends zzau implements zzhj {
    zzhh(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.tagmanager.internal.ITagManagerLoadContainerCallback");
    }

    public final void zze(boolean z10, String str) throws RemoteException {
        Parcel zza = zza();
        int i10 = zzaw.zza;
        zza.writeInt(z10 ? 1 : 0);
        zza.writeString(str);
        zzm(1, zza);
    }
}
