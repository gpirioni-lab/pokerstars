package com.google.android.gms.internal.ads;

import androidx.annotation.NonNull;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.internal.BaseGmsClient;

final class zzawl implements BaseGmsClient.BaseOnConnectionFailedListener {
    final /* synthetic */ zzawm zza;

    zzawl(zzawm zzawm) {
        this.zza = zzawm;
    }

    public final void onConnectionFailed(@NonNull ConnectionResult connectionResult) {
        synchronized (this.zza.zzc) {
            this.zza.zzf = null;
            zzawm zzawm = this.zza;
            if (zzawm.zzd != null) {
                zzawm.zzd = null;
            }
            this.zza.zzc.notifyAll();
        }
    }
}
