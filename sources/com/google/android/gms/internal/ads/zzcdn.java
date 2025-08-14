package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public final class zzcdn implements Iterable {
    private final List zza = new ArrayList();

    public final Iterator iterator() {
        return this.zza.iterator();
    }

    /* access modifiers changed from: package-private */
    @Nullable
    public final zzcdm zza(zzccj zzccj) {
        Iterator it = iterator();
        while (it.hasNext()) {
            zzcdm zzcdm = (zzcdm) it.next();
            if (zzcdm.zza == zzccj) {
                return zzcdm;
            }
        }
        return null;
    }

    public final void zzb(zzcdm zzcdm) {
        this.zza.add(zzcdm);
    }

    public final void zzc(zzcdm zzcdm) {
        this.zza.remove(zzcdm);
    }

    public final boolean zzd(zzccj zzccj) {
        ArrayList<zzcdm> arrayList = new ArrayList<>();
        Iterator it = iterator();
        while (it.hasNext()) {
            zzcdm zzcdm = (zzcdm) it.next();
            if (zzcdm.zza == zzccj) {
                arrayList.add(zzcdm);
            }
        }
        if (arrayList.isEmpty()) {
            return false;
        }
        for (zzcdm zzcdm2 : arrayList) {
            zzcdm2.zzb.zzf();
        }
        return true;
    }
}
