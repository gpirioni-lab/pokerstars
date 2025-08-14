package com.google.android.gms.internal.ads;

import android.content.Context;
import androidx.annotation.Nullable;

public final class zzdou implements zzcxd {
    @Nullable
    private final zzcfi zza;

    zzdou(@Nullable zzcfi zzcfi) {
        this.zza = zzcfi;
    }

    public final void zzbn(@Nullable Context context) {
        zzcfi zzcfi = this.zza;
        if (zzcfi != null) {
            zzcfi.destroy();
        }
    }

    public final void zzbp(@Nullable Context context) {
        zzcfi zzcfi = this.zza;
        if (zzcfi != null) {
            zzcfi.onPause();
        }
    }

    public final void zzbq(@Nullable Context context) {
        zzcfi zzcfi = this.zza;
        if (zzcfi != null) {
            zzcfi.onResume();
        }
    }
}
