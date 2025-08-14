package com.google.android.gms.internal.ads;

public final /* synthetic */ class zzehz implements zzfqw {
    public final /* synthetic */ zzeid zza;
    public final /* synthetic */ zzcfi zzb;
    public final /* synthetic */ zzfbe zzc;
    public final /* synthetic */ zzdnr zzd;

    public /* synthetic */ zzehz(zzeid zzeid, zzcfi zzcfi, zzfbe zzfbe, zzdnr zzdnr) {
        this.zza = zzeid;
        this.zzb = zzcfi;
        this.zzc = zzfbe;
        this.zzd = zzdnr;
    }

    public final Object apply(Object obj) {
        zzcfi zzcfi = this.zzb;
        zzfbe zzfbe = this.zzc;
        zzdnr zzdnr = this.zzd;
        if (zzfbe.zzN) {
            zzcfi.zzae();
        }
        zzcfi.zzY();
        zzcfi.onPause();
        return zzdnr.zzk();
    }
}
