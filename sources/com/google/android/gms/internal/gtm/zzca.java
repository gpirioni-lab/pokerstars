package com.google.android.gms.internal.gtm;

import com.google.android.gms.analytics.zzr;

final class zzca extends zzcy {
    final /* synthetic */ zzce zza;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    zzca(zzce zzce, zzbx zzbx) {
        super(zzbx);
        this.zza = zzce;
    }

    public final void zza() {
        zzce zzce = this.zza;
        zzr.zzh();
        if (zzce.zzg()) {
            zzce.zzN("Inactivity, disconnecting from device AnalyticsService");
            zzce.zzc();
        }
    }
}
