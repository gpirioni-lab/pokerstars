package com.google.android.gms.internal.ads;

import android.content.Context;
import android.view.WindowManager;
import androidx.annotation.Nullable;

final class zzzh implements zzzg {
    private final WindowManager zza;

    private zzzh(WindowManager windowManager) {
        this.zza = windowManager;
    }

    @Nullable
    public static zzzg zzc(Context context) {
        WindowManager windowManager = (WindowManager) context.getSystemService("window");
        if (windowManager != null) {
            return new zzzh(windowManager);
        }
        return null;
    }

    public final void zza() {
    }

    public final void zzb(zzze zzze) {
        zzzk.zzb(zzze.zza, this.zza.getDefaultDisplay());
    }
}
