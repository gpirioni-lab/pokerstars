package com.google.android.gms.measurement.internal;

import androidx.collection.e;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.internal.measurement.zzb;

final class zzgv extends e<String, zzb> {
    private final /* synthetic */ zzgp zza;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    zzgv(zzgp zzgp, int i10) {
        super(20);
        this.zza = zzgp;
    }

    /* access modifiers changed from: protected */
    public final /* synthetic */ Object create(Object obj) {
        String str = (String) obj;
        Preconditions.checkNotEmpty(str);
        return zzgp.zza(this.zza, str);
    }
}
