package kotlin.text;

import com.pokerstars.mpsrv.mpsrvConstants;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.h0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.t;
import kotlin.ranges.IntRange;
import kotlin.sequences.Sequence;
import org.jetbrains.annotations.NotNull;
import sk.y;

class s extends r {

    static final class a extends t implements Function2<CharSequence, Integer, Pair<? extends Integer, ? extends Integer>> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ char[] f43395l;

        /* renamed from: m  reason: collision with root package name */
        final /* synthetic */ boolean f43396m;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        a(char[] cArr, boolean z10) {
            super(2);
            this.f43395l = cArr;
            this.f43396m = z10;
        }

        public final Pair<Integer, Integer> a(@NotNull CharSequence charSequence, int i10) {
            int m02 = s.m0(charSequence, this.f43395l, i10, this.f43396m);
            if (m02 < 0) {
                return null;
            }
            return y.a(Integer.valueOf(m02), 1);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            return a((CharSequence) obj, ((Number) obj2).intValue());
        }
    }

    static final class b extends t implements Function2<CharSequence, Integer, Pair<? extends Integer, ? extends Integer>> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ List<String> f43397l;

        /* renamed from: m  reason: collision with root package name */
        final /* synthetic */ boolean f43398m;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        b(List<String> list, boolean z10) {
            super(2);
            this.f43397l = list;
            this.f43398m = z10;
        }

        public final Pair<Integer, Integer> a(@NotNull CharSequence charSequence, int i10) {
            Pair S = s.d0(charSequence, this.f43397l, i10, this.f43398m, false);
            if (S != null) {
                return y.a(S.c(), Integer.valueOf(((String) S.d()).length()));
            }
            return null;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            return a((CharSequence) obj, ((Number) obj2).intValue());
        }
    }

    static final class c extends t implements Function1<IntRange, String> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ CharSequence f43399l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        c(CharSequence charSequence) {
            super(1);
            this.f43399l = charSequence;
        }

        @NotNull
        /* renamed from: a */
        public final String invoke(@NotNull IntRange intRange) {
            return s.V0(this.f43399l, intRange);
        }
    }

    static /* synthetic */ Sequence A0(CharSequence charSequence, String[] strArr, int i10, boolean z10, int i11, int i12, Object obj) {
        if ((i12 & 2) != 0) {
            i10 = 0;
        }
        if ((i12 & 4) != 0) {
            z10 = false;
        }
        if ((i12 & 8) != 0) {
            i11 = 0;
        }
        return y0(charSequence, strArr, i10, z10, i11);
    }

    public static final boolean B0(@NotNull CharSequence charSequence, int i10, @NotNull CharSequence charSequence2, int i11, int i12, boolean z10) {
        if (i11 < 0 || i10 < 0 || i10 > charSequence.length() - i12 || i11 > charSequence2.length() - i12) {
            return false;
        }
        for (int i13 = 0; i13 < i12; i13++) {
            if (!a.f(charSequence.charAt(i10 + i13), charSequence2.charAt(i11 + i13), z10)) {
                return false;
            }
        }
        return true;
    }

    @NotNull
    public static String C0(@NotNull String str, @NotNull CharSequence charSequence) {
        if (U0(str, charSequence, false, 2, (Object) null)) {
            return str.substring(charSequence.length());
        }
        return str;
    }

    @NotNull
    public static CharSequence D0(@NotNull CharSequence charSequence, int i10, int i11) {
        if (i11 < i10) {
            throw new IndexOutOfBoundsException("End index (" + i11 + ") is less than start index (" + i10 + ").");
        } else if (i11 == i10) {
            return charSequence.subSequence(0, charSequence.length());
        } else {
            StringBuilder sb2 = new StringBuilder(charSequence.length() - (i11 - i10));
            sb2.append(charSequence, 0, i10);
            sb2.append(charSequence, i11, charSequence.length());
            return sb2;
        }
    }

    @NotNull
    public static String E0(@NotNull String str, @NotNull CharSequence charSequence) {
        if (c0(str, charSequence, false, 2, (Object) null)) {
            return str.substring(0, str.length() - charSequence.length());
        }
        return str;
    }

    @NotNull
    public static String F0(@NotNull String str, @NotNull CharSequence charSequence) {
        return G0(str, charSequence, charSequence);
    }

    @NotNull
    public static final String G0(@NotNull String str, @NotNull CharSequence charSequence, @NotNull CharSequence charSequence2) {
        if (str.length() < charSequence.length() + charSequence2.length() || !U0(str, charSequence, false, 2, (Object) null) || !c0(str, charSequence2, false, 2, (Object) null)) {
            return str;
        }
        return str.substring(charSequence.length(), str.length() - charSequence2.length());
    }

    @NotNull
    public static CharSequence H0(@NotNull CharSequence charSequence, int i10, int i11, @NotNull CharSequence charSequence2) {
        if (i11 >= i10) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(charSequence, 0, i10);
            sb2.append(charSequence2);
            sb2.append(charSequence, i11, charSequence.length());
            return sb2;
        }
        throw new IndexOutOfBoundsException("End index (" + i11 + ") is less than start index (" + i10 + ").");
    }

    @NotNull
    public static CharSequence I0(@NotNull CharSequence charSequence, @NotNull IntRange intRange, @NotNull CharSequence charSequence2) {
        return H0(charSequence, intRange.getStart().intValue(), intRange.c().intValue() + 1, charSequence2);
    }

    public static final void J0(int i10) {
        if (!(i10 >= 0)) {
            throw new IllegalArgumentException(("Limit must be non-negative, but was " + i10).toString());
        }
    }

    @NotNull
    public static final List<String> K0(@NotNull CharSequence charSequence, @NotNull char[] cArr, boolean z10, int i10) {
        if (cArr.length == 1) {
            return M0(charSequence, String.valueOf(cArr[0]), z10, i10);
        }
        Iterable<IntRange> m10 = q.m(z0(charSequence, cArr, 0, z10, i10, 2, (Object) null));
        ArrayList arrayList = new ArrayList(s.u(m10, 10));
        for (IntRange V0 : m10) {
            arrayList.add(V0(charSequence, V0));
        }
        return arrayList;
    }

    @NotNull
    public static final List<String> L0(@NotNull CharSequence charSequence, @NotNull String[] strArr, boolean z10, int i10) {
        boolean z11 = true;
        if (strArr.length == 1) {
            String str = strArr[0];
            if (str.length() != 0) {
                z11 = false;
            }
            if (!z11) {
                return M0(charSequence, str, z10, i10);
            }
        }
        Iterable<IntRange> m10 = q.m(A0(charSequence, strArr, 0, z10, i10, 2, (Object) null));
        ArrayList arrayList = new ArrayList(s.u(m10, 10));
        for (IntRange V0 : m10) {
            arrayList.add(V0(charSequence, V0));
        }
        return arrayList;
    }

    private static final List<String> M0(CharSequence charSequence, String str, boolean z10, int i10) {
        boolean z11;
        J0(i10);
        int i11 = 0;
        int h02 = h0(charSequence, str, 0, z10);
        if (h02 == -1 || i10 == 1) {
            return q.e(charSequence.toString());
        }
        if (i10 > 0) {
            z11 = true;
        } else {
            z11 = false;
        }
        int i12 = 10;
        if (z11) {
            i12 = m.g(i10, 10);
        }
        ArrayList arrayList = new ArrayList(i12);
        do {
            arrayList.add(charSequence.subSequence(i11, h02).toString());
            i11 = str.length() + h02;
            if ((z11 && arrayList.size() == i10 - 1) || (h02 = h0(charSequence, str, i11, z10)) == -1) {
                arrayList.add(charSequence.subSequence(i11, charSequence.length()).toString());
            }
            arrayList.add(charSequence.subSequence(i11, h02).toString());
            i11 = str.length() + h02;
            break;
        } while ((h02 = h0(charSequence, str, i11, z10)) == -1);
        arrayList.add(charSequence.subSequence(i11, charSequence.length()).toString());
        return arrayList;
    }

    public static /* synthetic */ List N0(CharSequence charSequence, char[] cArr, boolean z10, int i10, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            z10 = false;
        }
        if ((i11 & 4) != 0) {
            i10 = 0;
        }
        return K0(charSequence, cArr, z10, i10);
    }

    public static /* synthetic */ List O0(CharSequence charSequence, String[] strArr, boolean z10, int i10, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            z10 = false;
        }
        if ((i11 & 4) != 0) {
            i10 = 0;
        }
        return L0(charSequence, strArr, z10, i10);
    }

    @NotNull
    public static final Sequence<String> P0(@NotNull CharSequence charSequence, @NotNull String[] strArr, boolean z10, int i10) {
        return q.B(A0(charSequence, strArr, 0, z10, i10, 2, (Object) null), new c(charSequence));
    }

    public static /* synthetic */ Sequence Q0(CharSequence charSequence, String[] strArr, boolean z10, int i10, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            z10 = false;
        }
        if ((i11 & 4) != 0) {
            i10 = 0;
        }
        return P0(charSequence, strArr, z10, i10);
    }

    public static boolean R0(@NotNull CharSequence charSequence, char c10, boolean z10) {
        return charSequence.length() > 0 && a.f(charSequence.charAt(0), c10, z10);
    }

    public static final boolean S0(@NotNull CharSequence charSequence, @NotNull CharSequence charSequence2, boolean z10) {
        if (!z10 && (charSequence instanceof String) && (charSequence2 instanceof String)) {
            return r.R((String) charSequence, (String) charSequence2, false, 2, (Object) null);
        }
        return B0(charSequence, 0, charSequence2, 0, charSequence2.length(), z10);
    }

    public static final boolean T(@NotNull CharSequence charSequence, char c10, boolean z10) {
        return k0(charSequence, c10, 0, z10, 2, (Object) null) >= 0;
    }

    public static /* synthetic */ boolean T0(CharSequence charSequence, char c10, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        return R0(charSequence, c10, z10);
    }

    public static boolean U(@NotNull CharSequence charSequence, @NotNull CharSequence charSequence2, boolean z10) {
        if (charSequence2 instanceof String) {
            if (l0(charSequence, (String) charSequence2, 0, z10, 2, (Object) null) >= 0) {
                return true;
            }
        } else {
            if (j0(charSequence, charSequence2, 0, charSequence.length(), z10, false, 16, (Object) null) >= 0) {
                return true;
            }
        }
        return false;
    }

    public static /* synthetic */ boolean U0(CharSequence charSequence, CharSequence charSequence2, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        return S0(charSequence, charSequence2, z10);
    }

    public static /* synthetic */ boolean V(CharSequence charSequence, char c10, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        return T(charSequence, c10, z10);
    }

    @NotNull
    public static final String V0(@NotNull CharSequence charSequence, @NotNull IntRange intRange) {
        return charSequence.subSequence(intRange.getStart().intValue(), intRange.c().intValue() + 1).toString();
    }

    public static /* synthetic */ boolean W(CharSequence charSequence, CharSequence charSequence2, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        return U(charSequence, charSequence2, z10);
    }

    @NotNull
    public static String W0(@NotNull String str, @NotNull IntRange intRange) {
        return str.substring(intRange.getStart().intValue(), intRange.c().intValue() + 1);
    }

    public static final boolean X(CharSequence charSequence, CharSequence charSequence2) {
        if ((charSequence instanceof String) && (charSequence2 instanceof String)) {
            return r.B((String) charSequence, (String) charSequence2, true);
        }
        if (charSequence == charSequence2) {
            return true;
        }
        if (charSequence == null || charSequence2 == null || charSequence.length() != charSequence2.length()) {
            return false;
        }
        int length = charSequence.length();
        for (int i10 = 0; i10 < length; i10++) {
            if (!a.f(charSequence.charAt(i10), charSequence2.charAt(i10), true)) {
                return false;
            }
        }
        return true;
    }

    @NotNull
    public static final String X0(@NotNull String str, char c10, @NotNull String str2) {
        int k02 = k0(str, c10, 0, false, 6, (Object) null);
        if (k02 == -1) {
            return str2;
        }
        return str.substring(k02 + 1, str.length());
    }

    public static final boolean Y(CharSequence charSequence, CharSequence charSequence2) {
        if ((charSequence instanceof String) && (charSequence2 instanceof String)) {
            return Intrinsics.a(charSequence, charSequence2);
        }
        if (charSequence == charSequence2) {
            return true;
        }
        if (charSequence == null || charSequence2 == null || charSequence.length() != charSequence2.length()) {
            return false;
        }
        int length = charSequence.length();
        for (int i10 = 0; i10 < length; i10++) {
            if (charSequence.charAt(i10) != charSequence2.charAt(i10)) {
                return false;
            }
        }
        return true;
    }

    @NotNull
    public static String Y0(@NotNull String str, @NotNull String str2, @NotNull String str3) {
        int l02 = l0(str, str2, 0, false, 6, (Object) null);
        if (l02 == -1) {
            return str3;
        }
        return str.substring(l02 + str2.length(), str.length());
    }

    public static final boolean Z(@NotNull CharSequence charSequence, char c10, boolean z10) {
        return charSequence.length() > 0 && a.f(charSequence.charAt(f0(charSequence)), c10, z10);
    }

    public static /* synthetic */ String Z0(String str, char c10, String str2, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str2 = str;
        }
        return X0(str, c10, str2);
    }

    public static final boolean a0(@NotNull CharSequence charSequence, @NotNull CharSequence charSequence2, boolean z10) {
        if (!z10 && (charSequence instanceof String) && (charSequence2 instanceof String)) {
            return r.A((String) charSequence, (String) charSequence2, false, 2, (Object) null);
        }
        return B0(charSequence, charSequence.length() - charSequence2.length(), charSequence2, 0, charSequence2.length(), z10);
    }

    public static /* synthetic */ String a1(String str, String str2, String str3, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str3 = str;
        }
        return Y0(str, str2, str3);
    }

    public static /* synthetic */ boolean b0(CharSequence charSequence, char c10, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        return Z(charSequence, c10, z10);
    }

    @NotNull
    public static String b1(@NotNull String str, char c10, @NotNull String str2) {
        int p02 = p0(str, c10, 0, false, 6, (Object) null);
        if (p02 == -1) {
            return str2;
        }
        return str.substring(p02 + 1, str.length());
    }

    public static /* synthetic */ boolean c0(CharSequence charSequence, CharSequence charSequence2, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        return a0(charSequence, charSequence2, z10);
    }

    @NotNull
    public static final String c1(@NotNull String str, @NotNull String str2, @NotNull String str3) {
        int q02 = q0(str, str2, 0, false, 6, (Object) null);
        if (q02 == -1) {
            return str3;
        }
        return str.substring(q02 + str2.length(), str.length());
    }

    /* access modifiers changed from: private */
    public static final Pair<Integer, String> d0(CharSequence charSequence, Collection<String> collection, int i10, boolean z10, boolean z11) {
        kotlin.ranges.a aVar;
        T t10;
        T t11;
        int i11;
        if (z10 || collection.size() != 1) {
            if (!z11) {
                aVar = new IntRange(m.d(i10, 0), charSequence.length());
            } else {
                aVar = m.o(m.g(i10, f0(charSequence)), 0);
            }
            if (charSequence instanceof String) {
                int d10 = aVar.d();
                int e10 = aVar.e();
                int f10 = aVar.f();
                if ((f10 > 0 && d10 <= e10) || (f10 < 0 && e10 <= d10)) {
                    while (true) {
                        Iterator<T> it = collection.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                t11 = null;
                                break;
                            }
                            t11 = it.next();
                            String str = (String) t11;
                            if (r.F(str, 0, (String) charSequence, d10, str.length(), z10)) {
                                break;
                            }
                        }
                        String str2 = (String) t11;
                        if (str2 == null) {
                            if (d10 == e10) {
                                break;
                            }
                            d10 += f10;
                        } else {
                            return y.a(Integer.valueOf(d10), str2);
                        }
                    }
                }
            } else {
                int d11 = aVar.d();
                int e11 = aVar.e();
                int f11 = aVar.f();
                if ((f11 > 0 && d11 <= e11) || (f11 < 0 && e11 <= d11)) {
                    while (true) {
                        Iterator<T> it2 = collection.iterator();
                        while (true) {
                            if (!it2.hasNext()) {
                                t10 = null;
                                break;
                            }
                            t10 = it2.next();
                            String str3 = (String) t10;
                            if (B0(str3, 0, charSequence, d11, str3.length(), z10)) {
                                break;
                            }
                        }
                        String str4 = (String) t10;
                        if (str4 == null) {
                            if (d11 == e11) {
                                break;
                            }
                            d11 += f11;
                        } else {
                            return y.a(Integer.valueOf(d11), str4);
                        }
                    }
                }
            }
            return null;
        }
        String str5 = (String) z.G0(collection);
        CharSequence charSequence2 = charSequence;
        String str6 = str5;
        int i12 = i10;
        if (!z11) {
            i11 = l0(charSequence2, str6, i12, false, 4, (Object) null);
        } else {
            i11 = q0(charSequence2, str6, i12, false, 4, (Object) null);
        }
        if (i11 < 0) {
            return null;
        }
        return y.a(Integer.valueOf(i11), str5);
    }

    public static /* synthetic */ String d1(String str, char c10, String str2, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str2 = str;
        }
        return b1(str, c10, str2);
    }

    @NotNull
    public static IntRange e0(@NotNull CharSequence charSequence) {
        return new IntRange(0, charSequence.length() - 1);
    }

    public static /* synthetic */ String e1(String str, String str2, String str3, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str3 = str;
        }
        return c1(str, str2, str3);
    }

    public static int f0(@NotNull CharSequence charSequence) {
        return charSequence.length() - 1;
    }

    @NotNull
    public static final String f1(@NotNull String str, char c10, @NotNull String str2) {
        int k02 = k0(str, c10, 0, false, 6, (Object) null);
        if (k02 == -1) {
            return str2;
        }
        return str.substring(0, k02);
    }

    public static final int g0(@NotNull CharSequence charSequence, char c10, int i10, boolean z10) {
        if (!z10 && (charSequence instanceof String)) {
            return ((String) charSequence).indexOf(c10, i10);
        }
        return m0(charSequence, new char[]{c10}, i10, z10);
    }

    @NotNull
    public static final String g1(@NotNull String str, @NotNull String str2, @NotNull String str3) {
        int l02 = l0(str, str2, 0, false, 6, (Object) null);
        if (l02 == -1) {
            return str3;
        }
        return str.substring(0, l02);
    }

    public static final int h0(@NotNull CharSequence charSequence, @NotNull String str, int i10, boolean z10) {
        if (!z10 && (charSequence instanceof String)) {
            return ((String) charSequence).indexOf(str, i10);
        }
        return j0(charSequence, str, i10, charSequence.length(), z10, false, 16, (Object) null);
    }

    public static /* synthetic */ String h1(String str, char c10, String str2, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str2 = str;
        }
        return f1(str, c10, str2);
    }

    private static final int i0(CharSequence charSequence, CharSequence charSequence2, int i10, int i11, boolean z10, boolean z11) {
        kotlin.ranges.a aVar;
        if (!z11) {
            aVar = new IntRange(m.d(i10, 0), m.g(i11, charSequence.length()));
        } else {
            aVar = m.o(m.g(i10, f0(charSequence)), m.d(i11, 0));
        }
        if (!(charSequence instanceof String) || !(charSequence2 instanceof String)) {
            int d10 = aVar.d();
            int e10 = aVar.e();
            int f10 = aVar.f();
            if ((f10 <= 0 || d10 > e10) && (f10 >= 0 || e10 > d10)) {
                return -1;
            }
            while (true) {
                if (B0(charSequence2, 0, charSequence, d10, charSequence2.length(), z10)) {
                    return d10;
                }
                if (d10 == e10) {
                    return -1;
                }
                d10 += f10;
            }
        } else {
            int d11 = aVar.d();
            int e11 = aVar.e();
            int f11 = aVar.f();
            if ((f11 <= 0 || d11 > e11) && (f11 >= 0 || e11 > d11)) {
                return -1;
            }
            while (true) {
                if (r.F((String) charSequence2, 0, (String) charSequence, d11, charSequence2.length(), z10)) {
                    return d11;
                }
                if (d11 == e11) {
                    return -1;
                }
                d11 += f11;
            }
        }
    }

    public static /* synthetic */ String i1(String str, String str2, String str3, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str3 = str;
        }
        return g1(str, str2, str3);
    }

    static /* synthetic */ int j0(CharSequence charSequence, CharSequence charSequence2, int i10, int i11, boolean z10, boolean z11, int i12, Object obj) {
        return i0(charSequence, charSequence2, i10, i11, z10, (i12 & 16) != 0 ? false : z11);
    }

    @NotNull
    public static final String j1(@NotNull String str, char c10, @NotNull String str2) {
        int p02 = p0(str, c10, 0, false, 6, (Object) null);
        if (p02 == -1) {
            return str2;
        }
        return str.substring(0, p02);
    }

    public static /* synthetic */ int k0(CharSequence charSequence, char c10, int i10, boolean z10, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            i10 = 0;
        }
        if ((i11 & 4) != 0) {
            z10 = false;
        }
        return g0(charSequence, c10, i10, z10);
    }

    @NotNull
    public static String k1(@NotNull String str, @NotNull String str2, @NotNull String str3) {
        int q02 = q0(str, str2, 0, false, 6, (Object) null);
        if (q02 == -1) {
            return str3;
        }
        return str.substring(0, q02);
    }

    public static /* synthetic */ int l0(CharSequence charSequence, String str, int i10, boolean z10, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            i10 = 0;
        }
        if ((i11 & 4) != 0) {
            z10 = false;
        }
        return h0(charSequence, str, i10, z10);
    }

    public static /* synthetic */ String l1(String str, char c10, String str2, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str2 = str;
        }
        return j1(str, c10, str2);
    }

    public static final int m0(@NotNull CharSequence charSequence, @NotNull char[] cArr, int i10, boolean z10) {
        boolean z11;
        if (z10 || cArr.length != 1 || !(charSequence instanceof String)) {
            h0 g10 = new IntRange(m.d(i10, 0), f0(charSequence)).iterator();
            while (g10.hasNext()) {
                int nextInt = g10.nextInt();
                char charAt = charSequence.charAt(nextInt);
                int length = cArr.length;
                int i11 = 0;
                while (true) {
                    if (i11 >= length) {
                        z11 = false;
                        continue;
                        break;
                    } else if (a.f(cArr[i11], charAt, z10)) {
                        z11 = true;
                        continue;
                        break;
                    } else {
                        i11++;
                    }
                }
                if (z11) {
                    return nextInt;
                }
            }
            return -1;
        }
        return ((String) charSequence).indexOf(m.f0(cArr), i10);
    }

    public static Boolean m1(@NotNull String str) {
        if (Intrinsics.a(str, mpsrvConstants.PYRC2LTrue)) {
            return Boolean.TRUE;
        }
        if (Intrinsics.a(str, mpsrvConstants.PYRC2LFalse)) {
            return Boolean.FALSE;
        }
        return null;
    }

    public static final int n0(@NotNull CharSequence charSequence, char c10, int i10, boolean z10) {
        if (!z10 && (charSequence instanceof String)) {
            return ((String) charSequence).lastIndexOf(c10, i10);
        }
        return r0(charSequence, new char[]{c10}, i10, z10);
    }

    @NotNull
    public static CharSequence n1(@NotNull CharSequence charSequence) {
        int i10;
        int length = charSequence.length() - 1;
        int i11 = 0;
        boolean z10 = false;
        while (i11 <= length) {
            if (!z10) {
                i10 = i11;
            } else {
                i10 = length;
            }
            boolean b10 = CharsKt__CharJVMKt.b(charSequence.charAt(i10));
            if (!z10) {
                if (!b10) {
                    z10 = true;
                } else {
                    i11++;
                }
            } else if (!b10) {
                break;
            } else {
                length--;
            }
        }
        return charSequence.subSequence(i11, length + 1);
    }

    public static final int o0(@NotNull CharSequence charSequence, @NotNull String str, int i10, boolean z10) {
        if (z10 || !(charSequence instanceof String)) {
            return i0(charSequence, str, i10, 0, z10, true);
        }
        return ((String) charSequence).lastIndexOf(str, i10);
    }

    @NotNull
    public static String o1(@NotNull String str, @NotNull char... cArr) {
        int i10;
        int length = str.length() - 1;
        int i11 = 0;
        boolean z10 = false;
        while (i11 <= length) {
            if (!z10) {
                i10 = i11;
            } else {
                i10 = length;
            }
            boolean w10 = m.w(cArr, str.charAt(i10));
            if (!z10) {
                if (!w10) {
                    z10 = true;
                } else {
                    i11++;
                }
            } else if (!w10) {
                break;
            } else {
                length--;
            }
        }
        return str.subSequence(i11, length + 1).toString();
    }

    public static /* synthetic */ int p0(CharSequence charSequence, char c10, int i10, boolean z10, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            i10 = f0(charSequence);
        }
        if ((i11 & 4) != 0) {
            z10 = false;
        }
        return n0(charSequence, c10, i10, z10);
    }

    @NotNull
    public static CharSequence p1(@NotNull CharSequence charSequence) {
        int length = charSequence.length();
        for (int i10 = 0; i10 < length; i10++) {
            if (!CharsKt__CharJVMKt.b(charSequence.charAt(i10))) {
                return charSequence.subSequence(i10, charSequence.length());
            }
        }
        return "";
    }

    public static /* synthetic */ int q0(CharSequence charSequence, String str, int i10, boolean z10, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            i10 = f0(charSequence);
        }
        if ((i11 & 4) != 0) {
            z10 = false;
        }
        return o0(charSequence, str, i10, z10);
    }

    @NotNull
    public static String q1(@NotNull String str, @NotNull char... cArr) {
        Object obj;
        int length = str.length();
        int i10 = 0;
        while (true) {
            if (i10 >= length) {
                obj = "";
                break;
            } else if (!m.w(cArr, str.charAt(i10))) {
                obj = str.subSequence(i10, str.length());
                break;
            } else {
                i10++;
            }
        }
        return obj.toString();
    }

    public static final int r0(@NotNull CharSequence charSequence, @NotNull char[] cArr, int i10, boolean z10) {
        if (z10 || cArr.length != 1 || !(charSequence instanceof String)) {
            for (int g10 = m.g(i10, f0(charSequence)); -1 < g10; g10--) {
                char charAt = charSequence.charAt(g10);
                int length = cArr.length;
                boolean z11 = false;
                int i11 = 0;
                while (true) {
                    if (i11 >= length) {
                        break;
                    } else if (a.f(cArr[i11], charAt, z10)) {
                        z11 = true;
                        break;
                    } else {
                        i11++;
                    }
                }
                if (z11) {
                    return g10;
                }
            }
            return -1;
        }
        return ((String) charSequence).lastIndexOf(m.f0(cArr), i10);
    }

    @NotNull
    public static final Sequence<String> s0(@NotNull CharSequence charSequence) {
        return Q0(charSequence, new String[]{"\r\n", "\n", "\r"}, false, 0, 6, (Object) null);
    }

    @NotNull
    public static List<String> t0(@NotNull CharSequence charSequence) {
        return q.I(s0(charSequence));
    }

    @NotNull
    public static final CharSequence u0(@NotNull CharSequence charSequence, int i10, char c10) {
        if (i10 < 0) {
            throw new IllegalArgumentException("Desired length " + i10 + " is less than zero.");
        } else if (i10 <= charSequence.length()) {
            return charSequence.subSequence(0, charSequence.length());
        } else {
            StringBuilder sb2 = new StringBuilder(i10);
            h0 g10 = new IntRange(1, i10 - charSequence.length()).iterator();
            while (g10.hasNext()) {
                g10.nextInt();
                sb2.append(c10);
            }
            sb2.append(charSequence);
            return sb2;
        }
    }

    @NotNull
    public static String v0(@NotNull String str, int i10, char c10) {
        return u0(str, i10, c10).toString();
    }

    public static /* synthetic */ String w0(String str, int i10, char c10, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            c10 = ' ';
        }
        return v0(str, i10, c10);
    }

    private static final Sequence<IntRange> x0(CharSequence charSequence, char[] cArr, int i10, boolean z10, int i11) {
        J0(i11);
        return new c(charSequence, i10, i11, new a(cArr, z10));
    }

    private static final Sequence<IntRange> y0(CharSequence charSequence, String[] strArr, int i10, boolean z10, int i11) {
        J0(i11);
        return new c(charSequence, i10, i11, new b(l.d(strArr), z10));
    }

    static /* synthetic */ Sequence z0(CharSequence charSequence, char[] cArr, int i10, boolean z10, int i11, int i12, Object obj) {
        if ((i12 & 2) != 0) {
            i10 = 0;
        }
        if ((i12 & 4) != 0) {
            z10 = false;
        }
        if ((i12 & 8) != 0) {
            i11 = 0;
        }
        return x0(charSequence, cArr, i10, z10, i11);
    }
}
