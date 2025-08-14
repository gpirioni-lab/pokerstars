package o2;

import java.util.LinkedHashMap;
import java.util.Map;
import org.jetbrains.annotations.NotNull;

public abstract class a {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final Map<b<?>, Object> f13159a = new LinkedHashMap();

    /* renamed from: o2.a$a  reason: collision with other inner class name */
    public static final class C0185a extends a {
        @NotNull

        /* renamed from: b  reason: collision with root package name */
        public static final C0185a f13160b = new C0185a();

        private C0185a() {
        }

        public <T> T a(@NotNull b<T> bVar) {
            return null;
        }
    }

    public interface b<T> {
    }

    public abstract <T> T a(@NotNull b<T> bVar);

    @NotNull
    public final Map<b<?>, Object> b() {
        return this.f13159a;
    }
}
