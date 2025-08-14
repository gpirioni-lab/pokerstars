package com.google.android.gms.internal.ads;

import java.util.Collections;
import java.util.List;

abstract class zzfxo extends zzfxd {
    private List zza;

    zzfxo(zzfty zzfty, boolean z10) {
        super(zzfty, z10, true);
        List list;
        if (zzfty.isEmpty()) {
            list = Collections.emptyList();
        } else {
            list = zzfur.zza(zzfty.size());
        }
        for (int i10 = 0; i10 < zzfty.size(); i10++) {
            list.add((Object) null);
        }
        this.zza = list;
    }

    /* access modifiers changed from: package-private */
    public abstract Object zzG(List list);

    /* access modifiers changed from: package-private */
    public final void zzf(int i10, Object obj) {
        List list = this.zza;
        if (list != null) {
            list.set(i10, new zzfxn(obj));
        }
    }

    /* access modifiers changed from: package-private */
    public final void zzu() {
        List list = this.zza;
        if (list != null) {
            zzc(zzG(list));
        }
    }

    /* access modifiers changed from: package-private */
    public final void zzy(int i10) {
        super.zzy(i10);
        this.zza = null;
    }
}
