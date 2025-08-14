package com.google.android.gms.internal.ads;

import androidx.annotation.NonNull;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.internal.BaseGmsClient;

final class zzawz implements BaseGmsClient.BaseOnConnectionFailedListener {
    final /* synthetic */ zzcas zza;
    final /* synthetic */ zzaxa zzb;

    zzawz(zzaxa zzaxa, zzcas zzcas) {
        this.zzb = zzaxa;
        this.zza = zzcas;
    }

    public final void onConnectionFailed(@NonNull ConnectionResult connectionResult) {
        synchronized (this.zzb.zzd) {
            this.zza.zzd(new RuntimeException("Connection failed."));
        }
    }
}
