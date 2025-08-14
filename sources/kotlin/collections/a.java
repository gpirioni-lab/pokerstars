package kotlin.collections;

import java.util.Collection;
import java.util.Iterator;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.j;
import kotlin.jvm.internal.t;
import org.jetbrains.annotations.NotNull;

public abstract class a<E> implements Collection<E>, dl.a {

    /* renamed from: kotlin.collections.a$a  reason: collision with other inner class name */
    static final class C0677a extends t implements Function1<E, CharSequence> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ a<E> f39068l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        C0677a(a<? extends E> aVar) {
            super(1);
            this.f39068l = aVar;
        }

        @NotNull
        /* renamed from: a */
        public final CharSequence invoke(E e10) {
            return e10 == this.f39068l ? "(this Collection)" : String.valueOf(e10);
        }
    }

    protected a() {
    }

    public boolean add(E e10) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public boolean addAll(Collection<? extends E> collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public abstract int b();

    public void clear() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public boolean contains(E e10) {
        if (isEmpty()) {
            return false;
        }
        for (Object a10 : this) {
            if (Intrinsics.a(a10, e10)) {
                return true;
            }
        }
        return false;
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
        return size() == 0;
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
    public Object[] toArray() {
        return j.a(this);
    }

    @NotNull
    public String toString() {
        return z.r0(this, ", ", "[", "]", 0, (CharSequence) null, new C0677a(this), 24, (Object) null);
    }

    @NotNull
    public <T> T[] toArray(@NotNull T[] tArr) {
        return j.b(this, tArr);
    }
}
