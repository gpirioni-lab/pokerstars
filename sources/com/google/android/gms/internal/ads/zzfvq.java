package com.google.android.gms.internal.ads;

import java.util.Iterator;

final class zzfvq extends zzfui {
    private final transient zzfug zza;
    private final transient zzfud zzb;

    zzfvq(zzfug zzfug, zzfud zzfud) {
        this.zza = zzfug;
        this.zzb = zzfud;
    }

    public final boolean contains(Object obj) {
        return this.zza.get(obj) != null;
    }

    public final /* synthetic */ Iterator iterator() {
        return this.zzb.listIterator(0);
    }

    public final int size() {
        return this.zza.size();
    }

    /* access modifiers changed from: package-private */
    public final int zza(Object[] objArr, int i10) {
        return this.zzb.zza(objArr, i10);
    }

    public final zzfud zzd() {
        return this.zzb;
    }

    public final zzfwd zze() {
        return this.zzb.listIterator(0);
    }

    /* access modifiers changed from: package-private */
    public final boolean zzf() {
        throw null;
    }
}
