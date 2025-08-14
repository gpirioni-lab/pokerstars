package com.google.android.gms.internal.ads;

import android.os.RemoteException;
import com.google.android.gms.ads.internal.client.zze;

final class zzegm extends zzbpv {
    final /* synthetic */ zzegn zza;
    private final zzedq zzb;

    /* synthetic */ zzegm(zzegn zzegn, zzedq zzedq, zzegl zzegl) {
        this.zza = zzegn;
        this.zzb = zzedq;
    }

    public final void zze(String str) throws RemoteException {
        ((zzefj) this.zzb.zzc).zzi(0, str);
    }

    public final void zzf(zze zze) throws RemoteException {
        ((zzefj) this.zzb.zzc).zzh(zze);
    }

    public final void zzg(zzbou zzbou) throws RemoteException {
        this.zza.zzc = zzbou;
        ((zzefj) this.zzb.zzc).zzo();
    }
}
