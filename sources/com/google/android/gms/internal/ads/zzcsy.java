package com.google.android.gms.internal.ads;

import com.google.android.gms.ads.internal.overlay.zzo;
import java.util.concurrent.atomic.AtomicBoolean;

public final class zzcsy implements zzo {
    private final zzcxp zza;
    private final AtomicBoolean zzb = new AtomicBoolean(false);
    private final AtomicBoolean zzc = new AtomicBoolean(false);

    public zzcsy(zzcxp zzcxp) {
        this.zza = zzcxp;
    }

    private final void zzh() {
        if (!this.zzc.get()) {
            this.zzc.set(true);
            this.zza.zza();
        }
    }

    public final void zzbL() {
    }

    public final void zzbo() {
    }

    public final void zzbu() {
        zzh();
    }

    public final void zzbv() {
        this.zza.zzc();
    }

    public final void zzbx() {
    }

    public final void zzby(int i10) {
        this.zzb.set(true);
        zzh();
    }

    public final boolean zzg() {
        return this.zzb.get();
    }
}
