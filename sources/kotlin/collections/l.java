package kotlin.collections;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.RandomAccess;
import org.jetbrains.annotations.NotNull;

class l extends k {

    public static final class a extends c<Integer> implements RandomAccess {

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ int[] f39093b;

        a(int[] iArr) {
            this.f39093b = iArr;
        }

        public int b() {
            return this.f39093b.length;
        }

        public boolean c(int i10) {
            return m.x(this.f39093b, i10);
        }

        public final /* bridge */ boolean contains(Object obj) {
            if (!(obj instanceof Integer)) {
                return false;
            }
            return c(((Number) obj).intValue());
        }

        @NotNull
        /* renamed from: d */
        public Integer get(int i10) {
            return Integer.valueOf(this.f39093b[i10]);
        }

        public int e(int i10) {
            return m.P(this.f39093b, i10);
        }

        public int f(int i10) {
            return m.b0(this.f39093b, i10);
        }

        public final /* bridge */ int indexOf(Object obj) {
            if (!(obj instanceof Integer)) {
                return -1;
            }
            return e(((Number) obj).intValue());
        }

        public boolean isEmpty() {
            return this.f39093b.length == 0;
        }

        public final /* bridge */ int lastIndexOf(Object obj) {
            if (!(obj instanceof Integer)) {
                return -1;
            }
            return f(((Number) obj).intValue());
        }
    }

    @NotNull
    public static List<Integer> c(@NotNull int[] iArr) {
        return new a(iArr);
    }

    @NotNull
    public static <T> List<T> d(@NotNull T[] tArr) {
        return n.a(tArr);
    }

    @NotNull
    public static byte[] e(@NotNull byte[] bArr, @NotNull byte[] bArr2, int i10, int i11, int i12) {
        System.arraycopy(bArr, i11, bArr2, i10, i12 - i11);
        return bArr2;
    }

    @NotNull
    public static <T> T[] f(@NotNull T[] tArr, @NotNull T[] tArr2, int i10, int i11, int i12) {
        System.arraycopy(tArr, i11, tArr2, i10, i12 - i11);
        return tArr2;
    }

    public static /* synthetic */ byte[] g(byte[] bArr, byte[] bArr2, int i10, int i11, int i12, int i13, Object obj) {
        if ((i13 & 2) != 0) {
            i10 = 0;
        }
        if ((i13 & 4) != 0) {
            i11 = 0;
        }
        if ((i13 & 8) != 0) {
            i12 = bArr.length;
        }
        return e(bArr, bArr2, i10, i11, i12);
    }

    public static /* synthetic */ Object[] h(Object[] objArr, Object[] objArr2, int i10, int i11, int i12, int i13, Object obj) {
        if ((i13 & 2) != 0) {
            i10 = 0;
        }
        if ((i13 & 4) != 0) {
            i11 = 0;
        }
        if ((i13 & 8) != 0) {
            i12 = objArr.length;
        }
        return f(objArr, objArr2, i10, i11, i12);
    }

    @NotNull
    public static byte[] i(@NotNull byte[] bArr, int i10, int i11) {
        j.b(i11, bArr.length);
        return Arrays.copyOfRange(bArr, i10, i11);
    }

    @NotNull
    public static <T> T[] j(@NotNull T[] tArr, int i10, int i11) {
        j.b(i11, tArr.length);
        return Arrays.copyOfRange(tArr, i10, i11);
    }

    public static void k(@NotNull int[] iArr, int i10, int i11, int i12) {
        Arrays.fill(iArr, i11, i12, i10);
    }

    public static <T> void l(@NotNull T[] tArr, T t10, int i10, int i11) {
        Arrays.fill(tArr, i10, i11, t10);
    }

    public static /* synthetic */ void m(int[] iArr, int i10, int i11, int i12, int i13, Object obj) {
        if ((i13 & 2) != 0) {
            i11 = 0;
        }
        if ((i13 & 4) != 0) {
            i12 = iArr.length;
        }
        k(iArr, i10, i11, i12);
    }

    public static /* synthetic */ void n(Object[] objArr, Object obj, int i10, int i11, int i12, Object obj2) {
        if ((i12 & 2) != 0) {
            i10 = 0;
        }
        if ((i12 & 4) != 0) {
            i11 = objArr.length;
        }
        l(objArr, obj, i10, i11);
    }

    @NotNull
    public static byte[] o(@NotNull byte[] bArr, @NotNull byte[] bArr2) {
        int length = bArr.length;
        int length2 = bArr2.length;
        byte[] copyOf = Arrays.copyOf(bArr, length + length2);
        System.arraycopy(bArr2, 0, copyOf, length, length2);
        return copyOf;
    }

    @NotNull
    public static <T> T[] p(@NotNull T[] tArr, T t10) {
        int length = tArr.length;
        T[] copyOf = Arrays.copyOf(tArr, length + 1);
        copyOf[length] = t10;
        return copyOf;
    }

    @NotNull
    public static <T> T[] q(@NotNull T[] tArr, @NotNull T[] tArr2) {
        int length = tArr.length;
        int length2 = tArr2.length;
        T[] copyOf = Arrays.copyOf(tArr, length + length2);
        System.arraycopy(tArr2, 0, copyOf, length, length2);
        return copyOf;
    }

    public static final <T> void r(@NotNull T[] tArr) {
        if (tArr.length > 1) {
            Arrays.sort(tArr);
        }
    }

    public static final <T> void s(@NotNull T[] tArr, @NotNull Comparator<? super T> comparator) {
        if (tArr.length > 1) {
            Arrays.sort(tArr, comparator);
        }
    }
}
