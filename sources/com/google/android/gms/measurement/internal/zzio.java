package com.google.android.gms.measurement.internal;

import android.content.Context;
import android.os.Bundle;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.internal.measurement.zzdd;

@VisibleForTesting
public final class zzio {
    final Context zza;
    @Nullable
    String zzb;
    @Nullable
    String zzc;
    @Nullable
    String zzd;
    @Nullable
    Boolean zze;
    long zzf;
    @Nullable
    zzdd zzg;
    boolean zzh = true;
    @Nullable
    Long zzi;
    @Nullable
    String zzj;

    @VisibleForTesting
    public zzio(Context context, @Nullable zzdd zzdd, @Nullable Long l10) {
        Preconditions.checkNotNull(context);
        Context applicationContext = context.getApplicationContext();
        Preconditions.checkNotNull(applicationContext);
        this.zza = applicationContext;
        this.zzi = l10;
        if (zzdd != null) {
            this.zzg = zzdd;
            this.zzb = zzdd.zzf;
            this.zzc = zzdd.zze;
            this.zzd = zzdd.zzd;
            this.zzh = zzdd.zzc;
            this.zzf = zzdd.zzb;
            this.zzj = zzdd.zzh;
            Bundle bundle = zzdd.zzg;
            if (bundle != null) {
                this.zze = Boolean.valueOf(bundle.getBoolean("dataCollectionDefaultEnabled", true));
            }
        }
    }
}
