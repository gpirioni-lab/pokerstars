package androidx.datastore.preferences.protobuf;

import androidx.datastore.preferences.protobuf.a0;
import androidx.datastore.preferences.protobuf.u;
import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import java.util.RandomAccess;

final class i1 {

    /* renamed from: a  reason: collision with root package name */
    private static final Class<?> f5074a = B();

    /* renamed from: b  reason: collision with root package name */
    private static final n1<?, ?> f5075b = C(false);

    /* renamed from: c  reason: collision with root package name */
    private static final n1<?, ?> f5076c = C(true);

    /* renamed from: d  reason: collision with root package name */
    private static final n1<?, ?> f5077d = new p1();

    static <UT, UB> UB A(int i10, List<Integer> list, a0.e eVar, UB ub2, n1<UT, UB> n1Var) {
        if (eVar == null) {
            return ub2;
        }
        if (list instanceof RandomAccess) {
            int size = list.size();
            int i11 = 0;
            for (int i12 = 0; i12 < size; i12++) {
                int intValue = list.get(i12).intValue();
                if (eVar.isInRange(intValue)) {
                    if (i12 != i11) {
                        list.set(i11, Integer.valueOf(intValue));
                    }
                    i11++;
                } else {
                    ub2 = L(i10, intValue, ub2, n1Var);
                }
            }
            if (i11 != size) {
                list.subList(i11, size).clear();
            }
        } else {
            Iterator<Integer> it = list.iterator();
            while (it.hasNext()) {
                int intValue2 = it.next().intValue();
                if (!eVar.isInRange(intValue2)) {
                    ub2 = L(i10, intValue2, ub2, n1Var);
                    it.remove();
                }
            }
        }
        return ub2;
    }

    private static Class<?> B() {
        try {
            return Class.forName("androidx.datastore.preferences.protobuf.GeneratedMessageV3");
        } catch (Throwable unused) {
            return null;
        }
    }

    private static n1<?, ?> C(boolean z10) {
        try {
            Class<?> D = D();
            if (D == null) {
                return null;
            }
            return (n1) D.getConstructor(new Class[]{Boolean.TYPE}).newInstance(new Object[]{Boolean.valueOf(z10)});
        } catch (Throwable unused) {
            return null;
        }
    }

    private static Class<?> D() {
        try {
            return Class.forName("androidx.datastore.preferences.protobuf.UnknownFieldSetSchema");
        } catch (Throwable unused) {
            return null;
        }
    }

    static <T, FT extends u.b<FT>> void E(q<FT> qVar, T t10, T t11) {
        u<FT> c10 = qVar.c(t11);
        if (!c10.n()) {
            qVar.d(t10).u(c10);
        }
    }

    static <T> void F(m0 m0Var, T t10, T t11, long j10) {
        r1.O(t10, j10, m0Var.mergeFrom(r1.A(t10, j10), r1.A(t11, j10)));
    }

    static <T, UT, UB> void G(n1<UT, UB> n1Var, T t10, T t11) {
        n1Var.p(t10, n1Var.k(n1Var.g(t10), n1Var.g(t11)));
    }

    public static n1<?, ?> H() {
        return f5075b;
    }

    public static n1<?, ?> I() {
        return f5076c;
    }

    public static void J(Class<?> cls) {
        Class<?> cls2;
        if (!y.class.isAssignableFrom(cls) && (cls2 = f5074a) != null && !cls2.isAssignableFrom(cls)) {
            throw new IllegalArgumentException("Message classes must extend GeneratedMessage or GeneratedMessageLite");
        }
    }

    static boolean K(Object obj, Object obj2) {
        return obj == obj2 || (obj != null && obj.equals(obj2));
    }

    static <UT, UB> UB L(int i10, int i11, UB ub2, n1<UT, UB> n1Var) {
        if (ub2 == null) {
            ub2 = n1Var.n();
        }
        n1Var.e(ub2, i10, (long) i11);
        return ub2;
    }

    public static n1<?, ?> M() {
        return f5077d;
    }

    public static void N(int i10, List<Boolean> list, u1 u1Var, boolean z10) throws IOException {
        if (list != null && !list.isEmpty()) {
            u1Var.writeBoolList(i10, list, z10);
        }
    }

    public static void O(int i10, List<h> list, u1 u1Var) throws IOException {
        if (list != null && !list.isEmpty()) {
            u1Var.writeBytesList(i10, list);
        }
    }

    public static void P(int i10, List<Double> list, u1 u1Var, boolean z10) throws IOException {
        if (list != null && !list.isEmpty()) {
            u1Var.writeDoubleList(i10, list, z10);
        }
    }

    public static void Q(int i10, List<Integer> list, u1 u1Var, boolean z10) throws IOException {
        if (list != null && !list.isEmpty()) {
            u1Var.writeEnumList(i10, list, z10);
        }
    }

    public static void R(int i10, List<Integer> list, u1 u1Var, boolean z10) throws IOException {
        if (list != null && !list.isEmpty()) {
            u1Var.writeFixed32List(i10, list, z10);
        }
    }

    public static void S(int i10, List<Long> list, u1 u1Var, boolean z10) throws IOException {
        if (list != null && !list.isEmpty()) {
            u1Var.writeFixed64List(i10, list, z10);
        }
    }

    public static void T(int i10, List<Float> list, u1 u1Var, boolean z10) throws IOException {
        if (list != null && !list.isEmpty()) {
            u1Var.writeFloatList(i10, list, z10);
        }
    }

    public static void U(int i10, List<?> list, u1 u1Var, g1 g1Var) throws IOException {
        if (list != null && !list.isEmpty()) {
            u1Var.a(i10, list, g1Var);
        }
    }

    public static void V(int i10, List<Integer> list, u1 u1Var, boolean z10) throws IOException {
        if (list != null && !list.isEmpty()) {
            u1Var.writeInt32List(i10, list, z10);
        }
    }

    public static void W(int i10, List<Long> list, u1 u1Var, boolean z10) throws IOException {
        if (list != null && !list.isEmpty()) {
            u1Var.writeInt64List(i10, list, z10);
        }
    }

    public static void X(int i10, List<?> list, u1 u1Var, g1 g1Var) throws IOException {
        if (list != null && !list.isEmpty()) {
            u1Var.f(i10, list, g1Var);
        }
    }

    public static void Y(int i10, List<Integer> list, u1 u1Var, boolean z10) throws IOException {
        if (list != null && !list.isEmpty()) {
            u1Var.writeSFixed32List(i10, list, z10);
        }
    }

    public static void Z(int i10, List<Long> list, u1 u1Var, boolean z10) throws IOException {
        if (list != null && !list.isEmpty()) {
            u1Var.writeSFixed64List(i10, list, z10);
        }
    }

    static int a(int i10, List<?> list, boolean z10) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (z10) {
            return k.V(i10) + k.C(size);
        }
        return size * k.d(i10, true);
    }

    public static void a0(int i10, List<Integer> list, u1 u1Var, boolean z10) throws IOException {
        if (list != null && !list.isEmpty()) {
            u1Var.writeSInt32List(i10, list, z10);
        }
    }

    static int b(List<?> list) {
        return list.size();
    }

    public static void b0(int i10, List<Long> list, u1 u1Var, boolean z10) throws IOException {
        if (list != null && !list.isEmpty()) {
            u1Var.writeSInt64List(i10, list, z10);
        }
    }

    static int c(int i10, List<h> list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int V = size * k.V(i10);
        for (int i11 = 0; i11 < list.size(); i11++) {
            V += k.h(list.get(i11));
        }
        return V;
    }

    public static void c0(int i10, List<String> list, u1 u1Var) throws IOException {
        if (list != null && !list.isEmpty()) {
            u1Var.writeStringList(i10, list);
        }
    }

    static int d(int i10, List<Integer> list, boolean z10) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int e10 = e(list);
        if (z10) {
            return k.V(i10) + k.C(e10);
        }
        return e10 + (size * k.V(i10));
    }

    public static void d0(int i10, List<Integer> list, u1 u1Var, boolean z10) throws IOException {
        if (list != null && !list.isEmpty()) {
            u1Var.writeUInt32List(i10, list, z10);
        }
    }

    static int e(List<Integer> list) {
        int i10;
        int size = list.size();
        int i11 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof z) {
            z zVar = (z) list;
            i10 = 0;
            while (i11 < size) {
                i10 += k.l(zVar.getInt(i11));
                i11++;
            }
        } else {
            int i12 = 0;
            while (i11 < size) {
                i12 = i10 + k.l(list.get(i11).intValue());
                i11++;
            }
        }
        return i10;
    }

    public static void e0(int i10, List<Long> list, u1 u1Var, boolean z10) throws IOException {
        if (list != null && !list.isEmpty()) {
            u1Var.writeUInt64List(i10, list, z10);
        }
    }

    static int f(int i10, List<?> list, boolean z10) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (z10) {
            return k.V(i10) + k.C(size * 4);
        }
        return size * k.m(i10, 0);
    }

    static int g(List<?> list) {
        return list.size() * 4;
    }

    static int h(int i10, List<?> list, boolean z10) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (z10) {
            return k.V(i10) + k.C(size * 8);
        }
        return size * k.o(i10, 0);
    }

    static int i(List<?> list) {
        return list.size() * 8;
    }

    static int j(int i10, List<r0> list, g1 g1Var) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int i11 = 0;
        for (int i12 = 0; i12 < size; i12++) {
            i11 += k.s(i10, list.get(i12), g1Var);
        }
        return i11;
    }

    static int k(int i10, List<Integer> list, boolean z10) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int l10 = l(list);
        if (z10) {
            return k.V(i10) + k.C(l10);
        }
        return l10 + (size * k.V(i10));
    }

    static int l(List<Integer> list) {
        int i10;
        int size = list.size();
        int i11 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof z) {
            z zVar = (z) list;
            i10 = 0;
            while (i11 < size) {
                i10 += k.w(zVar.getInt(i11));
                i11++;
            }
        } else {
            int i12 = 0;
            while (i11 < size) {
                i12 = i10 + k.w(list.get(i11).intValue());
                i11++;
            }
        }
        return i10;
    }

    static int m(int i10, List<Long> list, boolean z10) {
        if (list.size() == 0) {
            return 0;
        }
        int n10 = n(list);
        if (z10) {
            return k.V(i10) + k.C(n10);
        }
        return n10 + (list.size() * k.V(i10));
    }

    static int n(List<Long> list) {
        int i10;
        int size = list.size();
        int i11 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof i0) {
            i0 i0Var = (i0) list;
            i10 = 0;
            while (i11 < size) {
                i10 += k.y(i0Var.getLong(i11));
                i11++;
            }
        } else {
            int i12 = 0;
            while (i11 < size) {
                i12 = i10 + k.y(list.get(i11).longValue());
                i11++;
            }
        }
        return i10;
    }

    static int o(int i10, Object obj, g1 g1Var) {
        if (obj instanceof e0) {
            return k.A(i10, (e0) obj);
        }
        return k.F(i10, (r0) obj, g1Var);
    }

    static int p(int i10, List<?> list, g1 g1Var) {
        int i11;
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int V = k.V(i10) * size;
        for (int i12 = 0; i12 < size; i12++) {
            Object obj = list.get(i12);
            if (obj instanceof e0) {
                i11 = k.B((e0) obj);
            } else {
                i11 = k.H((r0) obj, g1Var);
            }
            V += i11;
        }
        return V;
    }

    static int q(int i10, List<Integer> list, boolean z10) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int r10 = r(list);
        if (z10) {
            return k.V(i10) + k.C(r10);
        }
        return r10 + (size * k.V(i10));
    }

    static int r(List<Integer> list) {
        int i10;
        int size = list.size();
        int i11 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof z) {
            z zVar = (z) list;
            i10 = 0;
            while (i11 < size) {
                i10 += k.Q(zVar.getInt(i11));
                i11++;
            }
        } else {
            int i12 = 0;
            while (i11 < size) {
                i12 = i10 + k.Q(list.get(i11).intValue());
                i11++;
            }
        }
        return i10;
    }

    static int s(int i10, List<Long> list, boolean z10) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int t10 = t(list);
        if (z10) {
            return k.V(i10) + k.C(t10);
        }
        return t10 + (size * k.V(i10));
    }

    static int t(List<Long> list) {
        int i10;
        int size = list.size();
        int i11 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof i0) {
            i0 i0Var = (i0) list;
            i10 = 0;
            while (i11 < size) {
                i10 += k.S(i0Var.getLong(i11));
                i11++;
            }
        } else {
            int i12 = 0;
            while (i11 < size) {
                i12 = i10 + k.S(list.get(i11).longValue());
                i11++;
            }
        }
        return i10;
    }

    static int u(int i10, List<?> list) {
        int i11;
        int i12;
        int size = list.size();
        int i13 = 0;
        if (size == 0) {
            return 0;
        }
        int V = k.V(i10) * size;
        if (list instanceof g0) {
            g0 g0Var = (g0) list;
            while (i13 < size) {
                Object raw = g0Var.getRaw(i13);
                if (raw instanceof h) {
                    i12 = k.h((h) raw);
                } else {
                    i12 = k.U((String) raw);
                }
                V += i12;
                i13++;
            }
        } else {
            while (i13 < size) {
                Object obj = list.get(i13);
                if (obj instanceof h) {
                    i11 = k.h((h) obj);
                } else {
                    i11 = k.U((String) obj);
                }
                V += i11;
                i13++;
            }
        }
        return V;
    }

    static int v(int i10, List<Integer> list, boolean z10) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int w10 = w(list);
        if (z10) {
            return k.V(i10) + k.C(w10);
        }
        return w10 + (size * k.V(i10));
    }

    static int w(List<Integer> list) {
        int i10;
        int size = list.size();
        int i11 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof z) {
            z zVar = (z) list;
            i10 = 0;
            while (i11 < size) {
                i10 += k.X(zVar.getInt(i11));
                i11++;
            }
        } else {
            int i12 = 0;
            while (i11 < size) {
                i12 = i10 + k.X(list.get(i11).intValue());
                i11++;
            }
        }
        return i10;
    }

    static int x(int i10, List<Long> list, boolean z10) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int y10 = y(list);
        if (z10) {
            return k.V(i10) + k.C(y10);
        }
        return y10 + (size * k.V(i10));
    }

    static int y(List<Long> list) {
        int i10;
        int size = list.size();
        int i11 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof i0) {
            i0 i0Var = (i0) list;
            i10 = 0;
            while (i11 < size) {
                i10 += k.Z(i0Var.getLong(i11));
                i11++;
            }
        } else {
            int i12 = 0;
            while (i11 < size) {
                i12 = i10 + k.Z(list.get(i11).longValue());
                i11++;
            }
        }
        return i10;
    }

    static <UT, UB> UB z(int i10, List<Integer> list, a0.d<?> dVar, UB ub2, n1<UT, UB> n1Var) {
        if (dVar == null) {
            return ub2;
        }
        if (list instanceof RandomAccess) {
            int size = list.size();
            int i11 = 0;
            for (int i12 = 0; i12 < size; i12++) {
                int intValue = list.get(i12).intValue();
                if (dVar.findValueByNumber(intValue) != null) {
                    if (i12 != i11) {
                        list.set(i11, Integer.valueOf(intValue));
                    }
                    i11++;
                } else {
                    ub2 = L(i10, intValue, ub2, n1Var);
                }
            }
            if (i11 != size) {
                list.subList(i11, size).clear();
            }
        } else {
            Iterator<Integer> it = list.iterator();
            while (it.hasNext()) {
                int intValue2 = it.next().intValue();
                if (dVar.findValueByNumber(intValue2) == null) {
                    ub2 = L(i10, intValue2, ub2, n1Var);
                    it.remove();
                }
            }
        }
        return ub2;
    }
}
