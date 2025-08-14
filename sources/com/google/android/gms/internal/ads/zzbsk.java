package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.IInterface;

public final class zzbsk extends zzatw implements zzbsl {
    public static zzbsl zzb(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.ads.internal.purchase.client.IInAppPurchaseListener");
        if (queryLocalInterface instanceof zzbsl) {
            return (zzbsl) queryLocalInterface;
        }
        return new zzbsj(iBinder);
    }
}
