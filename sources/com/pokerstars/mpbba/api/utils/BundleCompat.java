package com.pokerstars.mpbba.api.utils;

import android.os.Build;
import android.os.Bundle;
import java.io.Serializable;
import org.jetbrains.annotations.NotNull;

public final class BundleCompat {
    @NotNull
    public static final BundleCompat INSTANCE = new BundleCompat();

    private BundleCompat() {
    }

    public static final <T extends Serializable> T getSerializable(Bundle bundle, String str, @NotNull Class<T> cls) {
        if (bundle == null) {
            return null;
        }
        if (Build.VERSION.SDK_INT >= 33) {
            return bundle.getSerializable(str, cls);
        }
        try {
            return bundle.getSerializable(str);
        } catch (Throwable unused) {
            return null;
        }
    }

    public static final <T extends Serializable> T getSerializable(Bundle bundle, String str, @NotNull Class<T> cls, T t10) {
        T serializable = getSerializable(bundle, str, cls);
        return serializable != null ? serializable : t10;
    }
}
