package com.google.android.gms.internal.ads;

import android.os.Bundle;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.BaseGmsClient;
import com.google.common.util.concurrent.ListenableFuture;

final class zzawy implements BaseGmsClient.BaseConnectionCallbacks {
    public static final /* synthetic */ int zzd = 0;
    final /* synthetic */ zzawq zza;
    final /* synthetic */ zzcas zzb;
    final /* synthetic */ zzaxa zzc;

    zzawy(zzaxa zzaxa, zzawq zzawq, zzcas zzcas) {
        this.zzc = zzaxa;
        this.zza = zzawq;
        this.zzb = zzcas;
    }

    public final void onConnected(@Nullable Bundle bundle) {
        synchronized (this.zzc.zzd) {
            zzaxa zzaxa = this.zzc;
            if (!zzaxa.zzb) {
                zzaxa.zzb = true;
                zzawp zza2 = this.zzc.zza;
                if (zza2 != null) {
                    ListenableFuture zza3 = zzcan.zza.zza(new zzawv(this, zza2, this.zza, this.zzb));
                    zzcas zzcas = this.zzb;
                    zzcas.addListener(new zzaww(zzcas, zza3), zzcan.zzf);
                }
            }
        }
    }

    public final void onConnectionSuspended(int i10) {
    }
}
