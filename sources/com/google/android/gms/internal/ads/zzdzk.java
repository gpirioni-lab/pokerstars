package com.google.android.gms.internal.ads;

import android.os.ParcelFileDescriptor;
import android.os.RemoteException;
import com.google.android.gms.ads.internal.util.zzaz;
import com.google.android.gms.ads.internal.util.zze;

final class zzdzk implements zzfya {
    final /* synthetic */ zzbuj zza;

    zzdzk(zzdzo zzdzo, zzbuj zzbuj) {
        this.zza = zzbuj;
    }

    public final void zza(Throwable th2) {
        try {
            this.zza.zze(zzaz.zzb(th2));
        } catch (RemoteException e10) {
            zze.zzb("Service can't call client", e10);
        }
    }

    public final /* bridge */ /* synthetic */ void zzb(Object obj) {
        try {
            this.zza.zzf((ParcelFileDescriptor) obj);
        } catch (RemoteException e10) {
            zze.zzb("Service can't call client", e10);
        }
    }
}
