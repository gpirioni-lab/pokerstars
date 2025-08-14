package com.google.android.gms.internal.gtm;

import android.content.Context;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.DefaultClock;
import com.google.android.gms.tagmanager.zzcf;
import com.google.android.gms.tagmanager.zzco;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ScheduledExecutorService;

@VisibleForTesting
public final class zzgt {
    private final Context zza;
    private final zzpo zzb;
    private final ExecutorService zzc;
    private final ScheduledExecutorService zzd;
    private final zzco zze;
    private final zzcf zzf;

    public zzgt(Context context, zzco zzco, zzcf zzcf) {
        zzpo zzpo = new zzpo(context);
        ExecutorService zza2 = zzjn.zza(context);
        ScheduledExecutorService zza3 = zzjp.zza;
        this.zza = ((Context) Preconditions.checkNotNull(context)).getApplicationContext();
        this.zze = (zzco) Preconditions.checkNotNull(zzco);
        this.zzf = (zzcf) Preconditions.checkNotNull(zzcf);
        this.zzb = (zzpo) Preconditions.checkNotNull(zzpo);
        this.zzc = (ExecutorService) Preconditions.checkNotNull(zza2);
        this.zzd = (ScheduledExecutorService) Preconditions.checkNotNull(zza3);
    }

    public final zzgs zza(String str, @Nullable String str2, @Nullable String str3) {
        zzid zzid = new zzid(this.zza, this.zze, this.zzf, str);
        zzgu zzgu = new zzgu(this.zza, str);
        return new zzgs(this.zza, str, str2, str3, zzid, this.zzb, this.zzc, this.zzd, this.zze, DefaultClock.getInstance(), zzgu);
    }
}
