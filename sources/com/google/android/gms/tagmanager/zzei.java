package com.google.android.gms.tagmanager;

import android.content.Context;
import com.google.android.gms.common.util.VisibleForTesting;
import com.google.android.gms.internal.gtm.zzgb;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

final class zzei implements zzai {
    private final String zza;
    private final Context zzb;
    private final ScheduledExecutorService zzc = zzgb.zza().zzb(1, 2);
    private ScheduledFuture zzd;
    private boolean zze;
    private final zzao zzf;
    private String zzg;
    private zzdf zzh;
    private final zzeh zzi = new zzeh(this);

    @VisibleForTesting
    zzei(Context context, String str, zzao zzao, zzeg zzeg, zzeh zzeh) {
        this.zzf = zzao;
        this.zzb = context;
        this.zza = str;
    }

    private final synchronized void zzd() {
        if (this.zze) {
            throw new IllegalStateException("called method after closed");
        }
    }

    public final synchronized void release() {
        zzd();
        ScheduledFuture scheduledFuture = this.zzd;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(false);
        }
        this.zzc.shutdown();
        this.zze = true;
    }

    public final synchronized void zza(long j10, String str) {
        String str2 = this.zza;
        zzdg.zzb.zzd("loadAfterDelay: containerId=" + str2 + " delay=" + j10);
        zzd();
        if (this.zzh != null) {
            ScheduledFuture scheduledFuture = this.zzd;
            if (scheduledFuture != null) {
                scheduledFuture.cancel(false);
            }
            ScheduledExecutorService scheduledExecutorService = this.zzc;
            zzeh zzeh = this.zzi;
            zzao zzao = this.zzf;
            zzei zzei = zzeh.zza;
            zzef zzef = new zzef(zzei.zzb, zzei.zza, zzao);
            zzef.zzb(this.zzh);
            zzef.zza(this.zzg);
            zzef.zzc(str);
            this.zzd = scheduledExecutorService.schedule(zzef, j10, TimeUnit.MILLISECONDS);
        } else {
            throw new IllegalStateException("callback must be set before loadAfterDelay() is called.");
        }
    }

    public final synchronized void zzb(String str) {
        zzd();
        this.zzg = str;
    }

    public final synchronized void zzc(zzdf zzdf) {
        zzd();
        this.zzh = zzdf;
    }
}
