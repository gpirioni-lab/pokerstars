package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;

public abstract class zzfpv extends zzatw implements zzfpw {
    public zzfpv() {
        super("com.google.android.play.core.lmd.protocol.ILmdOverlayServiceListener");
    }

    /* access modifiers changed from: protected */
    public final boolean zzbJ(int i10, Parcel parcel, Parcel parcel2, int i11) throws RemoteException {
        if (i10 != 1) {
            return false;
        }
        zzatx.zzc(parcel);
        zzb((Bundle) zzatx.zza(parcel, Bundle.CREATOR));
        return true;
    }
}
