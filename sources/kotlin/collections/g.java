package kotlin.collections;

import dl.a;
import java.util.Collection;
import java.util.Iterator;
import kotlin.jvm.internal.c;
import kotlin.jvm.internal.j;
import org.jetbrains.annotations.NotNull;

final class g<T> implements Collection<T>, a {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final T[] f39084a;

    /* renamed from: b  reason: collision with root package name */
    private final boolean f39085b;

    public g(@NotNull T[] tArr, boolean z10) {
        this.f39084a = tArr;
        this.f39085b = z10;
    }

    public boolean add(T t10) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public boolean addAll(Collection<? extends T> collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public int b() {
        return this.f39084a.length;
    }

    public void clear() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public boolean contains(Object obj) {
        return m.z(this.f39084a, obj);
    }

    public boolean containsAll(@NotNull Collection<? extends Object> collection) {
        if (collection.isEmpty()) {
            return true;
        }
        Iterator<T> it = collection.iterator();
        while (it.hasNext()) {
            if (!contains(it.next())) {
                return false;
            }
        }
        return true;
    }

    public boolean isEmpty() {
        return this.f39084a.length == 0;
    }

    @NotNull
    public Iterator<T> iterator() {
        return c.a(this.f39084a);
    }

    public boolean remove(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public boolean removeAll(Collection<? extends Object> collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public boolean retainAll(Collection<? extends Object> collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public final /* bridge */ int size() {
        return b();
    }

    @NotNull
    public final Object[] toArray() {
        return q.b(this.f39084a, this.f39085b);
    }

    public <T> T[] toArray(T[] tArr) {
        return j.b(this, tArr);
    }
}
