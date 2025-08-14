package com.google.android.gms.internal.ads;

import java.util.concurrent.Callable;

public final class zzasr implements Callable {
    private final zzary zza;
    private final zzanv zzb;

    public zzasr(zzary zzary, zzanv zzanv) {
        this.zza = zzary;
        this.zzb = zzanv;
    }

    public final /* bridge */ /* synthetic */ Object call() throws Exception {
        if (this.zza.zzl() != null) {
            this.zza.zzl().get();
        }
        zzaos zzc = this.zza.zzc();
        if (zzc == null) {
            return null;
        }
        try {
            synchronized (this.zzb) {
                zzanv zzanv = this.zzb;
                byte[] zzax = zzc.zzax();
                zzanv.zzak(zzax, 0, zzax.length, zzgrc.zza());
            }
            return null;
        } catch (zzgsc | NullPointerException unused) {
            return null;
        }
    }
}
