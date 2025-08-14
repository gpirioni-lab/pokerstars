package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import androidx.annotation.Nullable;
import com.google.android.gms.dynamic.ObjectWrapper;

public final class zzbwi {
    @Nullable
    public static final zzbvw zza(Context context, String str, zzbof zzbof) {
        zzbvw zzbvu;
        try {
            IBinder zze = ((zzbwa) zzcae.zzb(context, "com.google.android.gms.ads.rewarded.ChimeraRewardedAdCreatorImpl", zzbwh.zza)).zze(ObjectWrapper.wrap(context), str, zzbof, 233012000);
            if (zze == null) {
                return null;
            }
            IInterface queryLocalInterface = zze.queryLocalInterface("com.google.android.gms.ads.internal.rewarded.client.IRewardedAd");
            if (queryLocalInterface instanceof zzbvw) {
                zzbvu = (zzbvw) queryLocalInterface;
            } else {
                zzbvu = new zzbvu(zze);
            }
            return zzbvu;
        } catch (RemoteException | zzcad e10) {
            zzcaa.zzl("#007 Could not call remote method.", e10);
            return null;
        }
    }
}
