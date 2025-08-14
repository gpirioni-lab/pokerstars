package com.google.android.gms.internal.gtm;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.Preconditions;
import java.util.ArrayList;

final class zzgn implements Runnable, zzpl {
    final /* synthetic */ zzgs zza;

    /* synthetic */ zzgn(zzgs zzgs, zzgm zzgm) {
        this.zza = zzgs;
    }

    public final void run() {
        boolean z10 = true;
        if (this.zza.zzm != 1) {
            z10 = false;
        }
        Preconditions.checkState(z10);
        ArrayList arrayList = new ArrayList();
        this.zza.zzp = false;
        if (zzhv.zza().zze(this.zza.zzb)) {
            arrayList.add(0);
        } else {
            zzgs zzgs = this.zza;
            zzgs.zzp = zzgs.zzk.zzf();
            if (!this.zza.zzp) {
                arrayList.add(0);
                arrayList.add(1);
            } else {
                arrayList.add(1);
                arrayList.add(0);
            }
            arrayList.add(2);
        }
        zzgs zzgs2 = this.zza;
        zzgs2.zzf.zzc(zzgs2.zzb, zzgs2.zzd, zzgs2.zzc, arrayList, this, zzgs2.zzk);
    }

    public final void zza(zzpv zzpv) {
        if (zzpv.getStatus() == Status.RESULT_SUCCESS) {
            zzgs zzgs = this.zza;
            zzgs.zzg.execute(new zzgr(zzgs, zzpv));
            return;
        }
        zzgs zzgs2 = this.zza;
        zzgs2.zzg.execute(new zzgl(zzgs2, (zzgk) null));
    }
}
