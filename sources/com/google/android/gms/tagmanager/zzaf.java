package com.google.android.gms.tagmanager;

import com.google.android.gms.common.api.Status;

final class zzaf implements zzdf {
    final /* synthetic */ zzak zza;

    /* synthetic */ zzaf(zzak zzak, zzae zzae) {
        this.zza = zzak;
    }

    public final void zza(int i10) {
        if (i10 == 4) {
            this.zza.zzi.zzc();
        }
        synchronized (this.zza) {
            if (!this.zza.isReady()) {
                if (this.zza.zzl != null) {
                    zzak zzak = this.zza;
                    zzak.setResult(zzak.zzl);
                } else {
                    zzak zzak2 = this.zza;
                    zzak2.setResult(zzak2.createFailedResult(Status.RESULT_TIMEOUT));
                }
            }
        }
        this.zza.zzr(this.zza.zzi.zzb());
    }
}
