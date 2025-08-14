package com.google.android.gms.internal.ads;

import com.google.android.gms.ads.internal.client.zzba;
import java.util.concurrent.ScheduledExecutorService;

public final class zzeov implements zzgyt {
    private final zzgzg zza;
    private final zzgzg zzb;

    public zzeov(zzgzg zzgzg, zzgzg zzgzg2) {
        this.zza = zzgzg;
        this.zzb = zzgzg2;
    }

    public final /* bridge */ /* synthetic */ Object zzb() {
        zzfui zzfui;
        zzeol zza2 = zzeon.zza();
        ScheduledExecutorService scheduledExecutorService = (ScheduledExecutorService) this.zzb.zzb();
        if (((Boolean) zzba.zzc().zzb(zzbbr.zzdQ)).booleanValue()) {
            zzfui = zzfui.zzn(new zzeqr(zza2, (long) ((Integer) zzba.zzc().zzb(zzbbr.zzdR)).intValue(), scheduledExecutorService));
        } else {
            zzfui = zzfui.zzm();
        }
        zzgzb.zzb(zzfui);
        return zzfui;
    }
}
