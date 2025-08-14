package com.google.android.gms.internal.ads;

import androidx.annotation.NonNull;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.internal.BaseGmsClient;

final class zzbkm implements BaseGmsClient.BaseOnConnectionFailedListener {
    final /* synthetic */ zzcas zza;

    zzbkm(zzbkn zzbkn, zzcas zzcas) {
        this.zza = zzcas;
    }

    public final void onConnectionFailed(@NonNull ConnectionResult connectionResult) {
        this.zza.zzd(new RuntimeException("Connection failed."));
    }
}
