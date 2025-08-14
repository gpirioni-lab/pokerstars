package com.google.android.gms.internal.ads;

import java.util.Map;
import java.util.concurrent.Executor;

public final class zzdlw {
    private final Executor zza;
    private final zzcpi zzb;
    private final zzddq zzc;

    zzdlw(Executor executor, zzcpi zzcpi, zzddq zzddq) {
        this.zza = executor;
        this.zzc = zzddq;
        this.zzb = zzcpi;
    }

    public final void zza(zzcfi zzcfi) {
        if (zzcfi != null) {
            this.zzc.zza(zzcfi.zzF());
            this.zzc.zzo(new zzdls(zzcfi), this.zza);
            this.zzc.zzo(new zzdlt(zzcfi), this.zza);
            this.zzc.zzo(this.zzb, this.zza);
            this.zzb.zzf(zzcfi);
            zzcfi.zzad("/trackActiveViewUnit", new zzdlu(this));
            zzcfi.zzad("/untrackActiveViewUnit", new zzdlv(this));
        }
    }

    /* access modifiers changed from: package-private */
    public final /* synthetic */ void zzb(zzcfi zzcfi, Map map) {
        this.zzb.zzb();
    }

    /* access modifiers changed from: package-private */
    public final /* synthetic */ void zzc(zzcfi zzcfi, Map map) {
        this.zzb.zza();
    }
}
