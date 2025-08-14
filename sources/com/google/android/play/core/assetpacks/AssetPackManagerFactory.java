package com.google.android.play.core.assetpacks;

import android.content.Context;
import androidx.annotation.NonNull;

public final class AssetPackManagerFactory {
    private AssetPackManagerFactory() {
    }

    @NonNull
    public static synchronized AssetPackManager getInstance(@NonNull Context context) {
        AssetPackManager zza;
        synchronized (AssetPackManagerFactory.class) {
            zza = zzd.zza(context).zza();
        }
        return zza;
    }
}
