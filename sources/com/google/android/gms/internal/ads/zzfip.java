package com.google.android.gms.internal.ads;

import android.view.View;
import androidx.annotation.Nullable;

public abstract class zzfip {
    public static zzfip zza(zzfiq zzfiq, zzfir zzfir) {
        if (zzfin.zzb()) {
            return new zzfit(zzfiq, zzfir);
        }
        throw new IllegalStateException("Method called before OM SDK activation");
    }

    public abstract void zzb(View view, zzfiw zzfiw, @Nullable String str);

    public abstract void zzc();

    public abstract void zzd(View view);

    public abstract void zze();
}
