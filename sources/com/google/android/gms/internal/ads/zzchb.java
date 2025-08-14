package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.IInterface;

public abstract class zzchb extends zzatw implements zzchc {
    public static zzchc zzb(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.ads.measurement.IMeasurementManager");
        if (queryLocalInterface instanceof zzchc) {
            return (zzchc) queryLocalInterface;
        }
        return new zzcha(iBinder);
    }
}
