package androidx.datastore.preferences.protobuf;

import java.io.IOException;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

final class c1 {

    /* renamed from: c  reason: collision with root package name */
    private static final c1 f4999c = new c1();

    /* renamed from: a  reason: collision with root package name */
    private final h1 f5000a = new j0();

    /* renamed from: b  reason: collision with root package name */
    private final ConcurrentMap<Class<?>, g1<?>> f5001b = new ConcurrentHashMap();

    private c1() {
    }

    public static c1 a() {
        return f4999c;
    }

    public <T> void b(T t10, f1 f1Var, p pVar) throws IOException {
        e(t10).a(t10, f1Var, pVar);
    }

    public g1<?> c(Class<?> cls, g1<?> g1Var) {
        a0.b(cls, "messageType");
        a0.b(g1Var, "schema");
        return this.f5001b.putIfAbsent(cls, g1Var);
    }

    public <T> g1<T> d(Class<T> cls) {
        a0.b(cls, "messageType");
        g1<T> g1Var = this.f5001b.get(cls);
        if (g1Var != null) {
            return g1Var;
        }
        g1<T> createSchema = this.f5000a.createSchema(cls);
        g1<?> c10 = c(cls, createSchema);
        if (c10 != null) {
            return c10;
        }
        return createSchema;
    }

    public <T> g1<T> e(T t10) {
        return d(t10.getClass());
    }
}
