package com.google.android.gms.internal.consent_sdk;

import androidx.annotation.Nullable;
import java.util.concurrent.Executor;

public final class zzh {
    private final Executor zza;

    zzh(Executor executor) {
        this.zza = executor;
    }

    public final Executor zza() {
        return this.zza;
    }

    public final void zzb(@Nullable String str, @Nullable String str2, zzg... zzgArr) {
        this.zza.execute(new zze(str, str2, zzgArr));
    }
}
