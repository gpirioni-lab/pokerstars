package zc;

import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.ObjectStreamException;
import java.io.Serializable;
import java.util.AbstractMap;
import java.util.AbstractSet;
import java.util.Comparator;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;

public final class g<K, V> extends AbstractMap<K, V> implements Serializable {

    /* renamed from: i  reason: collision with root package name */
    private static final Comparator<Comparable> f29103i = new a();

    /* renamed from: a  reason: collision with root package name */
    private final Comparator<? super K> f29104a;

    /* renamed from: b  reason: collision with root package name */
    private final boolean f29105b;

    /* renamed from: c  reason: collision with root package name */
    e<K, V> f29106c;

    /* renamed from: d  reason: collision with root package name */
    int f29107d;

    /* renamed from: e  reason: collision with root package name */
    int f29108e;

    /* renamed from: f  reason: collision with root package name */
    final e<K, V> f29109f;

    /* renamed from: g  reason: collision with root package name */
    private g<K, V>.b f29110g;

    /* renamed from: h  reason: collision with root package name */
    private g<K, V>.c f29111h;

    class a implements Comparator<Comparable> {
        a() {
        }

        /* renamed from: a */
        public int compare(Comparable comparable, Comparable comparable2) {
            return comparable.compareTo(comparable2);
        }
    }

    class b extends AbstractSet<Map.Entry<K, V>> {

        class a extends g<K, V>.d<Map.Entry<K, V>> {
            a() {
                super();
            }

            /* renamed from: b */
            public Map.Entry<K, V> next() {
                return a();
            }
        }

        b() {
        }

        public void clear() {
            g.this.clear();
        }

        public boolean contains(Object obj) {
            return (obj instanceof Map.Entry) && g.this.c((Map.Entry) obj) != null;
        }

        public Iterator<Map.Entry<K, V>> iterator() {
            return new a();
        }

        public boolean remove(Object obj) {
            e c10;
            if (!(obj instanceof Map.Entry) || (c10 = g.this.c((Map.Entry) obj)) == null) {
                return false;
            }
            g.this.f(c10, true);
            return true;
        }

        public int size() {
            return g.this.f29107d;
        }
    }

    final class c extends AbstractSet<K> {

        class a extends g<K, V>.d<K> {
            a() {
                super();
            }

            public K next() {
                return a().f29125f;
            }
        }

        c() {
        }

        public void clear() {
            g.this.clear();
        }

        public boolean contains(Object obj) {
            return g.this.containsKey(obj);
        }

        public Iterator<K> iterator() {
            return new a();
        }

        public boolean remove(Object obj) {
            return g.this.g(obj) != null;
        }

        public int size() {
            return g.this.f29107d;
        }
    }

    private abstract class d<T> implements Iterator<T> {

        /* renamed from: a  reason: collision with root package name */
        e<K, V> f29116a;

        /* renamed from: b  reason: collision with root package name */
        e<K, V> f29117b = null;

        /* renamed from: c  reason: collision with root package name */
        int f29118c;

        d() {
            this.f29116a = g.this.f29109f.f29123d;
            this.f29118c = g.this.f29108e;
        }

        /* access modifiers changed from: package-private */
        public final e<K, V> a() {
            e<K, V> eVar = this.f29116a;
            g gVar = g.this;
            if (eVar == gVar.f29109f) {
                throw new NoSuchElementException();
            } else if (gVar.f29108e == this.f29118c) {
                this.f29116a = eVar.f29123d;
                this.f29117b = eVar;
                return eVar;
            } else {
                throw new ConcurrentModificationException();
            }
        }

        public final boolean hasNext() {
            return this.f29116a != g.this.f29109f;
        }

        public final void remove() {
            e<K, V> eVar = this.f29117b;
            if (eVar != null) {
                g.this.f(eVar, true);
                this.f29117b = null;
                this.f29118c = g.this.f29108e;
                return;
            }
            throw new IllegalStateException();
        }
    }

    static {
        Class<g> cls = g.class;
    }

    public g() {
        this(f29103i, true);
    }

    private boolean a(Object obj, Object obj2) {
        return obj == obj2 || (obj != null && obj.equals(obj2));
    }

    private void e(e<K, V> eVar, boolean z10) {
        int i10;
        int i11;
        int i12;
        int i13;
        while (eVar != null) {
            e<K, V> eVar2 = eVar.f29121b;
            e<K, V> eVar3 = eVar.f29122c;
            int i14 = 0;
            if (eVar2 != null) {
                i10 = eVar2.f29128i;
            } else {
                i10 = 0;
            }
            if (eVar3 != null) {
                i11 = eVar3.f29128i;
            } else {
                i11 = 0;
            }
            int i15 = i10 - i11;
            if (i15 == -2) {
                e<K, V> eVar4 = eVar3.f29121b;
                e<K, V> eVar5 = eVar3.f29122c;
                if (eVar5 != null) {
                    i13 = eVar5.f29128i;
                } else {
                    i13 = 0;
                }
                if (eVar4 != null) {
                    i14 = eVar4.f29128i;
                }
                int i16 = i14 - i13;
                if (i16 == -1 || (i16 == 0 && !z10)) {
                    i(eVar);
                } else {
                    j(eVar3);
                    i(eVar);
                }
                if (z10) {
                    return;
                }
            } else if (i15 == 2) {
                e<K, V> eVar6 = eVar2.f29121b;
                e<K, V> eVar7 = eVar2.f29122c;
                if (eVar7 != null) {
                    i12 = eVar7.f29128i;
                } else {
                    i12 = 0;
                }
                if (eVar6 != null) {
                    i14 = eVar6.f29128i;
                }
                int i17 = i14 - i12;
                if (i17 == 1 || (i17 == 0 && !z10)) {
                    j(eVar);
                } else {
                    i(eVar2);
                    j(eVar);
                }
                if (z10) {
                    return;
                }
            } else if (i15 == 0) {
                eVar.f29128i = i10 + 1;
                if (z10) {
                    return;
                }
            } else {
                eVar.f29128i = Math.max(i10, i11) + 1;
                if (!z10) {
                    return;
                }
            }
            eVar = eVar.f29120a;
        }
    }

    private void h(e<K, V> eVar, e<K, V> eVar2) {
        e<K, V> eVar3 = eVar.f29120a;
        eVar.f29120a = null;
        if (eVar2 != null) {
            eVar2.f29120a = eVar3;
        }
        if (eVar3 == null) {
            this.f29106c = eVar2;
        } else if (eVar3.f29121b == eVar) {
            eVar3.f29121b = eVar2;
        } else {
            eVar3.f29122c = eVar2;
        }
    }

    private void i(e<K, V> eVar) {
        int i10;
        int i11;
        e<K, V> eVar2 = eVar.f29121b;
        e<K, V> eVar3 = eVar.f29122c;
        e<K, V> eVar4 = eVar3.f29121b;
        e<K, V> eVar5 = eVar3.f29122c;
        eVar.f29122c = eVar4;
        if (eVar4 != null) {
            eVar4.f29120a = eVar;
        }
        h(eVar, eVar3);
        eVar3.f29121b = eVar;
        eVar.f29120a = eVar3;
        int i12 = 0;
        if (eVar2 != null) {
            i10 = eVar2.f29128i;
        } else {
            i10 = 0;
        }
        if (eVar4 != null) {
            i11 = eVar4.f29128i;
        } else {
            i11 = 0;
        }
        int max = Math.max(i10, i11) + 1;
        eVar.f29128i = max;
        if (eVar5 != null) {
            i12 = eVar5.f29128i;
        }
        eVar3.f29128i = Math.max(max, i12) + 1;
    }

    private void j(e<K, V> eVar) {
        int i10;
        int i11;
        e<K, V> eVar2 = eVar.f29121b;
        e<K, V> eVar3 = eVar.f29122c;
        e<K, V> eVar4 = eVar2.f29121b;
        e<K, V> eVar5 = eVar2.f29122c;
        eVar.f29121b = eVar5;
        if (eVar5 != null) {
            eVar5.f29120a = eVar;
        }
        h(eVar, eVar2);
        eVar2.f29122c = eVar;
        eVar.f29120a = eVar2;
        int i12 = 0;
        if (eVar3 != null) {
            i10 = eVar3.f29128i;
        } else {
            i10 = 0;
        }
        if (eVar5 != null) {
            i11 = eVar5.f29128i;
        } else {
            i11 = 0;
        }
        int max = Math.max(i10, i11) + 1;
        eVar.f29128i = max;
        if (eVar4 != null) {
            i12 = eVar4.f29128i;
        }
        eVar2.f29128i = Math.max(max, i12) + 1;
    }

    private void readObject(ObjectInputStream objectInputStream) throws IOException {
        throw new InvalidObjectException("Deserialization is unsupported");
    }

    private Object writeReplace() throws ObjectStreamException {
        return new LinkedHashMap(this);
    }

    /* access modifiers changed from: package-private */
    public e<K, V> b(K k10, boolean z10) {
        int i10;
        e<K, V> eVar;
        Comparable comparable;
        e<K, V> eVar2;
        Comparator<? super K> comparator = this.f29104a;
        e<K, V> eVar3 = this.f29106c;
        if (eVar3 != null) {
            if (comparator == f29103i) {
                comparable = (Comparable) k10;
            } else {
                comparable = null;
            }
            while (true) {
                if (comparable != null) {
                    i10 = comparable.compareTo(eVar3.f29125f);
                } else {
                    i10 = comparator.compare(k10, eVar3.f29125f);
                }
                if (i10 == 0) {
                    return eVar3;
                }
                if (i10 < 0) {
                    eVar2 = eVar3.f29121b;
                } else {
                    eVar2 = eVar3.f29122c;
                }
                if (eVar2 == null) {
                    break;
                }
                eVar3 = eVar2;
            }
        } else {
            i10 = 0;
        }
        if (!z10) {
            return null;
        }
        e<K, V> eVar4 = this.f29109f;
        if (eVar3 != null) {
            eVar = new e<>(this.f29105b, eVar3, k10, eVar4, eVar4.f29124e);
            if (i10 < 0) {
                eVar3.f29121b = eVar;
            } else {
                eVar3.f29122c = eVar;
            }
            e(eVar3, true);
        } else if (comparator != f29103i || (k10 instanceof Comparable)) {
            eVar = new e<>(this.f29105b, eVar3, k10, eVar4, eVar4.f29124e);
            this.f29106c = eVar;
        } else {
            throw new ClassCastException(k10.getClass().getName() + " is not Comparable");
        }
        this.f29107d++;
        this.f29108e++;
        return eVar;
    }

    /* access modifiers changed from: package-private */
    public e<K, V> c(Map.Entry<?, ?> entry) {
        boolean z10;
        e<K, V> d10 = d(entry.getKey());
        if (d10 == null || !a(d10.f29127h, entry.getValue())) {
            z10 = false;
        } else {
            z10 = true;
        }
        if (z10) {
            return d10;
        }
        return null;
    }

    public void clear() {
        this.f29106c = null;
        this.f29107d = 0;
        this.f29108e++;
        e<K, V> eVar = this.f29109f;
        eVar.f29124e = eVar;
        eVar.f29123d = eVar;
    }

    public boolean containsKey(Object obj) {
        return d(obj) != null;
    }

    /* access modifiers changed from: package-private */
    public e<K, V> d(Object obj) {
        if (obj == null) {
            return null;
        }
        try {
            return b(obj, false);
        } catch (ClassCastException unused) {
            return null;
        }
    }

    public Set<Map.Entry<K, V>> entrySet() {
        g<K, V>.b bVar = this.f29110g;
        if (bVar != null) {
            return bVar;
        }
        g<K, V>.b bVar2 = new b();
        this.f29110g = bVar2;
        return bVar2;
    }

    /* access modifiers changed from: package-private */
    public void f(e<K, V> eVar, boolean z10) {
        e<K, V> eVar2;
        int i10;
        if (z10) {
            e<K, V> eVar3 = eVar.f29124e;
            eVar3.f29123d = eVar.f29123d;
            eVar.f29123d.f29124e = eVar3;
        }
        e<K, V> eVar4 = eVar.f29121b;
        e<K, V> eVar5 = eVar.f29122c;
        e<K, V> eVar6 = eVar.f29120a;
        int i11 = 0;
        if (eVar4 == null || eVar5 == null) {
            if (eVar4 != null) {
                h(eVar, eVar4);
                eVar.f29121b = null;
            } else if (eVar5 != null) {
                h(eVar, eVar5);
                eVar.f29122c = null;
            } else {
                h(eVar, (e<K, V>) null);
            }
            e(eVar6, false);
            this.f29107d--;
            this.f29108e++;
            return;
        }
        if (eVar4.f29128i > eVar5.f29128i) {
            eVar2 = eVar4.b();
        } else {
            eVar2 = eVar5.a();
        }
        f(eVar2, false);
        e<K, V> eVar7 = eVar.f29121b;
        if (eVar7 != null) {
            i10 = eVar7.f29128i;
            eVar2.f29121b = eVar7;
            eVar7.f29120a = eVar2;
            eVar.f29121b = null;
        } else {
            i10 = 0;
        }
        e<K, V> eVar8 = eVar.f29122c;
        if (eVar8 != null) {
            i11 = eVar8.f29128i;
            eVar2.f29122c = eVar8;
            eVar8.f29120a = eVar2;
            eVar.f29122c = null;
        }
        eVar2.f29128i = Math.max(i10, i11) + 1;
        h(eVar, eVar2);
    }

    /* access modifiers changed from: package-private */
    public e<K, V> g(Object obj) {
        e<K, V> d10 = d(obj);
        if (d10 != null) {
            f(d10, true);
        }
        return d10;
    }

    public V get(Object obj) {
        e d10 = d(obj);
        if (d10 != null) {
            return d10.f29127h;
        }
        return null;
    }

    public Set<K> keySet() {
        g<K, V>.c cVar = this.f29111h;
        if (cVar != null) {
            return cVar;
        }
        g<K, V>.c cVar2 = new c();
        this.f29111h = cVar2;
        return cVar2;
    }

    public V put(K k10, V v10) {
        if (k10 == null) {
            throw new NullPointerException("key == null");
        } else if (v10 != null || this.f29105b) {
            e b10 = b(k10, true);
            V v11 = b10.f29127h;
            b10.f29127h = v10;
            return v11;
        } else {
            throw new NullPointerException("value == null");
        }
    }

    public V remove(Object obj) {
        e g10 = g(obj);
        if (g10 != null) {
            return g10.f29127h;
        }
        return null;
    }

    public int size() {
        return this.f29107d;
    }

    public g(boolean z10) {
        this(f29103i, z10);
    }

    public g(Comparator<? super K> comparator, boolean z10) {
        this.f29107d = 0;
        this.f29108e = 0;
        this.f29104a = comparator == null ? f29103i : comparator;
        this.f29105b = z10;
        this.f29109f = new e<>(z10);
    }

    static final class e<K, V> implements Map.Entry<K, V> {

        /* renamed from: a  reason: collision with root package name */
        e<K, V> f29120a;

        /* renamed from: b  reason: collision with root package name */
        e<K, V> f29121b;

        /* renamed from: c  reason: collision with root package name */
        e<K, V> f29122c;

        /* renamed from: d  reason: collision with root package name */
        e<K, V> f29123d;

        /* renamed from: e  reason: collision with root package name */
        e<K, V> f29124e;

        /* renamed from: f  reason: collision with root package name */
        final K f29125f;

        /* renamed from: g  reason: collision with root package name */
        final boolean f29126g;

        /* renamed from: h  reason: collision with root package name */
        V f29127h;

        /* renamed from: i  reason: collision with root package name */
        int f29128i;

        e(boolean z10) {
            this.f29125f = null;
            this.f29126g = z10;
            this.f29124e = this;
            this.f29123d = this;
        }

        public e<K, V> a() {
            e<K, V> eVar = this;
            for (e<K, V> eVar2 = this.f29121b; eVar2 != null; eVar2 = eVar2.f29121b) {
                eVar = eVar2;
            }
            return eVar;
        }

        public e<K, V> b() {
            e<K, V> eVar = this;
            for (e<K, V> eVar2 = this.f29122c; eVar2 != null; eVar2 = eVar2.f29122c) {
                eVar = eVar2;
            }
            return eVar;
        }

        /* JADX WARNING: Removed duplicated region for block: B:14:0x0031 A[ORIG_RETURN, RETURN, SYNTHETIC] */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public boolean equals(java.lang.Object r4) {
            /*
                r3 = this;
                boolean r0 = r4 instanceof java.util.Map.Entry
                r1 = 0
                if (r0 == 0) goto L_0x0032
                java.util.Map$Entry r4 = (java.util.Map.Entry) r4
                K r0 = r3.f29125f
                if (r0 != 0) goto L_0x0012
                java.lang.Object r0 = r4.getKey()
                if (r0 != 0) goto L_0x0032
                goto L_0x001c
            L_0x0012:
                java.lang.Object r2 = r4.getKey()
                boolean r0 = r0.equals(r2)
                if (r0 == 0) goto L_0x0032
            L_0x001c:
                V r0 = r3.f29127h
                if (r0 != 0) goto L_0x0027
                java.lang.Object r4 = r4.getValue()
                if (r4 != 0) goto L_0x0032
                goto L_0x0031
            L_0x0027:
                java.lang.Object r4 = r4.getValue()
                boolean r4 = r0.equals(r4)
                if (r4 == 0) goto L_0x0032
            L_0x0031:
                r1 = 1
            L_0x0032:
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: zc.g.e.equals(java.lang.Object):boolean");
        }

        public K getKey() {
            return this.f29125f;
        }

        public V getValue() {
            return this.f29127h;
        }

        public int hashCode() {
            int i10;
            K k10 = this.f29125f;
            int i11 = 0;
            if (k10 == null) {
                i10 = 0;
            } else {
                i10 = k10.hashCode();
            }
            V v10 = this.f29127h;
            if (v10 != null) {
                i11 = v10.hashCode();
            }
            return i10 ^ i11;
        }

        public V setValue(V v10) {
            if (v10 != null || this.f29126g) {
                V v11 = this.f29127h;
                this.f29127h = v10;
                return v11;
            }
            throw new NullPointerException("value == null");
        }

        public String toString() {
            return this.f29125f + "=" + this.f29127h;
        }

        e(boolean z10, e<K, V> eVar, K k10, e<K, V> eVar2, e<K, V> eVar3) {
            this.f29120a = eVar;
            this.f29125f = k10;
            this.f29126g = z10;
            this.f29128i = 1;
            this.f29123d = eVar2;
            this.f29124e = eVar3;
            eVar3.f29123d = this;
            eVar2.f29124e = this;
        }
    }
}
