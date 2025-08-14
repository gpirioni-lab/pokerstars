package com.google.android.play.core.splitinstall;

import androidx.annotation.Nullable;
import androidx.camera.view.h;
import java.util.concurrent.atomic.AtomicReference;

public final class zzr {
    private static final AtomicReference zza = new AtomicReference((Object) null);

    @Nullable
    static zzq zza() {
        return (zzq) zza.get();
    }

    public static void zzb(zzq zzq) {
        h.a(zza, (Object) null, zzq);
    }
}
