package com.google.android.gms.internal.ads;

import android.os.Binder;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.internal.BaseGmsClient;

public abstract class zzdws implements BaseGmsClient.BaseConnectionCallbacks, BaseGmsClient.BaseOnConnectionFailedListener {
    protected final zzcas zza = new zzcas();
    protected final Object zzb = new Object();
    protected boolean zzc = false;
    protected boolean zzd = false;
    protected zzbun zze;
    @VisibleForTesting
    protected zzbtn zzf;

    public void onConnectionFailed(@NonNull ConnectionResult connectionResult) {
        zzcaa.zze("Disconnected from remote ad request service.");
        this.zza.zzd(new zzdxh(1));
    }

    public final void onConnectionSuspended(int i10) {
        zzcaa.zze("Cannot connect to remote service, fallback to local instance.");
    }

    /* access modifiers changed from: protected */
    public final void zza() {
        synchronized (this.zzb) {
            this.zzd = true;
            if (this.zzf.isConnected() || this.zzf.isConnecting()) {
                this.zzf.disconnect();
            }
            Binder.flushPendingCommands();
        }
    }
}
