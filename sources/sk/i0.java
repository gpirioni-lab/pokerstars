package sk;

import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.j;
import org.jetbrains.annotations.NotNull;

public final class i0 implements Collection<h0>, dl.a {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final short[] f39776a;

    private static final class a implements Iterator<h0>, dl.a {
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        private final short[] f39777a;

        /* renamed from: b  reason: collision with root package name */
        private int f39778b;

        public a(@NotNull short[] sArr) {
            this.f39777a = sArr;
        }

        public short b() {
            int i10 = this.f39778b;
            short[] sArr = this.f39777a;
            if (i10 < sArr.length) {
                this.f39778b = i10 + 1;
                return h0.c(sArr[i10]);
            }
            throw new NoSuchElementException(String.valueOf(this.f39778b));
        }

        public boolean hasNext() {
            return this.f39778b < this.f39777a.length;
        }

        public /* bridge */ /* synthetic */ Object next() {
            return h0.a(b());
        }

        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    private /* synthetic */ i0(short[] sArr) {
        this.f39776a = sArr;
    }

    public static final /* synthetic */ i0 b(short[] sArr) {
        return new i0(sArr);
    }

    @NotNull
    public static short[] c(int i10) {
        return d(new short[i10]);
    }

    @NotNull
    public static short[] d(@NotNull short[] sArr) {
        return sArr;
    }

    public static boolean f(short[] sArr, short s10) {
        return m.A(sArr, s10);
    }

    public static boolean g(short[] sArr, @NotNull Collection<h0> collection) {
        boolean z10;
        if (!collection.isEmpty()) {
            for (T next : collection) {
                if (!(next instanceof h0) || !m.A(sArr, ((h0) next).m())) {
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

    public static boolean h(short[] sArr, Object obj) {
        return (obj instanceof i0) && Intrinsics.a(sArr, ((i0) obj).s());
    }

    public static final short i(short[] sArr, int i10) {
        return h0.c(sArr[i10]);
    }

    public static int k(short[] sArr) {
        return sArr.length;
    }

    public static int l(short[] sArr) {
        return Arrays.hashCode(sArr);
    }

    public static boolean n(short[] sArr) {
        return sArr.length == 0;
    }

    @NotNull
    public static Iterator<h0> o(short[] sArr) {
        return new a(sArr);
    }

    public static final void q(short[] sArr, int i10, short s10) {
        sArr[i10] = s10;
    }

    public static String r(short[] sArr) {
        return "UShortArray(storage=" + Arrays.toString(sArr) + ')';
    }

    public /* bridge */ /* synthetic */ boolean add(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public boolean addAll(Collection<? extends h0> collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public void clear() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public final /* bridge */ boolean contains(Object obj) {
        if (!(obj instanceof h0)) {
            return false;
        }
        return e(((h0) obj).m());
    }

    public boolean containsAll(@NotNull Collection<? extends Object> collection) {
        return g(this.f39776a, collection);
    }

    public boolean e(short s10) {
        return f(this.f39776a, s10);
    }

    public boolean equals(Object obj) {
        return h(this.f39776a, obj);
    }

    public int hashCode() {
        return l(this.f39776a);
    }

    public boolean isEmpty() {
        return n(this.f39776a);
    }

    @NotNull
    public Iterator<h0> iterator() {
        return o(this.f39776a);
    }

    /* renamed from: j */
    public int size() {
        return k(this.f39776a);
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

    public final /* synthetic */ short[] s() {
        return this.f39776a;
    }

    public Object[] toArray() {
        return j.a(this);
    }

    public <T> T[] toArray(T[] tArr) {
        return j.b(this, tArr);
    }

    public String toString() {
        return r(this.f39776a);
    }
}
