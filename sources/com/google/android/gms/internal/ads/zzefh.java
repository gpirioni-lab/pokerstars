package com.google.android.gms.internal.ads;

import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

public final class zzefh implements zzedn {
    /* access modifiers changed from: private */
    public final zzcqz zza;
    private final zzeeo zzb;
    private final zzfyo zzc;
    /* access modifiers changed from: private */
    public final zzcwk zzd;
    private final ScheduledExecutorService zze;

    public zzefh(zzcqz zzcqz, zzeeo zzeeo, zzcwk zzcwk, ScheduledExecutorService scheduledExecutorService, zzfyo zzfyo) {
        this.zza = zzcqz;
        this.zzb = zzeeo;
        this.zzd = zzcwk;
        this.zze = scheduledExecutorService;
        this.zzc = zzfyo;
    }

    public final ListenableFuture zza(zzfbr zzfbr, zzfbe zzfbe) {
        return this.zzc.zzb(new zzefe(this, zzfbr, zzfbe));
    }

    public final boolean zzb(zzfbr zzfbr, zzfbe zzfbe) {
        if (zzfbr.zza.zza.zza() == null || !this.zzb.zzb(zzfbr, zzfbe)) {
            return false;
        }
        return true;
    }

    /* access modifiers changed from: package-private */
    public final /* synthetic */ zzcqc zzc(zzfbr zzfbr, zzfbe zzfbe) throws Exception {
        return this.zza.zzb(new zzcst(zzfbr, zzfbe, (String) null), new zzcrm(zzfbr.zza.zza.zza(), new zzeff(this, zzfbr, zzfbe))).zza();
    }

    /* access modifiers changed from: package-private */
    public final /* synthetic */ void zzf(zzfbr zzfbr, zzfbe zzfbe) {
        zzfye.zzr(zzfye.zzo(this.zzb.zza(zzfbr, zzfbe), (long) zzfbe.zzS, TimeUnit.SECONDS, this.zze), new zzefg(this), this.zzc);
    }
}
