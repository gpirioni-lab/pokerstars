package com.google.android.gms.internal.ads;

import com.google.common.util.concurrent.ListenableFuture;

public final class zzeop implements zzesj {
    private final zzfyo zza;
    private final zzdph zzb;
    private final String zzc;
    private final zzfca zzd;

    public zzeop(zzfyo zzfyo, zzdph zzdph, zzfca zzfca, String str) {
        this.zza = zzfyo;
        this.zzb = zzdph;
        this.zzd = zzfca;
        this.zzc = str;
    }

    public final int zza() {
        return 17;
    }

    public final ListenableFuture zzb() {
        return this.zza.zzb(new zzeoo(this));
    }

    /* access modifiers changed from: package-private */
    public final /* synthetic */ zzeoq zzc() throws Exception {
        return new zzeoq(this.zzb.zzb(this.zzd.zzf, this.zzc), this.zzb.zza());
    }
}
