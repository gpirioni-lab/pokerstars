package com.google.android.gms.internal.ads;

import java.util.Collection;
import java.util.Iterator;
import java.util.Map;

final class zzfsi implements Iterator {
    final Iterator zza;
    Collection zzb;
    final /* synthetic */ zzfsj zzc;

    zzfsi(zzfsj zzfsj) {
        this.zzc = zzfsj;
        this.zza = zzfsj.zza.entrySet().iterator();
    }

    public final boolean hasNext() {
        return this.zza.hasNext();
    }

    public final /* bridge */ /* synthetic */ Object next() {
        Map.Entry entry = (Map.Entry) this.zza.next();
        this.zzb = (Collection) entry.getValue();
        return this.zzc.zza(entry);
    }

    public final void remove() {
        boolean z10;
        if (this.zzb != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        zzfri.zzj(z10, "no calls to next() since the last call to remove()");
        this.zza.remove();
        zzfsw zzfsw = this.zzc.zzb;
        zzfsw.zzb = zzfsw.zzb - this.zzb.size();
        this.zzb.clear();
        this.zzb = null;
    }
}
