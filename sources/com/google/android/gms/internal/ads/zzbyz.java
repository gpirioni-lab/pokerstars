package com.google.android.gms.internal.ads;

import android.content.Context;
import com.google.android.gms.ads.identifier.AdvertisingIdClient;
import com.google.android.gms.common.GooglePlayServicesNotAvailableException;
import com.google.android.gms.common.GooglePlayServicesRepairableException;
import java.io.IOException;

final class zzbyz implements Runnable {
    final /* synthetic */ Context zza;
    final /* synthetic */ zzcas zzb;

    zzbyz(zzbza zzbza, Context context, zzcas zzcas) {
        this.zza = context;
        this.zzb = zzcas;
    }

    public final void run() {
        try {
            this.zzb.zzc(AdvertisingIdClient.getAdvertisingIdInfo(this.zza));
        } catch (GooglePlayServicesNotAvailableException | GooglePlayServicesRepairableException | IOException | IllegalStateException e10) {
            this.zzb.zzd(e10);
            zzcaa.zzh("Exception while getting advertising Id info", e10);
        }
    }
}
