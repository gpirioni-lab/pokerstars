package com.google.android.gms.internal.gtm;

import java.util.List;

final class zzss extends zzst {
    final transient int zza;
    final transient int zzb;
    final /* synthetic */ zzst zzc;

    zzss(zzst zzst, int i10, int i11) {
        this.zzc = zzst;
        this.zza = i10;
        this.zzb = i11;
    }

    public final Object get(int i10) {
        zzsl.zza(i10, this.zzb, "index");
        return this.zzc.get(i10 + this.zza);
    }

    public final int size() {
        return this.zzb;
    }

    public final /* bridge */ /* synthetic */ List subList(int i10, int i11) {
        return subList(i10, i11);
    }

    /* access modifiers changed from: package-private */
    public final int zzb() {
        return this.zzc.zzc() + this.zza + this.zzb;
    }

    /* access modifiers changed from: package-private */
    public final int zzc() {
        return this.zzc.zzc() + this.zza;
    }

    /* access modifiers changed from: package-private */
    public final Object[] zze() {
        return this.zzc.zze();
    }

    public final zzst zzf(int i10, int i11) {
        zzsl.zzc(i10, i11, this.zzb);
        zzst zzst = this.zzc;
        int i12 = this.zza;
        return zzst.subList(i10 + i12, i11 + i12);
    }
}
