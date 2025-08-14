package com.google.android.gms.internal.ads;

public final class zzok {
    /* access modifiers changed from: private */
    public boolean zza;
    /* access modifiers changed from: private */
    public boolean zzb;
    /* access modifiers changed from: private */
    public boolean zzc;

    public final zzok zza(boolean z10) {
        this.zza = true;
        return this;
    }

    public final zzok zzb(boolean z10) {
        this.zzb = z10;
        return this;
    }

    public final zzok zzc(boolean z10) {
        this.zzc = z10;
        return this;
    }

    public final zzom zzd() {
        if (this.zza || (!this.zzb && !this.zzc)) {
            return new zzom(this, (zzol) null);
        }
        throw new IllegalStateException("Secondary offload attribute fields are true but primary isFormatSupported is false");
    }
}
