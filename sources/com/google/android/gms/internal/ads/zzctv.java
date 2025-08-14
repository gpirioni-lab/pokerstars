package com.google.android.gms.internal.ads;

import com.google.android.gms.ads.internal.client.zza;
import com.google.android.gms.ads.internal.client.zzl;
import com.google.android.gms.common.util.Clock;

public final class zzctv implements zzcxw, zza, zzczd, zzcxc, zzcwi, zzdbp {
    private final Clock zza;
    private final zzbzc zzb;

    public zzctv(Clock clock, zzbzc zzbzc) {
        this.zza = clock;
        this.zzb = zzbzc;
    }

    public final void onAdClicked() {
        this.zzb.zzd();
    }

    public final void zza() {
        this.zzb.zze();
    }

    public final void zzb() {
    }

    public final void zzbr(zzbun zzbun) {
    }

    public final void zzbs(zzfbr zzfbr) {
        this.zzb.zzk(this.zza.elapsedRealtime());
    }

    public final void zzbw(zzbvd zzbvd, String str, String str2) {
    }

    public final void zzc() {
    }

    public final void zze() {
    }

    public final void zzf() {
    }

    public final String zzg() {
        return this.zzb.zzc();
    }

    public final void zzh() {
    }

    public final void zzi(zzaxz zzaxz) {
        this.zzb.zzi();
    }

    public final void zzj(zzaxz zzaxz) {
    }

    public final void zzk(zzl zzl) {
        this.zzb.zzj(zzl);
    }

    public final void zzl(boolean z10) {
    }

    public final void zzm(zzaxz zzaxz) {
        this.zzb.zzg();
    }

    public final void zzn(boolean z10) {
    }

    public final void zzq() {
        this.zzb.zzf();
    }

    public final void zzr() {
        this.zzb.zzh(true);
    }
}
