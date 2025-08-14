package androidx.lifecycle;

import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import org.jetbrains.annotations.NotNull;

public class a1 {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final Map<String, u0> f5908a = new LinkedHashMap();

    public final void a() {
        for (u0 clear : this.f5908a.values()) {
            clear.clear();
        }
        this.f5908a.clear();
    }

    public final u0 b(@NotNull String str) {
        return this.f5908a.get(str);
    }

    @NotNull
    public final Set<String> c() {
        return new HashSet(this.f5908a.keySet());
    }

    public final void d(@NotNull String str, @NotNull u0 u0Var) {
        u0 put = this.f5908a.put(str, u0Var);
        if (put != null) {
            put.onCleared();
        }
    }
}
