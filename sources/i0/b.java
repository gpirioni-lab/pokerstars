package i0;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;

public class b<K, V> implements Iterable<Map.Entry<K, V>> {

    /* renamed from: a  reason: collision with root package name */
    c<K, V> f11630a;

    /* renamed from: b  reason: collision with root package name */
    private c<K, V> f11631b;

    /* renamed from: c  reason: collision with root package name */
    private final WeakHashMap<f<K, V>, Boolean> f11632c = new WeakHashMap<>();

    /* renamed from: d  reason: collision with root package name */
    private int f11633d = 0;

    static class a<K, V> extends e<K, V> {
        a(c<K, V> cVar, c<K, V> cVar2) {
            super(cVar, cVar2);
        }

        /* access modifiers changed from: package-private */
        public c<K, V> b(c<K, V> cVar) {
            return cVar.f11637d;
        }

        /* access modifiers changed from: package-private */
        public c<K, V> c(c<K, V> cVar) {
            return cVar.f11636c;
        }
    }

    /* renamed from: i0.b$b  reason: collision with other inner class name */
    private static class C0150b<K, V> extends e<K, V> {
        C0150b(c<K, V> cVar, c<K, V> cVar2) {
            super(cVar, cVar2);
        }

        /* access modifiers changed from: package-private */
        public c<K, V> b(c<K, V> cVar) {
            return cVar.f11636c;
        }

        /* access modifiers changed from: package-private */
        public c<K, V> c(c<K, V> cVar) {
            return cVar.f11637d;
        }
    }

    static class c<K, V> implements Map.Entry<K, V> {
        @NonNull

        /* renamed from: a  reason: collision with root package name */
        final K f11634a;
        @NonNull

        /* renamed from: b  reason: collision with root package name */
        final V f11635b;

        /* renamed from: c  reason: collision with root package name */
        c<K, V> f11636c;

        /* renamed from: d  reason: collision with root package name */
        c<K, V> f11637d;

        c(@NonNull K k10, @NonNull V v10) {
            this.f11634a = k10;
            this.f11635b = v10;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            if (!this.f11634a.equals(cVar.f11634a) || !this.f11635b.equals(cVar.f11635b)) {
                return false;
            }
            return true;
        }

        @NonNull
        public K getKey() {
            return this.f11634a;
        }

        @NonNull
        public V getValue() {
            return this.f11635b;
        }

        public int hashCode() {
            return this.f11634a.hashCode() ^ this.f11635b.hashCode();
        }

        public V setValue(V v10) {
            throw new UnsupportedOperationException("An entry modification is not supported");
        }

        public String toString() {
            return this.f11634a + "=" + this.f11635b;
        }
    }

    public class d extends f<K, V> implements Iterator<Map.Entry<K, V>> {

        /* renamed from: a  reason: collision with root package name */
        private c<K, V> f11638a;

        /* renamed from: b  reason: collision with root package name */
        private boolean f11639b = true;

        d() {
        }

        /* access modifiers changed from: package-private */
        public void a(@NonNull c<K, V> cVar) {
            boolean z10;
            c<K, V> cVar2 = this.f11638a;
            if (cVar == cVar2) {
                c<K, V> cVar3 = cVar2.f11637d;
                this.f11638a = cVar3;
                if (cVar3 == null) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                this.f11639b = z10;
            }
        }

        /* renamed from: b */
        public Map.Entry<K, V> next() {
            c<K, V> cVar;
            if (this.f11639b) {
                this.f11639b = false;
                this.f11638a = b.this.f11630a;
            } else {
                c<K, V> cVar2 = this.f11638a;
                if (cVar2 != null) {
                    cVar = cVar2.f11636c;
                } else {
                    cVar = null;
                }
                this.f11638a = cVar;
            }
            return this.f11638a;
        }

        public boolean hasNext() {
            if (!this.f11639b) {
                c<K, V> cVar = this.f11638a;
                if (cVar == null || cVar.f11636c == null) {
                    return false;
                }
                return true;
            } else if (b.this.f11630a != null) {
                return true;
            } else {
                return false;
            }
        }
    }

    private static abstract class e<K, V> extends f<K, V> implements Iterator<Map.Entry<K, V>> {

        /* renamed from: a  reason: collision with root package name */
        c<K, V> f11641a;

        /* renamed from: b  reason: collision with root package name */
        c<K, V> f11642b;

        e(c<K, V> cVar, c<K, V> cVar2) {
            this.f11641a = cVar2;
            this.f11642b = cVar;
        }

        private c<K, V> e() {
            c<K, V> cVar = this.f11642b;
            c<K, V> cVar2 = this.f11641a;
            if (cVar == cVar2 || cVar2 == null) {
                return null;
            }
            return c(cVar);
        }

        public void a(@NonNull c<K, V> cVar) {
            if (this.f11641a == cVar && cVar == this.f11642b) {
                this.f11642b = null;
                this.f11641a = null;
            }
            c<K, V> cVar2 = this.f11641a;
            if (cVar2 == cVar) {
                this.f11641a = b(cVar2);
            }
            if (this.f11642b == cVar) {
                this.f11642b = e();
            }
        }

        /* access modifiers changed from: package-private */
        public abstract c<K, V> b(c<K, V> cVar);

        /* access modifiers changed from: package-private */
        public abstract c<K, V> c(c<K, V> cVar);

        /* renamed from: d */
        public Map.Entry<K, V> next() {
            c<K, V> cVar = this.f11642b;
            this.f11642b = e();
            return cVar;
        }

        public boolean hasNext() {
            return this.f11642b != null;
        }
    }

    public static abstract class f<K, V> {
        /* access modifiers changed from: package-private */
        public abstract void a(@NonNull c<K, V> cVar);
    }

    @Nullable
    public Map.Entry<K, V> b() {
        return this.f11630a;
    }

    /* access modifiers changed from: protected */
    @Nullable
    public c<K, V> c(K k10) {
        c<K, V> cVar = this.f11630a;
        while (cVar != null && !cVar.f11634a.equals(k10)) {
            cVar = cVar.f11636c;
        }
        return cVar;
    }

    @NonNull
    public b<K, V>.d d() {
        b<K, V>.d dVar = new d();
        this.f11632c.put(dVar, Boolean.FALSE);
        return dVar;
    }

    @NonNull
    public Iterator<Map.Entry<K, V>> descendingIterator() {
        C0150b bVar = new C0150b(this.f11631b, this.f11630a);
        this.f11632c.put(bVar, Boolean.FALSE);
        return bVar;
    }

    @Nullable
    public Map.Entry<K, V> e() {
        return this.f11631b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        if (size() != bVar.size()) {
            return false;
        }
        Iterator it = iterator();
        Iterator it2 = bVar.iterator();
        while (it.hasNext() && it2.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            Object next = it2.next();
            if ((entry == null && next != null) || (entry != null && !entry.equals(next))) {
                return false;
            }
        }
        if (it.hasNext() || it2.hasNext()) {
            return false;
        }
        return true;
    }

    /* access modifiers changed from: package-private */
    public c<K, V> f(@NonNull K k10, @NonNull V v10) {
        c<K, V> cVar = new c<>(k10, v10);
        this.f11633d++;
        c<K, V> cVar2 = this.f11631b;
        if (cVar2 == null) {
            this.f11630a = cVar;
            this.f11631b = cVar;
            return cVar;
        }
        cVar2.f11636c = cVar;
        cVar.f11637d = cVar2;
        this.f11631b = cVar;
        return cVar;
    }

    public V g(@NonNull K k10, @NonNull V v10) {
        c c10 = c(k10);
        if (c10 != null) {
            return c10.f11635b;
        }
        f(k10, v10);
        return null;
    }

    public V h(@NonNull K k10) {
        c c10 = c(k10);
        if (c10 == null) {
            return null;
        }
        this.f11633d--;
        if (!this.f11632c.isEmpty()) {
            for (f<K, V> a10 : this.f11632c.keySet()) {
                a10.a(c10);
            }
        }
        c<K, V> cVar = c10.f11637d;
        if (cVar != null) {
            cVar.f11636c = c10.f11636c;
        } else {
            this.f11630a = c10.f11636c;
        }
        c<K, V> cVar2 = c10.f11636c;
        if (cVar2 != null) {
            cVar2.f11637d = cVar;
        } else {
            this.f11631b = cVar;
        }
        c10.f11636c = null;
        c10.f11637d = null;
        return c10.f11635b;
    }

    public int hashCode() {
        Iterator it = iterator();
        int i10 = 0;
        while (it.hasNext()) {
            i10 += ((Map.Entry) it.next()).hashCode();
        }
        return i10;
    }

    @NonNull
    public Iterator<Map.Entry<K, V>> iterator() {
        a aVar = new a(this.f11630a, this.f11631b);
        this.f11632c.put(aVar, Boolean.FALSE);
        return aVar;
    }

    public int size() {
        return this.f11633d;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("[");
        Iterator it = iterator();
        while (it.hasNext()) {
            sb2.append(((Map.Entry) it.next()).toString());
            if (it.hasNext()) {
                sb2.append(", ");
            }
        }
        sb2.append("]");
        return sb2.toString();
    }
}
