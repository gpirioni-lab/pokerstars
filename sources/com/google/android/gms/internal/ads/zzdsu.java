package com.google.android.gms.internal.ads;

import android.os.RemoteException;
import com.google.android.gms.ads.internal.client.zze;

final class zzdsu extends zzbwc {
    final /* synthetic */ zzdsw zza;

    zzdsu(zzdsw zzdsw) {
        this.zza = zzdsw;
    }

    public final void zze(int i10) throws RemoteException {
        zzdsw zzdsw = this.zza;
        zzdsw.zzb.zzm(zzdsw.zza, i10);
    }

    public final void zzf(zze zze) throws RemoteException {
        zzdsw zzdsw = this.zza;
        zzdsw.zzb.zzm(zzdsw.zza, zze.zza);
    }

    public final void zzg() throws RemoteException {
        zzdsw zzdsw = this.zza;
        zzdsw.zzb.zzp(zzdsw.zza);
    }
}
