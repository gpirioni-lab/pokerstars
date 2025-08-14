package com.google.android.gms.internal.ads;

import android.os.RemoteException;

public class zzeht extends zzeiu {
    private final zzdef zza;

    public zzeht(zzcwg zzcwg, zzddu zzddu, zzcxa zzcxa, zzcxp zzcxp, zzcxu zzcxu, zzcwv zzcwv, zzdbc zzdbc, zzdem zzdem, zzcyo zzcyo, zzdef zzdef, zzday zzday) {
        super(zzcwg, zzddu, zzcxa, zzcxp, zzcxu, zzdbc, zzcyo, zzdem, zzday, zzcwv);
        this.zza = zzdef;
    }

    public final void zzs(zzbvp zzbvp) {
        this.zza.zza(zzbvp);
    }

    public final void zzt(zzbvt zzbvt) throws RemoteException {
        this.zza.zza(new zzbvp(zzbvt.zzf(), zzbvt.zze()));
    }

    public final void zzu() throws RemoteException {
        this.zza.zzb();
    }

    public final void zzv() {
        this.zza.zzb();
    }

    public final void zzy() {
        this.zza.zzc();
    }
}
