package com.google.android.gms.internal.ads;

public final class zzcj {
    private final zzaf zza = new zzaf();

    public final zzcj zza(int i10) {
        this.zza.zza(i10);
        return this;
    }

    public final zzcj zzb(zzcl zzcl) {
        zzaf zzaf = this.zza;
        zzah zza2 = zzcl.zzd;
        for (int i10 = 0; i10 < zza2.zzb(); i10++) {
            zzaf.zza(zza2.zza(i10));
        }
        return this;
    }

    public final zzcj zzc(int... iArr) {
        zzaf zzaf = this.zza;
        for (int i10 = 0; i10 < 19; i10++) {
            zzaf.zza(iArr[i10]);
        }
        return this;
    }

    public final zzcj zzd(int i10, boolean z10) {
        zzaf zzaf = this.zza;
        if (z10) {
            zzaf.zza(i10);
        }
        return this;
    }

    public final zzcl zze() {
        return new zzcl(this.zza.zzb(), (zzck) null);
    }
}
