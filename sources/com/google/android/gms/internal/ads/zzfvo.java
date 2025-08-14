package com.google.android.gms.internal.ads;

import java.util.AbstractMap;

final class zzfvo extends zzfud {
    final /* synthetic */ zzfvp zza;

    zzfvo(zzfvp zzfvp) {
        this.zza = zzfvp;
    }

    public final /* bridge */ /* synthetic */ Object get(int i10) {
        zzfri.zza(i10, this.zza.zzc, "index");
        zzfvp zzfvp = this.zza;
        int i11 = i10 + i10;
        Object obj = zzfvp.zzb[i11];
        obj.getClass();
        Object obj2 = zzfvp.zzb[i11 + 1];
        obj2.getClass();
        return new AbstractMap.SimpleImmutableEntry(obj, obj2);
    }

    public final int size() {
        return this.zza.zzc;
    }

    public final boolean zzf() {
        return true;
    }
}
