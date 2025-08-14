package org.apache.commons.collections4.map;

import java.util.AbstractCollection;
import java.util.AbstractMap;
import java.util.AbstractSet;
import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;

public class AbstractHashedMap<K, V> extends AbstractMap<K, V> {

    /* renamed from: i  reason: collision with root package name */
    protected static final Object f44658i = new Object();

    /* renamed from: a  reason: collision with root package name */
    transient float f44659a;

    /* renamed from: b  reason: collision with root package name */
    transient int f44660b;

    /* renamed from: c  reason: collision with root package name */
    transient c<K, V>[] f44661c;

    /* renamed from: d  reason: collision with root package name */
    transient int f44662d;

    /* renamed from: e  reason: collision with root package name */
    transient int f44663e;

    /* renamed from: f  reason: collision with root package name */
    transient a<K, V> f44664f;

    /* renamed from: g  reason: collision with root package name */
    transient f<K> f44665g;

    /* renamed from: h  reason: collision with root package name */
    transient h<V> f44666h;

    protected static class a<K, V> extends AbstractSet<Map.Entry<K, V>> {

        /* renamed from: a  reason: collision with root package name */
        private final AbstractHashedMap<K, V> f44667a;

        protected a(AbstractHashedMap<K, V> abstractHashedMap) {
            this.f44667a = abstractHashedMap;
        }

        public void clear() {
            this.f44667a.clear();
        }

        public boolean contains(Object obj) {
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            c<K, V> n10 = this.f44667a.n(entry.getKey());
            if (n10 == null || !n10.equals(entry)) {
                return false;
            }
            return true;
        }

        public Iterator<Map.Entry<K, V>> iterator() {
            return this.f44667a.i();
        }

        public boolean remove(Object obj) {
            if (!(obj instanceof Map.Entry) || !contains(obj)) {
                return false;
            }
            this.f44667a.remove(((Map.Entry) obj).getKey());
            return true;
        }

        public int size() {
            return this.f44667a.size();
        }
    }

    protected static class b<K, V> extends d<K, V> implements Iterator<Map.Entry<K, V>> {
        protected b(AbstractHashedMap<K, V> abstractHashedMap) {
            super(abstractHashedMap);
        }

        /* renamed from: c */
        public Map.Entry<K, V> next() {
            return super.b();
        }
    }

    protected static class c<K, V> implements Map.Entry<K, V> {

        /* renamed from: a  reason: collision with root package name */
        protected c<K, V> f44668a;

        /* renamed from: b  reason: collision with root package name */
        protected int f44669b;

        /* renamed from: c  reason: collision with root package name */
        protected Object f44670c;

        /* renamed from: d  reason: collision with root package name */
        protected Object f44671d;

        protected c(c<K, V> cVar, int i10, Object obj, V v10) {
            this.f44668a = cVar;
            this.f44669b = i10;
            this.f44670c = obj;
            this.f44671d = v10;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            if (getKey() != null ? getKey().equals(entry.getKey()) : entry.getKey() == null) {
                if (getValue() == null) {
                    if (entry.getValue() == null) {
                        return true;
                    }
                } else if (getValue().equals(entry.getValue())) {
                    return true;
                }
            }
            return false;
        }

        public K getKey() {
            K k10 = this.f44670c;
            if (k10 == AbstractHashedMap.f44658i) {
                return null;
            }
            return k10;
        }

        public V getValue() {
            return this.f44671d;
        }

        public int hashCode() {
            int i10;
            int i11 = 0;
            if (getKey() == null) {
                i10 = 0;
            } else {
                i10 = getKey().hashCode();
            }
            if (getValue() != null) {
                i11 = getValue().hashCode();
            }
            return i10 ^ i11;
        }

        public V setValue(V v10) {
            V v11 = this.f44671d;
            this.f44671d = v10;
            return v11;
        }

        public String toString() {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(getKey());
            sb2.append('=');
            sb2.append(getValue());
            return sb2.toString();
        }
    }

    protected static abstract class d<K, V> {

        /* renamed from: a  reason: collision with root package name */
        private final AbstractHashedMap<K, V> f44672a;

        /* renamed from: b  reason: collision with root package name */
        private int f44673b;

        /* renamed from: c  reason: collision with root package name */
        private c<K, V> f44674c;

        /* renamed from: d  reason: collision with root package name */
        private c<K, V> f44675d;

        /* renamed from: e  reason: collision with root package name */
        private int f44676e;

        protected d(AbstractHashedMap<K, V> abstractHashedMap) {
            this.f44672a = abstractHashedMap;
            c<K, V>[] cVarArr = abstractHashedMap.f44661c;
            int length = cVarArr.length;
            c<K, V> cVar = null;
            while (length > 0 && cVar == null) {
                length--;
                cVar = cVarArr[length];
            }
            this.f44675d = cVar;
            this.f44673b = length;
            this.f44676e = abstractHashedMap.f44663e;
        }

        /* access modifiers changed from: protected */
        public c<K, V> a() {
            return this.f44674c;
        }

        /* access modifiers changed from: protected */
        public c<K, V> b() {
            AbstractHashedMap<K, V> abstractHashedMap = this.f44672a;
            if (abstractHashedMap.f44663e == this.f44676e) {
                c<K, V> cVar = this.f44675d;
                if (cVar != null) {
                    c<K, V>[] cVarArr = abstractHashedMap.f44661c;
                    int i10 = this.f44673b;
                    c<K, V> cVar2 = cVar.f44668a;
                    while (cVar2 == null && i10 > 0) {
                        i10--;
                        cVar2 = cVarArr[i10];
                    }
                    this.f44675d = cVar2;
                    this.f44673b = i10;
                    this.f44674c = cVar;
                    return cVar;
                }
                throw new NoSuchElementException("No next() entry in the iteration");
            }
            throw new ConcurrentModificationException();
        }

        public boolean hasNext() {
            return this.f44675d != null;
        }

        public void remove() {
            c<K, V> cVar = this.f44674c;
            if (cVar != null) {
                AbstractHashedMap<K, V> abstractHashedMap = this.f44672a;
                if (abstractHashedMap.f44663e == this.f44676e) {
                    abstractHashedMap.remove(cVar.getKey());
                    this.f44674c = null;
                    this.f44676e = this.f44672a.f44663e;
                    return;
                }
                throw new ConcurrentModificationException();
            }
            throw new IllegalStateException("remove() can only be called once after next()");
        }

        public String toString() {
            if (this.f44674c == null) {
                return "Iterator[]";
            }
            return "Iterator[" + this.f44674c.getKey() + "=" + this.f44674c.getValue() + "]";
        }
    }

    protected static class e<K, V> extends d<K, V> implements eo.a<K, V> {
        protected e(AbstractHashedMap<K, V> abstractHashedMap) {
            super(abstractHashedMap);
        }

        public V getValue() {
            c a10 = a();
            if (a10 != null) {
                return a10.getValue();
            }
            throw new IllegalStateException("getValue() can only be called after next() and before remove()");
        }

        public K next() {
            return super.b().getKey();
        }
    }

    protected static class f<K> extends AbstractSet<K> {

        /* renamed from: a  reason: collision with root package name */
        private final AbstractHashedMap<K, ?> f44677a;

        protected f(AbstractHashedMap<K, ?> abstractHashedMap) {
            this.f44677a = abstractHashedMap;
        }

        public void clear() {
            this.f44677a.clear();
        }

        public boolean contains(Object obj) {
            return this.f44677a.containsKey(obj);
        }

        public Iterator<K> iterator() {
            return this.f44677a.j();
        }

        public boolean remove(Object obj) {
            boolean containsKey = this.f44677a.containsKey(obj);
            this.f44677a.remove(obj);
            return containsKey;
        }

        public int size() {
            return this.f44677a.size();
        }
    }

    protected static class g<K> extends d<K, Object> implements Iterator<K> {
        protected g(AbstractHashedMap<K, ?> abstractHashedMap) {
            super(abstractHashedMap);
        }

        public K next() {
            return super.b().getKey();
        }
    }

    protected static class h<V> extends AbstractCollection<V> {

        /* renamed from: a  reason: collision with root package name */
        private final AbstractHashedMap<?, V> f44678a;

        protected h(AbstractHashedMap<?, V> abstractHashedMap) {
            this.f44678a = abstractHashedMap;
        }

        public void clear() {
            this.f44678a.clear();
        }

        public boolean contains(Object obj) {
            return this.f44678a.containsValue(obj);
        }

        public Iterator<V> iterator() {
            return this.f44678a.k();
        }

        public int size() {
            return this.f44678a.size();
        }
    }

    protected static class i<V> extends d<Object, V> implements Iterator<V> {
        protected i(AbstractHashedMap<?, V> abstractHashedMap) {
            super(abstractHashedMap);
        }

        public V next() {
            return super.b().getValue();
        }
    }

    protected AbstractHashedMap() {
    }

    private void _putAll(Map<? extends K, ? extends V> map) {
        int size = map.size();
        if (size != 0) {
            m(c((int) ((((float) (this.f44660b + size)) / this.f44659a) + 1.0f)));
            for (Map.Entry next : map.entrySet()) {
                put(next.getKey(), next.getValue());
            }
        }
    }

    /* access modifiers changed from: protected */
    public void a(c<K, V> cVar, int i10) {
        this.f44661c[i10] = cVar;
    }

    /* access modifiers changed from: protected */
    public void b(int i10, int i11, K k10, V v10) {
        this.f44663e++;
        a(h(this.f44661c[i10], i11, k10, v10), i10);
        this.f44660b++;
        e();
    }

    /* access modifiers changed from: protected */
    public int c(int i10) {
        if (i10 > 1073741824) {
            return 1073741824;
        }
        int i11 = 1;
        while (i11 < i10) {
            i11 <<= 1;
        }
        if (i11 > 1073741824) {
            return 1073741824;
        }
        return i11;
    }

    public void clear() {
        this.f44663e++;
        c<K, V>[] cVarArr = this.f44661c;
        for (int length = cVarArr.length - 1; length >= 0; length--) {
            cVarArr[length] = null;
        }
        this.f44660b = 0;
    }

    public boolean containsKey(Object obj) {
        Object g10 = g(obj);
        int o10 = o(g10);
        c<K, V>[] cVarArr = this.f44661c;
        for (c<K, V> cVar = cVarArr[p(o10, cVarArr.length)]; cVar != null; cVar = cVar.f44668a) {
            if (cVar.f44669b == o10 && r(g10, cVar.f44670c)) {
                return true;
            }
        }
        return false;
    }

    public boolean containsValue(Object obj) {
        if (obj == null) {
            for (c<K, V> cVar : this.f44661c) {
                while (cVar != null) {
                    if (cVar.getValue() == null) {
                        return true;
                    }
                    cVar = cVar.f44668a;
                }
            }
        } else {
            for (c<K, V> cVar2 : this.f44661c) {
                while (cVar2 != null) {
                    if (s(obj, cVar2.getValue())) {
                        return true;
                    }
                    cVar2 = cVar2.f44668a;
                }
            }
        }
        return false;
    }

    /* access modifiers changed from: protected */
    public int d(int i10, float f10) {
        return (int) (((float) i10) * f10);
    }

    /* access modifiers changed from: protected */
    public void e() {
        int length;
        if (this.f44660b >= this.f44662d && (length = this.f44661c.length * 2) <= 1073741824) {
            m(length);
        }
    }

    public Set<Map.Entry<K, V>> entrySet() {
        if (this.f44664f == null) {
            this.f44664f = new a<>(this);
        }
        return this.f44664f;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Map)) {
            return false;
        }
        Map map = (Map) obj;
        if (map.size() != size()) {
            return false;
        }
        eo.a t10 = t();
        while (t10.hasNext()) {
            try {
                Object next = t10.next();
                Object value = t10.getValue();
                if (value == null) {
                    if (map.get(next) != null || !map.containsKey(next)) {
                        return false;
                    }
                } else if (!value.equals(map.get(next))) {
                    return false;
                }
            } catch (ClassCastException | NullPointerException unused) {
                return false;
            }
        }
        return true;
    }

    /* access modifiers changed from: protected */
    /* renamed from: f */
    public AbstractHashedMap<K, V> clone() {
        try {
            AbstractHashedMap<K, V> abstractHashedMap = (AbstractHashedMap) super.clone();
            abstractHashedMap.f44661c = new c[this.f44661c.length];
            abstractHashedMap.f44664f = null;
            abstractHashedMap.f44665g = null;
            abstractHashedMap.f44666h = null;
            abstractHashedMap.f44663e = 0;
            abstractHashedMap.f44660b = 0;
            abstractHashedMap.q();
            abstractHashedMap.putAll(this);
            return abstractHashedMap;
        } catch (CloneNotSupportedException unused) {
            throw new InternalError();
        }
    }

    /* access modifiers changed from: protected */
    public Object g(Object obj) {
        return obj == null ? f44658i : obj;
    }

    public V get(Object obj) {
        Object g10 = g(obj);
        int o10 = o(g10);
        c<K, V>[] cVarArr = this.f44661c;
        for (c<K, V> cVar = cVarArr[p(o10, cVarArr.length)]; cVar != null; cVar = cVar.f44668a) {
            if (cVar.f44669b == o10 && r(g10, cVar.f44670c)) {
                return cVar.getValue();
            }
        }
        return null;
    }

    /* access modifiers changed from: protected */
    public c<K, V> h(c<K, V> cVar, int i10, K k10, V v10) {
        return new c<>(cVar, i10, g(k10), v10);
    }

    public int hashCode() {
        Iterator i10 = i();
        int i11 = 0;
        while (i10.hasNext()) {
            i11 += ((Map.Entry) i10.next()).hashCode();
        }
        return i11;
    }

    /* access modifiers changed from: protected */
    public Iterator<Map.Entry<K, V>> i() {
        if (size() == 0) {
            return fo.c.a();
        }
        return new b(this);
    }

    public boolean isEmpty() {
        return this.f44660b == 0;
    }

    /* access modifiers changed from: protected */
    public Iterator<K> j() {
        if (size() == 0) {
            return fo.c.a();
        }
        return new g(this);
    }

    /* access modifiers changed from: protected */
    public Iterator<V> k() {
        if (size() == 0) {
            return fo.c.a();
        }
        return new i(this);
    }

    public Set<K> keySet() {
        if (this.f44665g == null) {
            this.f44665g = new f<>(this);
        }
        return this.f44665g;
    }

    /* access modifiers changed from: protected */
    public void l(c<K, V> cVar) {
        cVar.f44668a = null;
        cVar.f44670c = null;
        cVar.f44671d = null;
    }

    /* access modifiers changed from: protected */
    public void m(int i10) {
        c<K, V>[] cVarArr = this.f44661c;
        int length = cVarArr.length;
        if (i10 > length) {
            if (this.f44660b == 0) {
                this.f44662d = d(i10, this.f44659a);
                this.f44661c = new c[i10];
                return;
            }
            c<K, V>[] cVarArr2 = new c[i10];
            this.f44663e++;
            for (int i11 = length - 1; i11 >= 0; i11--) {
                c<K, V> cVar = cVarArr[i11];
                if (cVar != null) {
                    cVarArr[i11] = null;
                    while (true) {
                        c<K, V> cVar2 = cVar.f44668a;
                        int p10 = p(cVar.f44669b, i10);
                        cVar.f44668a = cVarArr2[p10];
                        cVarArr2[p10] = cVar;
                        if (cVar2 == null) {
                            break;
                        }
                        cVar = cVar2;
                    }
                }
            }
            this.f44662d = d(i10, this.f44659a);
            this.f44661c = cVarArr2;
        }
    }

    /* access modifiers changed from: protected */
    public c<K, V> n(Object obj) {
        Object g10 = g(obj);
        int o10 = o(g10);
        c<K, V>[] cVarArr = this.f44661c;
        for (c<K, V> cVar = cVarArr[p(o10, cVarArr.length)]; cVar != null; cVar = cVar.f44668a) {
            if (cVar.f44669b == o10 && r(g10, cVar.f44670c)) {
                return cVar;
            }
        }
        return null;
    }

    /* access modifiers changed from: protected */
    public int o(Object obj) {
        int hashCode = obj.hashCode();
        int i10 = hashCode + (~(hashCode << 9));
        int i11 = i10 ^ (i10 >>> 14);
        int i12 = i11 + (i11 << 4);
        return i12 ^ (i12 >>> 10);
    }

    /* access modifiers changed from: protected */
    public int p(int i10, int i11) {
        return i10 & (i11 - 1);
    }

    public V put(K k10, V v10) {
        Object g10 = g(k10);
        int o10 = o(g10);
        int p10 = p(o10, this.f44661c.length);
        c<K, V> cVar = this.f44661c[p10];
        while (cVar != null) {
            if (cVar.f44669b != o10 || !r(g10, cVar.f44670c)) {
                cVar = cVar.f44668a;
            } else {
                V value = cVar.getValue();
                x(cVar, v10);
                return value;
            }
        }
        b(p10, o10, k10, v10);
        return null;
    }

    public void putAll(Map<? extends K, ? extends V> map) {
        _putAll(map);
    }

    /* access modifiers changed from: protected */
    public void q() {
    }

    /* access modifiers changed from: protected */
    public boolean r(Object obj, Object obj2) {
        return obj == obj2 || obj.equals(obj2);
    }

    public V remove(Object obj) {
        Object g10 = g(obj);
        int o10 = o(g10);
        int p10 = p(o10, this.f44661c.length);
        c<K, V> cVar = this.f44661c[p10];
        c<K, V> cVar2 = null;
        while (cVar != null) {
            if (cVar.f44669b != o10 || !r(g10, cVar.f44670c)) {
                cVar2 = cVar;
                cVar = cVar.f44668a;
            } else {
                V value = cVar.getValue();
                w(cVar, p10, cVar2);
                return value;
            }
        }
        return null;
    }

    /* access modifiers changed from: protected */
    public boolean s(Object obj, Object obj2) {
        return obj == obj2 || obj.equals(obj2);
    }

    public int size() {
        return this.f44660b;
    }

    public eo.a<K, V> t() {
        if (this.f44660b == 0) {
            return fo.d.a();
        }
        return new e(this);
    }

    public String toString() {
        if (size() == 0) {
            return "{}";
        }
        StringBuilder sb2 = new StringBuilder(size() * 32);
        sb2.append('{');
        eo.a t10 = t();
        boolean hasNext = t10.hasNext();
        while (hasNext) {
            Object next = t10.next();
            Object value = t10.getValue();
            if (next == this) {
                next = "(this Map)";
            }
            sb2.append(next);
            sb2.append('=');
            if (value == this) {
                value = "(this Map)";
            }
            sb2.append(value);
            hasNext = t10.hasNext();
            if (hasNext) {
                sb2.append(',');
                sb2.append(' ');
            }
        }
        sb2.append('}');
        return sb2.toString();
    }

    /* access modifiers changed from: protected */
    public void v(c<K, V> cVar, int i10, c<K, V> cVar2) {
        if (cVar2 == null) {
            this.f44661c[i10] = cVar.f44668a;
        } else {
            cVar2.f44668a = cVar.f44668a;
        }
    }

    public Collection<V> values() {
        if (this.f44666h == null) {
            this.f44666h = new h<>(this);
        }
        return this.f44666h;
    }

    /* access modifiers changed from: protected */
    public void w(c<K, V> cVar, int i10, c<K, V> cVar2) {
        this.f44663e++;
        v(cVar, i10, cVar2);
        this.f44660b--;
        l(cVar);
    }

    /* access modifiers changed from: protected */
    public void x(c<K, V> cVar, V v10) {
        cVar.setValue(v10);
    }
}
