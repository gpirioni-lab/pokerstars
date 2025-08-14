package androidx.collection;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.Collection;
import java.util.Map;
import java.util.Set;

public class a<K, V> extends g<K, V> implements Map<K, V> {
    @Nullable

    /* renamed from: h  reason: collision with root package name */
    f<K, V> f3186h;

    /* renamed from: androidx.collection.a$a  reason: collision with other inner class name */
    class C0029a extends f<K, V> {
        C0029a() {
        }

        /* access modifiers changed from: protected */
        public void a() {
            a.this.clear();
        }

        /* access modifiers changed from: protected */
        public Object b(int i10, int i11) {
            return a.this.f3227b[(i10 << 1) + i11];
        }

        /* access modifiers changed from: protected */
        public Map<K, V> c() {
            return a.this;
        }

        /* access modifiers changed from: protected */
        public int d() {
            return a.this.f3228c;
        }

        /* access modifiers changed from: protected */
        public int e(Object obj) {
            return a.this.f(obj);
        }

        /* access modifiers changed from: protected */
        public int f(Object obj) {
            return a.this.h(obj);
        }

        /* access modifiers changed from: protected */
        public void g(K k10, V v10) {
            a.this.put(k10, v10);
        }

        /* access modifiers changed from: protected */
        public void h(int i10) {
            a.this.k(i10);
        }

        /* access modifiers changed from: protected */
        public V i(int i10, V v10) {
            return a.this.l(i10, v10);
        }
    }

    public a() {
    }

    private f<K, V> n() {
        if (this.f3186h == null) {
            this.f3186h = new C0029a();
        }
        return this.f3186h;
    }

    public Set<Map.Entry<K, V>> entrySet() {
        return n().l();
    }

    public Set<K> keySet() {
        return n().m();
    }

    public boolean o(@NonNull Collection<?> collection) {
        return f.p(this, collection);
    }

    public void putAll(Map<? extends K, ? extends V> map) {
        c(this.f3228c + map.size());
        for (Map.Entry next : map.entrySet()) {
            put(next.getKey(), next.getValue());
        }
    }

    public Collection<V> values() {
        return n().n();
    }

    public a(int i10) {
        super(i10);
    }

    public a(g gVar) {
        super(gVar);
    }
}
