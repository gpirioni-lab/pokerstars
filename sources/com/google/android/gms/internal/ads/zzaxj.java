package com.google.android.gms.internal.ads;

import android.os.RemoteException;

public final class zzaxj {
    final /* synthetic */ zzaxk zza;
    private final byte[] zzb;
    private int zzc;

    /* synthetic */ zzaxj(zzaxk zzaxk, byte[] bArr, zzaxi zzaxi) {
        this.zza = zzaxk;
        this.zzb = bArr;
    }

    /* access modifiers changed from: private */
    public final synchronized void zzd() {
        try {
            zzaxk zzaxk = this.zza;
            if (zzaxk.zzb) {
                zzaxk.zza.zzj(this.zzb);
                this.zza.zza.zzi(0);
                this.zza.zza.zzg(this.zzc);
                this.zza.zza.zzh((int[]) null);
                this.zza.zza.zzf();
            }
        } catch (RemoteException e10) {
            zzcaa.zzf("Clearcut log failed", e10);
        }
    }

    public final zzaxj zza(int i10) {
        this.zzc = i10;
        return this;
    }

    public final synchronized void zzc() {
        this.zza.zzc.execute(new zzaxh(this));
    }
}
