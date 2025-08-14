package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.os.RemoteException;
import androidx.annotation.Nullable;
import com.google.android.gms.ads.internal.client.zzba;
import com.google.android.gms.ads.internal.client.zzbu;
import com.google.android.gms.ads.internal.client.zzdg;
import com.google.android.gms.ads.internal.client.zzdn;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.dynamic.ObjectWrapper;

public final class zzcpx extends zzavx {
    private final zzcpw zza;
    private final zzbu zzb;
    private final zzexc zzc;
    private boolean zzd = ((Boolean) zzba.zzc().zzb(zzbbr.zzaE)).booleanValue();
    private final zzdrh zze;

    public zzcpx(zzcpw zzcpw, zzbu zzbu, zzexc zzexc, zzdrh zzdrh) {
        this.zza = zzcpw;
        this.zzb = zzbu;
        this.zzc = zzexc;
        this.zze = zzdrh;
    }

    public final zzbu zze() {
        return this.zzb;
    }

    @Nullable
    public final zzdn zzf() {
        if (!((Boolean) zzba.zzc().zzb(zzbbr.zzgF)).booleanValue()) {
            return null;
        }
        return this.zza.zzl();
    }

    public final void zzg(boolean z10) {
        this.zzd = z10;
    }

    public final void zzh(zzdg zzdg) {
        Preconditions.checkMainThread("setOnPaidEventListener must be called on the main UI thread.");
        if (this.zzc != null) {
            try {
                if (!zzdg.zzf()) {
                    this.zze.zze();
                }
            } catch (RemoteException e10) {
                zzcaa.zzf("Error in making CSI ping for reporting paid event callback", e10);
            }
            this.zzc.zzn(zzdg);
        }
    }

    public final void zzi(IObjectWrapper iObjectWrapper, zzawf zzawf) {
        try {
            this.zzc.zzq(zzawf);
            this.zza.zzd((Activity) ObjectWrapper.unwrap(iObjectWrapper), zzawf, this.zzd);
        } catch (RemoteException e10) {
            zzcaa.zzl("#007 Could not call remote method.", e10);
        }
    }
}
