package com.google.android.gms.internal.gtm;

import java.util.Collections;
import java.util.Map;

public final class zzrr {
    private final Map zza;
    private final zzam zzb;

    /* synthetic */ zzrr(Map map, zzam zzam, zzrq zzrq) {
        this.zza = map;
        this.zzb = zzam;
    }

    public static zzrt zzb() {
        return new zzrt((zzrs) null);
    }

    public final String toString() {
        String valueOf = String.valueOf(Collections.unmodifiableMap(this.zza));
        String valueOf2 = String.valueOf(this.zzb);
        return "Properties: " + valueOf + " pushAfterEvaluate: " + valueOf2;
    }

    public final zzam zza() {
        return this.zzb;
    }

    public final Map zzc() {
        return Collections.unmodifiableMap(this.zza);
    }

    public final void zzd(String str, zzam zzam) {
        this.zza.put(str, zzam);
    }
}
