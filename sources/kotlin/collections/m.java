package kotlin.collections;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Set;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.t;
import kotlin.ranges.IntRange;
import kotlin.sequences.Sequence;
import org.jetbrains.annotations.NotNull;
import sk.y;

class m extends l {

    public static final class a implements Iterable<T>, dl.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Object[] f39094a;

        public a(Object[] objArr) {
            this.f39094a = objArr;
        }

        @NotNull
        public Iterator<T> iterator() {
            return kotlin.jvm.internal.c.a(this.f39094a);
        }
    }

    public static final class b implements Sequence<T> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Object[] f39095a;

        public b(Object[] objArr) {
            this.f39095a = objArr;
        }

        @NotNull
        public Iterator<T> iterator() {
            return kotlin.jvm.internal.c.a(this.f39095a);
        }
    }

    static final class c extends t implements Function0<Iterator<? extends T>> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ T[] f39096l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        c(T[] tArr) {
            super(0);
            this.f39096l = tArr;
        }

        @NotNull
        /* renamed from: b */
        public final Iterator<T> invoke() {
            return kotlin.jvm.internal.c.a(this.f39096l);
        }
    }

    public static boolean A(@NotNull short[] sArr, short s10) {
        return S(sArr, s10) >= 0;
    }

    @NotNull
    public static <T> List<T> A0(@NotNull T[] tArr) {
        return new ArrayList(r.g(tArr));
    }

    @NotNull
    public static <T> List<T> B(@NotNull T[] tArr) {
        return z.T0(D0(tArr));
    }

    @NotNull
    public static final List<Short> B0(@NotNull short[] sArr) {
        ArrayList arrayList = new ArrayList(sArr.length);
        for (short valueOf : sArr) {
            arrayList.add(Short.valueOf(valueOf));
        }
        return arrayList;
    }

    @NotNull
    public static <T> List<T> C(@NotNull T[] tArr) {
        return (List) D(tArr, new ArrayList());
    }

    @NotNull
    public static final List<Boolean> C0(@NotNull boolean[] zArr) {
        ArrayList arrayList = new ArrayList(zArr.length);
        for (boolean valueOf : zArr) {
            arrayList.add(Boolean.valueOf(valueOf));
        }
        return arrayList;
    }

    @NotNull
    public static final <C extends Collection<? super T>, T> C D(@NotNull T[] tArr, @NotNull C c10) {
        for (T t10 : tArr) {
            if (t10 != null) {
                c10.add(t10);
            }
        }
        return c10;
    }

    @NotNull
    public static final <T> Set<T> D0(@NotNull T[] tArr) {
        return (Set) k0(tArr, new LinkedHashSet(m0.e(tArr.length)));
    }

    public static <T> T E(@NotNull T[] tArr) {
        boolean z10;
        if (tArr.length == 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (!z10) {
            return tArr[0];
        }
        throw new NoSuchElementException("Array is empty.");
    }

    @NotNull
    public static <T> Set<T> E0(@NotNull T[] tArr) {
        int length = tArr.length;
        if (length == 0) {
            return t0.e();
        }
        if (length != 1) {
            return (Set) k0(tArr, new LinkedHashSet(m0.e(tArr.length)));
        }
        return s0.d(tArr[0]);
    }

    public static <T> T F(@NotNull T[] tArr) {
        if (tArr.length == 0) {
            return null;
        }
        return tArr[0];
    }

    @NotNull
    public static <T> Iterable<IndexedValue<T>> F0(@NotNull T[] tArr) {
        return new f0(new c(tArr));
    }

    @NotNull
    public static <T> IntRange G(@NotNull T[] tArr) {
        return new IntRange(0, K(tArr));
    }

    @NotNull
    public static <T, R> List<Pair<T, R>> G0(@NotNull T[] tArr, @NotNull R[] rArr) {
        int min = Math.min(tArr.length, rArr.length);
        ArrayList arrayList = new ArrayList(min);
        for (int i10 = 0; i10 < min; i10++) {
            arrayList.add(y.a(tArr[i10], rArr[i10]));
        }
        return arrayList;
    }

    public static final int H(@NotNull byte[] bArr) {
        return bArr.length - 1;
    }

    public static final int I(@NotNull int[] iArr) {
        return iArr.length - 1;
    }

    public static int J(@NotNull long[] jArr) {
        return jArr.length - 1;
    }

    public static <T> int K(@NotNull T[] tArr) {
        return tArr.length - 1;
    }

    public static Integer L(@NotNull int[] iArr, int i10) {
        if (i10 < 0 || i10 > I(iArr)) {
            return null;
        }
        return Integer.valueOf(iArr[i10]);
    }

    public static <T> T M(@NotNull T[] tArr, int i10) {
        if (i10 < 0 || i10 > K(tArr)) {
            return null;
        }
        return tArr[i10];
    }

    public static final int N(@NotNull byte[] bArr, byte b10) {
        int length = bArr.length;
        for (int i10 = 0; i10 < length; i10++) {
            if (b10 == bArr[i10]) {
                return i10;
            }
        }
        return -1;
    }

    public static final int O(@NotNull char[] cArr, char c10) {
        int length = cArr.length;
        for (int i10 = 0; i10 < length; i10++) {
            if (c10 == cArr[i10]) {
                return i10;
            }
        }
        return -1;
    }

    public static int P(@NotNull int[] iArr, int i10) {
        int length = iArr.length;
        for (int i11 = 0; i11 < length; i11++) {
            if (i10 == iArr[i11]) {
                return i11;
            }
        }
        return -1;
    }

    public static final int Q(@NotNull long[] jArr, long j10) {
        int length = jArr.length;
        for (int i10 = 0; i10 < length; i10++) {
            if (j10 == jArr[i10]) {
                return i10;
            }
        }
        return -1;
    }

    public static <T> int R(@NotNull T[] tArr, T t10) {
        int i10 = 0;
        if (t10 == null) {
            int length = tArr.length;
            while (i10 < length) {
                if (tArr[i10] == null) {
                    return i10;
                }
                i10++;
            }
            return -1;
        }
        int length2 = tArr.length;
        while (i10 < length2) {
            if (Intrinsics.a(t10, tArr[i10])) {
                return i10;
            }
            i10++;
        }
        return -1;
    }

    public static final int S(@NotNull short[] sArr, short s10) {
        int length = sArr.length;
        for (int i10 = 0; i10 < length; i10++) {
            if (s10 == sArr[i10]) {
                return i10;
            }
        }
        return -1;
    }

    @NotNull
    public static final <A extends Appendable> A T(@NotNull byte[] bArr, @NotNull A a10, @NotNull CharSequence charSequence, @NotNull CharSequence charSequence2, @NotNull CharSequence charSequence3, int i10, @NotNull CharSequence charSequence4, Function1<? super Byte, ? extends CharSequence> function1) {
        a10.append(charSequence2);
        int i11 = 0;
        for (byte b10 : bArr) {
            i11++;
            if (i11 > 1) {
                a10.append(charSequence);
            }
            if (i10 >= 0 && i11 > i10) {
                break;
            }
            if (function1 != null) {
                a10.append((CharSequence) function1.invoke(Byte.valueOf(b10)));
            } else {
                a10.append(String.valueOf(b10));
            }
        }
        if (i10 >= 0 && i11 > i10) {
            a10.append(charSequence4);
        }
        a10.append(charSequence3);
        return a10;
    }

    @NotNull
    public static final <T, A extends Appendable> A U(@NotNull T[] tArr, @NotNull A a10, @NotNull CharSequence charSequence, @NotNull CharSequence charSequence2, @NotNull CharSequence charSequence3, int i10, @NotNull CharSequence charSequence4, Function1<? super T, ? extends CharSequence> function1) {
        a10.append(charSequence2);
        int i11 = 0;
        for (T t10 : tArr) {
            i11++;
            if (i11 > 1) {
                a10.append(charSequence);
            }
            if (i10 >= 0 && i11 > i10) {
                break;
            }
            j.a(a10, t10, function1);
        }
        if (i10 >= 0 && i11 > i10) {
            a10.append(charSequence4);
        }
        a10.append(charSequence3);
        return a10;
    }

    public static /* synthetic */ Appendable V(Object[] objArr, Appendable appendable, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i10, CharSequence charSequence4, Function1 function1, int i11, Object obj) {
        String str = (i11 & 2) != 0 ? ", " : charSequence;
        CharSequence charSequence5 = "";
        CharSequence charSequence6 = (i11 & 4) != 0 ? charSequence5 : charSequence2;
        if ((i11 & 8) == 0) {
            charSequence5 = charSequence3;
        }
        return U(objArr, appendable, str, charSequence6, charSequence5, (i11 & 16) != 0 ? -1 : i10, (i11 & 32) != 0 ? "..." : charSequence4, (i11 & 64) != 0 ? null : function1);
    }

    @NotNull
    public static final String W(@NotNull byte[] bArr, @NotNull CharSequence charSequence, @NotNull CharSequence charSequence2, @NotNull CharSequence charSequence3, int i10, @NotNull CharSequence charSequence4, Function1<? super Byte, ? extends CharSequence> function1) {
        return ((StringBuilder) T(bArr, new StringBuilder(), charSequence, charSequence2, charSequence3, i10, charSequence4, function1)).toString();
    }

    @NotNull
    public static final <T> String X(@NotNull T[] tArr, @NotNull CharSequence charSequence, @NotNull CharSequence charSequence2, @NotNull CharSequence charSequence3, int i10, @NotNull CharSequence charSequence4, Function1<? super T, ? extends CharSequence> function1) {
        return ((StringBuilder) U(tArr, new StringBuilder(), charSequence, charSequence2, charSequence3, i10, charSequence4, function1)).toString();
    }

    public static /* synthetic */ String Y(byte[] bArr, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i10, CharSequence charSequence4, Function1 function1, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            charSequence = ", ";
        }
        CharSequence charSequence5 = "";
        CharSequence charSequence6 = (i11 & 2) != 0 ? charSequence5 : charSequence2;
        if ((i11 & 4) == 0) {
            charSequence5 = charSequence3;
        }
        int i12 = (i11 & 8) != 0 ? -1 : i10;
        if ((i11 & 16) != 0) {
            charSequence4 = "...";
        }
        CharSequence charSequence7 = charSequence4;
        if ((i11 & 32) != 0) {
            function1 = null;
        }
        return W(bArr, charSequence, charSequence6, charSequence5, i12, charSequence7, function1);
    }

    public static /* synthetic */ String Z(Object[] objArr, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i10, CharSequence charSequence4, Function1 function1, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            charSequence = ", ";
        }
        CharSequence charSequence5 = "";
        CharSequence charSequence6 = (i11 & 2) != 0 ? charSequence5 : charSequence2;
        if ((i11 & 4) == 0) {
            charSequence5 = charSequence3;
        }
        int i12 = (i11 & 8) != 0 ? -1 : i10;
        if ((i11 & 16) != 0) {
            charSequence4 = "...";
        }
        CharSequence charSequence7 = charSequence4;
        if ((i11 & 32) != 0) {
            function1 = null;
        }
        return X(objArr, charSequence, charSequence6, charSequence5, i12, charSequence7, function1);
    }

    public static <T> T a0(@NotNull T[] tArr) {
        boolean z10;
        if (tArr.length == 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (!z10) {
            return tArr[K(tArr)];
        }
        throw new NoSuchElementException("Array is empty.");
    }

    public static final int b0(@NotNull int[] iArr, int i10) {
        int length = iArr.length - 1;
        if (length >= 0) {
            while (true) {
                int i11 = length - 1;
                if (i10 == iArr[length]) {
                    return length;
                }
                if (i11 < 0) {
                    break;
                }
                length = i11;
            }
        }
        return -1;
    }

    @NotNull
    public static <T, R> List<R> c0(@NotNull T[] tArr, @NotNull Function1<? super T, ? extends R> function1) {
        ArrayList arrayList = new ArrayList(tArr.length);
        for (T invoke : tArr) {
            arrayList.add(function1.invoke(invoke));
        }
        return arrayList;
    }

    public static <T> void d0(@NotNull T[] tArr) {
        int length = (tArr.length / 2) - 1;
        if (length >= 0) {
            int K = K(tArr);
            h0 g10 = new IntRange(0, length).iterator();
            while (g10.hasNext()) {
                int nextInt = g10.nextInt();
                T t10 = tArr[nextInt];
                tArr[nextInt] = tArr[K];
                tArr[K] = t10;
                K--;
            }
        }
    }

    @NotNull
    public static byte[] e0(@NotNull byte[] bArr) {
        boolean z10;
        if (bArr.length == 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            return bArr;
        }
        byte[] bArr2 = new byte[bArr.length];
        int H = H(bArr);
        h0 g10 = new IntRange(0, H).iterator();
        while (g10.hasNext()) {
            int nextInt = g10.nextInt();
            bArr2[H - nextInt] = bArr[nextInt];
        }
        return bArr2;
    }

    public static char f0(@NotNull char[] cArr) {
        int length = cArr.length;
        if (length == 0) {
            throw new NoSuchElementException("Array is empty.");
        } else if (length == 1) {
            return cArr[0];
        } else {
            throw new IllegalArgumentException("Array has more than one element.");
        }
    }

    public static <T> T g0(@NotNull T[] tArr) {
        int length = tArr.length;
        if (length == 0) {
            throw new NoSuchElementException("Array is empty.");
        } else if (length == 1) {
            return tArr[0];
        } else {
            throw new IllegalArgumentException("Array has more than one element.");
        }
    }

    public static <T> T h0(@NotNull T[] tArr) {
        if (tArr.length == 1) {
            return tArr[0];
        }
        return null;
    }

    @NotNull
    public static final <T> T[] i0(@NotNull T[] tArr, @NotNull Comparator<? super T> comparator) {
        boolean z10;
        if (tArr.length == 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            return tArr;
        }
        T[] copyOf = Arrays.copyOf(tArr, tArr.length);
        l.s(copyOf, comparator);
        return copyOf;
    }

    @NotNull
    public static <T> List<T> j0(@NotNull T[] tArr, @NotNull Comparator<? super T> comparator) {
        return l.d(i0(tArr, comparator));
    }

    @NotNull
    public static final <T, C extends Collection<? super T>> C k0(@NotNull T[] tArr, @NotNull C c10) {
        for (T add : tArr) {
            c10.add(add);
        }
        return c10;
    }

    @NotNull
    public static List<Byte> l0(@NotNull byte[] bArr) {
        int length = bArr.length;
        if (length == 0) {
            return r.j();
        }
        if (length != 1) {
            return u0(bArr);
        }
        return q.e(Byte.valueOf(bArr[0]));
    }

    @NotNull
    public static List<Character> m0(@NotNull char[] cArr) {
        int length = cArr.length;
        if (length == 0) {
            return r.j();
        }
        if (length != 1) {
            return v0(cArr);
        }
        return q.e(Character.valueOf(cArr[0]));
    }

    @NotNull
    public static List<Double> n0(@NotNull double[] dArr) {
        int length = dArr.length;
        if (length == 0) {
            return r.j();
        }
        if (length != 1) {
            return w0(dArr);
        }
        return q.e(Double.valueOf(dArr[0]));
    }

    @NotNull
    public static List<Float> o0(@NotNull float[] fArr) {
        int length = fArr.length;
        if (length == 0) {
            return r.j();
        }
        if (length != 1) {
            return x0(fArr);
        }
        return q.e(Float.valueOf(fArr[0]));
    }

    @NotNull
    public static List<Integer> p0(@NotNull int[] iArr) {
        int length = iArr.length;
        if (length == 0) {
            return r.j();
        }
        if (length != 1) {
            return y0(iArr);
        }
        return q.e(Integer.valueOf(iArr[0]));
    }

    @NotNull
    public static List<Long> q0(@NotNull long[] jArr) {
        int length = jArr.length;
        if (length == 0) {
            return r.j();
        }
        if (length != 1) {
            return z0(jArr);
        }
        return q.e(Long.valueOf(jArr[0]));
    }

    @NotNull
    public static <T> List<T> r0(@NotNull T[] tArr) {
        int length = tArr.length;
        if (length == 0) {
            return r.j();
        }
        if (length != 1) {
            return A0(tArr);
        }
        return q.e(tArr[0]);
    }

    @NotNull
    public static List<Short> s0(@NotNull short[] sArr) {
        int length = sArr.length;
        if (length == 0) {
            return r.j();
        }
        if (length != 1) {
            return B0(sArr);
        }
        return q.e(Short.valueOf(sArr[0]));
    }

    @NotNull
    public static <T> Iterable<T> t(@NotNull T[] tArr) {
        boolean z10;
        if (tArr.length == 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            return r.j();
        }
        return new a(tArr);
    }

    @NotNull
    public static List<Boolean> t0(@NotNull boolean[] zArr) {
        int length = zArr.length;
        if (length == 0) {
            return r.j();
        }
        if (length != 1) {
            return C0(zArr);
        }
        return q.e(Boolean.valueOf(zArr[0]));
    }

    @NotNull
    public static <T> Sequence<T> u(@NotNull T[] tArr) {
        boolean z10;
        if (tArr.length == 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            return o.e();
        }
        return new b(tArr);
    }

    @NotNull
    public static final List<Byte> u0(@NotNull byte[] bArr) {
        ArrayList arrayList = new ArrayList(bArr.length);
        for (byte valueOf : bArr) {
            arrayList.add(Byte.valueOf(valueOf));
        }
        return arrayList;
    }

    public static boolean v(@NotNull byte[] bArr, byte b10) {
        return N(bArr, b10) >= 0;
    }

    @NotNull
    public static final List<Character> v0(@NotNull char[] cArr) {
        ArrayList arrayList = new ArrayList(cArr.length);
        for (char valueOf : cArr) {
            arrayList.add(Character.valueOf(valueOf));
        }
        return arrayList;
    }

    public static boolean w(@NotNull char[] cArr, char c10) {
        return O(cArr, c10) >= 0;
    }

    @NotNull
    public static final List<Double> w0(@NotNull double[] dArr) {
        ArrayList arrayList = new ArrayList(dArr.length);
        for (double valueOf : dArr) {
            arrayList.add(Double.valueOf(valueOf));
        }
        return arrayList;
    }

    public static boolean x(@NotNull int[] iArr, int i10) {
        return P(iArr, i10) >= 0;
    }

    @NotNull
    public static final List<Float> x0(@NotNull float[] fArr) {
        ArrayList arrayList = new ArrayList(fArr.length);
        for (float valueOf : fArr) {
            arrayList.add(Float.valueOf(valueOf));
        }
        return arrayList;
    }

    public static boolean y(@NotNull long[] jArr, long j10) {
        return Q(jArr, j10) >= 0;
    }

    @NotNull
    public static final List<Integer> y0(@NotNull int[] iArr) {
        ArrayList arrayList = new ArrayList(iArr.length);
        for (int valueOf : iArr) {
            arrayList.add(Integer.valueOf(valueOf));
        }
        return arrayList;
    }

    public static <T> boolean z(@NotNull T[] tArr, T t10) {
        return R(tArr, t10) >= 0;
    }

    @NotNull
    public static final List<Long> z0(@NotNull long[] jArr) {
        ArrayList arrayList = new ArrayList(jArr.length);
        for (long valueOf : jArr) {
            arrayList.add(Long.valueOf(valueOf));
        }
        return arrayList;
    }
}
