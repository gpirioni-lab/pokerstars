package com.pokerstars.mpbba.api;

import android.content.Context;
import android.graphics.drawable.Drawable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.pokerstars.mpbba.impl.StyleManagerImpl;

public class StyleManager {

    public interface Style {
        @Nullable
        Boolean getBoolean(String str);

        @Nullable
        Integer getColor(String str);

        @Nullable
        Drawable getDrawable(String str);

        @Nullable
        Float getFloat(String str);

        @Nullable
        Drawable getStateDrawable(String str, String str2);

        @Nullable
        String getString(String str);

        @Nullable
        Style getStyle(String str);
    }

    public static class StyleException extends Exception {
        static final long serialVersionUID = 1;

        public StyleException(Throwable th2) {
            super(th2);
        }
    }

    public static void addTransformer(@NonNull Transformer transformer) {
        StyleManagerImpl.safeRun(new k(transformer));
    }

    public static void applyStyle(@Nullable Style style, @Nullable String str, @Nullable Object obj, @Nullable Context context) {
        StyleManagerImpl.safeRun(new j(style, str, obj, context));
    }

    @NonNull
    public static String buildPath(String... strArr) {
        return StyleManagerImpl.buildPath(strArr);
    }

    public static void createInstance() {
        StyleManagerImpl.init();
    }

    @NonNull
    public static String exportJson() {
        StyleManagerImpl instance = StyleManagerImpl.getInstance();
        if (instance != null) {
            return instance.toString();
        }
        return "";
    }

    @Nullable
    public static Style getStyle(String str) {
        StyleManagerImpl instance = StyleManagerImpl.getInstance();
        if (instance != null) {
            return instance.getStyle(str);
        }
        return null;
    }

    public static void load(@NonNull String str, boolean z10, boolean z11) throws StyleException {
        StyleManagerImpl.run(new i(str, z10, z11));
    }

    public static void loadFromJsonString(@NonNull String str, boolean z10, boolean z11) throws StyleException {
        StyleManagerImpl.run(new h(str, z10, z11));
    }
}
