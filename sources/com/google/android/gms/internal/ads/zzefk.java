package com.google.android.gms.internal.ads;

import android.os.RemoteException;
import com.google.android.gms.dynamic.IObjectWrapper;

public final class zzefk extends zzbvn implements zzcxs {
    private zzbvo zza;
    private zzcxr zzb;
    private zzdeh zzc;

    public final synchronized void zza(zzcxr zzcxr) {
        this.zzb = zzcxr;
    }

    public final synchronized void zzc(zzbvo zzbvo) {
        this.zza = zzbvo;
    }

    public final synchronized void zzd(zzdeh zzdeh) {
        this.zzc = zzdeh;
    }

    public final synchronized void zze(IObjectWrapper iObjectWrapper) throws RemoteException {
        zzbvo zzbvo = this.zza;
        if (zzbvo != null) {
            ((zzeii) zzbvo).zzb.onAdClicked();
        }
    }

    public final synchronized void zzf(IObjectWrapper iObjectWrapper) throws RemoteException {
        zzbvo zzbvo = this.zza;
        if (zzbvo != null) {
            zzbvo.zzf(iObjectWrapper);
        }
    }

    public final synchronized void zzg(IObjectWrapper iObjectWrapper, int i10) throws RemoteException {
        zzcxr zzcxr = this.zzb;
        if (zzcxr != null) {
            zzcxr.zza(i10);
        }
    }

    public final synchronized void zzh(IObjectWrapper iObjectWrapper) throws RemoteException {
        zzbvo zzbvo = this.zza;
        if (zzbvo != null) {
            ((zzeii) zzbvo).zzc.zzb();
        }
    }

    public final synchronized void zzi(IObjectWrapper iObjectWrapper) throws RemoteException {
        zzcxr zzcxr = this.zzb;
        if (zzcxr != null) {
            zzcxr.zzd();
        }
    }

    public final synchronized void zzj(IObjectWrapper iObjectWrapper) throws RemoteException {
        zzbvo zzbvo = this.zza;
        if (zzbvo != null) {
            ((zzeii) zzbvo).zza.zzbv();
        }
    }

    public final synchronized void zzk(IObjectWrapper iObjectWrapper, int i10) throws RemoteException {
        zzdeh zzdeh = this.zzc;
        if (zzdeh != null) {
            zzcaa.zzj("Fail to initialize adapter ".concat(String.valueOf(((zzeih) zzdeh).zzc.zza)));
        }
    }

    public final synchronized void zzl(IObjectWrapper iObjectWrapper) throws RemoteException {
        zzdeh zzdeh = this.zzc;
        if (zzdeh != null) {
            ((zzeih) zzdeh).zzd.zzb.execute(new zzeig((zzeih) zzdeh, ((zzeih) zzdeh).zza, ((zzeih) zzdeh).zzb, ((zzeih) zzdeh).zzc));
        }
    }

    public final synchronized void zzm(IObjectWrapper iObjectWrapper, zzbvp zzbvp) throws RemoteException {
        zzbvo zzbvo = this.zza;
        if (zzbvo != null) {
            ((zzeii) zzbvo).zzd.zza(zzbvp);
        }
    }

    public final synchronized void zzn(IObjectWrapper iObjectWrapper) throws RemoteException {
        zzbvo zzbvo = this.zza;
        if (zzbvo != null) {
            ((zzeii) zzbvo).zzc.zze();
        }
    }

    public final synchronized void zzo(IObjectWrapper iObjectWrapper) throws RemoteException {
        zzbvo zzbvo = this.zza;
        if (zzbvo != null) {
            ((zzeii) zzbvo).zzd.zzc();
        }
    }
}
