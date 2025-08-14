package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.content.Context;
import android.os.RemoteException;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.AdLoadCallback;
import com.google.android.gms.ads.FullScreenContentCallback;
import com.google.android.gms.ads.LoadAdError;
import com.google.android.gms.ads.MobileAds;
import com.google.android.gms.ads.OnPaidEventListener;
import com.google.android.gms.ads.ResponseInfo;
import com.google.android.gms.ads.admanager.AdManagerInterstitialAd;
import com.google.android.gms.ads.admanager.AppEventListener;
import com.google.android.gms.ads.internal.client.zzay;
import com.google.android.gms.ads.internal.client.zzbb;
import com.google.android.gms.ads.internal.client.zzbu;
import com.google.android.gms.ads.internal.client.zzdn;
import com.google.android.gms.ads.internal.client.zzdx;
import com.google.android.gms.ads.internal.client.zzfe;
import com.google.android.gms.ads.internal.client.zzh;
import com.google.android.gms.ads.internal.client.zzp;
import com.google.android.gms.ads.internal.client.zzq;
import com.google.android.gms.dynamic.ObjectWrapper;

public final class zzblk extends AdManagerInterstitialAd {
    private final Context zza;
    private final zzp zzb = zzp.zza;
    private final zzbu zzc;
    private final String zzd;
    private final zzboc zze;
    @Nullable
    private AppEventListener zzf;
    @Nullable
    private FullScreenContentCallback zzg;
    @Nullable
    private OnPaidEventListener zzh;

    public zzblk(Context context, String str) {
        zzboc zzboc = new zzboc();
        this.zze = zzboc;
        this.zza = context;
        this.zzd = str;
        this.zzc = zzay.zza().zze(context, new zzq(), str, zzboc);
    }

    public final String getAdUnitId() {
        return this.zzd;
    }

    @Nullable
    public final AppEventListener getAppEventListener() {
        return this.zzf;
    }

    @Nullable
    public final FullScreenContentCallback getFullScreenContentCallback() {
        return this.zzg;
    }

    @Nullable
    public final OnPaidEventListener getOnPaidEventListener() {
        return this.zzh;
    }

    @NonNull
    public final ResponseInfo getResponseInfo() {
        zzdn zzdn = null;
        try {
            zzbu zzbu = this.zzc;
            if (zzbu != null) {
                zzdn = zzbu.zzk();
            }
        } catch (RemoteException e10) {
            zzcaa.zzl("#007 Could not call remote method.", e10);
        }
        return ResponseInfo.zzb(zzdn);
    }

    public final void setAppEventListener(@Nullable AppEventListener appEventListener) {
        zzaut zzaut;
        try {
            this.zzf = appEventListener;
            zzbu zzbu = this.zzc;
            if (zzbu != null) {
                if (appEventListener != null) {
                    zzaut = new zzaut(appEventListener);
                } else {
                    zzaut = null;
                }
                zzbu.zzG(zzaut);
            }
        } catch (RemoteException e10) {
            zzcaa.zzl("#007 Could not call remote method.", e10);
        }
    }

    public final void setFullScreenContentCallback(@Nullable FullScreenContentCallback fullScreenContentCallback) {
        try {
            this.zzg = fullScreenContentCallback;
            zzbu zzbu = this.zzc;
            if (zzbu != null) {
                zzbu.zzJ(new zzbb(fullScreenContentCallback));
            }
        } catch (RemoteException e10) {
            zzcaa.zzl("#007 Could not call remote method.", e10);
        }
    }

    public final void setImmersiveMode(boolean z10) {
        try {
            zzbu zzbu = this.zzc;
            if (zzbu != null) {
                zzbu.zzL(z10);
            }
        } catch (RemoteException e10) {
            zzcaa.zzl("#007 Could not call remote method.", e10);
        }
    }

    public final void setOnPaidEventListener(@Nullable OnPaidEventListener onPaidEventListener) {
        try {
            this.zzh = onPaidEventListener;
            zzbu zzbu = this.zzc;
            if (zzbu != null) {
                zzbu.zzP(new zzfe(onPaidEventListener));
            }
        } catch (RemoteException e10) {
            zzcaa.zzl("#007 Could not call remote method.", e10);
        }
    }

    public final void show(@NonNull Activity activity) {
        if (activity == null) {
            zzcaa.zzj("The activity for show is null, will proceed with show using the context provided when loading the ad.");
        }
        try {
            zzbu zzbu = this.zzc;
            if (zzbu != null) {
                zzbu.zzW(ObjectWrapper.wrap(activity));
            }
        } catch (RemoteException e10) {
            zzcaa.zzl("#007 Could not call remote method.", e10);
        }
    }

    public final void zza(zzdx zzdx, AdLoadCallback adLoadCallback) {
        try {
            zzbu zzbu = this.zzc;
            if (zzbu != null) {
                zzbu.zzy(this.zzb.zza(this.zza, zzdx), new zzh(adLoadCallback, this));
            }
        } catch (RemoteException e10) {
            zzcaa.zzl("#007 Could not call remote method.", e10);
            adLoadCallback.onAdFailedToLoad(new LoadAdError(0, "Internal Error.", MobileAds.ERROR_DOMAIN, (AdError) null, (ResponseInfo) null));
        }
    }
}
