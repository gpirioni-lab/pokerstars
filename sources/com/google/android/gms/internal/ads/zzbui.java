package com.google.android.gms.internal.ads;

import android.os.Parcel;
import android.os.ParcelFileDescriptor;
import android.os.RemoteException;
import com.google.android.gms.ads.internal.util.zzaz;

public abstract class zzbui extends zzatw implements zzbuj {
    public zzbui() {
        super("com.google.android.gms.ads.internal.request.INonagonStreamingResponseListener");
    }

    /* access modifiers changed from: protected */
    public final boolean zzbJ(int i10, Parcel parcel, Parcel parcel2, int i11) throws RemoteException {
        if (i10 == 1) {
            zzatx.zzc(parcel);
            zzf((ParcelFileDescriptor) zzatx.zza(parcel, ParcelFileDescriptor.CREATOR));
        } else if (i10 != 2) {
            return false;
        } else {
            zzatx.zzc(parcel);
            zze((zzaz) zzatx.zza(parcel, zzaz.CREATOR));
        }
        parcel2.writeNoException();
        return true;
    }
}
