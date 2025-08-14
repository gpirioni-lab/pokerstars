package com.google.android.gms.internal.ads;

import android.content.Context;
import com.google.android.gms.common.util.Clock;
import java.util.concurrent.Executor;

public final class zzdhk implements zzgyt {
    private final zzgzg zza;
    private final zzgzg zzb;
    private final zzgzg zzc;
    private final zzgzg zzd;

    public zzdhk(zzgzg zzgzg, zzgzg zzgzg2, zzgzg zzgzg3, zzgzg zzgzg4) {
        this.zza = zzgzg;
        this.zzb = zzgzg2;
        this.zzc = zzgzg3;
        this.zzd = zzgzg4;
    }

    public final /* bridge */ /* synthetic */ Object zzb() {
        return new zzcpi((Executor) this.zzb.zzb(), new zzcou((Context) this.zzc.zzb(), (zzaub) this.zza.zzb()), (Clock) this.zzd.zzb());
    }
}
