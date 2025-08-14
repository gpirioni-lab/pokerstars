package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.os.DeadObjectException;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.BaseGmsClient;

final class zzbkl implements BaseGmsClient.BaseConnectionCallbacks {
    final /* synthetic */ zzcas zza;
    final /* synthetic */ zzbkn zzb;

    zzbkl(zzbkn zzbkn, zzcas zzcas) {
        this.zzb = zzbkn;
        this.zza = zzcas;
    }

    public final void onConnected(@Nullable Bundle bundle) {
        try {
            this.zza.zzc(this.zzb.zza.zzp());
        } catch (DeadObjectException e10) {
            this.zza.zzd(e10);
        }
    }

    public final void onConnectionSuspended(int i10) {
        zzcas zzcas = this.zza;
        zzcas.zzd(new RuntimeException("onConnectionSuspended: " + i10));
    }
}
