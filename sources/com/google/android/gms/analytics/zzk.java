package com.google.android.gms.analytics;

import androidx.annotation.VisibleForTesting;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.Clock;
import java.util.ArrayList;
import java.util.List;

public class zzk {
    protected final zzh zza;
    private final zzr zzb;
    private final List zzc = new ArrayList();

    @VisibleForTesting
    protected zzk(zzr zzr, Clock clock) {
        Preconditions.checkNotNull(zzr);
        this.zzb = zzr;
        zzh zzh = new zzh(this, clock);
        zzh.zzh();
        this.zza = zzh;
    }

    /* access modifiers changed from: protected */
    public void zze(zzh zzh) {
        throw null;
    }

    /* access modifiers changed from: protected */
    public final zzr zzm() {
        return this.zzb;
    }

    /* access modifiers changed from: protected */
    public final void zzn(zzh zzh) {
        for (zzi zza2 : this.zzc) {
            zza2.zza();
        }
    }
}
