package com.google.android.gms.internal.ads;

import com.google.android.gms.common.util.Predicate;

public final /* synthetic */ class zzblr implements Predicate {
    public final /* synthetic */ zzbir zza;

    public /* synthetic */ zzblr(zzbir zzbir) {
        this.zza = zzbir;
    }

    public final boolean apply(Object obj) {
        zzbir zzbir = this.zza;
        zzbir zzbir2 = (zzbir) obj;
        if (!(zzbir2 instanceof zzblw) || !((zzblw) zzbir2).zzb.equals(zzbir)) {
            return false;
        }
        return true;
    }
}
