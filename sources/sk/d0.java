package sk;

import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.j;
import org.jetbrains.annotations.NotNull;

public final class d0 implements Collection<c0>, dl.a {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final int[] f39764a;

    private static final class a implements Iterator<c0>, dl.a {
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        private final int[] f39765a;

        /* renamed from: b  reason: collision with root package name */
        private int f39766b;

        public a(@NotNull int[] iArr) {
            this.f39765a = iArr;
        }

        public int b() {
            int i10 = this.f39766b;
            int[] iArr = this.f39765a;
            if (i10 < iArr.length) {
                this.f39766b = i10 + 1;
                return c0.c(iArr[i10]);
            }
            throw new NoSuchElementException(String.valueOf(this.f39766b));
        }

        public boolean hasNext() {
            return this.f39766b < this.f39765a.length;
        }

        public /* bridge */ /* synthetic */ Object next() {
            return c0.a(b());
        }

        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    private /* synthetic */ d0(int[] iArr) {
        this.f39764a = iArr;
    }

    public static final /* synthetic */ d0 b(int[] iArr) {
        return new d0(iArr);
    }

    @NotNull
    public static int[] c(int i10) {
        return d(new int[i10]);
    }

    @NotNull
    public static int[] d(@NotNull int[] iArr) {
        return iArr;
    }

    public static boolean f(int[] iArr, int i10) {
        return m.x(iArr, i10);
    }

    public static boolean g(int[] iArr, @NotNull Collection<c0> collection) {
        boolean z10;
        if (!collection.isEmpty()) {
            for (T next : collection) {
                if (!(next instanceof c0) || !m.x(iArr, ((c0) next).m())) {
                    z10 = false;
                    continue;
                } else {
                    z10 = true;
                    continue;
                }
                if (!z10) {
                    return false;
                }
            }
        }
        return true;
    }

    public static boolean h(int[] iArr, Object obj) {
        return (obj instanceof d0) && Intrinsics.a(iArr, ((d0) obj).s());
    }

    public static final int i(int[] iArr, int i10) {
        return c0.c(iArr[i10]);
    }

    public static int k(int[] iArr) {
        return iArr.length;
    }

    public static int l(int[] iArr) {
        return Arrays.hashCode(iArr);
    }

    public static boolean n(int[] iArr) {
        return iArr.length == 0;
    }

    @NotNull
    public static Iterator<c0> o(int[] iArr) {
        return new a(iArr);
    }

    public static final void q(int[] iArr, int i10, int i11) {
        iArr[i10] = i11;
    }

    public static String r(int[] iArr) {
        return "UIntArray(storage=" + Arrays.toString(iArr) + ')';
    }

    public /* bridge */ /* synthetic */ boolean add(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public boolean addAll(Collection<? extends c0> collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public void clear() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public final /* bridge */ boolean contains(Object obj) {
        if (!(obj instanceof c0)) {
            return false;
        }
        return e(((c0) obj).m());
    }

    public boolean containsAll(@NotNull Collection<? extends Object> collection) {
        return g(this.f39764a, collection);
    }

    public boolean e(int i10) {
        return f(this.f39764a, i10);
    }

    public boolean equals(Object obj) {
        return h(this.f39764a, obj);
    }

    public int hashCode() {
        return l(this.f39764a);
    }

    public boolean isEmpty() {
        return n(this.f39764a);
    }

    @NotNull
    public Iterator<c0> iterator() {
        return o(this.f39764a);
    }

    /* renamed from: j */
    public int size() {
        return k(this.f39764a);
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

    public final /* synthetic */ int[] s() {
        return this.f39764a;
    }

    public Object[] toArray() {
        return j.a(this);
    }

    public <T> T[] toArray(T[] tArr) {
        return j.b(this, tArr);
    }

    public String toString() {
        return r(this.f39764a);
    }
}
