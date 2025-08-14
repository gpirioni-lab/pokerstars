package com.google.android.gms.internal.ads;

public final /* synthetic */ class zzedv implements zzfqw {
    public final /* synthetic */ zzedy zza;
    public final /* synthetic */ zzcfi zzb;
    public final /* synthetic */ zzfbe zzc;
    public final /* synthetic */ zzcpn zzd;

    public /* synthetic */ zzedv(zzedy zzedy, zzcfi zzcfi, zzfbe zzfbe, zzcpn zzcpn) {
        this.zza = zzedy;
        this.zzb = zzcfi;
        this.zzc = zzfbe;
        this.zzd = zzcpn;
    }

    public final Object apply(Object obj) {
        zzcfi zzcfi = this.zzb;
        zzfbe zzfbe = this.zzc;
        zzcpn zzcpn = this.zzd;
        if (zzfbe.zzN) {
            zzcfi.zzae();
        }
        zzcfi.zzY();
        zzcfi.onPause();
        return zzcpn.zza();
    }
}
