package tk;

import com.pokerstars.mpbba.impl.styler.StyleConstants;
import java.io.NotSerializableException;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import kotlin.collections.h0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import org.jetbrains.annotations.NotNull;

public final class d<K, V> implements Map<K, V>, Serializable, dl.e {
    @NotNull

    /* renamed from: m  reason: collision with root package name */
    public static final a f40024m = new a((DefaultConstructorMarker) null);
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: n  reason: collision with root package name */
    public static final d f40025n;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public K[] f40026a;
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public V[] f40027b;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    public int[] f40028c;
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private int[] f40029d;

    /* renamed from: e  reason: collision with root package name */
    private int f40030e;
    /* access modifiers changed from: private */

    /* renamed from: f  reason: collision with root package name */
    public int f40031f;

    /* renamed from: g  reason: collision with root package name */
    private int f40032g;

    /* renamed from: h  reason: collision with root package name */
    private int f40033h;

    /* renamed from: i  reason: collision with root package name */
    private f<K> f40034i;

    /* renamed from: j  reason: collision with root package name */
    private g<V> f40035j;

    /* renamed from: k  reason: collision with root package name */
    private e<K, V> f40036k;

    /* renamed from: l  reason: collision with root package name */
    private boolean f40037l;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* access modifiers changed from: private */
        public final int c(int i10) {
            return Integer.highestOneBit(m.d(i10, 1) * 3);
        }

        /* access modifiers changed from: private */
        public final int d(int i10) {
            return Integer.numberOfLeadingZeros(i10) + 1;
        }

        @NotNull
        public final d e() {
            return d.f40025n;
        }
    }

    public static final class b<K, V> extends C0698d<K, V> implements Iterator<Map.Entry<K, V>>, dl.a {
        public b(@NotNull d<K, V> dVar) {
            super(dVar);
        }

        @NotNull
        /* renamed from: h */
        public c<K, V> next() {
            if (b() < d().f40031f) {
                int b10 = b();
                f(b10 + 1);
                g(b10);
                c<K, V> cVar = new c<>(d(), c());
                e();
                return cVar;
            }
            throw new NoSuchElementException();
        }

        public final void i(@NotNull StringBuilder sb2) {
            if (b() < d().f40031f) {
                int b10 = b();
                f(b10 + 1);
                g(b10);
                Object obj = d().f40026a[c()];
                if (Intrinsics.a(obj, d())) {
                    sb2.append("(this Map)");
                } else {
                    sb2.append(obj);
                }
                sb2.append('=');
                Object obj2 = d().f40027b[c()];
                if (Intrinsics.a(obj2, d())) {
                    sb2.append("(this Map)");
                } else {
                    sb2.append(obj2);
                }
                e();
                return;
            }
            throw new NoSuchElementException();
        }

        public final int j() {
            int i10;
            if (b() < d().f40031f) {
                int b10 = b();
                f(b10 + 1);
                g(b10);
                Object obj = d().f40026a[c()];
                int i11 = 0;
                if (obj != null) {
                    i10 = obj.hashCode();
                } else {
                    i10 = 0;
                }
                Object obj2 = d().f40027b[c()];
                if (obj2 != null) {
                    i11 = obj2.hashCode();
                }
                int i12 = i10 ^ i11;
                e();
                return i12;
            }
            throw new NoSuchElementException();
        }
    }

    public static final class c<K, V> implements Map.Entry<K, V>, dl.a {
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        private final d<K, V> f40038a;

        /* renamed from: b  reason: collision with root package name */
        private final int f40039b;

        public c(@NotNull d<K, V> dVar, int i10) {
            this.f40038a = dVar;
            this.f40039b = i10;
        }

        public boolean equals(Object obj) {
            if (obj instanceof Map.Entry) {
                Map.Entry entry = (Map.Entry) obj;
                if (!Intrinsics.a(entry.getKey(), getKey()) || !Intrinsics.a(entry.getValue(), getValue())) {
                    return false;
                }
                return true;
            }
            return false;
        }

        public K getKey() {
            return this.f40038a.f40026a[this.f40039b];
        }

        public V getValue() {
            return this.f40038a.f40027b[this.f40039b];
        }

        public int hashCode() {
            Object key = getKey();
            int i10 = 0;
            int hashCode = key != null ? key.hashCode() : 0;
            Object value = getValue();
            if (value != null) {
                i10 = value.hashCode();
            }
            return hashCode ^ i10;
        }

        public V setValue(V v10) {
            this.f40038a.l();
            V[] b10 = this.f40038a.j();
            int i10 = this.f40039b;
            V v11 = b10[i10];
            b10[i10] = v10;
            return v11;
        }

        @NotNull
        public String toString() {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(getKey());
            sb2.append('=');
            sb2.append(getValue());
            return sb2.toString();
        }
    }

    /* renamed from: tk.d$d  reason: collision with other inner class name */
    public static class C0698d<K, V> {
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        private final d<K, V> f40040a;

        /* renamed from: b  reason: collision with root package name */
        private int f40041b;

        /* renamed from: c  reason: collision with root package name */
        private int f40042c = -1;

        public C0698d(@NotNull d<K, V> dVar) {
            this.f40040a = dVar;
            e();
        }

        public final int b() {
            return this.f40041b;
        }

        public final int c() {
            return this.f40042c;
        }

        @NotNull
        public final d<K, V> d() {
            return this.f40040a;
        }

        public final void e() {
            while (this.f40041b < this.f40040a.f40031f) {
                int[] f10 = this.f40040a.f40028c;
                int i10 = this.f40041b;
                if (f10[i10] < 0) {
                    this.f40041b = i10 + 1;
                } else {
                    return;
                }
            }
        }

        public final void f(int i10) {
            this.f40041b = i10;
        }

        public final void g(int i10) {
            this.f40042c = i10;
        }

        public final boolean hasNext() {
            return this.f40041b < this.f40040a.f40031f;
        }

        public final void remove() {
            boolean z10;
            if (this.f40042c != -1) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10) {
                this.f40040a.l();
                this.f40040a.N(this.f40042c);
                this.f40042c = -1;
                return;
            }
            throw new IllegalStateException("Call next() before removing element from the iterator.".toString());
        }
    }

    public static final class e<K, V> extends C0698d<K, V> implements Iterator<K>, dl.a {
        public e(@NotNull d<K, V> dVar) {
            super(dVar);
        }

        public K next() {
            if (b() < d().f40031f) {
                int b10 = b();
                f(b10 + 1);
                g(b10);
                K k10 = d().f40026a[c()];
                e();
                return k10;
            }
            throw new NoSuchElementException();
        }
    }

    public static final class f<K, V> extends C0698d<K, V> implements Iterator<V>, dl.a {
        public f(@NotNull d<K, V> dVar) {
            super(dVar);
        }

        public V next() {
            if (b() < d().f40031f) {
                int b10 = b();
                f(b10 + 1);
                g(b10);
                V v10 = d().f40027b[c()];
                e();
                return v10;
            }
            throw new NoSuchElementException();
        }
    }

    static {
        d dVar = new d(0);
        dVar.f40037l = true;
        f40025n = dVar;
    }

    private d(K[] kArr, V[] vArr, int[] iArr, int[] iArr2, int i10, int i11) {
        this.f40026a = kArr;
        this.f40027b = vArr;
        this.f40028c = iArr;
        this.f40029d = iArr2;
        this.f40030e = i10;
        this.f40031f = i11;
        this.f40032g = f40024m.d(z());
    }

    private final int D(K k10) {
        return ((k10 != null ? k10.hashCode() : 0) * -1640531527) >>> this.f40032g;
    }

    private final boolean G(Collection<? extends Map.Entry<? extends K, ? extends V>> collection) {
        boolean z10 = false;
        if (collection.isEmpty()) {
            return false;
        }
        s(collection.size());
        for (Map.Entry H : collection) {
            if (H(H)) {
                z10 = true;
            }
        }
        return z10;
    }

    private final boolean H(Map.Entry<? extends K, ? extends V> entry) {
        int i10 = i(entry.getKey());
        Object[] j10 = j();
        if (i10 >= 0) {
            j10[i10] = entry.getValue();
            return true;
        }
        int i11 = (-i10) - 1;
        if (Intrinsics.a(entry.getValue(), j10[i11])) {
            return false;
        }
        j10[i11] = entry.getValue();
        return true;
    }

    private final boolean I(int i10) {
        int D = D(this.f40026a[i10]);
        int i11 = this.f40030e;
        while (true) {
            int[] iArr = this.f40029d;
            if (iArr[D] == 0) {
                iArr[D] = i10 + 1;
                this.f40028c[i10] = D;
                return true;
            }
            i11--;
            if (i11 < 0) {
                return false;
            }
            int i12 = D - 1;
            if (D == 0) {
                D = z() - 1;
            } else {
                D = i12;
            }
        }
    }

    private final void J(int i10) {
        if (this.f40031f > size()) {
            m();
        }
        int i11 = 0;
        if (i10 != z()) {
            this.f40029d = new int[i10];
            this.f40032g = f40024m.d(i10);
        } else {
            l.k(this.f40029d, 0, 0, z());
        }
        while (i11 < this.f40031f) {
            int i12 = i11 + 1;
            if (I(i11)) {
                i11 = i12;
            } else {
                throw new IllegalStateException("This cannot happen with fixed magic multiplier and grow-only hash array. Have object hashCodes changed?");
            }
        }
    }

    private final void L(int i10) {
        int g10 = m.g(this.f40030e * 2, z() / 2);
        int i11 = 0;
        int i12 = i10;
        do {
            int i13 = i10 - 1;
            if (i10 == 0) {
                i10 = z() - 1;
            } else {
                i10 = i13;
            }
            i11++;
            if (i11 > this.f40030e) {
                this.f40029d[i12] = 0;
                return;
            }
            int[] iArr = this.f40029d;
            int i14 = iArr[i10];
            if (i14 == 0) {
                iArr[i12] = 0;
                return;
            }
            if (i14 < 0) {
                iArr[i12] = -1;
            } else {
                int i15 = i14 - 1;
                if (((D(this.f40026a[i15]) - i10) & (z() - 1)) >= i11) {
                    this.f40029d[i12] = i14;
                    this.f40028c[i15] = i12;
                }
                g10--;
            }
            i12 = i10;
            i11 = 0;
            g10--;
        } while (g10 >= 0);
        this.f40029d[i12] = -1;
    }

    /* access modifiers changed from: private */
    public final void N(int i10) {
        c.f(this.f40026a, i10);
        L(this.f40028c[i10]);
        this.f40028c[i10] = -1;
        this.f40033h = size() - 1;
    }

    private final boolean P(int i10) {
        int x10 = x();
        int i11 = this.f40031f;
        int i12 = x10 - i11;
        int size = i11 - size();
        if (i12 >= i10 || i12 + size < i10 || size < x() / 4) {
            return false;
        }
        return true;
    }

    /* access modifiers changed from: private */
    public final V[] j() {
        V[] vArr = this.f40027b;
        if (vArr != null) {
            return vArr;
        }
        V[] d10 = c.d(x());
        this.f40027b = d10;
        return d10;
    }

    private final void m() {
        int i10;
        V[] vArr = this.f40027b;
        int i11 = 0;
        int i12 = 0;
        while (true) {
            i10 = this.f40031f;
            if (i11 >= i10) {
                break;
            }
            if (this.f40028c[i11] >= 0) {
                K[] kArr = this.f40026a;
                kArr[i12] = kArr[i11];
                if (vArr != null) {
                    vArr[i12] = vArr[i11];
                }
                i12++;
            }
            i11++;
        }
        c.g(this.f40026a, i12, i10);
        if (vArr != null) {
            c.g(vArr, i12, this.f40031f);
        }
        this.f40031f = i12;
    }

    private final boolean q(Map<?, ?> map) {
        return size() == map.size() && n(map.entrySet());
    }

    private final void r(int i10) {
        V[] vArr;
        if (i10 < 0) {
            throw new OutOfMemoryError();
        } else if (i10 > x()) {
            int x10 = (x() * 3) / 2;
            if (i10 <= x10) {
                i10 = x10;
            }
            this.f40026a = c.e(this.f40026a, i10);
            V[] vArr2 = this.f40027b;
            if (vArr2 != null) {
                vArr = c.e(vArr2, i10);
            } else {
                vArr = null;
            }
            this.f40027b = vArr;
            this.f40028c = Arrays.copyOf(this.f40028c, i10);
            int a10 = f40024m.c(i10);
            if (a10 > z()) {
                J(a10);
            }
        }
    }

    private final void s(int i10) {
        if (P(i10)) {
            J(z());
        } else {
            r(this.f40031f + i10);
        }
    }

    private final int v(K k10) {
        int D = D(k10);
        int i10 = this.f40030e;
        while (true) {
            int i11 = this.f40029d[D];
            if (i11 == 0) {
                return -1;
            }
            if (i11 > 0) {
                int i12 = i11 - 1;
                if (Intrinsics.a(this.f40026a[i12], k10)) {
                    return i12;
                }
            }
            i10--;
            if (i10 < 0) {
                return -1;
            }
            int i13 = D - 1;
            if (D == 0) {
                D = z() - 1;
            } else {
                D = i13;
            }
        }
    }

    private final int w(V v10) {
        int i10 = this.f40031f;
        while (true) {
            i10--;
            if (i10 < 0) {
                return -1;
            }
            if (this.f40028c[i10] >= 0 && Intrinsics.a(this.f40027b[i10], v10)) {
                return i10;
            }
        }
    }

    private final Object writeReplace() {
        if (this.f40037l) {
            return new i(this);
        }
        throw new NotSerializableException("The map cannot be serialized while it is being built.");
    }

    private final int z() {
        return this.f40029d.length;
    }

    @NotNull
    public Set<K> A() {
        f<K> fVar = this.f40034i;
        if (fVar != null) {
            return fVar;
        }
        f<K> fVar2 = new f<>(this);
        this.f40034i = fVar2;
        return fVar2;
    }

    public int B() {
        return this.f40033h;
    }

    @NotNull
    public Collection<V> C() {
        g<V> gVar = this.f40035j;
        if (gVar != null) {
            return gVar;
        }
        g<V> gVar2 = new g<>(this);
        this.f40035j = gVar2;
        return gVar2;
    }

    public final boolean E() {
        return this.f40037l;
    }

    @NotNull
    public final e<K, V> F() {
        return new e<>(this);
    }

    public final boolean K(@NotNull Map.Entry<? extends K, ? extends V> entry) {
        l();
        int v10 = v(entry.getKey());
        if (v10 < 0 || !Intrinsics.a(this.f40027b[v10], entry.getValue())) {
            return false;
        }
        N(v10);
        return true;
    }

    public final int M(K k10) {
        l();
        int v10 = v(k10);
        if (v10 < 0) {
            return -1;
        }
        N(v10);
        return v10;
    }

    public final boolean O(V v10) {
        l();
        int w10 = w(v10);
        if (w10 < 0) {
            return false;
        }
        N(w10);
        return true;
    }

    @NotNull
    public final f<K, V> Q() {
        return new f<>(this);
    }

    public void clear() {
        l();
        h0 g10 = new IntRange(0, this.f40031f - 1).iterator();
        while (g10.hasNext()) {
            int nextInt = g10.nextInt();
            int[] iArr = this.f40028c;
            int i10 = iArr[nextInt];
            if (i10 >= 0) {
                this.f40029d[i10] = 0;
                iArr[nextInt] = -1;
            }
        }
        c.g(this.f40026a, 0, this.f40031f);
        V[] vArr = this.f40027b;
        if (vArr != null) {
            c.g(vArr, 0, this.f40031f);
        }
        this.f40033h = 0;
        this.f40031f = 0;
    }

    public boolean containsKey(Object obj) {
        return v(obj) >= 0;
    }

    public boolean containsValue(Object obj) {
        return w(obj) >= 0;
    }

    public final /* bridge */ Set<Map.Entry<K, V>> entrySet() {
        return y();
    }

    public boolean equals(Object obj) {
        if (obj == this || ((obj instanceof Map) && q((Map) obj))) {
            return true;
        }
        return false;
    }

    public V get(Object obj) {
        int v10 = v(obj);
        if (v10 < 0) {
            return null;
        }
        return this.f40027b[v10];
    }

    public int hashCode() {
        b t10 = t();
        int i10 = 0;
        while (t10.hasNext()) {
            i10 += t10.j();
        }
        return i10;
    }

    public final int i(K k10) {
        l();
        while (true) {
            int D = D(k10);
            int g10 = m.g(this.f40030e * 2, z() / 2);
            int i10 = 0;
            while (true) {
                int i11 = this.f40029d[D];
                if (i11 <= 0) {
                    if (this.f40031f >= x()) {
                        s(1);
                    } else {
                        int i12 = this.f40031f;
                        int i13 = i12 + 1;
                        this.f40031f = i13;
                        this.f40026a[i12] = k10;
                        this.f40028c[i12] = D;
                        this.f40029d[D] = i13;
                        this.f40033h = size() + 1;
                        if (i10 > this.f40030e) {
                            this.f40030e = i10;
                        }
                        return i12;
                    }
                } else if (Intrinsics.a(this.f40026a[i11 - 1], k10)) {
                    return -i11;
                } else {
                    i10++;
                    if (i10 > g10) {
                        J(z() * 2);
                        break;
                    }
                    int i14 = D - 1;
                    if (D == 0) {
                        D = z() - 1;
                    } else {
                        D = i14;
                    }
                }
            }
        }
    }

    public boolean isEmpty() {
        return size() == 0;
    }

    @NotNull
    public final Map<K, V> k() {
        l();
        this.f40037l = true;
        if (size() > 0) {
            return this;
        }
        return f40025n;
    }

    public final /* bridge */ Set<K> keySet() {
        return A();
    }

    public final void l() {
        if (this.f40037l) {
            throw new UnsupportedOperationException();
        }
    }

    public final boolean n(@NotNull Collection<?> collection) {
        for (Object next : collection) {
            if (next != null) {
                try {
                    if (!o((Map.Entry) next)) {
                    }
                } catch (ClassCastException unused) {
                }
            }
            return false;
        }
        return true;
    }

    public final boolean o(@NotNull Map.Entry<? extends K, ? extends V> entry) {
        int v10 = v(entry.getKey());
        if (v10 < 0) {
            return false;
        }
        return Intrinsics.a(this.f40027b[v10], entry.getValue());
    }

    public V put(K k10, V v10) {
        l();
        int i10 = i(k10);
        V[] j10 = j();
        if (i10 < 0) {
            int i11 = (-i10) - 1;
            V v11 = j10[i11];
            j10[i11] = v10;
            return v11;
        }
        j10[i10] = v10;
        return null;
    }

    public void putAll(@NotNull Map<? extends K, ? extends V> map) {
        l();
        G(map.entrySet());
    }

    public V remove(Object obj) {
        int M = M(obj);
        if (M < 0) {
            return null;
        }
        V[] vArr = this.f40027b;
        V v10 = vArr[M];
        c.f(vArr, M);
        return v10;
    }

    public final /* bridge */ int size() {
        return B();
    }

    @NotNull
    public final b<K, V> t() {
        return new b<>(this);
    }

    @NotNull
    public String toString() {
        StringBuilder sb2 = new StringBuilder((size() * 3) + 2);
        sb2.append(StyleConstants.SpecialSymbols.PLACEHOLDER_START);
        b t10 = t();
        int i10 = 0;
        while (t10.hasNext()) {
            if (i10 > 0) {
                sb2.append(", ");
            }
            t10.i(sb2);
            i10++;
        }
        sb2.append(StyleConstants.SpecialSymbols.PLACEHOLDER_END);
        return sb2.toString();
    }

    public final /* bridge */ Collection<V> values() {
        return C();
    }

    public final int x() {
        return this.f40026a.length;
    }

    @NotNull
    public Set<Map.Entry<K, V>> y() {
        e<K, V> eVar = this.f40036k;
        if (eVar != null) {
            return eVar;
        }
        e<K, V> eVar2 = new e<>(this);
        this.f40036k = eVar2;
        return eVar2;
    }

    public d() {
        this(8);
    }

    public d(int i10) {
        this(c.d(i10), (V[]) null, new int[i10], new int[f40024m.c(i10)], 2, 0);
    }
}
