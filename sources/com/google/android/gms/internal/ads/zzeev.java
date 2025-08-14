package com.google.android.gms.internal.ads;

import android.os.RemoteException;
import com.google.android.gms.ads.internal.client.zzdq;

public final /* synthetic */ class zzeev implements zzcsc {
    public final /* synthetic */ zzedq zza;

    public /* synthetic */ zzeev(zzedq zzedq) {
        this.zza = zzedq;
    }

    public final zzdq zza() {
        try {
            return ((zzbqc) this.zza.zzb).zze();
        } catch (RemoteException e10) {
            throw new zzfcf(e10);
        }
    }
}
