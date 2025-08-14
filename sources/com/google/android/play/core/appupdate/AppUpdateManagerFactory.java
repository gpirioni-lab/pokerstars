package com.google.android.play.core.appupdate;

import android.content.Context;
import androidx.annotation.NonNull;

public final class AppUpdateManagerFactory {
    private AppUpdateManagerFactory() {
    }

    @NonNull
    public static AppUpdateManager create(@NonNull Context context) {
        return zza.zza(context).zza();
    }
}
