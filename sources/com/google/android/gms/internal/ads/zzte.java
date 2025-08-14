package com.google.android.gms.internal.ads;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

final class zzte {
    private final zzabi zza;
    private final Map zzb = new HashMap();
    private final Set zzc = new HashSet();
    private final Map zzd = new HashMap();
    private zzgh zze;

    public zzte(zzabi zzabi) {
        this.zza = zzabi;
    }

    public final void zza(zzgh zzgh) {
        if (zzgh != this.zze) {
            this.zze = zzgh;
            this.zzb.clear();
            this.zzd.clear();
        }
    }
}
