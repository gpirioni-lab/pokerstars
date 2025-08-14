package com.google.android.gms.internal.ads;

import android.content.Context;
import com.google.android.gms.ads.AdFormat;
import com.google.android.gms.ads.internal.client.zzba;
import com.google.android.gms.ads.internal.client.zzq;
import com.google.android.gms.ads.nonagon.signalgeneration.zzac;
import com.google.android.gms.ads.nonagon.signalgeneration.zzg;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

public final class zzerq implements zzesj {
    private final String zza;
    private final zzfyo zzb;
    private final ScheduledExecutorService zzc;
    private final Context zzd;
    private final zzfca zze;
    private final zzchd zzf;

    zzerq(zzfyo zzfyo, ScheduledExecutorService scheduledExecutorService, String str, Context context, zzfca zzfca, zzchd zzchd) {
        this.zzb = zzfyo;
        this.zzc = scheduledExecutorService;
        this.zza = str;
        this.zzd = context;
        this.zze = zzfca;
        this.zzf = zzchd;
    }

    public static /* synthetic */ ListenableFuture zzc(zzerq zzerq) {
        String str = zzerq.zza;
        if (((Boolean) zzba.zzc().zzb(zzbbr.zzgY)).booleanValue()) {
            str = AdFormat.UNKNOWN.name();
        }
        zzg zzo = zzerq.zzf.zzo();
        zzcvq zzcvq = new zzcvq();
        zzcvq.zze(zzerq.zzd);
        zzfby zzfby = new zzfby();
        zzfby.zzs("adUnitId");
        zzfby.zzE(zzerq.zze.zzd);
        zzfby.zzr(new zzq());
        zzfby.zzx(true);
        zzcvq.zzi(zzfby.zzG());
        zzo.zza(zzcvq.zzj());
        zzac zzac = new zzac();
        zzac.zza(str);
        zzo.zzb(zzac.zzb());
        new zzdbt();
        return zzfye.zze(zzfye.zzm((zzfxv) zzfye.zzo(zzfxv.zzu(zzo.zzc().zzc()), ((Long) zzba.zzc().zzb(zzbbr.zzgZ)).longValue(), TimeUnit.MILLISECONDS, zzerq.zzc), zzero.zza, zzerq.zzb), Exception.class, zzerp.zza, zzerq.zzb);
    }

    public final int zza() {
        return 33;
    }

    public final ListenableFuture zzb() {
        if (!((Boolean) zzba.zzc().zzb(zzbbr.zzgX)).booleanValue() || this.zze.zzq) {
            return zzfye.zzh(new zzerr((String) null));
        }
        return zzfye.zzk(new zzern(this), this.zzb);
    }
}
