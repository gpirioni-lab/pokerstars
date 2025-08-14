package com.google.android.gms.internal.ads;

import android.os.RemoteException;
import com.google.android.gms.ads.internal.client.zze;
import com.google.android.gms.ads.mediation.Adapter;
import com.google.android.gms.dynamic.ObjectWrapper;

public final class zzbpi extends zzbok {
    private final Adapter zza;
    private final zzbvo zzb;

    zzbpi(Adapter adapter, zzbvo zzbvo) {
        this.zza = adapter;
        this.zzb = zzbvo;
    }

    public final void zze() throws RemoteException {
        zzbvo zzbvo = this.zzb;
        if (zzbvo != null) {
            zzbvo.zze(ObjectWrapper.wrap(this.zza));
        }
    }

    public final void zzf() throws RemoteException {
        zzbvo zzbvo = this.zzb;
        if (zzbvo != null) {
            zzbvo.zzf(ObjectWrapper.wrap(this.zza));
        }
    }

    public final void zzg(int i10) throws RemoteException {
        zzbvo zzbvo = this.zzb;
        if (zzbvo != null) {
            zzbvo.zzg(ObjectWrapper.wrap(this.zza), i10);
        }
    }

    public final void zzh(zze zze) throws RemoteException {
    }

    public final void zzi(int i10, String str) throws RemoteException {
    }

    public final void zzj(int i10) throws RemoteException {
    }

    public final void zzk(zze zze) {
    }

    public final void zzl(String str) {
    }

    public final void zzm() throws RemoteException {
    }

    public final void zzn() throws RemoteException {
    }

    public final void zzo() throws RemoteException {
        zzbvo zzbvo = this.zzb;
        if (zzbvo != null) {
            zzbvo.zzi(ObjectWrapper.wrap(this.zza));
        }
    }

    public final void zzp() throws RemoteException {
        zzbvo zzbvo = this.zzb;
        if (zzbvo != null) {
            zzbvo.zzj(ObjectWrapper.wrap(this.zza));
        }
    }

    public final void zzq(String str, String str2) throws RemoteException {
    }

    public final void zzr(zzbfq zzbfq, String str) throws RemoteException {
    }

    public final void zzs(zzbvp zzbvp) throws RemoteException {
    }

    public final void zzt(zzbvt zzbvt) throws RemoteException {
        zzbvo zzbvo = this.zzb;
        if (zzbvo != null) {
            zzbvo.zzm(ObjectWrapper.wrap(this.zza), new zzbvp(zzbvt.zzf(), zzbvt.zze()));
        }
    }

    public final void zzu() throws RemoteException {
        zzbvo zzbvo = this.zzb;
        if (zzbvo != null) {
            zzbvo.zzn(ObjectWrapper.wrap(this.zza));
        }
    }

    public final void zzv() throws RemoteException {
    }

    public final void zzw() throws RemoteException {
    }

    public final void zzx() throws RemoteException {
    }

    public final void zzy() throws RemoteException {
        zzbvo zzbvo = this.zzb;
        if (zzbvo != null) {
            zzbvo.zzo(ObjectWrapper.wrap(this.zza));
        }
    }
}
