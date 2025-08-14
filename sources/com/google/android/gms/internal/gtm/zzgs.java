package com.google.android.gms.internal.gtm;

import android.content.Context;
import android.os.Bundle;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.Clock;
import com.google.android.gms.tagmanager.zzco;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

@VisibleForTesting
public final class zzgs {
    /* access modifiers changed from: private */
    public final Context zza;
    /* access modifiers changed from: private */
    public final String zzb;
    /* access modifiers changed from: private */
    public final String zzc;
    /* access modifiers changed from: private */
    public final String zzd;
    /* access modifiers changed from: private */
    public final zzid zze;
    /* access modifiers changed from: private */
    public final zzpo zzf;
    /* access modifiers changed from: private */
    public final ExecutorService zzg;
    private final ScheduledExecutorService zzh;
    /* access modifiers changed from: private */
    public final zzco zzi;
    /* access modifiers changed from: private */
    public final Clock zzj;
    /* access modifiers changed from: private */
    public final zzgu zzk;
    /* access modifiers changed from: private */
    public zzic zzl;
    /* access modifiers changed from: private */
    public volatile int zzm = 1;
    /* access modifiers changed from: private */
    public List zzn = new ArrayList();
    private ScheduledFuture zzo = null;
    /* access modifiers changed from: private */
    public boolean zzp = false;

    zzgs(Context context, String str, @Nullable String str2, @Nullable String str3, zzid zzid, zzpo zzpo, ExecutorService executorService, ScheduledExecutorService scheduledExecutorService, zzco zzco, Clock clock, zzgu zzgu) {
        this.zza = context;
        String str4 = (String) Preconditions.checkNotNull(str);
        this.zzb = str4;
        this.zze = (zzid) Preconditions.checkNotNull(zzid);
        this.zzf = (zzpo) Preconditions.checkNotNull(zzpo);
        ExecutorService executorService2 = (ExecutorService) Preconditions.checkNotNull(executorService);
        this.zzg = executorService2;
        this.zzh = (ScheduledExecutorService) Preconditions.checkNotNull(scheduledExecutorService);
        zzco zzco2 = (zzco) Preconditions.checkNotNull(zzco);
        this.zzi = zzco2;
        this.zzj = (Clock) Preconditions.checkNotNull(clock);
        this.zzk = (zzgu) Preconditions.checkNotNull(zzgu);
        this.zzc = str3;
        this.zzd = str2;
        this.zzn.add(new zzgz("gtm.load", new Bundle(), "gtm", new Date(), false, zzco2));
        zzho.zzd("Container " + str4 + "is scheduled for loading.");
        executorService2.execute(new zzgn(this, (zzgm) null));
    }

    static /* bridge */ /* synthetic */ void zzr(zzgs zzgs, long j10) {
        ScheduledFuture scheduledFuture = zzgs.zzo;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(false);
        }
        String str = zzgs.zzb;
        zzho.zzd("Refresh container " + str + " in " + j10 + "ms.");
        zzgs.zzo = zzgs.zzh.schedule(new zzgj(zzgs), j10, TimeUnit.MILLISECONDS);
    }

    public final void zzs() {
        this.zzg.execute(new zzgi(this));
    }

    @VisibleForTesting
    public final void zzt(zzgz zzgz) {
        this.zzg.execute(new zzgo(this, zzgz));
    }
}
