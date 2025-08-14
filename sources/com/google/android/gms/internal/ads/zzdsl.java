package com.google.android.gms.internal.ads;

import android.os.RemoteException;

public final class zzdsl {
    private final zzbjp zza;

    zzdsl(zzbjp zzbjp) {
        this.zza = zzbjp;
    }

    private final void zzs(zzdsk zzdsk) throws RemoteException {
        String zza2 = zzdsk.zza(zzdsk);
        zzcaa.zzi("Dispatching AFMA event on publisher webview: ".concat(zza2));
        this.zza.zzb(zza2);
    }

    public final void zza() throws RemoteException {
        zzs(new zzdsk("initialize", (zzdsj) null));
    }

    public final void zzb(long j10) throws RemoteException {
        zzdsk zzdsk = new zzdsk("interstitial", (zzdsj) null);
        zzdsk.zza = Long.valueOf(j10);
        zzdsk.zzc = "onAdClicked";
        this.zza.zzb(zzdsk.zza(zzdsk));
    }

    public final void zzc(long j10) throws RemoteException {
        zzdsk zzdsk = new zzdsk("interstitial", (zzdsj) null);
        zzdsk.zza = Long.valueOf(j10);
        zzdsk.zzc = "onAdClosed";
        zzs(zzdsk);
    }

    public final void zzd(long j10, int i10) throws RemoteException {
        zzdsk zzdsk = new zzdsk("interstitial", (zzdsj) null);
        zzdsk.zza = Long.valueOf(j10);
        zzdsk.zzc = "onAdFailedToLoad";
        zzdsk.zzd = Integer.valueOf(i10);
        zzs(zzdsk);
    }

    public final void zze(long j10) throws RemoteException {
        zzdsk zzdsk = new zzdsk("interstitial", (zzdsj) null);
        zzdsk.zza = Long.valueOf(j10);
        zzdsk.zzc = "onAdLoaded";
        zzs(zzdsk);
    }

    public final void zzf(long j10) throws RemoteException {
        zzdsk zzdsk = new zzdsk("interstitial", (zzdsj) null);
        zzdsk.zza = Long.valueOf(j10);
        zzdsk.zzc = "onNativeAdObjectNotAvailable";
        zzs(zzdsk);
    }

    public final void zzg(long j10) throws RemoteException {
        zzdsk zzdsk = new zzdsk("interstitial", (zzdsj) null);
        zzdsk.zza = Long.valueOf(j10);
        zzdsk.zzc = "onAdOpened";
        zzs(zzdsk);
    }

    public final void zzh(long j10) throws RemoteException {
        zzdsk zzdsk = new zzdsk("creation", (zzdsj) null);
        zzdsk.zza = Long.valueOf(j10);
        zzdsk.zzc = "nativeObjectCreated";
        zzs(zzdsk);
    }

    public final void zzi(long j10) throws RemoteException {
        zzdsk zzdsk = new zzdsk("creation", (zzdsj) null);
        zzdsk.zza = Long.valueOf(j10);
        zzdsk.zzc = "nativeObjectNotCreated";
        zzs(zzdsk);
    }

    public final void zzj(long j10) throws RemoteException {
        zzdsk zzdsk = new zzdsk("rewarded", (zzdsj) null);
        zzdsk.zza = Long.valueOf(j10);
        zzdsk.zzc = "onAdClicked";
        zzs(zzdsk);
    }

    public final void zzk(long j10) throws RemoteException {
        zzdsk zzdsk = new zzdsk("rewarded", (zzdsj) null);
        zzdsk.zza = Long.valueOf(j10);
        zzdsk.zzc = "onRewardedAdClosed";
        zzs(zzdsk);
    }

    public final void zzl(long j10, zzbvt zzbvt) throws RemoteException {
        zzdsk zzdsk = new zzdsk("rewarded", (zzdsj) null);
        zzdsk.zza = Long.valueOf(j10);
        zzdsk.zzc = "onUserEarnedReward";
        zzdsk.zze = zzbvt.zzf();
        zzdsk.zzf = Integer.valueOf(zzbvt.zze());
        zzs(zzdsk);
    }

    public final void zzm(long j10, int i10) throws RemoteException {
        zzdsk zzdsk = new zzdsk("rewarded", (zzdsj) null);
        zzdsk.zza = Long.valueOf(j10);
        zzdsk.zzc = "onRewardedAdFailedToLoad";
        zzdsk.zzd = Integer.valueOf(i10);
        zzs(zzdsk);
    }

    public final void zzn(long j10, int i10) throws RemoteException {
        zzdsk zzdsk = new zzdsk("rewarded", (zzdsj) null);
        zzdsk.zza = Long.valueOf(j10);
        zzdsk.zzc = "onRewardedAdFailedToShow";
        zzdsk.zzd = Integer.valueOf(i10);
        zzs(zzdsk);
    }

    public final void zzo(long j10) throws RemoteException {
        zzdsk zzdsk = new zzdsk("rewarded", (zzdsj) null);
        zzdsk.zza = Long.valueOf(j10);
        zzdsk.zzc = "onAdImpression";
        zzs(zzdsk);
    }

    public final void zzp(long j10) throws RemoteException {
        zzdsk zzdsk = new zzdsk("rewarded", (zzdsj) null);
        zzdsk.zza = Long.valueOf(j10);
        zzdsk.zzc = "onRewardedAdLoaded";
        zzs(zzdsk);
    }

    public final void zzq(long j10) throws RemoteException {
        zzdsk zzdsk = new zzdsk("rewarded", (zzdsj) null);
        zzdsk.zza = Long.valueOf(j10);
        zzdsk.zzc = "onNativeAdObjectNotAvailable";
        zzs(zzdsk);
    }

    public final void zzr(long j10) throws RemoteException {
        zzdsk zzdsk = new zzdsk("rewarded", (zzdsj) null);
        zzdsk.zza = Long.valueOf(j10);
        zzdsk.zzc = "onRewardedAdOpened";
        zzs(zzdsk);
    }
}
