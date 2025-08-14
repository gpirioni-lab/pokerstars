package com.google.android.gms.internal.ads;

import android.os.Parcel;
import android.os.ParcelFileDescriptor;
import android.os.RemoteException;

public abstract class zzbkf extends zzatw implements zzbkg {
    public zzbkf() {
        super("com.google.android.gms.ads.internal.httpcache.IHttpAssetsCacheCallback");
    }

    /* access modifiers changed from: protected */
    public final boolean zzbJ(int i10, Parcel parcel, Parcel parcel2, int i11) throws RemoteException {
        if (i10 != 1) {
            return false;
        }
        zzatx.zzc(parcel);
        zzb((ParcelFileDescriptor) zzatx.zza(parcel, ParcelFileDescriptor.CREATOR));
        return true;
    }
}
