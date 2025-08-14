package com.google.android.play.core.splitinstall;

import android.content.Context;
import androidx.annotation.NonNull;

public final class SplitInstallManagerFactory {
    private SplitInstallManagerFactory() {
    }

    @NonNull
    public static SplitInstallManager create(@NonNull Context context) {
        return zzu.zza(context).zza();
    }
}
