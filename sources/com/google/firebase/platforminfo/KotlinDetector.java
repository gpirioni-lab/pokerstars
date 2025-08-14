package com.google.firebase.platforminfo;

import androidx.annotation.Nullable;
import sk.k;

public final class KotlinDetector {
    private KotlinDetector() {
    }

    @Nullable
    public static String detectVersion() {
        try {
            return k.f39782f.toString();
        } catch (NoClassDefFoundError unused) {
            return null;
        }
    }
}
