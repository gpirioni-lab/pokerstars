package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.RemoteException;
import com.google.android.gms.ads.internal.client.zzbh;
import com.google.android.gms.ads.internal.client.zzbm;
import com.google.android.gms.ads.internal.client.zzl;

public final class zzekb extends zzbm {
    private final zzeli zza;

    public zzekb(Context context, zzchd zzchd, zzfby zzfby, zzdin zzdin, zzbh zzbh) {
        zzelk zzelk = new zzelk(zzdin, zzchd.zzy());
        zzelk.zze(zzbh);
        this.zza = new zzeli(new zzelu(zzchd, context, zzelk, zzfby), zzfby.zzI());
    }

    public final synchronized String zze() {
        return this.zza.zza();
    }

    public final synchronized String zzf() {
        return this.zza.zzb();
    }

    public final void zzg(zzl zzl) throws RemoteException {
        this.zza.zzd(zzl, 1);
    }

    public final synchronized void zzh(zzl zzl, int i10) throws RemoteException {
        this.zza.zzd(zzl, i10);
    }

    public final synchronized boolean zzi() throws RemoteException {
        return this.zza.zze();
    }
}
