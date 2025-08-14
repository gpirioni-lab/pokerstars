package com.google.android.gms.internal.ads;

import android.content.Context;
import com.google.android.gms.ads.internal.client.zzba;
import com.google.android.gms.ads.internal.zzt;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.Set;

public final class zzeqn implements zzesj {
    private final zzfyo zza;
    private final Context zzb;
    private final Set zzc;

    public zzeqn(zzfyo zzfyo, Context context, Set set) {
        this.zza = zzfyo;
        this.zzb = context;
        this.zzc = set;
    }

    public final int zza() {
        return 27;
    }

    public final ListenableFuture zzb() {
        return this.zza.zzb(new zzeqm(this));
    }

    /* access modifiers changed from: package-private */
    public final /* synthetic */ zzeqo zzc() throws Exception {
        if (((Boolean) zzba.zzc().zzb(zzbbr.zzeR)).booleanValue()) {
            Set set = this.zzc;
            if (set.contains("rewarded") || set.contains("interstitial") || set.contains("native") || set.contains("banner")) {
                return new zzeqo(zzt.zzA().zze(this.zzb));
            }
        }
        return new zzeqo((String) null);
    }
}
