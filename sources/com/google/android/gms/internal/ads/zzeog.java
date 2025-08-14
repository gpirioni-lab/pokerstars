package com.google.android.gms.internal.ads;

import android.os.Bundle;
import androidx.annotation.Nullable;
import com.google.common.util.concurrent.ListenableFuture;

public final class zzeog implements zzesj {
    @Nullable
    private final zzeyc zza;

    zzeog(@Nullable zzeyc zzeyc) {
        this.zza = zzeyc;
    }

    public final int zza() {
        return 15;
    }

    public final ListenableFuture zzb() {
        zzeyc zzeyc = this.zza;
        zzeof zzeof = null;
        if (!(zzeyc == null || zzeyc.zza() == null || zzeyc.zza().isEmpty())) {
            zzeof = new zzeof(this);
        }
        return zzfye.zzh(zzeof);
    }

    /* access modifiers changed from: package-private */
    public final /* synthetic */ void zzc(Bundle bundle) {
        bundle.putString("key_schema", this.zza.zza());
    }
}
