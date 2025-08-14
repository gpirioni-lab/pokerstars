package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;

public abstract class zzbyn extends zzatw implements zzbyo {
    public zzbyn() {
        super("com.google.android.gms.ads.internal.signals.ISignalCallback");
    }

    /* access modifiers changed from: protected */
    public final boolean zzbJ(int i10, Parcel parcel, Parcel parcel2, int i11) throws RemoteException {
        if (i10 == 1) {
            parcel.readString();
            parcel.readString();
            zzatx.zzc(parcel);
        } else if (i10 == 2) {
            String readString = parcel.readString();
            zzatx.zzc(parcel);
            zzb(readString);
        } else if (i10 != 3) {
            return false;
        } else {
            zzatx.zzc(parcel);
            zzc(parcel.readString(), parcel.readString(), (Bundle) zzatx.zza(parcel, Bundle.CREATOR));
        }
        parcel2.writeNoException();
        return true;
    }
}
