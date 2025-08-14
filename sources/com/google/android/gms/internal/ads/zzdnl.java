package com.google.android.gms.internal.ads;

import android.os.RemoteException;
import androidx.annotation.Nullable;
import com.google.android.gms.ads.VideoController;
import com.google.android.gms.ads.internal.client.zzdq;
import com.google.android.gms.ads.internal.client.zzdt;

public final class zzdnl extends VideoController.VideoLifecycleCallbacks {
    private final zzdic zza;

    public zzdnl(zzdic zzdic) {
        this.zza = zzdic;
    }

    @Nullable
    private static zzdt zza(zzdic zzdic) {
        zzdq zzj = zzdic.zzj();
        if (zzj == null) {
            return null;
        }
        try {
            return zzj.zzi();
        } catch (RemoteException unused) {
            return null;
        }
    }

    public final void onVideoEnd() {
        zzdt zza2 = zza(this.zza);
        if (zza2 != null) {
            try {
                zza2.zze();
            } catch (RemoteException e10) {
                zzcaa.zzk("Unable to call onVideoEnd()", e10);
            }
        }
    }

    public final void onVideoPause() {
        zzdt zza2 = zza(this.zza);
        if (zza2 != null) {
            try {
                zza2.zzg();
            } catch (RemoteException e10) {
                zzcaa.zzk("Unable to call onVideoEnd()", e10);
            }
        }
    }

    public final void onVideoStart() {
        zzdt zza2 = zza(this.zza);
        if (zza2 != null) {
            try {
                zza2.zzi();
            } catch (RemoteException e10) {
                zzcaa.zzk("Unable to call onVideoEnd()", e10);
            }
        }
    }
}
