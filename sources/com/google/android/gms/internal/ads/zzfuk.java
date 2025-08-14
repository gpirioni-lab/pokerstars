package com.google.android.gms.internal.ads;

import java.util.Iterator;

final class zzfuk extends zzfse {
    final /* synthetic */ Iterator zza;
    final /* synthetic */ zzfrj zzb;

    zzfuk(Iterator it, zzfrj zzfrj) {
        this.zza = it;
        this.zzb = zzfrj;
    }

    /* access modifiers changed from: protected */
    public final Object zza() {
        while (this.zza.hasNext()) {
            Object next = this.zza.next();
            if (this.zzb.zza(next)) {
                return next;
            }
        }
        zzb();
        return null;
    }
}
