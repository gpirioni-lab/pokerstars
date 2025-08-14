package com.google.android.gms.ads.internal.client;

import android.os.Bundle;
import android.os.RemoteException;
import androidx.annotation.Nullable;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.internal.ads.zzbvt;
import com.google.android.gms.internal.ads.zzbvv;
import com.google.android.gms.internal.ads.zzbvz;
import com.google.android.gms.internal.ads.zzbwd;
import com.google.android.gms.internal.ads.zzbwe;
import com.google.android.gms.internal.ads.zzbwk;
import com.google.android.gms.internal.ads.zzbzt;
import com.google.android.gms.internal.ads.zzcaa;

public final class zzfc extends zzbvv {
    private static void zzr(zzbwd zzbwd) {
        zzcaa.zzg("This app is using a lightweight version of the Google Mobile Ads SDK that requires the latest Google Play services to be installed, but Google Play services is either missing or out of date.");
        zzbzt.zza.post(new zzfb(zzbwd));
    }

    public final Bundle zzb() throws RemoteException {
        return new Bundle();
    }

    public final zzdn zzc() {
        return null;
    }

    @Nullable
    public final zzbvt zzd() {
        return null;
    }

    public final String zze() throws RemoteException {
        return "";
    }

    public final void zzf(zzl zzl, zzbwd zzbwd) throws RemoteException {
        zzr(zzbwd);
    }

    public final void zzg(zzl zzl, zzbwd zzbwd) throws RemoteException {
        zzr(zzbwd);
    }

    public final void zzh(boolean z10) {
    }

    public final void zzi(zzdd zzdd) throws RemoteException {
    }

    public final void zzj(zzdg zzdg) {
    }

    public final void zzk(zzbvz zzbvz) throws RemoteException {
    }

    public final void zzl(zzbwk zzbwk) {
    }

    public final void zzm(IObjectWrapper iObjectWrapper) throws RemoteException {
    }

    public final void zzn(IObjectWrapper iObjectWrapper, boolean z10) {
    }

    public final boolean zzo() throws RemoteException {
        return false;
    }

    public final void zzp(zzbwe zzbwe) throws RemoteException {
    }
}
