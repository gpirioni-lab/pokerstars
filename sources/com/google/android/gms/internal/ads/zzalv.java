package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;

public final class zzalv {
    @Nullable
    public final Object zza;
    @Nullable
    public final zzaky zzb;
    @Nullable
    public final zzaly zzc;
    public boolean zzd;

    private zzalv(zzaly zzaly) {
        this.zzd = false;
        this.zza = null;
        this.zzb = null;
        this.zzc = zzaly;
    }

    private zzalv(@Nullable Object obj, @Nullable zzaky zzaky) {
        this.zzd = false;
        this.zza = obj;
        this.zzb = zzaky;
        this.zzc = null;
    }

    public static zzalv zza(zzaly zzaly) {
        return new zzalv(zzaly);
    }

    public static zzalv zzb(@Nullable Object obj, @Nullable zzaky zzaky) {
        return new zzalv(obj, zzaky);
    }

    public final boolean zzc() {
        return this.zzc == null;
    }
}
