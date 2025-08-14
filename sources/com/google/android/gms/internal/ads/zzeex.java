package com.google.android.gms.internal.ads;

import android.os.RemoteException;
import android.view.View;
import com.google.android.gms.ads.internal.client.zze;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.dynamic.ObjectWrapper;

final class zzeex extends zzbpp {
    final /* synthetic */ zzeey zza;
    private final zzedq zzb;

    /* synthetic */ zzeex(zzeey zzeey, zzedq zzedq, zzeew zzeew) {
        this.zza = zzeey;
        this.zzb = zzedq;
    }

    public final void zze(String str) throws RemoteException {
        ((zzefj) this.zzb.zzc).zzi(0, str);
    }

    public final void zzf(zze zze) throws RemoteException {
        ((zzefj) this.zzb.zzc).zzh(zze);
    }

    public final void zzg(IObjectWrapper iObjectWrapper) throws RemoteException {
        this.zza.zzc = (View) ObjectWrapper.unwrap(iObjectWrapper);
        ((zzefj) this.zzb.zzc).zzo();
    }

    public final void zzh(zzboo zzboo) throws RemoteException {
        this.zza.zzd = zzboo;
        ((zzefj) this.zzb.zzc).zzo();
    }
}
