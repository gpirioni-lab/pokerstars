package com.google.android.gms.internal.ads;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

public final class zzgyx extends zzgyp {
    private static final zzgzg zza = zzgyu.zza(Collections.emptyMap());

    /* synthetic */ zzgyx(Map map, zzgyv zzgyv) {
        super(map);
    }

    public static zzgyw zzc(int i10) {
        return new zzgyw(i10, (zzgyv) null);
    }

    /* renamed from: zzd */
    public final Map zzb() {
        LinkedHashMap zzb = zzgyq.zzb(zza().size());
        for (Map.Entry entry : zza().entrySet()) {
            zzb.put(entry.getKey(), ((zzgzg) entry.getValue()).zzb());
        }
        return Collections.unmodifiableMap(zzb);
    }
}
