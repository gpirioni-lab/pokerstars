package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.IInterface;

public abstract class zzfpt extends zzatw implements zzfpu {
    public static zzfpu zzb(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.play.core.lmd.protocol.ILmdOverlayService");
        if (queryLocalInterface instanceof zzfpu) {
            return (zzfpu) queryLocalInterface;
        }
        return new zzfps(iBinder);
    }
}
