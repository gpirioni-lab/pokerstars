package com.google.android.gms.internal.ads;

import android.content.Context;
import com.google.android.gms.ads.internal.client.zzff;
import com.google.android.gms.common.util.Clock;

public final class zzbxh {
    private final Clock zza;
    private final zzbxf zzb;

    zzbxh(Clock clock, zzbxf zzbxf) {
        this.zza = clock;
        this.zzb = zzbxf;
    }

    public static zzbxh zza(Context context) {
        return zzbyg.zzd(context).zzb();
    }

    public final void zzb(int i10, long j10) {
        this.zzb.zzb(i10, j10);
    }

    public final void zzc() {
        this.zzb.zza();
    }

    public final void zzd(zzff zzff) {
        this.zzb.zzb(-1, this.zza.currentTimeMillis());
    }

    public final void zze() {
        this.zzb.zzb(-1, this.zza.currentTimeMillis());
    }
}
