package com.google.android.play.core.assetpacks;

import androidx.annotation.Nullable;
import com.google.android.play.core.assetpacks.model.AssetPackStorageMethod;

public abstract class AssetPackLocation {
    private static final AssetPackLocation zza = new zzbm(1, (String) null, (String) null);

    static AssetPackLocation zza() {
        return zza;
    }

    @Nullable
    public abstract String assetsPath();

    @AssetPackStorageMethod
    public abstract int packStorageMethod();

    @Nullable
    public abstract String path();
}
