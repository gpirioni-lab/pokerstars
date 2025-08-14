package com.google.android.gms.internal.gtm;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;

public final class zzhk extends zzau implements zzhm {
    zzhk(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.tagmanager.internal.ITagManagerService");
    }

    public final void zze() throws RemoteException {
        zzl(102, zza());
    }

    public final void zzf(String str, Bundle bundle, String str2, long j10, boolean z10) throws RemoteException {
        Parcel zza = zza();
        zza.writeString(str);
        zzaw.zzd(zza, bundle);
        zza.writeString(str2);
        zza.writeLong(j10);
        zza.writeInt(z10 ? 1 : 0);
        zzl(101, zza);
    }

    public final void zzg(String str, String str2, String str3) throws RemoteException {
        throw null;
    }

    public final void zzh(String str, String str2, String str3, zzhj zzhj) throws RemoteException {
        Parcel zza = zza();
        zza.writeString(str);
        zza.writeString(str2);
        zza.writeString((String) null);
        zzaw.zze(zza, zzhj);
        zzl(2, zza);
    }

    public final void zzi() throws RemoteException {
        zzl(3, zza());
    }
}
