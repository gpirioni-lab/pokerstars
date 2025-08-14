package com.google.android.gms.internal.ads;

public final /* synthetic */ class zzefo implements zzfqw {
    public final /* synthetic */ zzefq zza;
    public final /* synthetic */ zzcfi zzb;
    public final /* synthetic */ zzfbe zzc;
    public final /* synthetic */ zzdeq zzd;

    public /* synthetic */ zzefo(zzefq zzefq, zzcfi zzcfi, zzfbe zzfbe, zzdeq zzdeq) {
        this.zza = zzefq;
        this.zzb = zzcfi;
        this.zzc = zzfbe;
        this.zzd = zzdeq;
    }

    public final Object apply(Object obj) {
        zzcfi zzcfi = this.zzb;
        zzfbe zzfbe = this.zzc;
        zzdeq zzdeq = this.zzd;
        if (zzfbe.zzN) {
            zzcfi.zzae();
        }
        zzcfi.zzY();
        zzcfi.onPause();
        return zzdeq.zzg();
    }
}
