package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Bundle;
import android.os.RemoteException;
import com.google.android.gms.ads.internal.client.zzba;
import com.google.android.gms.dynamic.ObjectWrapper;
import com.google.android.gms.measurement.api.AppMeasurementSdk;

public final /* synthetic */ class zzbnx implements Runnable {
    public final /* synthetic */ zzbny zza;
    public final /* synthetic */ Context zzb;
    public final /* synthetic */ String zzc;

    public /* synthetic */ zzbnx(zzbny zzbny, Context context, String str) {
        this.zza = zzbny;
        this.zzb = context;
        this.zzc = str;
    }

    public final void run() {
        Context context = this.zzb;
        String str = this.zzc;
        zzbbr.zza(context);
        Bundle bundle = new Bundle();
        bundle.putBoolean("measurementEnabled", ((Boolean) zzba.zzc().zzb(zzbbr.zzai)).booleanValue());
        if (((Boolean) zzba.zzc().zzb(zzbbr.zzap)).booleanValue()) {
            bundle.putString("ad_storage", "denied");
            bundle.putString("analytics_storage", "denied");
        }
        try {
            ((zzchc) zzcae.zzb(context, "com.google.android.gms.ads.measurement.DynamiteMeasurementManager", zzbnw.zza)).zze(ObjectWrapper.wrap(context), new zzbnv(AppMeasurementSdk.getInstance(context, "FA-Ads", "am", str, bundle)));
        } catch (RemoteException | zzcad | NullPointerException e10) {
            zzcaa.zzl("#007 Could not call remote method.", e10);
        }
    }
}
