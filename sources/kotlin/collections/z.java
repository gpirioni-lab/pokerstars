package kotlin.collections;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.ListIterator;
import java.util.NoSuchElementException;
import java.util.RandomAccess;
import java.util.Set;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.t;
import kotlin.sequences.Sequence;
import org.jetbrains.annotations.NotNull;
import sk.y;

class z extends y {

    public static final class a implements Sequence<T> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Iterable f39100a;

        public a(Iterable iterable) {
            this.f39100a = iterable;
        }

        @NotNull
        public Iterator<T> iterator() {
            return this.f39100a.iterator();
        }
    }

    static final class b extends t implements Function1<Integer, T> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ int f39101l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        b(int i10) {
            super(1);
            this.f39101l = i10;
        }

        public final T b(int i10) {
            throw new IndexOutOfBoundsException("Collection doesn't contain element at index " + this.f39101l + '.');
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            return b(((Number) obj).intValue());
        }
    }

    static final class c extends t implements Function0<Iterator<? extends T>> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ Iterable<T> f39102l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        c(Iterable<? extends T> iterable) {
            super(0);
            this.f39102l = iterable;
        }

        @NotNull
        /* renamed from: b */
        public final Iterator<T> invoke() {
            return this.f39102l.iterator();
        }
    }

    @NotNull
    public static <T> List<T> A0(@NotNull Iterable<? extends T> iterable, @NotNull Iterable<? extends T> iterable2) {
        if (iterable instanceof Collection) {
            return C0((Collection) iterable, iterable2);
        }
        ArrayList arrayList = new ArrayList();
        boolean unused = w.z(arrayList, iterable);
        boolean unused2 = w.z(arrayList, iterable2);
        return arrayList;
    }

    @NotNull
    public static <T> List<T> B0(@NotNull Iterable<? extends T> iterable, T t10) {
        if (iterable instanceof Collection) {
            return D0((Collection) iterable, t10);
        }
        ArrayList arrayList = new ArrayList();
        boolean unused = w.z(arrayList, iterable);
        arrayList.add(t10);
        return arrayList;
    }

    @NotNull
    public static <T> List<T> C0(@NotNull Collection<? extends T> collection, @NotNull Iterable<? extends T> iterable) {
        if (iterable instanceof Collection) {
            Collection collection2 = (Collection) iterable;
            ArrayList arrayList = new ArrayList(collection.size() + collection2.size());
            arrayList.addAll(collection);
            arrayList.addAll(collection2);
            return arrayList;
        }
        ArrayList arrayList2 = new ArrayList(collection);
        boolean unused = w.z(arrayList2, iterable);
        return arrayList2;
    }

    @NotNull
    public static <T> List<T> D0(@NotNull Collection<? extends T> collection, T t10) {
        ArrayList arrayList = new ArrayList(collection.size() + 1);
        arrayList.addAll(collection);
        arrayList.add(t10);
        return arrayList;
    }

    public static <T> T E0(@NotNull Collection<? extends T> collection, @NotNull kotlin.random.c cVar) {
        if (!collection.isEmpty()) {
            return b0(collection, cVar.d(collection.size()));
        }
        throw new NoSuchElementException("Collection is empty.");
    }

    @NotNull
    public static <T> List<T> F0(@NotNull Iterable<? extends T> iterable) {
        if ((iterable instanceof Collection) && ((Collection) iterable).size() <= 1) {
            return T0(iterable);
        }
        List<T> U0 = U0(iterable);
        y.R(U0);
        return U0;
    }

    public static <T> T G0(@NotNull Iterable<? extends T> iterable) {
        if (iterable instanceof List) {
            return H0((List) iterable);
        }
        Iterator<? extends T> it = iterable.iterator();
        if (it.hasNext()) {
            T next = it.next();
            if (!it.hasNext()) {
                return next;
            }
            throw new IllegalArgumentException("Collection has more than one element.");
        }
        throw new NoSuchElementException("Collection is empty.");
    }

    public static <T> T H0(@NotNull List<? extends T> list) {
        int size = list.size();
        if (size == 0) {
            throw new NoSuchElementException("List is empty.");
        } else if (size == 1) {
            return list.get(0);
        } else {
            throw new IllegalArgumentException("List has more than one element.");
        }
    }

    public static <T> T I0(@NotNull Iterable<? extends T> iterable) {
        if (iterable instanceof List) {
            List list = (List) iterable;
            if (list.size() == 1) {
                return list.get(0);
            }
            return null;
        }
        Iterator<? extends T> it = iterable.iterator();
        if (!it.hasNext()) {
            return null;
        }
        T next = it.next();
        if (it.hasNext()) {
            return null;
        }
        return next;
    }

    public static <T> T J0(@NotNull List<? extends T> list) {
        if (list.size() == 1) {
            return list.get(0);
        }
        return null;
    }

    @NotNull
    public static <T extends Comparable<? super T>> List<T> K0(@NotNull Iterable<? extends T> iterable) {
        if (iterable instanceof Collection) {
            Collection collection = (Collection) iterable;
            if (collection.size() <= 1) {
                return T0(iterable);
            }
            Object[] array = collection.toArray(new Comparable[0]);
            l.r((Comparable[]) array);
            return l.d(array);
        }
        List<T> U0 = U0(iterable);
        v.x(U0);
        return U0;
    }

    @NotNull
    public static <T> List<T> L0(@NotNull Iterable<? extends T> iterable, @NotNull Comparator<? super T> comparator) {
        if (iterable instanceof Collection) {
            Collection collection = (Collection) iterable;
            if (collection.size() <= 1) {
                return T0(iterable);
            }
            Object[] array = collection.toArray(new Object[0]);
            l.s(array, comparator);
            return l.d(array);
        }
        List<T> U0 = U0(iterable);
        v.y(U0, comparator);
        return U0;
    }

    @NotNull
    public static <T> List<T> M0(@NotNull Iterable<? extends T> iterable, int i10) {
        boolean z10;
        int i11 = 0;
        if (i10 >= 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (!z10) {
            throw new IllegalArgumentException(("Requested element count " + i10 + " is less than zero.").toString());
        } else if (i10 == 0) {
            return r.j();
        } else {
            if (iterable instanceof Collection) {
                if (i10 >= ((Collection) iterable).size()) {
                    return T0(iterable);
                }
                if (i10 == 1) {
                    return q.e(g0(iterable));
                }
            }
            ArrayList arrayList = new ArrayList(i10);
            for (Object add : iterable) {
                arrayList.add(add);
                i11++;
                if (i11 == i10) {
                    break;
                }
            }
            return r.q(arrayList);
        }
    }

    @NotNull
    public static <T> List<T> N0(@NotNull List<? extends T> list, int i10) {
        boolean z10;
        if (i10 >= 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (!z10) {
            throw new IllegalArgumentException(("Requested element count " + i10 + " is less than zero.").toString());
        } else if (i10 == 0) {
            return r.j();
        } else {
            int size = list.size();
            if (i10 >= size) {
                return T0(list);
            }
            if (i10 == 1) {
                return q.e(t0(list));
            }
            ArrayList arrayList = new ArrayList(i10);
            if (list instanceof RandomAccess) {
                for (int i11 = size - i10; i11 < size; i11++) {
                    arrayList.add(list.get(i11));
                }
            } else {
                ListIterator<? extends T> listIterator = list.listIterator(size - i10);
                while (listIterator.hasNext()) {
                    arrayList.add(listIterator.next());
                }
            }
            return arrayList;
        }
    }

    @NotNull
    public static boolean[] O0(@NotNull Collection<Boolean> collection) {
        boolean[] zArr = new boolean[collection.size()];
        int i10 = 0;
        for (Boolean booleanValue : collection) {
            zArr[i10] = booleanValue.booleanValue();
            i10++;
        }
        return zArr;
    }

    @NotNull
    public static byte[] P0(@NotNull Collection<Byte> collection) {
        byte[] bArr = new byte[collection.size()];
        int i10 = 0;
        for (Byte byteValue : collection) {
            bArr[i10] = byteValue.byteValue();
            i10++;
        }
        return bArr;
    }

    @NotNull
    public static <T, C extends Collection<? super T>> C Q0(@NotNull Iterable<? extends T> iterable, @NotNull C c10) {
        for (Object add : iterable) {
            c10.add(add);
        }
        return c10;
    }

    @NotNull
    public static <T> HashSet<T> R0(@NotNull Iterable<? extends T> iterable) {
        return (HashSet) Q0(iterable, new HashSet(m0.e(s.u(iterable, 12))));
    }

    @NotNull
    public static int[] S0(@NotNull Collection<Integer> collection) {
        int[] iArr = new int[collection.size()];
        int i10 = 0;
        for (Integer intValue : collection) {
            iArr[i10] = intValue.intValue();
            i10++;
        }
        return iArr;
    }

    public static <T> boolean T(@NotNull Iterable<? extends T> iterable, @NotNull Function1<? super T, Boolean> function1) {
        if ((iterable instanceof Collection) && ((Collection) iterable).isEmpty()) {
            return true;
        }
        for (Object invoke : iterable) {
            if (!function1.invoke(invoke).booleanValue()) {
                return false;
            }
        }
        return true;
    }

    @NotNull
    public static <T> List<T> T0(@NotNull Iterable<? extends T> iterable) {
        Object obj;
        if (!(iterable instanceof Collection)) {
            return r.q(U0(iterable));
        }
        Collection collection = (Collection) iterable;
        int size = collection.size();
        if (size == 0) {
            return r.j();
        }
        if (size != 1) {
            return V0(collection);
        }
        if (iterable instanceof List) {
            obj = ((List) iterable).get(0);
        } else {
            obj = iterable.iterator().next();
        }
        return q.e(obj);
    }

    public static <T> boolean U(@NotNull Iterable<? extends T> iterable) {
        if (iterable instanceof Collection) {
            return !((Collection) iterable).isEmpty();
        }
        return iterable.iterator().hasNext();
    }

    @NotNull
    public static final <T> List<T> U0(@NotNull Iterable<? extends T> iterable) {
        if (iterable instanceof Collection) {
            return V0((Collection) iterable);
        }
        return (List) Q0(iterable, new ArrayList());
    }

    @NotNull
    public static <T> Sequence<T> V(@NotNull Iterable<? extends T> iterable) {
        return new a(iterable);
    }

    @NotNull
    public static <T> List<T> V0(@NotNull Collection<? extends T> collection) {
        return new ArrayList(collection);
    }

    public static double W(@NotNull Iterable<Long> iterable) {
        double d10 = 0.0d;
        int i10 = 0;
        for (Long longValue : iterable) {
            d10 += (double) longValue.longValue();
            i10++;
            if (i10 < 0) {
                r.s();
            }
        }
        if (i10 == 0) {
            return Double.NaN;
        }
        return d10 / ((double) i10);
    }

    @NotNull
    public static <T> Set<T> W0(@NotNull Iterable<? extends T> iterable) {
        if (iterable instanceof Collection) {
            return new LinkedHashSet((Collection) iterable);
        }
        return (Set) Q0(iterable, new LinkedHashSet());
    }

    public static <T> boolean X(@NotNull Iterable<? extends T> iterable, T t10) {
        if (iterable instanceof Collection) {
            return ((Collection) iterable).contains(t10);
        }
        if (l0(iterable, t10) >= 0) {
            return true;
        }
        return false;
    }

    @NotNull
    public static <T> Set<T> X0(@NotNull Iterable<? extends T> iterable) {
        Object obj;
        if (!(iterable instanceof Collection)) {
            return t0.h((Set) Q0(iterable, new LinkedHashSet()));
        }
        Collection collection = (Collection) iterable;
        int size = collection.size();
        if (size == 0) {
            return t0.e();
        }
        if (size != 1) {
            return (Set) Q0(iterable, new LinkedHashSet(m0.e(collection.size())));
        }
        if (iterable instanceof List) {
            obj = ((List) iterable).get(0);
        } else {
            obj = iterable.iterator().next();
        }
        return s0.d(obj);
    }

    @NotNull
    public static <T> List<T> Y(@NotNull Iterable<? extends T> iterable) {
        return T0(W0(iterable));
    }

    @NotNull
    public static <T> Set<T> Y0(@NotNull Iterable<? extends T> iterable, @NotNull Iterable<? extends T> iterable2) {
        Set<T> W0 = W0(iterable);
        boolean unused = w.z(W0, iterable2);
        return W0;
    }

    @NotNull
    public static <T> List<T> Z(@NotNull Iterable<? extends T> iterable, int i10) {
        boolean z10;
        ArrayList arrayList;
        int i11 = 0;
        if (i10 >= 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (!z10) {
            throw new IllegalArgumentException(("Requested element count " + i10 + " is less than zero.").toString());
        } else if (i10 == 0) {
            return T0(iterable);
        } else {
            if (iterable instanceof Collection) {
                Collection collection = (Collection) iterable;
                int size = collection.size() - i10;
                if (size <= 0) {
                    return r.j();
                }
                if (size == 1) {
                    return q.e(s0(iterable));
                }
                arrayList = new ArrayList(size);
                if (iterable instanceof List) {
                    if (iterable instanceof RandomAccess) {
                        int size2 = collection.size();
                        while (i10 < size2) {
                            arrayList.add(((List) iterable).get(i10));
                            i10++;
                        }
                    } else {
                        ListIterator listIterator = ((List) iterable).listIterator(i10);
                        while (listIterator.hasNext()) {
                            arrayList.add(listIterator.next());
                        }
                    }
                    return arrayList;
                }
            } else {
                arrayList = new ArrayList();
            }
            for (Object next : iterable) {
                if (i11 >= i10) {
                    arrayList.add(next);
                } else {
                    i11++;
                }
            }
            return r.q(arrayList);
        }
    }

    @NotNull
    public static <T> Iterable<IndexedValue<T>> Z0(@NotNull Iterable<? extends T> iterable) {
        return new f0(new c(iterable));
    }

    @NotNull
    public static <T> List<T> a0(@NotNull List<? extends T> list, int i10) {
        boolean z10;
        if (i10 >= 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            return M0(list, m.d(list.size() - i10, 0));
        }
        throw new IllegalArgumentException(("Requested element count " + i10 + " is less than zero.").toString());
    }

    @NotNull
    public static <T, R> List<Pair<T, R>> a1(@NotNull Iterable<? extends T> iterable, @NotNull Iterable<? extends R> iterable2) {
        Iterator<? extends T> it = iterable.iterator();
        Iterator<? extends R> it2 = iterable2.iterator();
        ArrayList arrayList = new ArrayList(Math.min(s.u(iterable, 10), s.u(iterable2, 10)));
        while (it.hasNext() && it2.hasNext()) {
            arrayList.add(y.a(it.next(), it2.next()));
        }
        return arrayList;
    }

    public static final <T> T b0(@NotNull Iterable<? extends T> iterable, int i10) {
        if (iterable instanceof List) {
            return ((List) iterable).get(i10);
        }
        return c0(iterable, i10, new b(i10));
    }

    public static final <T> T c0(@NotNull Iterable<? extends T> iterable, int i10, @NotNull Function1<? super Integer, ? extends T> function1) {
        if (iterable instanceof List) {
            List list = (List) iterable;
            if (i10 < 0 || i10 > r.l(list)) {
                return function1.invoke(Integer.valueOf(i10));
            }
            return list.get(i10);
        } else if (i10 < 0) {
            return function1.invoke(Integer.valueOf(i10));
        } else {
            int i11 = 0;
            for (T next : iterable) {
                int i12 = i11 + 1;
                if (i10 == i11) {
                    return next;
                }
                i11 = i12;
            }
            return function1.invoke(Integer.valueOf(i10));
        }
    }

    @NotNull
    public static <T> List<T> d0(@NotNull Iterable<? extends T> iterable, @NotNull Function1<? super T, Boolean> function1) {
        ArrayList arrayList = new ArrayList();
        for (Object next : iterable) {
            if (function1.invoke(next).booleanValue()) {
                arrayList.add(next);
            }
        }
        return arrayList;
    }

    @NotNull
    public static <T> List<T> e0(@NotNull Iterable<? extends T> iterable) {
        return (List) f0(iterable, new ArrayList());
    }

    @NotNull
    public static final <C extends Collection<? super T>, T> C f0(@NotNull Iterable<? extends T> iterable, @NotNull C c10) {
        for (Object next : iterable) {
            if (next != null) {
                c10.add(next);
            }
        }
        return c10;
    }

    public static <T> T g0(@NotNull Iterable<? extends T> iterable) {
        if (iterable instanceof List) {
            return h0((List) iterable);
        }
        Iterator<? extends T> it = iterable.iterator();
        if (it.hasNext()) {
            return it.next();
        }
        throw new NoSuchElementException("Collection is empty.");
    }

    public static <T> T h0(@NotNull List<? extends T> list) {
        if (!list.isEmpty()) {
            return list.get(0);
        }
        throw new NoSuchElementException("List is empty.");
    }

    public static <T> T i0(@NotNull Iterable<? extends T> iterable) {
        if (iterable instanceof List) {
            List list = (List) iterable;
            if (list.isEmpty()) {
                return null;
            }
            return list.get(0);
        }
        Iterator<? extends T> it = iterable.iterator();
        if (!it.hasNext()) {
            return null;
        }
        return it.next();
    }

    public static <T> T j0(@NotNull List<? extends T> list) {
        if (list.isEmpty()) {
            return null;
        }
        return list.get(0);
    }

    public static <T> T k0(@NotNull List<? extends T> list, int i10) {
        if (i10 < 0 || i10 > r.l(list)) {
            return null;
        }
        return list.get(i10);
    }

    public static final <T> int l0(@NotNull Iterable<? extends T> iterable, T t10) {
        if (iterable instanceof List) {
            return ((List) iterable).indexOf(t10);
        }
        int i10 = 0;
        for (Object next : iterable) {
            if (i10 < 0) {
                r.t();
            }
            if (Intrinsics.a(t10, next)) {
                return i10;
            }
            i10++;
        }
        return -1;
    }

    public static <T> int m0(@NotNull List<? extends T> list, T t10) {
        return list.indexOf(t10);
    }

    @NotNull
    public static <T> Set<T> n0(@NotNull Iterable<? extends T> iterable, @NotNull Iterable<? extends T> iterable2) {
        Set<T> W0 = W0(iterable);
        w.J(W0, iterable2);
        return W0;
    }

    @NotNull
    public static final <T, A extends Appendable> A o0(@NotNull Iterable<? extends T> iterable, @NotNull A a10, @NotNull CharSequence charSequence, @NotNull CharSequence charSequence2, @NotNull CharSequence charSequence3, int i10, @NotNull CharSequence charSequence4, Function1<? super T, ? extends CharSequence> function1) {
        a10.append(charSequence2);
        int i11 = 0;
        for (Object next : iterable) {
            i11++;
            if (i11 > 1) {
                a10.append(charSequence);
            }
            if (i10 >= 0 && i11 > i10) {
                break;
            }
            j.a(a10, next, function1);
        }
        if (i10 >= 0 && i11 > i10) {
            a10.append(charSequence4);
        }
        a10.append(charSequence3);
        return a10;
    }

    public static /* synthetic */ Appendable p0(Iterable iterable, Appendable appendable, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i10, CharSequence charSequence4, Function1 function1, int i11, Object obj) {
        String str = (i11 & 2) != 0 ? ", " : charSequence;
        CharSequence charSequence5 = "";
        CharSequence charSequence6 = (i11 & 4) != 0 ? charSequence5 : charSequence2;
        if ((i11 & 8) == 0) {
            charSequence5 = charSequence3;
        }
        return o0(iterable, appendable, str, charSequence6, charSequence5, (i11 & 16) != 0 ? -1 : i10, (i11 & 32) != 0 ? "..." : charSequence4, (i11 & 64) != 0 ? null : function1);
    }

    @NotNull
    public static final <T> String q0(@NotNull Iterable<? extends T> iterable, @NotNull CharSequence charSequence, @NotNull CharSequence charSequence2, @NotNull CharSequence charSequence3, int i10, @NotNull CharSequence charSequence4, Function1<? super T, ? extends CharSequence> function1) {
        return ((StringBuilder) o0(iterable, new StringBuilder(), charSequence, charSequence2, charSequence3, i10, charSequence4, function1)).toString();
    }

    public static /* synthetic */ String r0(Iterable iterable, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i10, CharSequence charSequence4, Function1 function1, int i11, Object obj) {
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
        return q0(iterable, charSequence, charSequence6, charSequence5, i12, charSequence7, function1);
    }

    public static <T> T s0(@NotNull Iterable<? extends T> iterable) {
        if (iterable instanceof List) {
            return t0((List) iterable);
        }
        Iterator<? extends T> it = iterable.iterator();
        if (it.hasNext()) {
            T next = it.next();
            while (it.hasNext()) {
                next = it.next();
            }
            return next;
        }
        throw new NoSuchElementException("Collection is empty.");
    }

    public static <T> T t0(@NotNull List<? extends T> list) {
        if (!list.isEmpty()) {
            return list.get(r.l(list));
        }
        throw new NoSuchElementException("List is empty.");
    }

    public static <T> T u0(@NotNull Iterable<? extends T> iterable) {
        if (iterable instanceof List) {
            List list = (List) iterable;
            if (list.isEmpty()) {
                return null;
            }
            return list.get(list.size() - 1);
        }
        Iterator<? extends T> it = iterable.iterator();
        if (!it.hasNext()) {
            return null;
        }
        T next = it.next();
        while (it.hasNext()) {
            next = it.next();
        }
        return next;
    }

    public static <T> T v0(@NotNull List<? extends T> list) {
        if (list.isEmpty()) {
            return null;
        }
        return list.get(list.size() - 1);
    }

    @NotNull
    public static <T, R> List<R> w0(@NotNull Iterable<? extends T> iterable, @NotNull Function1<? super T, ? extends R> function1) {
        ArrayList arrayList = new ArrayList(s.u(iterable, 10));
        for (Object invoke : iterable) {
            arrayList.add(function1.invoke(invoke));
        }
        return arrayList;
    }

    public static <T extends Comparable<? super T>> T x0(@NotNull Iterable<? extends T> iterable) {
        Iterator<? extends T> it = iterable.iterator();
        if (!it.hasNext()) {
            return null;
        }
        T t10 = (Comparable) it.next();
        while (it.hasNext()) {
            T t11 = (Comparable) it.next();
            if (t10.compareTo(t11) > 0) {
                t10 = t11;
            }
        }
        return t10;
    }

    @NotNull
    public static <T> List<T> y0(@NotNull Iterable<? extends T> iterable, @NotNull Iterable<? extends T> iterable2) {
        Collection<? extends T> B = w.B(iterable2);
        if (B.isEmpty()) {
            return T0(iterable);
        }
        ArrayList arrayList = new ArrayList();
        for (Object next : iterable) {
            if (!B.contains(next)) {
                arrayList.add(next);
            }
        }
        return arrayList;
    }

    @NotNull
    public static <T> List<T> z0(@NotNull Iterable<? extends T> iterable, T t10) {
        ArrayList arrayList = new ArrayList(s.u(iterable, 10));
        boolean z10 = false;
        for (Object next : iterable) {
            boolean z11 = true;
            if (!z10 && Intrinsics.a(next, t10)) {
                z10 = true;
                z11 = false;
            }
            if (z11) {
                arrayList.add(next);
            }
        }
        return arrayList;
    }
}
