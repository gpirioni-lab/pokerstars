package com.google.android.gms.ads.internal.client;

import android.os.RemoteException;
import androidx.annotation.Nullable;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.internal.ads.zzbkv;
import com.google.android.gms.internal.ads.zzbof;
import com.google.android.gms.internal.ads.zzbzt;
import com.google.android.gms.internal.ads.zzcaa;
import java.util.Collections;
import java.util.List;

public final class zzey extends zzcn {
    private zzbkv zza;

    /* access modifiers changed from: package-private */
    public final /* synthetic */ void zzb() {
        zzbkv zzbkv = this.zza;
        if (zzbkv != null) {
            try {
                zzbkv.zzb(Collections.emptyList());
            } catch (RemoteException e10) {
                zzcaa.zzk("Could not notify onComplete event.", e10);
            }
        }
    }

    public final float zze() throws RemoteException {
        return 1.0f;
    }

    public final String zzf() {
        return "";
    }

    public final List zzg() throws RemoteException {
        return Collections.emptyList();
    }

    public final void zzh(@Nullable String str) throws RemoteException {
    }

    public final void zzi() {
    }

    public final void zzj(boolean z10) throws RemoteException {
    }

    public final void zzk() throws RemoteException {
        zzcaa.zzg("The initialization is not processed because MobileAdsSettingsManager is not created successfully.");
        zzbzt.zza.post(new zzex(this));
    }

    public final void zzl(@Nullable String str, IObjectWrapper iObjectWrapper) throws RemoteException {
    }

    public final void zzm(zzda zzda) {
    }

    public final void zzn(IObjectWrapper iObjectWrapper, String str) throws RemoteException {
    }

    public final void zzo(zzbof zzbof) throws RemoteException {
    }

    public final void zzp(boolean z10) throws RemoteException {
    }

    public final void zzq(float f10) throws RemoteException {
    }

    public final void zzr(String str) throws RemoteException {
    }

    public final void zzs(zzbkv zzbkv) throws RemoteException {
        this.zza = zzbkv;
    }

    public final void zzt(String str) {
    }

    public final void zzu(zzff zzff) throws RemoteException {
    }

    public final boolean zzv() throws RemoteException {
        return false;
    }
}
