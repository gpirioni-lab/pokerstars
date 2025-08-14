package androidx.datastore.preferences.protobuf;

import androidx.datastore.preferences.protobuf.u;
import java.lang.Comparable;
import java.util.AbstractMap;
import java.util.AbstractSet;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import java.util.SortedMap;
import java.util.TreeMap;

class j1<K extends Comparable<K>, V> extends AbstractMap<K, V> {

    /* renamed from: a  reason: collision with root package name */
    private final int f5086a;
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public List<j1<K, V>.e> f5087b;
    /* access modifiers changed from: private */

    /* renamed from: c  reason: collision with root package name */
    public Map<K, V> f5088c;

    /* renamed from: d  reason: collision with root package name */
    private boolean f5089d;

    /* renamed from: e  reason: collision with root package name */
    private volatile j1<K, V>.g f5090e;
    /* access modifiers changed from: private */

    /* renamed from: f  reason: collision with root package name */
    public Map<K, V> f5091f;

    /* renamed from: g  reason: collision with root package name */
    private volatile j1<K, V>.c f5092g;

    static class a extends j1<FieldDescriptorType, Object> {
        a(int i10) {
            super(i10, (a) null);
        }

        public void p() {
            if (!o()) {
                for (int i10 = 0; i10 < k(); i10++) {
                    Map.Entry j10 = j(i10);
                    if (((u.b) j10.getKey()).isRepeated()) {
                        j10.setValue(Collections.unmodifiableList((List) j10.getValue()));
                    }
                }
                for (Map.Entry entry : m()) {
                    if (((u.b) entry.getKey()).isRepeated()) {
                        entry.setValue(Collections.unmodifiableList((List) entry.getValue()));
                    }
                }
            }
            j1.super.p();
        }

        public /* bridge */ /* synthetic */ Object put(Object obj, Object obj2) {
            return j1.super.put((u.b) obj, obj2);
        }
    }

    private class c extends j1<K, V>.g {
        private c() {
            super(j1.this, (a) null);
        }

        public Iterator<Map.Entry<K, V>> iterator() {
            return new b(j1.this, (a) null);
        }

        /* synthetic */ c(j1 j1Var, a aVar) {
            this();
        }
    }

    private static class d {
        /* access modifiers changed from: private */

        /* renamed from: a  reason: collision with root package name */
        public static final Iterator<Object> f5097a = new a();

        /* renamed from: b  reason: collision with root package name */
        private static final Iterable<Object> f5098b = new b();

        static class a implements Iterator<Object> {
            a() {
            }

            public boolean hasNext() {
                return false;
            }

            public Object next() {
                throw new NoSuchElementException();
            }

            public void remove() {
                throw new UnsupportedOperationException();
            }
        }

        static class b implements Iterable<Object> {
            b() {
            }

            public Iterator<Object> iterator() {
                return d.f5097a;
            }
        }

        static <T> Iterable<T> b() {
            return f5098b;
        }
    }

    private class e implements Map.Entry<K, V>, Comparable<j1<K, V>.e> {

        /* renamed from: a  reason: collision with root package name */
        private final K f5099a;

        /* renamed from: b  reason: collision with root package name */
        private V f5100b;

        e(j1 j1Var, Map.Entry<K, V> entry) {
            this((Comparable) entry.getKey(), entry.getValue());
        }

        private boolean c(Object obj, Object obj2) {
            return obj == null ? obj2 == null : obj.equals(obj2);
        }

        /* renamed from: a */
        public int compareTo(j1<K, V>.e eVar) {
            return getKey().compareTo(eVar.getKey());
        }

        /* renamed from: d */
        public K getKey() {
            return this.f5099a;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            if (!c(this.f5099a, entry.getKey()) || !c(this.f5100b, entry.getValue())) {
                return false;
            }
            return true;
        }

        public V getValue() {
            return this.f5100b;
        }

        public int hashCode() {
            K k10 = this.f5099a;
            int i10 = 0;
            int hashCode = k10 == null ? 0 : k10.hashCode();
            V v10 = this.f5100b;
            if (v10 != null) {
                i10 = v10.hashCode();
            }
            return hashCode ^ i10;
        }

        public V setValue(V v10) {
            j1.this.g();
            V v11 = this.f5100b;
            this.f5100b = v10;
            return v11;
        }

        public String toString() {
            return this.f5099a + "=" + this.f5100b;
        }

        e(K k10, V v10) {
            this.f5099a = k10;
            this.f5100b = v10;
        }
    }

    private class g extends AbstractSet<Map.Entry<K, V>> {
        private g() {
        }

        /* renamed from: b */
        public boolean add(Map.Entry<K, V> entry) {
            if (contains(entry)) {
                return false;
            }
            j1.this.put((Comparable) entry.getKey(), entry.getValue());
            return true;
        }

        public void clear() {
            j1.this.clear();
        }

        public boolean contains(Object obj) {
            Map.Entry entry = (Map.Entry) obj;
            Object obj2 = j1.this.get(entry.getKey());
            Object value = entry.getValue();
            if (obj2 == value || (obj2 != null && obj2.equals(value))) {
                return true;
            }
            return false;
        }

        public Iterator<Map.Entry<K, V>> iterator() {
            return new f(j1.this, (a) null);
        }

        public boolean remove(Object obj) {
            Map.Entry entry = (Map.Entry) obj;
            if (!contains(entry)) {
                return false;
            }
            j1.this.remove(entry.getKey());
            return true;
        }

        public int size() {
            return j1.this.size();
        }

        /* synthetic */ g(j1 j1Var, a aVar) {
            this();
        }
    }

    /* synthetic */ j1(int i10, a aVar) {
        this(i10);
    }

    private int f(K k10) {
        int size = this.f5087b.size() - 1;
        if (size >= 0) {
            int compareTo = k10.compareTo(this.f5087b.get(size).getKey());
            if (compareTo > 0) {
                return -(size + 2);
            }
            if (compareTo == 0) {
                return size;
            }
        }
        int i10 = 0;
        while (i10 <= size) {
            int i11 = (i10 + size) / 2;
            int compareTo2 = k10.compareTo(this.f5087b.get(i11).getKey());
            if (compareTo2 < 0) {
                size = i11 - 1;
            } else if (compareTo2 <= 0) {
                return i11;
            } else {
                i10 = i11 + 1;
            }
        }
        return -(i10 + 1);
    }

    /* access modifiers changed from: private */
    public void g() {
        if (this.f5089d) {
            throw new UnsupportedOperationException();
        }
    }

    private void i() {
        g();
        if (this.f5087b.isEmpty() && !(this.f5087b instanceof ArrayList)) {
            this.f5087b = new ArrayList(this.f5086a);
        }
    }

    private SortedMap<K, V> n() {
        g();
        if (this.f5088c.isEmpty() && !(this.f5088c instanceof TreeMap)) {
            TreeMap treeMap = new TreeMap();
            this.f5088c = treeMap;
            TreeMap treeMap2 = treeMap;
            this.f5091f = treeMap.descendingMap();
        }
        return (SortedMap) this.f5088c;
    }

    static <FieldDescriptorType extends u.b<FieldDescriptorType>> j1<FieldDescriptorType, Object> q(int i10) {
        return new a(i10);
    }

    /* access modifiers changed from: private */
    public V s(int i10) {
        g();
        V value = this.f5087b.remove(i10).getValue();
        if (!this.f5088c.isEmpty()) {
            Iterator it = n().entrySet().iterator();
            this.f5087b.add(new e(this, (Map.Entry) it.next()));
            it.remove();
        }
        return value;
    }

    public void clear() {
        g();
        if (!this.f5087b.isEmpty()) {
            this.f5087b.clear();
        }
        if (!this.f5088c.isEmpty()) {
            this.f5088c.clear();
        }
    }

    public boolean containsKey(Object obj) {
        Comparable comparable = (Comparable) obj;
        if (f(comparable) >= 0 || this.f5088c.containsKey(comparable)) {
            return true;
        }
        return false;
    }

    public Set<Map.Entry<K, V>> entrySet() {
        if (this.f5090e == null) {
            this.f5090e = new g(this, (a) null);
        }
        return this.f5090e;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j1)) {
            return super.equals(obj);
        }
        j1 j1Var = (j1) obj;
        int size = size();
        if (size != j1Var.size()) {
            return false;
        }
        int k10 = k();
        if (k10 != j1Var.k()) {
            return entrySet().equals(j1Var.entrySet());
        }
        for (int i10 = 0; i10 < k10; i10++) {
            if (!j(i10).equals(j1Var.j(i10))) {
                return false;
            }
        }
        if (k10 != size) {
            return this.f5088c.equals(j1Var.f5088c);
        }
        return true;
    }

    public V get(Object obj) {
        Comparable comparable = (Comparable) obj;
        int f10 = f(comparable);
        if (f10 >= 0) {
            return this.f5087b.get(f10).getValue();
        }
        return this.f5088c.get(comparable);
    }

    /* access modifiers changed from: package-private */
    public Set<Map.Entry<K, V>> h() {
        if (this.f5092g == null) {
            this.f5092g = new c(this, (a) null);
        }
        return this.f5092g;
    }

    public int hashCode() {
        int k10 = k();
        int i10 = 0;
        for (int i11 = 0; i11 < k10; i11++) {
            i10 += this.f5087b.get(i11).hashCode();
        }
        if (l() > 0) {
            return i10 + this.f5088c.hashCode();
        }
        return i10;
    }

    public Map.Entry<K, V> j(int i10) {
        return this.f5087b.get(i10);
    }

    public int k() {
        return this.f5087b.size();
    }

    public int l() {
        return this.f5088c.size();
    }

    public Iterable<Map.Entry<K, V>> m() {
        if (this.f5088c.isEmpty()) {
            return d.b();
        }
        return this.f5088c.entrySet();
    }

    public boolean o() {
        return this.f5089d;
    }

    public void p() {
        Map<K, V> map;
        Map<K, V> map2;
        if (!this.f5089d) {
            if (this.f5088c.isEmpty()) {
                map = Collections.emptyMap();
            } else {
                map = Collections.unmodifiableMap(this.f5088c);
            }
            this.f5088c = map;
            if (this.f5091f.isEmpty()) {
                map2 = Collections.emptyMap();
            } else {
                map2 = Collections.unmodifiableMap(this.f5091f);
            }
            this.f5091f = map2;
            this.f5089d = true;
        }
    }

    /* renamed from: r */
    public V put(K k10, V v10) {
        g();
        int f10 = f(k10);
        if (f10 >= 0) {
            return this.f5087b.get(f10).setValue(v10);
        }
        i();
        int i10 = -(f10 + 1);
        if (i10 >= this.f5086a) {
            return n().put(k10, v10);
        }
        int size = this.f5087b.size();
        int i11 = this.f5086a;
        if (size == i11) {
            e remove = this.f5087b.remove(i11 - 1);
            n().put(remove.getKey(), remove.getValue());
        }
        this.f5087b.add(i10, new e(k10, v10));
        return null;
    }

    public V remove(Object obj) {
        g();
        Comparable comparable = (Comparable) obj;
        int f10 = f(comparable);
        if (f10 >= 0) {
            return s(f10);
        }
        if (this.f5088c.isEmpty()) {
            return null;
        }
        return this.f5088c.remove(comparable);
    }

    public int size() {
        return this.f5087b.size() + this.f5088c.size();
    }

    private class b implements Iterator<Map.Entry<K, V>> {

        /* renamed from: a  reason: collision with root package name */
        private int f5093a;

        /* renamed from: b  reason: collision with root package name */
        private Iterator<Map.Entry<K, V>> f5094b;

        private b() {
            this.f5093a = j1.this.f5087b.size();
        }

        private Iterator<Map.Entry<K, V>> a() {
            if (this.f5094b == null) {
                this.f5094b = j1.this.f5091f.entrySet().iterator();
            }
            return this.f5094b;
        }

        /* renamed from: b */
        public Map.Entry<K, V> next() {
            if (a().hasNext()) {
                return (Map.Entry) a().next();
            }
            List b10 = j1.this.f5087b;
            int i10 = this.f5093a - 1;
            this.f5093a = i10;
            return (Map.Entry) b10.get(i10);
        }

        public boolean hasNext() {
            int i10 = this.f5093a;
            return (i10 > 0 && i10 <= j1.this.f5087b.size()) || a().hasNext();
        }

        public void remove() {
            throw new UnsupportedOperationException();
        }

        /* synthetic */ b(j1 j1Var, a aVar) {
            this();
        }
    }

    private class f implements Iterator<Map.Entry<K, V>> {

        /* renamed from: a  reason: collision with root package name */
        private int f5102a;

        /* renamed from: b  reason: collision with root package name */
        private boolean f5103b;

        /* renamed from: c  reason: collision with root package name */
        private Iterator<Map.Entry<K, V>> f5104c;

        private f() {
            this.f5102a = -1;
        }

        private Iterator<Map.Entry<K, V>> a() {
            if (this.f5104c == null) {
                this.f5104c = j1.this.f5088c.entrySet().iterator();
            }
            return this.f5104c;
        }

        /* renamed from: b */
        public Map.Entry<K, V> next() {
            this.f5103b = true;
            int i10 = this.f5102a + 1;
            this.f5102a = i10;
            if (i10 < j1.this.f5087b.size()) {
                return (Map.Entry) j1.this.f5087b.get(this.f5102a);
            }
            return (Map.Entry) a().next();
        }

        public boolean hasNext() {
            if (this.f5102a + 1 < j1.this.f5087b.size()) {
                return true;
            }
            if (j1.this.f5088c.isEmpty() || !a().hasNext()) {
                return false;
            }
            return true;
        }

        public void remove() {
            if (this.f5103b) {
                this.f5103b = false;
                j1.this.g();
                if (this.f5102a < j1.this.f5087b.size()) {
                    j1 j1Var = j1.this;
                    int i10 = this.f5102a;
                    this.f5102a = i10 - 1;
                    Object unused = j1Var.s(i10);
                    return;
                }
                a().remove();
                return;
            }
            throw new IllegalStateException("remove() was called before next()");
        }

        /* synthetic */ f(j1 j1Var, a aVar) {
            this();
        }
    }

    private j1(int i10) {
        this.f5086a = i10;
        this.f5087b = Collections.emptyList();
        this.f5088c = Collections.emptyMap();
        this.f5091f = Collections.emptyMap();
    }
}
