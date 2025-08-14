package com.google.android.gms.internal.ads;

import android.os.RemoteException;
import android.view.View;
import com.google.android.gms.ads.nativead.NativeCustomFormatAd;
import com.google.android.gms.dynamic.ObjectWrapper;

public final class zzbri implements NativeCustomFormatAd.DisplayOpenMeasurement {
    private final zzbfq zza;

    public zzbri(zzbfq zzbfq) {
        this.zza = zzbfq;
        try {
            zzbfq.zzm();
        } catch (RemoteException e10) {
            zzcaa.zzh("", e10);
        }
    }

    public final void setView(View view) {
        try {
            this.zza.zzp(ObjectWrapper.wrap(view));
        } catch (RemoteException e10) {
            zzcaa.zzh("", e10);
        }
    }

    public final boolean start() {
        try {
            return this.zza.zzt();
        } catch (RemoteException e10) {
            zzcaa.zzh("", e10);
            return false;
        }
    }
}
