package com.google.android.gms.internal.ads;

import android.os.Bundle;
import java.util.Set;

public final class zzcyc extends zzdbs implements zzbhh {
    private final Bundle zzb = new Bundle();

    zzcyc(Set set) {
        super(set);
    }

    public final synchronized void zza(String str, Bundle bundle) {
        this.zzb.putAll(bundle);
        zzt(zzcyb.zza);
    }

    public final synchronized Bundle zzb() {
        return new Bundle(this.zzb);
    }
}
