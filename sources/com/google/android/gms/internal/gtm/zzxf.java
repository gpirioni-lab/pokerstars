package com.google.android.gms.internal.gtm;

import java.util.ArrayList;
import java.util.List;

public abstract class zzxf extends zzxj implements zzyv {
    protected zzwy zza = zzwy.zze();

    private final void zzc(zzxh zzxh) {
        if (zzxh.zza != ((zzxj) zzb(6, (Object) null, (Object) null))) {
            throw new IllegalArgumentException("This extension is for a different message type.  Please make sure that you are not suppressing any generics type warnings.");
        }
    }

    /* access modifiers changed from: package-private */
    public final zzwy zzT() {
        if (this.zza.zzl()) {
            this.zza = this.zza.clone();
        }
        return this.zza;
    }

    public final Object zzU(zzwr zzwr) {
        zzxh zzxh = (zzxh) zzwr;
        zzc(zzxh);
        Object zzf = this.zza.zzf(zzxh.zzd);
        if (zzf == null) {
            return zzxh.zzb;
        }
        zzxg zzxg = zzxh.zzd;
        if (!zzxg.zzd) {
            return zzxh.zza(zzf);
        }
        if (zzxg.zzc.zza() != zzaap.ENUM) {
            return zzf;
        }
        ArrayList arrayList = new ArrayList();
        for (Object zza2 : (List) zzf) {
            arrayList.add(zzxh.zza(zza2));
        }
        return arrayList;
    }

    public final boolean zzV(zzwr zzwr) {
        zzxh zzxh = (zzxh) zzwr;
        zzc(zzxh);
        zzwy zzwy = this.zza;
        zzxg zzxg = zzxh.zzd;
        if (zzxg.zzd) {
            throw new IllegalArgumentException("hasField() can only be called on non-repeated fields.");
        } else if (zzwy.zza.get(zzxg) != null) {
            return true;
        } else {
            return false;
        }
    }
}
