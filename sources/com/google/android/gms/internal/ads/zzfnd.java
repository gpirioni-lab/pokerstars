package com.google.android.gms.internal.ads;

import android.os.RemoteException;
import android.util.Log;

public final class zzfnd {
    final /* synthetic */ zzfne zza;
    private final byte[] zzb;
    private int zzc;
    private int zzd;

    /* synthetic */ zzfnd(zzfne zzfne, byte[] bArr, zzfnc zzfnc) {
        this.zza = zzfne;
        this.zzb = bArr;
    }

    public final zzfnd zza(int i10) {
        this.zzd = i10;
        return this;
    }

    public final zzfnd zzb(int i10) {
        this.zzc = i10;
        return this;
    }

    public final synchronized void zzc() {
        try {
            zzfne zzfne = this.zza;
            if (zzfne.zzb) {
                zzfne.zza.zzj(this.zzb);
                this.zza.zza.zzi(this.zzc);
                this.zza.zza.zzg(this.zzd);
                this.zza.zza.zzh((int[]) null);
                this.zza.zza.zzf();
            }
        } catch (RemoteException e10) {
            Log.d("GASS", "Clearcut log failed", e10);
        }
    }
}
