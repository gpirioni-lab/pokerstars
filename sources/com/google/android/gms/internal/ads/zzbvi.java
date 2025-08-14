package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.IInterface;

public abstract class zzbvi extends zzatw implements zzbvj {
    public static zzbvj zzb(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.ads.internal.reward.client.IRewardedVideoAdListener");
        if (queryLocalInterface instanceof zzbvj) {
            return (zzbvj) queryLocalInterface;
        }
        return new zzbvh(iBinder);
    }
}
