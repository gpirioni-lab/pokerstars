package com.google.android.gms.internal.ads;

import com.google.android.gms.ads.internal.client.zzba;
import com.google.android.gms.tasks.Tasks;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

public final class zzeuf implements zzesj {
    private final zzbzj zza;
    private final String zzb;
    private final ScheduledExecutorService zzc;
    private final zzfyo zzd;
    private final zzawh zze;

    zzeuf(String str, zzawh zzawh, zzbzj zzbzj, ScheduledExecutorService scheduledExecutorService, zzfyo zzfyo) {
        this.zzb = str;
        this.zze = zzawh;
        this.zza = zzbzj;
        this.zzc = scheduledExecutorService;
        this.zzd = zzfyo;
    }

    public final int zza() {
        return 43;
    }

    public final ListenableFuture zzb() {
        if (((Boolean) zzba.zzc().zzb(zzbbr.zzcy)).booleanValue()) {
            if (((Boolean) zzba.zzc().zzb(zzbbr.zzcD)).booleanValue()) {
                ListenableFuture zzn = zzfye.zzn(zzfom.zza(Tasks.forResult(null)), zzeud.zza, this.zzd);
                if (((Boolean) zzbcz.zza.zze()).booleanValue()) {
                    zzn = zzfye.zzo(zzn, ((Long) zzbcz.zzb.zze()).longValue(), TimeUnit.MILLISECONDS, this.zzc);
                }
                return zzfye.zze(zzn, Exception.class, new zzeue(this), this.zzd);
            }
        }
        return zzfye.zzh(new zzeug((String) null, -1));
    }

    /* access modifiers changed from: package-private */
    public final /* synthetic */ zzeug zzc(Exception exc) {
        this.zza.zzu(exc, "AppSetIdInfoGmscoreSignal");
        return new zzeug((String) null, -1);
    }
}
