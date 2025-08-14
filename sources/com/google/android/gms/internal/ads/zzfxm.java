package com.google.android.gms.internal.ads;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

final class zzfxm extends zzfxo {
    zzfxm(zzfty zzfty, boolean z10) {
        super(zzfty, z10);
        zzv();
    }

    public final /* bridge */ /* synthetic */ Object zzG(List list) {
        Object obj;
        ArrayList zza = zzfur.zza(list.size());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            zzfxn zzfxn = (zzfxn) it.next();
            if (zzfxn != null) {
                obj = zzfxn.zza;
            } else {
                obj = null;
            }
            zza.add(obj);
        }
        return Collections.unmodifiableList(zza);
    }
}
