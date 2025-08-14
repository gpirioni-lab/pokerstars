package com.google.android.gms.internal.ads;

import android.content.Context;
import androidx.annotation.Nullable;

public final class zzps {
    /* access modifiers changed from: private */
    public zzoj zza = zzoj.zza;
    private boolean zzb;
    /* access modifiers changed from: private */
    public final zzpr zzc = zzpr.zza;
    /* access modifiers changed from: private */
    @Nullable
    public zzpu zzd;
    /* access modifiers changed from: private */
    public zzpm zze;

    @Deprecated
    public final zzps zzc(zzoj zzoj) {
        this.zza = zzoj;
        return this;
    }

    public final zzps zzd(zzdr[] zzdrArr) {
        this.zzd = new zzpu(zzdrArr);
        return this;
    }

    public final zzqe zze() {
        zzdy.zzf(!this.zzb);
        this.zzb = true;
        if (this.zzd == null) {
            this.zzd = new zzpu(new zzdr[0]);
        }
        if (this.zze == null) {
            this.zze = new zzpm((Context) null);
        }
        return new zzqe(this, (zzqd) null);
    }
}
