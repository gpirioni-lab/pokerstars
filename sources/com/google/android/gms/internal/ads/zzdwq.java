package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Bundle;
import android.os.RemoteException;
import androidx.annotation.NonNull;
import com.google.android.gms.ads.internal.zzt;
import com.google.android.gms.common.ConnectionResult;

public final class zzdwq extends zzdws {
    public zzdwq(Context context) {
        this.zzf = new zzbtn(context, zzt.zzt().zzb(), this, this);
    }

    public final void onConnected(Bundle bundle) {
        synchronized (this.zzb) {
            if (!this.zzd) {
                this.zzd = true;
                try {
                    this.zzf.zzp().zzg(this.zze, new zzdwr(this));
                } catch (RemoteException | IllegalArgumentException unused) {
                    this.zza.zzd(new zzdxh(1));
                } catch (Throwable th2) {
                    zzt.zzo().zzu(th2, "RemoteAdRequestClientTask.onConnected");
                    this.zza.zzd(new zzdxh(1));
                }
            }
        }
    }

    public final void onConnectionFailed(@NonNull ConnectionResult connectionResult) {
        zzcaa.zze("Cannot connect to remote service, fallback to local instance.");
        this.zza.zzd(new zzdxh(1));
    }
}
