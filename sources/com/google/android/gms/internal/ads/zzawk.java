package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.os.DeadObjectException;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.BaseGmsClient;

final class zzawk implements BaseGmsClient.BaseConnectionCallbacks {
    final /* synthetic */ zzawm zza;

    zzawk(zzawm zzawm) {
        this.zza = zzawm;
    }

    public final void onConnected(@Nullable Bundle bundle) {
        synchronized (this.zza.zzc) {
            try {
                zzawm zzawm = this.zza;
                if (zzawm.zzd != null) {
                    zzawm.zzf = zzawm.zzd.zzq();
                }
            } catch (DeadObjectException e10) {
                zzcaa.zzh("Unable to obtain a cache service instance.", e10);
                zzawm.zzh(this.zza);
            }
            this.zza.zzc.notifyAll();
        }
    }

    public final void onConnectionSuspended(int i10) {
        synchronized (this.zza.zzc) {
            this.zza.zzf = null;
            this.zza.zzc.notifyAll();
        }
    }
}
