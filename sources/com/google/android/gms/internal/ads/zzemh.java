package com.google.android.gms.internal.ads;

import com.google.android.gms.ads.internal.client.zzba;
import com.google.android.gms.ads.nonagon.signalgeneration.zzf;
import com.google.common.util.concurrent.ListenableFuture;

public final class zzemh implements zzesj {
    private final zzfyo zza;
    private final zzfca zzb;
    private final zzfcn zzc;

    zzemh(zzfyo zzfyo, zzfca zzfca, zzfcn zzfcn) {
        this.zza = zzfyo;
        this.zzb = zzfca;
        this.zzc = zzfcn;
    }

    public final int zza() {
        return 5;
    }

    public final ListenableFuture zzb() {
        return this.zza.zzb(new zzemg(this));
    }

    /* access modifiers changed from: package-private */
    public final /* synthetic */ zzemi zzc() throws Exception {
        String str = null;
        if (((Boolean) zzba.zzc().zzb(zzbbr.zzhb)).booleanValue() && "requester_type_2".equals(zzf.zzb(this.zzb.zzd))) {
            str = zzfcn.zza();
        }
        return new zzemi(str);
    }
}
