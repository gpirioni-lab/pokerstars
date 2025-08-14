package kotlin.reflect.jvm.internal.impl.protobuf;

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
import kotlin.reflect.jvm.internal.impl.protobuf.h;

class v<K extends Comparable<K>, V> extends AbstractMap<K, V> {

    /* renamed from: a  reason: collision with root package name */
    private final int f42764a;
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public List<v<K, V>.c> f42765b;
    /* access modifiers changed from: private */

    /* renamed from: c  reason: collision with root package name */
    public Map<K, V> f42766c;

    /* renamed from: d  reason: collision with root package name */
    private boolean f42767d;

    /* renamed from: e  reason: collision with root package name */
    private volatile v<K, V>.e f42768e;

    static class a extends v<FieldDescriptorType, Object> {
        a(int i10) {
            super(i10, (a) null);
        }

        public void m() {
            if (!l()) {
                for (int i10 = 0; i10 < i(); i10++) {
                    Map.Entry h10 = h(i10);
                    if (((h.b) h10.getKey()).isRepeated()) {
                        h10.setValue(Collections.unmodifiableList((List) h10.getValue()));
                    }
                }
                for (Map.Entry entry : j()) {
                    if (((h.b) entry.getKey()).isRepeated()) {
                        entry.setValue(Collections.unmodifiableList((List) entry.getValue()));
                    }
                }
            }
            v.super.m();
        }

        public /* bridge */ /* synthetic */ Object put(Object obj, Object obj2) {
            return v.super.o((h.b) obj, obj2);
        }
    }

    private static class b {
        /* access modifiers changed from: private */

        /* renamed from: a  reason: collision with root package name */
        public static final Iterator<Object> f42769a = new a();

        /* renamed from: b  reason: collision with root package name */
        private static final Iterable<Object> f42770b = new C0783b();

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

        /* renamed from: kotlin.reflect.jvm.internal.impl.protobuf.v$b$b  reason: collision with other inner class name */
        static class C0783b implements Iterable<Object> {
            C0783b() {
            }

            public Iterator<Object> iterator() {
                return b.f42769a;
            }
        }

        static <T> Iterable<T> b() {
            return f42770b;
        }
    }

    private class c implements Comparable<v<K, V>.c>, Map.Entry<K, V> {

        /* renamed from: a  reason: collision with root package name */
        private final K f42771a;

        /* renamed from: b  reason: collision with root package name */
        private V f42772b;

        c(v vVar, Map.Entry<K, V> entry) {
            this((Comparable) entry.getKey(), entry.getValue());
        }

        private boolean c(Object obj, Object obj2) {
            return obj == null ? obj2 == null : obj.equals(obj2);
        }

        /* renamed from: a */
        public int compareTo(v<K, V>.c cVar) {
            return getKey().compareTo(cVar.getKey());
        }

        /* renamed from: d */
        public K getKey() {
            return this.f42771a;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            if (!c(this.f42771a, entry.getKey()) || !c(this.f42772b, entry.getValue())) {
                return false;
            }
            return true;
        }

        public V getValue() {
            return this.f42772b;
        }

        public int hashCode() {
            K k10 = this.f42771a;
            int i10 = 0;
            int hashCode = k10 == null ? 0 : k10.hashCode();
            V v10 = this.f42772b;
            if (v10 != null) {
                i10 = v10.hashCode();
            }
            return hashCode ^ i10;
        }

        public V setValue(V v10) {
            v.this.f();
            V v11 = this.f42772b;
            this.f42772b = v10;
            return v11;
        }

        public String toString() {
            String valueOf = String.valueOf(this.f42771a);
            String valueOf2 = String.valueOf(this.f42772b);
            StringBuilder sb2 = new StringBuilder(valueOf.length() + 1 + valueOf2.length());
            sb2.append(valueOf);
            sb2.append("=");
            sb2.append(valueOf2);
            return sb2.toString();
        }

        c(K k10, V v10) {
            this.f42771a = k10;
            this.f42772b = v10;
        }
    }

    private class e extends AbstractSet<Map.Entry<K, V>> {
        private e() {
        }

        /* renamed from: b */
        public boolean add(Map.Entry<K, V> entry) {
            if (contains(entry)) {
                return false;
            }
            v.this.o((Comparable) entry.getKey(), entry.getValue());
            return true;
        }

        public void clear() {
            v.this.clear();
        }

        public boolean contains(Object obj) {
            Map.Entry entry = (Map.Entry) obj;
            Object obj2 = v.this.get(entry.getKey());
            Object value = entry.getValue();
            if (obj2 == value || (obj2 != null && obj2.equals(value))) {
                return true;
            }
            return false;
        }

        public Iterator<Map.Entry<K, V>> iterator() {
            return new d(v.this, (a) null);
        }

        public boolean remove(Object obj) {
            Map.Entry entry = (Map.Entry) obj;
            if (!contains(entry)) {
                return false;
            }
            v.this.remove(entry.getKey());
            return true;
        }

        public int size() {
            return v.this.size();
        }

        /* synthetic */ e(v vVar, a aVar) {
            this();
        }
    }

    /* synthetic */ v(int i10, a aVar) {
        this(i10);
    }

    private int e(K k10) {
        int size = this.f42765b.size() - 1;
        if (size >= 0) {
            int compareTo = k10.compareTo(this.f42765b.get(size).getKey());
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
            int compareTo2 = k10.compareTo(this.f42765b.get(i11).getKey());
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
    public void f() {
        if (this.f42767d) {
            throw new UnsupportedOperationException();
        }
    }

    private void g() {
        f();
        if (this.f42765b.isEmpty() && !(this.f42765b instanceof ArrayList)) {
            this.f42765b = new ArrayList(this.f42764a);
        }
    }

    private SortedMap<K, V> k() {
        f();
        if (this.f42766c.isEmpty() && !(this.f42766c instanceof TreeMap)) {
            this.f42766c = new TreeMap();
        }
        return (SortedMap) this.f42766c;
    }

    static <FieldDescriptorType extends h.b<FieldDescriptorType>> v<FieldDescriptorType, Object> n(int i10) {
        return new a(i10);
    }

    /* access modifiers changed from: private */
    public V p(int i10) {
        f();
        V value = this.f42765b.remove(i10).getValue();
        if (!this.f42766c.isEmpty()) {
            Iterator it = k().entrySet().iterator();
            this.f42765b.add(new c(this, (Map.Entry) it.next()));
            it.remove();
        }
        return value;
    }

    public void clear() {
        f();
        if (!this.f42765b.isEmpty()) {
            this.f42765b.clear();
        }
        if (!this.f42766c.isEmpty()) {
            this.f42766c.clear();
        }
    }

    public boolean containsKey(Object obj) {
        Comparable comparable = (Comparable) obj;
        if (e(comparable) >= 0 || this.f42766c.containsKey(comparable)) {
            return true;
        }
        return false;
    }

    public Set<Map.Entry<K, V>> entrySet() {
        if (this.f42768e == null) {
            this.f42768e = new e(this, (a) null);
        }
        return this.f42768e;
    }

    public V get(Object obj) {
        Comparable comparable = (Comparable) obj;
        int e10 = e(comparable);
        if (e10 >= 0) {
            return this.f42765b.get(e10).getValue();
        }
        return this.f42766c.get(comparable);
    }

    public Map.Entry<K, V> h(int i10) {
        return this.f42765b.get(i10);
    }

    public int i() {
        return this.f42765b.size();
    }

    public Iterable<Map.Entry<K, V>> j() {
        return this.f42766c.isEmpty() ? b.b() : this.f42766c.entrySet();
    }

    public boolean l() {
        return this.f42767d;
    }

    public void m() {
        Map<K, V> map;
        if (!this.f42767d) {
            if (this.f42766c.isEmpty()) {
                map = Collections.emptyMap();
            } else {
                map = Collections.unmodifiableMap(this.f42766c);
            }
            this.f42766c = map;
            this.f42767d = true;
        }
    }

    public V o(K k10, V v10) {
        f();
        int e10 = e(k10);
        if (e10 >= 0) {
            return this.f42765b.get(e10).setValue(v10);
        }
        g();
        int i10 = -(e10 + 1);
        if (i10 >= this.f42764a) {
            return k().put(k10, v10);
        }
        int size = this.f42765b.size();
        int i11 = this.f42764a;
        if (size == i11) {
            c remove = this.f42765b.remove(i11 - 1);
            k().put(remove.getKey(), remove.getValue());
        }
        this.f42765b.add(i10, new c(k10, v10));
        return null;
    }

    public V remove(Object obj) {
        f();
        Comparable comparable = (Comparable) obj;
        int e10 = e(comparable);
        if (e10 >= 0) {
            return p(e10);
        }
        if (this.f42766c.isEmpty()) {
            return null;
        }
        return this.f42766c.remove(comparable);
    }

    public int size() {
        return this.f42765b.size() + this.f42766c.size();
    }

    private class d implements Iterator<Map.Entry<K, V>> {

        /* renamed from: a  reason: collision with root package name */
        private int f42774a;

        /* renamed from: b  reason: collision with root package name */
        private boolean f42775b;

        /* renamed from: c  reason: collision with root package name */
        private Iterator<Map.Entry<K, V>> f42776c;

        private d() {
            this.f42774a = -1;
        }

        private Iterator<Map.Entry<K, V>> a() {
            if (this.f42776c == null) {
                this.f42776c = v.this.f42766c.entrySet().iterator();
            }
            return this.f42776c;
        }

        /* renamed from: b */
        public Map.Entry<K, V> next() {
            this.f42775b = true;
            int i10 = this.f42774a + 1;
            this.f42774a = i10;
            if (i10 < v.this.f42765b.size()) {
                return (Map.Entry) v.this.f42765b.get(this.f42774a);
            }
            return (Map.Entry) a().next();
        }

        public boolean hasNext() {
            return this.f42774a + 1 < v.this.f42765b.size() || a().hasNext();
        }

        public void remove() {
            if (this.f42775b) {
                this.f42775b = false;
                v.this.f();
                if (this.f42774a < v.this.f42765b.size()) {
                    v vVar = v.this;
                    int i10 = this.f42774a;
                    this.f42774a = i10 - 1;
                    Object unused = vVar.p(i10);
                    return;
                }
                a().remove();
                return;
            }
            throw new IllegalStateException("remove() was called before next()");
        }

        /* synthetic */ d(v vVar, a aVar) {
            this();
        }
    }

    private v(int i10) {
        this.f42764a = i10;
        this.f42765b = Collections.emptyList();
        this.f42766c = Collections.emptyMap();
    }
}
