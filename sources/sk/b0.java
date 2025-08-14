package sk;

import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.j;
import org.jetbrains.annotations.NotNull;

public final class b0 implements Collection<a0>, dl.a {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final byte[] f39755a;

    private static final class a implements Iterator<a0>, dl.a {
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        private final byte[] f39756a;

        /* renamed from: b  reason: collision with root package name */
        private int f39757b;

        public a(@NotNull byte[] bArr) {
            this.f39756a = bArr;
        }

        public byte b() {
            int i10 = this.f39757b;
            byte[] bArr = this.f39756a;
            if (i10 < bArr.length) {
                this.f39757b = i10 + 1;
                return a0.c(bArr[i10]);
            }
            throw new NoSuchElementException(String.valueOf(this.f39757b));
        }

        public boolean hasNext() {
            return this.f39757b < this.f39756a.length;
        }

        public /* bridge */ /* synthetic */ Object next() {
            return a0.a(b());
        }

        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    private /* synthetic */ b0(byte[] bArr) {
        this.f39755a = bArr;
    }

    public static final /* synthetic */ b0 b(byte[] bArr) {
        return new b0(bArr);
    }

    @NotNull
    public static byte[] c(int i10) {
        return d(new byte[i10]);
    }

    @NotNull
    public static byte[] d(@NotNull byte[] bArr) {
        return bArr;
    }

    public static boolean f(byte[] bArr, byte b10) {
        return m.v(bArr, b10);
    }

    public static boolean g(byte[] bArr, @NotNull Collection<a0> collection) {
        boolean z10;
        if (!collection.isEmpty()) {
            for (T next : collection) {
                if (!(next instanceof a0) || !m.v(bArr, ((a0) next).m())) {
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

    public static boolean h(byte[] bArr, Object obj) {
        return (obj instanceof b0) && Intrinsics.a(bArr, ((b0) obj).s());
    }

    public static final byte i(byte[] bArr, int i10) {
        return a0.c(bArr[i10]);
    }

    public static int k(byte[] bArr) {
        return bArr.length;
    }

    public static int l(byte[] bArr) {
        return Arrays.hashCode(bArr);
    }

    public static boolean n(byte[] bArr) {
        return bArr.length == 0;
    }

    @NotNull
    public static Iterator<a0> o(byte[] bArr) {
        return new a(bArr);
    }

    public static final void q(byte[] bArr, int i10, byte b10) {
        bArr[i10] = b10;
    }

    public static String r(byte[] bArr) {
        return "UByteArray(storage=" + Arrays.toString(bArr) + ')';
    }

    public /* bridge */ /* synthetic */ boolean add(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public boolean addAll(Collection<? extends a0> collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public void clear() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public final /* bridge */ boolean contains(Object obj) {
        if (!(obj instanceof a0)) {
            return false;
        }
        return e(((a0) obj).m());
    }

    public boolean containsAll(@NotNull Collection<? extends Object> collection) {
        return g(this.f39755a, collection);
    }

    public boolean e(byte b10) {
        return f(this.f39755a, b10);
    }

    public boolean equals(Object obj) {
        return h(this.f39755a, obj);
    }

    public int hashCode() {
        return l(this.f39755a);
    }

    public boolean isEmpty() {
        return n(this.f39755a);
    }

    @NotNull
    public Iterator<a0> iterator() {
        return o(this.f39755a);
    }

    /* renamed from: j */
    public int size() {
        return k(this.f39755a);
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

    public final /* synthetic */ byte[] s() {
        return this.f39755a;
    }

    public Object[] toArray() {
        return j.a(this);
    }

    public <T> T[] toArray(T[] tArr) {
        return j.b(this, tArr);
    }

    public String toString() {
        return r(this.f39755a);
    }
}
