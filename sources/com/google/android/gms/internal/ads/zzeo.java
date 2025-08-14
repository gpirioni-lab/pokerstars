package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;

final class zzeo {
    public final Object zza;
    private zzaf zzb = new zzaf();
    private boolean zzc;
    private boolean zzd;

    public zzeo(Object obj) {
        this.zza = obj;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || zzeo.class != obj.getClass()) {
            return false;
        }
        return this.zza.equals(((zzeo) obj).zza);
    }

    public final int hashCode() {
        return this.zza.hashCode();
    }

    public final void zza(int i10, zzem zzem) {
        if (!this.zzd) {
            if (i10 != -1) {
                this.zzb.zza(i10);
            }
            this.zzc = true;
            zzem.zza(this.zza);
        }
    }

    public final void zzb(zzen zzen) {
        if (!this.zzd && this.zzc) {
            zzah zzb2 = this.zzb.zzb();
            this.zzb = new zzaf();
            this.zzc = false;
            zzen.zza(this.zza, zzb2);
        }
    }

    public final void zzc(zzen zzen) {
        this.zzd = true;
        if (this.zzc) {
            this.zzc = false;
            zzen.zza(this.zza, this.zzb.zzb());
        }
    }
}
