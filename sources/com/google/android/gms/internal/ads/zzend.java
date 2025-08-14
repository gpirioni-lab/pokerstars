package com.google.android.gms.internal.ads;

import com.google.common.util.concurrent.ListenableFuture;

public final class zzend implements zzesj {
    private final zzfyo zza;
    private final zzfca zzb;
    private final zzcag zzc;
    private final zzbzn zzd;

    public zzend(zzfyo zzfyo, zzfca zzfca, zzcag zzcag, zzbzn zzbzn) {
        this.zza = zzfyo;
        this.zzb = zzfca;
        this.zzc = zzcag;
        this.zzd = zzbzn;
    }

    public final int zza() {
        return 9;
    }

    public final ListenableFuture zzb() {
        return this.zza.zzb(new zzenc(this));
    }

    /* access modifiers changed from: package-private */
    public final /* synthetic */ zzene zzc() throws Exception {
        return new zzene(this.zzb.zzj, this.zzc, this.zzd.zzm());
    }
}
