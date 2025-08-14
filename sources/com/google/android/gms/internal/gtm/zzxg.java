package com.google.android.gms.internal.gtm;

final class zzxg implements zzwx {
    final zzxm zza;
    final int zzb;
    final zzaao zzc;
    final boolean zzd;

    zzxg(zzxm zzxm, int i10, zzaao zzaao, boolean z10, boolean z11) {
        this.zza = zzxm;
        this.zzb = i10;
        this.zzc = zzaao;
        this.zzd = z10;
    }

    public final /* synthetic */ int compareTo(Object obj) {
        return this.zzb - ((zzxg) obj).zzb;
    }

    public final int zza() {
        return this.zzb;
    }

    public final zzyt zzb(zzyt zzyt, zzyu zzyu) {
        ((zzxd) zzyt).zzA((zzxj) zzyu);
        return zzyt;
    }

    public final zzyz zzc(zzyz zzyz, zzyz zzyz2) {
        throw new UnsupportedOperationException();
    }

    public final zzaao zzd() {
        return this.zzc;
    }

    public final zzaap zze() {
        return this.zzc.zza();
    }

    public final boolean zzf() {
        return false;
    }

    public final boolean zzg() {
        return this.zzd;
    }
}
