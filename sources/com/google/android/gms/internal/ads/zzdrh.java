package com.google.android.gms.internal.ads;

import com.google.android.gms.ads.internal.client.zzba;
import java.util.Map;
import java.util.concurrent.Executor;

@Deprecated
public final class zzdrh {
    /* access modifiers changed from: private */
    public final zzdrm zza;
    /* access modifiers changed from: private */
    public final Executor zzb;
    /* access modifiers changed from: private */
    public final Map zzc;

    public zzdrh(zzdrm zzdrm, Executor executor) {
        this.zza = zzdrm;
        this.zzc = zzdrm.zza();
        this.zzb = executor;
    }

    public final zzdrg zza() {
        zzdrg zzdrg = new zzdrg(this);
        zzdrg unused = zzdrg.zzb.putAll(zzdrg.zza.zzc);
        return zzdrg;
    }

    public final void zze() {
        if (((Boolean) zzba.zzc().zzb(zzbbr.zzkt)).booleanValue()) {
            zzdrg zza2 = zza();
            zza2.zzb("action", "pecr");
            zza2.zzg();
        }
    }
}
