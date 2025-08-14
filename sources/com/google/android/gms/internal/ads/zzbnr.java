package com.google.android.gms.internal.ads;

import com.google.common.util.concurrent.ListenableFuture;

public final class zzbnr {
    private final zzbmu zza;
    private ListenableFuture zzb;

    zzbnr(zzbmu zzbmu) {
        this.zza = zzbmu;
    }

    private final void zzd() {
        if (this.zzb == null) {
            zzcas zzcas = new zzcas();
            this.zzb = zzcas;
            this.zza.zzb((zzaqx) null).zzi(new zzbnp(zzcas), new zzbnq(zzcas));
        }
    }

    public final zzbnu zza(String str, zzbnb zzbnb, zzbna zzbna) {
        zzd();
        return new zzbnu(this.zzb, "google.afma.activeView.handleUpdate", zzbnb, zzbna);
    }

    public final void zzb(String str, zzbir zzbir) {
        zzd();
        this.zzb = zzfye.zzn(this.zzb, new zzbnn(str, zzbir), zzcan.zzf);
    }

    public final void zzc(String str, zzbir zzbir) {
        this.zzb = zzfye.zzm(this.zzb, new zzbno(str, zzbir), zzcan.zzf);
    }
}
