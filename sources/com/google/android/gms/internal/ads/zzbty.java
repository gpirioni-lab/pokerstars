package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;

public abstract class zzbty extends zzatw implements zzbtz {
    public zzbty() {
        super("com.google.android.gms.ads.internal.request.IAdRequestService");
    }

    /* access modifiers changed from: protected */
    public final boolean zzbJ(int i10, Parcel parcel, Parcel parcel2, int i11) throws RemoteException {
        zzbuj zzbuj = null;
        if (i10 == 1) {
            zzbto zzbto = (zzbto) zzatx.zza(parcel, zzbto.CREATOR);
            zzatx.zzc(parcel);
            parcel2.writeNoException();
            zzatx.zze(parcel2, (Parcelable) null);
        } else if (i10 == 2) {
            zzbto zzbto2 = (zzbto) zzatx.zza(parcel, zzbto.CREATOR);
            IBinder readStrongBinder = parcel.readStrongBinder();
            if (readStrongBinder != null) {
                IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.ads.internal.request.IAdResponseListener");
                if (queryLocalInterface instanceof zzbua) {
                    zzbua zzbua = (zzbua) queryLocalInterface;
                }
            }
            zzatx.zzc(parcel);
            parcel2.writeNoException();
        } else if (i10 == 4) {
            zzbun zzbun = (zzbun) zzatx.zza(parcel, zzbun.CREATOR);
            IBinder readStrongBinder2 = parcel.readStrongBinder();
            if (readStrongBinder2 != null) {
                IInterface queryLocalInterface2 = readStrongBinder2.queryLocalInterface("com.google.android.gms.ads.internal.request.INonagonStreamingResponseListener");
                if (queryLocalInterface2 instanceof zzbuj) {
                    zzbuj = (zzbuj) queryLocalInterface2;
                } else {
                    zzbuj = new zzbuh(readStrongBinder2);
                }
            }
            zzatx.zzc(parcel);
            zzg(zzbun, zzbuj);
            parcel2.writeNoException();
        } else if (i10 == 5) {
            zzbun zzbun2 = (zzbun) zzatx.zza(parcel, zzbun.CREATOR);
            IBinder readStrongBinder3 = parcel.readStrongBinder();
            if (readStrongBinder3 != null) {
                IInterface queryLocalInterface3 = readStrongBinder3.queryLocalInterface("com.google.android.gms.ads.internal.request.INonagonStreamingResponseListener");
                if (queryLocalInterface3 instanceof zzbuj) {
                    zzbuj = (zzbuj) queryLocalInterface3;
                } else {
                    zzbuj = new zzbuh(readStrongBinder3);
                }
            }
            zzatx.zzc(parcel);
            zzf(zzbun2, zzbuj);
            parcel2.writeNoException();
        } else if (i10 == 6) {
            zzbun zzbun3 = (zzbun) zzatx.zza(parcel, zzbun.CREATOR);
            IBinder readStrongBinder4 = parcel.readStrongBinder();
            if (readStrongBinder4 != null) {
                IInterface queryLocalInterface4 = readStrongBinder4.queryLocalInterface("com.google.android.gms.ads.internal.request.INonagonStreamingResponseListener");
                if (queryLocalInterface4 instanceof zzbuj) {
                    zzbuj = (zzbuj) queryLocalInterface4;
                } else {
                    zzbuj = new zzbuh(readStrongBinder4);
                }
            }
            zzatx.zzc(parcel);
            zze(zzbun3, zzbuj);
            parcel2.writeNoException();
        } else if (i10 != 7) {
            return false;
        } else {
            String readString = parcel.readString();
            IBinder readStrongBinder5 = parcel.readStrongBinder();
            if (readStrongBinder5 != null) {
                IInterface queryLocalInterface5 = readStrongBinder5.queryLocalInterface("com.google.android.gms.ads.internal.request.INonagonStreamingResponseListener");
                if (queryLocalInterface5 instanceof zzbuj) {
                    zzbuj = (zzbuj) queryLocalInterface5;
                } else {
                    zzbuj = new zzbuh(readStrongBinder5);
                }
            }
            zzatx.zzc(parcel);
            zzh(readString, zzbuj);
            parcel2.writeNoException();
        }
        return true;
    }
}
