package com.google.android.gms.internal.ads;

import android.os.RemoteException;
import com.google.android.gms.ads.internal.client.zza;
import com.google.android.gms.ads.internal.client.zzbe;

public final class zzelb implements zza, zzddw {
    private zzbe zza;

    public final synchronized void onAdClicked() {
        zzbe zzbe = this.zza;
        if (zzbe != null) {
            try {
                zzbe.zzb();
            } catch (RemoteException e10) {
                zzcaa.zzk("Remote Exception at onAdClicked.", e10);
            }
        }
    }

    public final synchronized void zza(zzbe zzbe) {
        this.zza = zzbe;
    }

    public final synchronized void zzbK() {
        zzbe zzbe = this.zza;
        if (zzbe != null) {
            try {
                zzbe.zzb();
            } catch (RemoteException e10) {
                zzcaa.zzk("Remote Exception at onPhysicalClick.", e10);
            }
        }
    }

    public final synchronized void zzs() {
    }
}
