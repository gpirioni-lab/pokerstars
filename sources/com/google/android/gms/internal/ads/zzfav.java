package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.os.RemoteException;
import androidx.annotation.Nullable;
import com.google.android.gms.ads.internal.client.zzba;
import com.google.android.gms.ads.internal.client.zzdd;
import com.google.android.gms.ads.internal.client.zzdg;
import com.google.android.gms.ads.internal.client.zzdn;
import com.google.android.gms.ads.internal.client.zze;
import com.google.android.gms.ads.internal.client.zzl;
import com.google.android.gms.ads.internal.util.zzs;
import com.google.android.gms.ads.internal.zzt;
import com.google.android.gms.ads.rewarded.OnAdMetadataChangedListener;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.dynamic.ObjectWrapper;

public final class zzfav extends zzbvv {
    private final zzfar zza;
    private final zzfah zzb;
    private final String zzc;
    /* access modifiers changed from: private */
    public final zzfbs zzd;
    private final Context zze;
    private final zzcag zzf;
    private final zzaqx zzg;
    private final zzdrh zzh;
    /* access modifiers changed from: private */
    @Nullable
    public zzdnq zzi;
    private boolean zzj = ((Boolean) zzba.zzc().zzb(zzbbr.zzaD)).booleanValue();

    public zzfav(@Nullable String str, zzfar zzfar, Context context, zzfah zzfah, zzfbs zzfbs, zzcag zzcag, zzaqx zzaqx, zzdrh zzdrh) {
        this.zzc = str;
        this.zza = zzfar;
        this.zzb = zzfah;
        this.zzd = zzfbs;
        this.zze = context;
        this.zzf = zzcag;
        this.zzg = zzaqx;
        this.zzh = zzdrh;
    }

    private final synchronized void zzu(zzl zzl, zzbwd zzbwd, int i10) throws RemoteException {
        boolean z10 = false;
        if (((Boolean) zzbdi.zzl.zze()).booleanValue()) {
            if (((Boolean) zzba.zzc().zzb(zzbbr.zzkc)).booleanValue()) {
                z10 = true;
            }
        }
        if (this.zzf.zzc < ((Integer) zzba.zzc().zzb(zzbbr.zzkd)).intValue() || !z10) {
            Preconditions.checkMainThread("#008 Must be called on the main UI thread.");
        }
        this.zzb.zzk(zzbwd);
        zzt.zzp();
        if (zzs.zzE(this.zze)) {
            if (zzl.zzs == null) {
                zzcaa.zzg("Failed to load the ad because app ID is missing.");
                this.zzb.zzbF(zzfdb.zzd(4, (String) null, (zze) null));
                return;
            }
        }
        if (this.zzi == null) {
            zzfaj zzfaj = new zzfaj((String) null);
            this.zza.zzj(i10);
            this.zza.zzb(zzl, this.zzc, zzfaj, new zzfau(this));
        }
    }

    public final Bundle zzb() {
        Preconditions.checkMainThread("#008 Must be called on the main UI thread.");
        zzdnq zzdnq = this.zzi;
        if (zzdnq != null) {
            return zzdnq.zza();
        }
        return new Bundle();
    }

    @Nullable
    public final zzdn zzc() {
        zzdnq zzdnq;
        if (((Boolean) zzba.zzc().zzb(zzbbr.zzgF)).booleanValue() && (zzdnq = this.zzi) != null) {
            return zzdnq.zzl();
        }
        return null;
    }

    @Nullable
    public final zzbvt zzd() {
        Preconditions.checkMainThread("#008 Must be called on the main UI thread.");
        zzdnq zzdnq = this.zzi;
        if (zzdnq != null) {
            return zzdnq.zzc();
        }
        return null;
    }

    @Nullable
    public final synchronized String zze() throws RemoteException {
        zzdnq zzdnq = this.zzi;
        if (zzdnq == null || zzdnq.zzl() == null) {
            return null;
        }
        return zzdnq.zzl().zzg();
    }

    public final synchronized void zzf(zzl zzl, zzbwd zzbwd) throws RemoteException {
        zzu(zzl, zzbwd, 2);
    }

    public final synchronized void zzg(zzl zzl, zzbwd zzbwd) throws RemoteException {
        zzu(zzl, zzbwd, 3);
    }

    public final synchronized void zzh(boolean z10) {
        Preconditions.checkMainThread("setImmersiveMode must be called on the main UI thread.");
        this.zzj = z10;
    }

    public final void zzi(zzdd zzdd) {
        if (zzdd == null) {
            this.zzb.zzg((OnAdMetadataChangedListener) null);
        } else {
            this.zzb.zzg(new zzfat(this, zzdd));
        }
    }

    public final void zzj(zzdg zzdg) {
        Preconditions.checkMainThread("setOnPaidEventListener must be called on the main UI thread.");
        try {
            if (!zzdg.zzf()) {
                this.zzh.zze();
            }
        } catch (RemoteException e10) {
            zzcaa.zzf("Error in making CSI ping for reporting paid event callback", e10);
        }
        this.zzb.zzi(zzdg);
    }

    public final void zzk(zzbvz zzbvz) {
        Preconditions.checkMainThread("#008 Must be called on the main UI thread.");
        this.zzb.zzj(zzbvz);
    }

    public final synchronized void zzl(zzbwk zzbwk) {
        Preconditions.checkMainThread("#008 Must be called on the main UI thread.");
        zzfbs zzfbs = this.zzd;
        zzfbs.zza = zzbwk.zza;
        zzfbs.zzb = zzbwk.zzb;
    }

    public final synchronized void zzm(IObjectWrapper iObjectWrapper) throws RemoteException {
        zzn(iObjectWrapper, this.zzj);
    }

    public final synchronized void zzn(IObjectWrapper iObjectWrapper, boolean z10) throws RemoteException {
        Preconditions.checkMainThread("#008 Must be called on the main UI thread.");
        if (this.zzi == null) {
            zzcaa.zzj("Rewarded can not be shown before loaded");
            this.zzb.zzp(zzfdb.zzd(9, (String) null, (zze) null));
            return;
        }
        if (((Boolean) zzba.zzc().zzb(zzbbr.zzcv)).booleanValue()) {
            this.zzg.zzc().zzn(new Throwable().getStackTrace());
        }
        this.zzi.zzh(z10, (Activity) ObjectWrapper.unwrap(iObjectWrapper));
    }

    public final boolean zzo() {
        Preconditions.checkMainThread("#008 Must be called on the main UI thread.");
        zzdnq zzdnq = this.zzi;
        return zzdnq != null && !zzdnq.zzf();
    }

    public final void zzp(zzbwe zzbwe) {
        Preconditions.checkMainThread("#008 Must be called on the main UI thread.");
        this.zzb.zzo(zzbwe);
    }
}
