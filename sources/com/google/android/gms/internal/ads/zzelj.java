package com.google.android.gms.internal.ads;

import android.os.RemoteException;
import com.google.android.gms.ads.internal.client.zze;

public final /* synthetic */ class zzelj implements zzcwl {
    public final /* synthetic */ zzekx zza;
    public final /* synthetic */ zzblj zzb;

    public /* synthetic */ zzelj(zzekx zzekx, zzblj zzblj) {
        this.zza = zzekx;
        this.zzb = zzblj;
    }

    public final void zzbF(zze zze) {
        zzekx zzekx = this.zza;
        zzblj zzblj = this.zzb;
        zzekx.zzbF(zze);
        if (zzblj != null) {
            try {
                zzblj.zzf(zze);
            } catch (RemoteException e10) {
                zzcaa.zzl("#007 Could not call remote method.", e10);
            }
        }
        if (zzblj != null) {
            try {
                zzblj.zze(zze.zza);
            } catch (RemoteException e11) {
                zzcaa.zzl("#007 Could not call remote method.", e11);
            }
        }
    }
}
