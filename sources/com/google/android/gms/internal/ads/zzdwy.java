package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Bundle;
import android.os.RemoteException;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.ads.internal.zzt;
import com.google.android.gms.common.ConnectionResult;
import com.google.common.util.concurrent.ListenableFuture;

public final class zzdwy extends zzdws {
    private String zzg;
    private int zzh = 1;

    zzdwy(Context context) {
        this.zzf = new zzbtn(context, zzt.zzt().zzb(), this, this);
    }

    public final void onConnected(@Nullable Bundle bundle) {
        synchronized (this.zzb) {
            if (!this.zzd) {
                this.zzd = true;
                try {
                    int i10 = this.zzh;
                    if (i10 == 2) {
                        this.zzf.zzp().zze(this.zze, new zzdwr(this));
                    } else if (i10 == 3) {
                        this.zzf.zzp().zzh(this.zzg, new zzdwr(this));
                    } else {
                        this.zza.zzd(new zzdxh(1));
                    }
                } catch (RemoteException | IllegalArgumentException unused) {
                    this.zza.zzd(new zzdxh(1));
                } catch (Throwable th2) {
                    zzt.zzo().zzu(th2, "RemoteUrlAndCacheKeyClientTask.onConnected");
                    this.zza.zzd(new zzdxh(1));
                }
            }
        }
    }

    public final void onConnectionFailed(@NonNull ConnectionResult connectionResult) {
        zzcaa.zze("Cannot connect to remote service, fallback to local instance.");
        this.zza.zzd(new zzdxh(1));
    }

    public final ListenableFuture zzb(zzbun zzbun) {
        synchronized (this.zzb) {
            int i10 = this.zzh;
            if (i10 != 1 && i10 != 2) {
                ListenableFuture zzg2 = zzfye.zzg(new zzdxh(2));
                return zzg2;
            } else if (this.zzc) {
                zzcas zzcas = this.zza;
                return zzcas;
            } else {
                this.zzh = 2;
                this.zzc = true;
                this.zze = zzbun;
                this.zzf.checkAvailabilityAndConnect();
                this.zza.addListener(new zzdwx(this), zzcan.zzf);
                zzcas zzcas2 = this.zza;
                return zzcas2;
            }
        }
    }

    public final ListenableFuture zzc(String str) {
        synchronized (this.zzb) {
            int i10 = this.zzh;
            if (i10 != 1 && i10 != 3) {
                ListenableFuture zzg2 = zzfye.zzg(new zzdxh(2));
                return zzg2;
            } else if (this.zzc) {
                zzcas zzcas = this.zza;
                return zzcas;
            } else {
                this.zzh = 3;
                this.zzc = true;
                this.zzg = str;
                this.zzf.checkAvailabilityAndConnect();
                this.zza.addListener(new zzdww(this), zzcan.zzf);
                zzcas zzcas2 = this.zza;
                return zzcas2;
            }
        }
    }
}
