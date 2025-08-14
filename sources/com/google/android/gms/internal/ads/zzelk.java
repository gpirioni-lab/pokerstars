package com.google.android.gms.internal.ads;

import com.google.android.gms.ads.internal.client.zzbh;

public final class zzelk {
    private final zzdin zza;
    private final zzekx zzb;
    private final zzcwl zzc;

    public zzelk(zzdin zzdin, zzfgo zzfgo) {
        this.zza = zzdin;
        zzekx zzekx = new zzekx(zzfgo);
        this.zzb = zzekx;
        this.zzc = new zzelj(zzekx, zzdin.zzg());
    }

    public final zzcwl zza() {
        return this.zzc;
    }

    public final zzcxw zzb() {
        return this.zzb;
    }

    public final zzdgh zzc() {
        return new zzdgh(this.zza, this.zzb.zzg());
    }

    public final zzekx zzd() {
        return this.zzb;
    }

    public final void zze(zzbh zzbh) {
        this.zzb.zzj(zzbh);
    }
}
