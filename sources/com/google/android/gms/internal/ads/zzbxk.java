package com.google.android.gms.internal.ads;

import android.content.Context;
import com.google.android.gms.ads.internal.util.zzg;
import com.google.android.gms.common.util.Clock;

final class zzbxk {
    private Context zza;
    private Clock zzb;
    private zzg zzc;
    private zzbyf zzd;

    private zzbxk() {
    }

    /* synthetic */ zzbxk(zzbxj zzbxj) {
    }

    public final zzbxk zza(zzg zzg) {
        this.zzc = zzg;
        return this;
    }

    public final zzbxk zzb(Context context) {
        context.getClass();
        this.zza = context;
        return this;
    }

    public final zzbxk zzc(Clock clock) {
        clock.getClass();
        this.zzb = clock;
        return this;
    }

    public final zzbxk zzd(zzbyf zzbyf) {
        this.zzd = zzbyf;
        return this;
    }

    public final zzbyg zze() {
        zzgzb.zzc(this.zza, Context.class);
        zzgzb.zzc(this.zzb, Clock.class);
        zzgzb.zzc(this.zzc, zzg.class);
        zzgzb.zzc(this.zzd, zzbyf.class);
        return new zzbxm(this.zza, this.zzb, this.zzc, this.zzd, (zzbxl) null);
    }
}
