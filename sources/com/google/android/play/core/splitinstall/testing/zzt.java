package com.google.android.play.core.splitinstall.testing;

import androidx.annotation.Nullable;
import com.google.android.play.core.splitinstall.model.SplitInstallErrorCode;
import java.util.HashMap;
import java.util.Map;

public abstract class zzt {
    public static final zzt zza = zzc().zze();

    static zzs zzc() {
        zza zza2 = new zza();
        zza2.zzb(new HashMap());
        return zza2;
    }

    @SplitInstallErrorCode
    @Nullable
    public abstract Integer zza();

    public abstract Map zzb();
}
