package com.google.android.gms.internal.ads;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executor;

public class zzdbs {
    protected final Map zza = new HashMap();

    protected zzdbs(Set set) {
        zzp(set);
    }

    public final synchronized void zzk(zzddo zzddo) {
        zzo(zzddo.zza, zzddo.zzb);
    }

    public final synchronized void zzo(Object obj, Executor executor) {
        this.zza.put(obj, executor);
    }

    public final synchronized void zzp(Set set) {
        Iterator it = set.iterator();
        while (it.hasNext()) {
            zzk((zzddo) it.next());
        }
    }

    /* access modifiers changed from: protected */
    public final synchronized void zzt(zzdbr zzdbr) {
        for (Map.Entry entry : this.zza.entrySet()) {
            ((Executor) entry.getValue()).execute(new zzdbq(zzdbr, entry.getKey()));
        }
    }
}
