package com.google.android.gms.tagmanager;

import com.google.android.gms.internal.gtm.zzam;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

abstract class zzbt {
    private final Set zzr;
    private final String zzs;

    public zzbt(String str, String... strArr) {
        this.zzs = str;
        this.zzr = new HashSet(strArr.length);
        for (String add : strArr) {
            this.zzr.add(add);
        }
    }

    public abstract zzam zza(Map map);

    public abstract boolean zzb();

    public final String zze() {
        return this.zzs;
    }

    public final Set zzf() {
        return this.zzr;
    }

    /* access modifiers changed from: package-private */
    public final boolean zzg(Set set) {
        return set.containsAll(this.zzr);
    }
}
