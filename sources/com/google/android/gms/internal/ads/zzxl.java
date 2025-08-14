package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;

public abstract class zzxl {
    @Nullable
    private zzxk zza;
    @Nullable
    private zzxt zzb;

    @Nullable
    public zzlo zzc() {
        throw null;
    }

    public void zzi() {
        this.zza = null;
        this.zzb = null;
    }

    public void zzj(zzk zzk) {
        throw null;
    }

    public boolean zzm() {
        throw null;
    }

    public abstract zzxm zzo(zzlp[] zzlpArr, zzvs zzvs, zzts zzts, zzcw zzcw) throws zzil;

    public abstract void zzp(@Nullable Object obj);

    /* access modifiers changed from: protected */
    public final zzxt zzq() {
        zzxt zzxt = this.zzb;
        zzdy.zzb(zzxt);
        return zzxt;
    }

    public final void zzr(zzxk zzxk, zzxt zzxt) {
        this.zza = zzxk;
        this.zzb = zzxt;
    }

    /* access modifiers changed from: protected */
    public final void zzs() {
        zzxk zzxk = this.zza;
        if (zzxk != null) {
            zzxk.zzj();
        }
    }
}
