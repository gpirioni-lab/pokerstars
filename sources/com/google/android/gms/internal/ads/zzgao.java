package com.google.android.gms.internal.ads;

import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.ConcurrentMap;

public final class zzgao {
    private final ConcurrentMap zza;
    private final List zzb;
    private final zzgak zzc;
    private final Class zzd;
    private final zzgjt zze;

    /* synthetic */ zzgao(ConcurrentMap concurrentMap, List list, zzgak zzgak, zzgjt zzgjt, Class cls, zzgan zzgan) {
        this.zza = concurrentMap;
        this.zzb = list;
        this.zzc = zzgak;
        this.zzd = cls;
        this.zze = zzgjt;
    }

    public final zzgak zza() {
        return this.zzc;
    }

    public final zzgjt zzb() {
        return this.zze;
    }

    public final Class zzc() {
        return this.zzd;
    }

    public final Collection zzd() {
        return this.zza.values();
    }

    public final List zze(byte[] bArr) {
        List list = (List) this.zza.get(new zzgam(bArr, (zzgal) null));
        if (list != null) {
            return list;
        }
        return Collections.emptyList();
    }

    public final boolean zzf() {
        return !this.zze.zza().isEmpty();
    }
}
