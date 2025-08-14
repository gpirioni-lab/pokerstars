package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.IInterface;

public abstract class zzatz extends zzatw implements zzaua {
    public static zzaua zzb(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.ads.clearcut.IClearcut");
        if (queryLocalInterface instanceof zzaua) {
            return (zzaua) queryLocalInterface;
        }
        return new zzaty(iBinder);
    }
}
