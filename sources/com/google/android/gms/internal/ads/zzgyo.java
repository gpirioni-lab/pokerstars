package com.google.android.gms.internal.ads;

import java.util.LinkedHashMap;

public class zzgyo {
    final LinkedHashMap zza;

    zzgyo(int i10) {
        this.zza = zzgyq.zzb(i10);
    }

    /* access modifiers changed from: package-private */
    public final zzgyo zza(Object obj, zzgzg zzgzg) {
        LinkedHashMap linkedHashMap = this.zza;
        zzgzb.zza(obj, "key");
        zzgzb.zza(zzgzg, "provider");
        linkedHashMap.put(obj, zzgzg);
        return this;
    }
}
