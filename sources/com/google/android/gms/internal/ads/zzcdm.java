package com.google.android.gms.internal.ads;

import com.google.android.gms.ads.internal.client.zzba;
import com.google.android.gms.ads.internal.util.zzb;
import com.google.android.gms.ads.internal.util.zzs;
import com.google.android.gms.ads.internal.zzt;
import com.google.common.util.concurrent.ListenableFuture;

public final class zzcdm extends zzb {
    final zzccj zza;
    final zzcdu zzb;
    private final String zzc;
    private final String[] zzd;

    zzcdm(zzccj zzccj, zzcdu zzcdu, String str, String[] strArr) {
        this.zza = zzccj;
        this.zzb = zzcdu;
        this.zzc = str;
        this.zzd = strArr;
        zzt.zzy().zzb(this);
    }

    public final void zza() {
        try {
            this.zzb.zzu(this.zzc, this.zzd);
        } finally {
            zzs.zza.post(new zzcdl(this));
        }
    }

    public final ListenableFuture zzb() {
        if (!((Boolean) zzba.zzc().zzb(zzbbr.zzbT)).booleanValue() || !(this.zzb instanceof zzced)) {
            return super.zzb();
        }
        return zzcan.zze.zzb(new zzcdk(this));
    }

    /* access modifiers changed from: package-private */
    public final /* synthetic */ Boolean zzd() throws Exception {
        return Boolean.valueOf(this.zzb.zzw(this.zzc, this.zzd, this));
    }

    public final String zze() {
        return this.zzc;
    }
}
