package com.google.android.gms.tagmanager;

import android.os.Bundle;
import com.google.android.gms.measurement.AppMeasurement;
import java.util.Map;

final class zzbm extends zzcn {
    final /* synthetic */ AppMeasurement zza;

    zzbm(AppMeasurement appMeasurement) {
        this.zza = appMeasurement;
    }

    public final Map zzb() {
        return this.zza.getUserProperties(true);
    }

    public final void zzc(String str, String str2, Bundle bundle, long j10) {
        this.zza.logEventInternalNoInterceptor(str, str2, bundle, j10);
    }

    public final void zzd(zzci zzci) {
        this.zza.registerOnMeasurementEventListener(new zzbl(this, zzci));
    }

    public final void zze(zzcl zzcl) {
        this.zza.setEventInterceptor(new zzbk(this, zzcl));
    }
}
