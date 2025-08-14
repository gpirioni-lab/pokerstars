package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

public abstract class zzboe extends zzatw implements zzbof {
    public zzboe() {
        super("com.google.android.gms.ads.internal.mediation.client.IAdapterCreator");
    }

    public static zzbof zzf(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.IAdapterCreator");
        if (queryLocalInterface instanceof zzbof) {
            return (zzbof) queryLocalInterface;
        }
        return new zzbod(iBinder);
    }

    /* access modifiers changed from: protected */
    public final boolean zzbJ(int i10, Parcel parcel, Parcel parcel2, int i11) throws RemoteException {
        if (i10 == 1) {
            String readString = parcel.readString();
            zzatx.zzc(parcel);
            zzboi zzb = zzb(readString);
            parcel2.writeNoException();
            zzatx.zzf(parcel2, zzb);
        } else if (i10 == 2) {
            String readString2 = parcel.readString();
            zzatx.zzc(parcel);
            boolean zze = zze(readString2);
            parcel2.writeNoException();
            parcel2.writeInt(zze ? 1 : 0);
        } else if (i10 == 3) {
            String readString3 = parcel.readString();
            zzatx.zzc(parcel);
            zzbqc zzc = zzc(readString3);
            parcel2.writeNoException();
            zzatx.zzf(parcel2, zzc);
        } else if (i10 != 4) {
            return false;
        } else {
            String readString4 = parcel.readString();
            zzatx.zzc(parcel);
            boolean zzd = zzd(readString4);
            parcel2.writeNoException();
            parcel2.writeInt(zzd ? 1 : 0);
        }
        return true;
    }
}
