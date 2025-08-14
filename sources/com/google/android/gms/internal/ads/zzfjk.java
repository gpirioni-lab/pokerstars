package com.google.android.gms.internal.ads;

import android.view.View;
import androidx.annotation.Nullable;

public final class zzfjk {
    private final zzfkv zza;
    private final String zzb;
    private final zzfiw zzc;
    private final String zzd = "Ad overlay";

    public zzfjk(View view, zzfiw zzfiw, @Nullable String str) {
        this.zza = new zzfkv(view);
        this.zzb = view.getClass().getCanonicalName();
        this.zzc = zzfiw;
    }

    public final zzfiw zza() {
        return this.zzc;
    }

    public final zzfkv zzb() {
        return this.zza;
    }

    public final String zzc() {
        return this.zzd;
    }

    public final String zzd() {
        return this.zzb;
    }
}
