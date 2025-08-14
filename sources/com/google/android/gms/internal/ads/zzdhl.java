package com.google.android.gms.internal.ads;

import android.graphics.drawable.Drawable;
import android.os.RemoteException;
import androidx.annotation.Nullable;
import com.google.android.gms.ads.internal.client.zzba;
import com.google.android.gms.ads.internal.client.zzdq;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.dynamic.ObjectWrapper;

public final class zzdhl extends zzbes {
    private final zzdic zza;
    private IObjectWrapper zzb;

    public zzdhl(zzdic zzdic) {
        this.zza = zzdic;
    }

    private static float zzb(IObjectWrapper iObjectWrapper) {
        Drawable drawable;
        if (iObjectWrapper == null || (drawable = (Drawable) ObjectWrapper.unwrap(iObjectWrapper)) == null || drawable.getIntrinsicWidth() == -1 || drawable.getIntrinsicHeight() == -1) {
            return 0.0f;
        }
        return ((float) drawable.getIntrinsicWidth()) / ((float) drawable.getIntrinsicHeight());
    }

    public final float zze() throws RemoteException {
        float f10;
        if (!((Boolean) zzba.zzc().zzb(zzbbr.zzge)).booleanValue()) {
            return 0.0f;
        }
        if (this.zza.zzb() != 0.0f) {
            return this.zza.zzb();
        }
        if (this.zza.zzj() != null) {
            try {
                return this.zza.zzj().zze();
            } catch (RemoteException e10) {
                zzcaa.zzh("Remote exception getting video controller aspect ratio.", e10);
                return 0.0f;
            }
        } else {
            IObjectWrapper iObjectWrapper = this.zzb;
            if (iObjectWrapper != null) {
                return zzb(iObjectWrapper);
            }
            zzbew zzm = this.zza.zzm();
            if (zzm == null) {
                return 0.0f;
            }
            if (zzm.zzd() == -1 || zzm.zzc() == -1) {
                f10 = 0.0f;
            } else {
                f10 = ((float) zzm.zzd()) / ((float) zzm.zzc());
            }
            if (f10 == 0.0f) {
                return zzb(zzm.zzf());
            }
            return f10;
        }
    }

    public final float zzf() throws RemoteException {
        if (((Boolean) zzba.zzc().zzb(zzbbr.zzgf)).booleanValue() && this.zza.zzj() != null) {
            return this.zza.zzj().zzf();
        }
        return 0.0f;
    }

    public final float zzg() throws RemoteException {
        if (((Boolean) zzba.zzc().zzb(zzbbr.zzgf)).booleanValue() && this.zza.zzj() != null) {
            return this.zza.zzj().zzg();
        }
        return 0.0f;
    }

    @Nullable
    public final zzdq zzh() throws RemoteException {
        if (!((Boolean) zzba.zzc().zzb(zzbbr.zzgf)).booleanValue()) {
            return null;
        }
        return this.zza.zzj();
    }

    @Nullable
    public final IObjectWrapper zzi() throws RemoteException {
        IObjectWrapper iObjectWrapper = this.zzb;
        if (iObjectWrapper != null) {
            return iObjectWrapper;
        }
        zzbew zzm = this.zza.zzm();
        if (zzm == null) {
            return null;
        }
        return zzm.zzf();
    }

    public final void zzj(IObjectWrapper iObjectWrapper) {
        this.zzb = iObjectWrapper;
    }

    public final boolean zzk() throws RemoteException {
        if (!((Boolean) zzba.zzc().zzb(zzbbr.zzgf)).booleanValue()) {
            return false;
        }
        return this.zza.zzaf();
    }

    public final boolean zzl() throws RemoteException {
        if (((Boolean) zzba.zzc().zzb(zzbbr.zzgf)).booleanValue() && this.zza.zzj() != null) {
            return true;
        }
        return false;
    }

    public final void zzm(zzbge zzbge) {
        if (((Boolean) zzba.zzc().zzb(zzbbr.zzgf)).booleanValue() && (this.zza.zzj() instanceof zzcge)) {
            ((zzcge) this.zza.zzj()).zzv(zzbge);
        }
    }
}
