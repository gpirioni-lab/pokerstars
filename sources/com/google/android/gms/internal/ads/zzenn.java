package com.google.android.gms.internal.ads;

import android.content.Context;
import androidx.annotation.VisibleForTesting;
import com.google.android.gms.ads.internal.client.zzba;
import com.google.android.gms.appset.AppSet;
import com.google.android.gms.appset.AppSetIdClient;
import com.google.android.gms.appset.AppSetIdInfo;
import com.google.android.gms.tasks.Task;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

public final class zzenn implements zzesj {
    @VisibleForTesting
    final zzbzj zza;
    @VisibleForTesting
    AppSetIdClient zzb;
    private final ScheduledExecutorService zzc;
    private final zzfyo zzd;
    private final Context zze;

    zzenn(Context context, zzbzj zzbzj, ScheduledExecutorService scheduledExecutorService, zzfyo zzfyo) {
        if (!((Boolean) zzba.zzc().zzb(zzbbr.zzcC)).booleanValue()) {
            this.zzb = AppSet.getClient(context);
        }
        this.zze = context;
        this.zza = zzbzj;
        this.zzc = scheduledExecutorService;
        this.zzd = zzfyo;
    }

    public final int zza() {
        return 11;
    }

    public final ListenableFuture zzb() {
        Task<AppSetIdInfo> task;
        if (((Boolean) zzba.zzc().zzb(zzbbr.zzcy)).booleanValue()) {
            if (!((Boolean) zzba.zzc().zzb(zzbbr.zzcD)).booleanValue()) {
                if (!((Boolean) zzba.zzc().zzb(zzbbr.zzcz)).booleanValue()) {
                    return zzfye.zzm(zzfom.zza(this.zzb.getAppSetIdInfo()), zzenk.zza, zzcan.zzf);
                }
                if (((Boolean) zzba.zzc().zzb(zzbbr.zzcC)).booleanValue()) {
                    task = zzfde.zza(this.zze);
                } else {
                    task = this.zzb.getAppSetIdInfo();
                }
                if (task == null) {
                    return zzfye.zzh(new zzeno((String) null, -1));
                }
                ListenableFuture zzn = zzfye.zzn(zzfom.zza(task), zzenl.zza, zzcan.zzf);
                if (((Boolean) zzba.zzc().zzb(zzbbr.zzcA)).booleanValue()) {
                    zzn = zzfye.zzo(zzn, ((Long) zzba.zzc().zzb(zzbbr.zzcB)).longValue(), TimeUnit.MILLISECONDS, this.zzc);
                }
                return zzfye.zze(zzn, Exception.class, new zzenm(this), this.zzd);
            }
        }
        return zzfye.zzh(new zzeno((String) null, -1));
    }
}
