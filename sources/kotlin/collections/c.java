package kotlin.collections;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.NoSuchElementException;
import java.util.RandomAccess;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

public abstract class c<E> extends a<E> implements List<E> {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final a f39074a = new a((DefaultConstructorMarker) null);

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void a(int i10, int i11, int i12) {
            if (i10 < 0 || i11 > i12) {
                throw new IndexOutOfBoundsException("startIndex: " + i10 + ", endIndex: " + i11 + ", size: " + i12);
            } else if (i10 > i11) {
                throw new IllegalArgumentException("startIndex: " + i10 + " > endIndex: " + i11);
            }
        }

        public final void b(int i10, int i11) {
            if (i10 < 0 || i10 >= i11) {
                throw new IndexOutOfBoundsException("index: " + i10 + ", size: " + i11);
            }
        }

        public final void c(int i10, int i11) {
            if (i10 < 0 || i10 > i11) {
                throw new IndexOutOfBoundsException("index: " + i10 + ", size: " + i11);
            }
        }

        public final void d(int i10, int i11, int i12) {
            if (i10 < 0 || i11 > i12) {
                throw new IndexOutOfBoundsException("fromIndex: " + i10 + ", toIndex: " + i11 + ", size: " + i12);
            } else if (i10 > i11) {
                throw new IllegalArgumentException("fromIndex: " + i10 + " > toIndex: " + i11);
            }
        }

        public final boolean e(@NotNull Collection<?> collection, @NotNull Collection<?> collection2) {
            if (collection.size() != collection2.size()) {
                return false;
            }
            Iterator<?> it = collection2.iterator();
            for (Object a10 : collection) {
                if (!Intrinsics.a(a10, it.next())) {
                    return false;
                }
            }
            return true;
        }

        public final int f(@NotNull Collection<?> collection) {
            int i10;
            int i11 = 1;
            for (Object next : collection) {
                int i12 = i11 * 31;
                if (next != null) {
                    i10 = next.hashCode();
                } else {
                    i10 = 0;
                }
                i11 = i12 + i10;
            }
            return i11;
        }
    }

    private class b implements Iterator<E>, dl.a {

        /* renamed from: a  reason: collision with root package name */
        private int f39075a;

        public b() {
        }

        /* access modifiers changed from: protected */
        public final int b() {
            return this.f39075a;
        }

        /* access modifiers changed from: protected */
        public final void c(int i10) {
            this.f39075a = i10;
        }

        public boolean hasNext() {
            return this.f39075a < c.this.size();
        }

        public E next() {
            if (hasNext()) {
                c<E> cVar = c.this;
                int i10 = this.f39075a;
                this.f39075a = i10 + 1;
                return cVar.get(i10);
            }
            throw new NoSuchElementException();
        }

        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    /* renamed from: kotlin.collections.c$c  reason: collision with other inner class name */
    private class C0678c extends c<E>.b implements ListIterator<E> {
        public C0678c(int i10) {
            super();
            c.f39074a.c(i10, c.this.size());
            c(i10);
        }

        public void add(E e10) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        public boolean hasPrevious() {
            return b() > 0;
        }

        public int nextIndex() {
            return b();
        }

        public E previous() {
            if (hasPrevious()) {
                c<E> cVar = c.this;
                c(b() - 1);
                return cVar.get(b());
            }
            throw new NoSuchElementException();
        }

        public int previousIndex() {
            return b() - 1;
        }

        public void set(E e10) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    private static final class d<E> extends c<E> implements RandomAccess {
        @NotNull

        /* renamed from: b  reason: collision with root package name */
        private final c<E> f39078b;

        /* renamed from: c  reason: collision with root package name */
        private final int f39079c;

        /* renamed from: d  reason: collision with root package name */
        private int f39080d;

        public d(@NotNull c<? extends E> cVar, int i10, int i11) {
            this.f39078b = cVar;
            this.f39079c = i10;
            c.f39074a.d(i10, i11, cVar.size());
            this.f39080d = i11 - i10;
        }

        public int b() {
            return this.f39080d;
        }

        public E get(int i10) {
            c.f39074a.b(i10, this.f39080d);
            return this.f39078b.get(this.f39079c + i10);
        }
    }

    protected c() {
    }

    public void add(int i10, E e10) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public boolean addAll(int i10, Collection<? extends E> collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof List)) {
            return false;
        }
        return f39074a.e(this, (Collection) obj);
    }

    public abstract E get(int i10);

    public int hashCode() {
        return f39074a.f(this);
    }

    public int indexOf(E e10) {
        int i10 = 0;
        for (Object a10 : this) {
            if (Intrinsics.a(a10, e10)) {
                return i10;
            }
            i10++;
        }
        return -1;
    }

    @NotNull
    public Iterator<E> iterator() {
        return new b();
    }

    public int lastIndexOf(E e10) {
        ListIterator listIterator = listIterator(size());
        while (listIterator.hasPrevious()) {
            if (Intrinsics.a(listIterator.previous(), e10)) {
                return listIterator.nextIndex();
            }
        }
        return -1;
    }

    @NotNull
    public ListIterator<E> listIterator() {
        return new C0678c(0);
    }

    public E remove(int i10) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public E set(int i10, E e10) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @NotNull
    public List<E> subList(int i10, int i11) {
        return new d(this, i10, i11);
    }

    @NotNull
    public ListIterator<E> listIterator(int i10) {
        return new C0678c(i10);
    }
}
