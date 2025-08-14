package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Bundle;
import android.os.RemoteException;
import com.google.android.gms.ads.internal.zzt;
import com.google.common.util.concurrent.ListenableFuture;

public final class zzdwu extends zzdws {
    zzdwu(Context context) {
        this.zzf = new zzbtn(context, zzt.zzt().zzb(), this, this);
    }

    public final void onConnected(Bundle bundle) {
        synchronized (this.zzb) {
            if (!this.zzd) {
                this.zzd = true;
                try {
                    this.zzf.zzp().zzf(this.zze, new zzdwr(this));
                } catch (RemoteException | IllegalArgumentException unused) {
                    this.zza.zzd(new zzdxh(1));
                } catch (Throwable th2) {
                    zzt.zzo().zzu(th2, "RemoteSignalsClientTask.onConnected");
                    this.zza.zzd(new zzdxh(1));
                }
            }
        }
    }

    public final ListenableFuture zzb(zzbun zzbun) {
        synchronized (this.zzb) {
            if (this.zzc) {
                zzcas zzcas = this.zza;
                return zzcas;
            }
            this.zzc = true;
            this.zze = zzbun;
            this.zzf.checkAvailabilityAndConnect();
            this.zza.addListener(new zzdwt(this), zzcan.zzf);
            zzcas zzcas2 = this.zza;
            return zzcas2;
        }
    }
}
