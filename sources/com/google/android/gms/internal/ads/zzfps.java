package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;

public final class zzfps extends zzatv implements zzfpu {
    zzfps(IBinder iBinder) {
        super(iBinder, "com.google.android.play.core.lmd.protocol.ILmdOverlayService");
    }

    public final void zze(Bundle bundle, zzfpw zzfpw) throws RemoteException {
        Parcel zza = zza();
        zzatx.zzd(zza, bundle);
        zzatx.zzf(zza, zzfpw);
        zzbi(2, zza);
    }

    public final void zzf(String str, Bundle bundle, zzfpw zzfpw) throws RemoteException {
        Parcel zza = zza();
        zza.writeString(str);
        zzatx.zzd(zza, bundle);
        zzatx.zzf(zza, zzfpw);
        zzbi(1, zza);
    }

    public final void zzg(Bundle bundle, zzfpw zzfpw) throws RemoteException {
        Parcel zza = zza();
        zzatx.zzd(zza, bundle);
        zzatx.zzf(zza, zzfpw);
        zzbi(3, zza);
    }
}
