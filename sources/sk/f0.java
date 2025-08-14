package sk;

import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.j;
import org.jetbrains.annotations.NotNull;

public final class f0 implements Collection<e0>, dl.a {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final long[] f39769a;

    private static final class a implements Iterator<e0>, dl.a {
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        private final long[] f39770a;

        /* renamed from: b  reason: collision with root package name */
        private int f39771b;

        public a(@NotNull long[] jArr) {
            this.f39770a = jArr;
        }

        public long b() {
            int i10 = this.f39771b;
            long[] jArr = this.f39770a;
            if (i10 < jArr.length) {
                this.f39771b = i10 + 1;
                return e0.c(jArr[i10]);
            }
            throw new NoSuchElementException(String.valueOf(this.f39771b));
        }

        public boolean hasNext() {
            return this.f39771b < this.f39770a.length;
        }

        public /* bridge */ /* synthetic */ Object next() {
            return e0.a(b());
        }

        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    private /* synthetic */ f0(long[] jArr) {
        this.f39769a = jArr;
    }

    public static final /* synthetic */ f0 b(long[] jArr) {
        return new f0(jArr);
    }

    @NotNull
    public static long[] c(int i10) {
        return d(new long[i10]);
    }

    @NotNull
    public static long[] d(@NotNull long[] jArr) {
        return jArr;
    }

    public static boolean f(long[] jArr, long j10) {
        return m.y(jArr, j10);
    }

    public static boolean g(long[] jArr, @NotNull Collection<e0> collection) {
        boolean z10;
        if (!collection.isEmpty()) {
            for (T next : collection) {
                if (!(next instanceof e0) || !m.y(jArr, ((e0) next).m())) {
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

    public static boolean h(long[] jArr, Object obj) {
        return (obj instanceof f0) && Intrinsics.a(jArr, ((f0) obj).s());
    }

    public static final long i(long[] jArr, int i10) {
        return e0.c(jArr[i10]);
    }

    public static int k(long[] jArr) {
        return jArr.length;
    }

    public static int l(long[] jArr) {
        return Arrays.hashCode(jArr);
    }

    public static boolean n(long[] jArr) {
        return jArr.length == 0;
    }

    @NotNull
    public static Iterator<e0> o(long[] jArr) {
        return new a(jArr);
    }

    public static final void q(long[] jArr, int i10, long j10) {
        jArr[i10] = j10;
    }

    public static String r(long[] jArr) {
        return "ULongArray(storage=" + Arrays.toString(jArr) + ')';
    }

    public /* bridge */ /* synthetic */ boolean add(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public boolean addAll(Collection<? extends e0> collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public void clear() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public final /* bridge */ boolean contains(Object obj) {
        if (!(obj instanceof e0)) {
            return false;
        }
        return e(((e0) obj).m());
    }

    public boolean containsAll(@NotNull Collection<? extends Object> collection) {
        return g(this.f39769a, collection);
    }

    public boolean e(long j10) {
        return f(this.f39769a, j10);
    }

    public boolean equals(Object obj) {
        return h(this.f39769a, obj);
    }

    public int hashCode() {
        return l(this.f39769a);
    }

    public boolean isEmpty() {
        return n(this.f39769a);
    }

    @NotNull
    public Iterator<e0> iterator() {
        return o(this.f39769a);
    }

    /* renamed from: j */
    public int size() {
        return k(this.f39769a);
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

    public final /* synthetic */ long[] s() {
        return this.f39769a;
    }

    public Object[] toArray() {
        return j.a(this);
    }

    public <T> T[] toArray(T[] tArr) {
        return j.b(this, tArr);
    }

    public String toString() {
        return r(this.f39769a);
    }
}
