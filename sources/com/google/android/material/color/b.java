package com.google.android.material.color;

import android.os.Build;
import androidx.annotation.Nullable;
import androidx.core.os.a;

public final /* synthetic */ class b {
    @Nullable
    public static ColorResourcesOverride a() {
        int i10 = Build.VERSION.SDK_INT;
        if (30 <= i10 && i10 <= 33) {
            return ResourcesLoaderColorResourcesOverride.getInstance();
        }
        if (a.d()) {
            return ResourcesLoaderColorResourcesOverride.getInstance();
        }
        return null;
    }
}
