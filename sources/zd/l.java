package zd;

import com.pokerstars.mf.d1;
import com.pokerstars.mpbba.impl.components.BaseWebViewContainer;
import java.util.HashMap;
import org.jetbrains.annotations.NotNull;

public final class l {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final l f29153a = new l();
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private static final HashMap<Class<?>, BaseWebViewContainer> f29154b = new HashMap<>();

    private l() {
    }

    private final <T extends BaseWebViewContainer> T a(Class<T> cls) {
        T t10;
        if (cls.isAssignableFrom(m.class)) {
            t10 = new m();
        } else if (cls.isAssignableFrom(e.class)) {
            t10 = new e();
        } else if (cls.isAssignableFrom(d.class)) {
            t10 = new d();
        } else if (cls.isAssignableFrom(h.class)) {
            t10 = new h();
        } else if (cls.isAssignableFrom(k.class)) {
            t10 = new k();
        } else {
            Exception exc = new Exception("No container class found for " + cls);
            d1.g(exc, "createContainer Exception: SingletonContainersFactory failed");
            throw exc;
        }
        f29154b.put(cls, t10);
        return t10;
    }

    @NotNull
    public final <T extends BaseWebViewContainer> T b(@NotNull Class<T> cls) {
        T t10 = (BaseWebViewContainer) f29154b.get(cls);
        return t10 == null ? a(cls) : t10;
    }

    public final void c() {
        for (BaseWebViewContainer destroyContainer : f29154b.values()) {
            destroyContainer.destroyContainer();
        }
        f29154b.clear();
    }
}
