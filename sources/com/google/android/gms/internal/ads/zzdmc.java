package com.google.android.gms.internal.ads;

import android.os.RemoteException;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import androidx.annotation.Nullable;
import com.google.android.gms.ads.internal.client.zzdq;
import com.google.android.gms.ads.internal.zzt;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.dynamic.ObjectWrapper;
import java.util.Collections;

public final class zzdmc extends zzblc implements ViewTreeObserver.OnGlobalLayoutListener, ViewTreeObserver.OnScrollChangedListener, zzbeh {
    private View zza;
    private zzdq zzb;
    private zzdhx zzc;
    private boolean zzd = false;
    private boolean zze = false;

    public zzdmc(zzdhx zzdhx, zzdic zzdic) {
        this.zza = zzdic.zzf();
        this.zzb = zzdic.zzj();
        this.zzc = zzdhx;
        if (zzdic.zzs() != null) {
            zzdic.zzs().zzam(this);
        }
    }

    private final void zzg() {
        View view;
        zzdhx zzdhx = this.zzc;
        if (zzdhx != null && (view = this.zza) != null) {
            zzdhx.zzz(view, Collections.emptyMap(), Collections.emptyMap(), zzdhx.zzV(this.zza));
        }
    }

    private final void zzh() {
        View view = this.zza;
        if (view != null) {
            ViewParent parent = view.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(this.zza);
            }
        }
    }

    private static final void zzi(zzblg zzblg, int i10) {
        try {
            zzblg.zze(i10);
        } catch (RemoteException e10) {
            zzcaa.zzl("#007 Could not call remote method.", e10);
        }
    }

    public final void onGlobalLayout() {
        zzg();
    }

    public final void onScrollChanged() {
        zzg();
    }

    @Nullable
    public final zzdq zzb() throws RemoteException {
        Preconditions.checkMainThread("#008 Must be called on the main UI thread.");
        if (!this.zzd) {
            return this.zzb;
        }
        zzcaa.zzg("getVideoController: Instream ad should not be used after destroyed");
        return null;
    }

    @Nullable
    public final zzbet zzc() {
        Preconditions.checkMainThread("#008 Must be called on the main UI thread.");
        if (this.zzd) {
            zzcaa.zzg("getVideoController: Instream ad should not be used after destroyed");
            return null;
        }
        zzdhx zzdhx = this.zzc;
        if (zzdhx == null || zzdhx.zzc() == null) {
            return null;
        }
        return zzdhx.zzc().zza();
    }

    public final void zzd() throws RemoteException {
        Preconditions.checkMainThread("#008 Must be called on the main UI thread.");
        zzh();
        zzdhx zzdhx = this.zzc;
        if (zzdhx != null) {
            zzdhx.zzb();
        }
        this.zzc = null;
        this.zza = null;
        this.zzb = null;
        this.zzd = true;
    }

    public final void zze(IObjectWrapper iObjectWrapper) throws RemoteException {
        Preconditions.checkMainThread("#008 Must be called on the main UI thread.");
        zzf(iObjectWrapper, new zzdmb(this));
    }

    public final void zzf(IObjectWrapper iObjectWrapper, zzblg zzblg) throws RemoteException {
        String str;
        Preconditions.checkMainThread("#008 Must be called on the main UI thread.");
        if (this.zzd) {
            zzcaa.zzg("Instream ad can not be shown after destroy().");
            zzi(zzblg, 2);
            return;
        }
        View view = this.zza;
        if (view == null || this.zzb == null) {
            if (view == null) {
                str = "can not get video view.";
            } else {
                str = "can not get video controller.";
            }
            zzcaa.zzg("Instream internal error: ".concat(str));
            zzi(zzblg, 0);
        } else if (this.zze) {
            zzcaa.zzg("Instream ad should not be used again.");
            zzi(zzblg, 1);
        } else {
            this.zze = true;
            zzh();
            ((ViewGroup) ObjectWrapper.unwrap(iObjectWrapper)).addView(this.zza, new ViewGroup.LayoutParams(-1, -1));
            zzt.zzx();
            zzcba.zza(this.zza, this);
            zzt.zzx();
            zzcba.zzb(this.zza, this);
            zzg();
            try {
                zzblg.zzf();
            } catch (RemoteException e10) {
                zzcaa.zzl("#007 Could not call remote method.", e10);
            }
        }
    }
}
