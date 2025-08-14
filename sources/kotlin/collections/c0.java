package kotlin.collections;

import dl.a;
import java.io.Serializable;
import java.util.Collection;
import java.util.Map;
import java.util.Set;
import org.jetbrains.annotations.NotNull;

final class c0 implements Map, Serializable, a {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final c0 f39081a = new c0();
    private static final long serialVersionUID = 8246714829545688274L;

    private c0() {
    }

    private final Object readResolve() {
        return f39081a;
    }

    public boolean b(@NotNull Void voidR) {
        return false;
    }

    /* renamed from: c */
    public Void get(Object obj) {
        return null;
    }

    public void clear() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public boolean containsKey(Object obj) {
        return false;
    }

    public final /* bridge */ boolean containsValue(Object obj) {
        if (!(obj instanceof Void)) {
            return false;
        }
        return b((Void) obj);
    }

    @NotNull
    public Set<Map.Entry> d() {
        return d0.f39082a;
    }

    @NotNull
    public Set<Object> e() {
        return d0.f39082a;
    }

    public final /* bridge */ Set<Map.Entry> entrySet() {
        return d();
    }

    public boolean equals(Object obj) {
        return (obj instanceof Map) && ((Map) obj).isEmpty();
    }

    public int f() {
        return 0;
    }

    @NotNull
    public Collection g() {
        return b0.f39073a;
    }

    /* renamed from: h */
    public Void remove(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public int hashCode() {
        return 0;
    }

    public boolean isEmpty() {
        return true;
    }

    public final /* bridge */ Set<Object> keySet() {
        return e();
    }

    public /* bridge */ /* synthetic */ Object put(Object obj, Object obj2) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public void putAll(Map map) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public final /* bridge */ int size() {
        return f();
    }

    @NotNull
    public String toString() {
        return "{}";
    }

    public final /* bridge */ Collection values() {
        return g();
    }
}
