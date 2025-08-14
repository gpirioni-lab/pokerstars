package com.google.android.gms.analytics;

import android.annotation.TargetApi;
import android.app.job.JobParameters;
import android.app.job.JobService;
import android.content.Intent;
import androidx.annotation.NonNull;
import com.google.android.gms.internal.gtm.zzfo;
import com.google.android.gms.internal.gtm.zzfp;

@TargetApi(24)
public final class AnalyticsJobService extends JobService implements zzfo {
    private zzfp zza;

    private final zzfp zzb() {
        if (this.zza == null) {
            this.zza = new zzfp(this);
        }
        return this.zza;
    }

    public boolean callServiceStopSelfResult(int i10) {
        return stopSelfResult(i10);
    }

    public final void onCreate() {
        super.onCreate();
        zzb().zze();
    }

    public final void onDestroy() {
        zzb().zzf();
        super.onDestroy();
    }

    public final int onStartCommand(@NonNull Intent intent, int i10, int i11) {
        zzb().zza(intent, i10, i11);
        return 2;
    }

    public boolean onStartJob(@NonNull JobParameters jobParameters) {
        zzb().zzi(jobParameters);
        return true;
    }

    public boolean onStopJob(@NonNull JobParameters jobParameters) {
        return false;
    }

    @TargetApi(24)
    public final void zza(@NonNull JobParameters jobParameters, boolean z10) {
        jobFinished(jobParameters, false);
    }
}
