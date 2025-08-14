package n6;

import androidx.collection.a;
import androidx.collection.g;

public final class b<K, V> extends a<K, V> {

    /* renamed from: i  reason: collision with root package name */
    private int f12934i;

    public void clear() {
        this.f12934i = 0;
        super.clear();
    }

    public int hashCode() {
        if (this.f12934i == 0) {
            this.f12934i = super.hashCode();
        }
        return this.f12934i;
    }

    public void j(g<? extends K, ? extends V> gVar) {
        this.f12934i = 0;
        super.j(gVar);
    }

    public V k(int i10) {
        this.f12934i = 0;
        return super.k(i10);
    }

    public V l(int i10, V v10) {
        this.f12934i = 0;
        return super.l(i10, v10);
    }

    public V put(K k10, V v10) {
        this.f12934i = 0;
        return super.put(k10, v10);
    }
}
