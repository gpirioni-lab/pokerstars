package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

public abstract class zzbuc extends zzatw implements zzbud {
    public zzbuc() {
        super("com.google.android.gms.ads.internal.request.IAdsService");
    }

    /* access modifiers changed from: protected */
    public final boolean zzbJ(int i10, Parcel parcel, Parcel parcel2, int i11) throws RemoteException {
        zzbug zzbug = null;
        if (i10 == 1) {
            zzbtr zzbtr = (zzbtr) zzatx.zza(parcel, zzbtr.CREATOR);
            IBinder readStrongBinder = parcel.readStrongBinder();
            if (readStrongBinder != null) {
                IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.ads.internal.request.IAdsServiceResponseListener");
                if (queryLocalInterface instanceof zzbug) {
                    zzbug = (zzbug) queryLocalInterface;
                } else {
                    zzbug = new zzbue(readStrongBinder);
                }
            }
            zzatx.zzc(parcel);
            zzf(zzbtr, zzbug);
        } else if (i10 == 2) {
            zzbtr zzbtr2 = (zzbtr) zzatx.zza(parcel, zzbtr.CREATOR);
            IBinder readStrongBinder2 = parcel.readStrongBinder();
            if (readStrongBinder2 != null) {
                IInterface queryLocalInterface2 = readStrongBinder2.queryLocalInterface("com.google.android.gms.ads.internal.request.IAdsServiceResponseListener");
                if (queryLocalInterface2 instanceof zzbug) {
                    zzbug zzbug2 = (zzbug) queryLocalInterface2;
                }
            }
            zzatx.zzc(parcel);
        } else if (i10 != 3) {
            return false;
        } else {
            zzbtv zzbtv = (zzbtv) zzatx.zza(parcel, zzbtv.CREATOR);
            IBinder readStrongBinder3 = parcel.readStrongBinder();
            if (readStrongBinder3 != null) {
                IInterface queryLocalInterface3 = readStrongBinder3.queryLocalInterface("com.google.android.gms.ads.internal.request.IAdsServiceResponseListener");
                if (queryLocalInterface3 instanceof zzbug) {
                    zzbug = (zzbug) queryLocalInterface3;
                } else {
                    zzbug = new zzbue(readStrongBinder3);
                }
            }
            zzatx.zzc(parcel);
            zze(zzbtv, zzbug);
        }
        parcel2.writeNoException();
        return true;
    }
}
