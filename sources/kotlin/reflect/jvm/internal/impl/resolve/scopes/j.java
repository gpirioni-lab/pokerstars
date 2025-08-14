package kotlin.reflect.jvm.internal.impl.resolve.scopes;

import java.util.HashSet;
import java.util.Set;
import nm.f;
import org.jetbrains.annotations.NotNull;

public final class j {
    public static final Set<f> a(@NotNull Iterable<? extends h> iterable) {
        HashSet hashSet = new HashSet();
        for (h f10 : iterable) {
            Set<f> f11 = f10.f();
            if (f11 == null) {
                return null;
            }
            boolean unused = w.z(hashSet, f11);
        }
        return hashSet;
    }
}
