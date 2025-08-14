package kotlin.jvm.internal;

import java.util.Iterator;
import org.jetbrains.annotations.NotNull;

public final class c {
    @NotNull
    public static final <T> Iterator<T> a(@NotNull T[] tArr) {
        return new b(tArr);
    }
}
