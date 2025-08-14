package com.google.android.gms.internal.ads;

import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.ads.internal.client.zze;
import com.google.android.gms.dynamic.IObjectWrapper;

public abstract class zzbpp extends zzatw implements zzbpq {
    public zzbpp() {
        super("com.google.android.gms.ads.internal.mediation.client.rtb.IBannerCallback");
    }

    /* access modifiers changed from: protected */
    public final boolean zzbJ(int i10, Parcel parcel, Parcel parcel2, int i11) throws RemoteException {
        if (i10 == 1) {
            IObjectWrapper asInterface = IObjectWrapper.Stub.asInterface(parcel.readStrongBinder());
            zzatx.zzc(parcel);
            zzg(asInterface);
        } else if (i10 == 2) {
            String readString = parcel.readString();
            zzatx.zzc(parcel);
            zze(readString);
        } else if (i10 == 3) {
            zzatx.zzc(parcel);
            zzf((zze) zzatx.zza(parcel, zze.CREATOR));
        } else if (i10 != 4) {
            return false;
        } else {
            zzboo zzb = zzbon.zzb(parcel.readStrongBinder());
            zzatx.zzc(parcel);
            zzh(zzb);
        }
        parcel2.writeNoException();
        return true;
    }
}
