package tl;

import org.jetbrains.annotations.NotNull;

public final class e {
    public static final Class<?> a(@NotNull ClassLoader classLoader, @NotNull String str) {
        try {
            return Class.forName(str, false, classLoader);
        } catch (ClassNotFoundException unused) {
            return null;
        }
    }
}
