package v5;

import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import v5.l;

class g<K extends l, V> {

    /* renamed from: a  reason: collision with root package name */
    private final a<K, V> f15889a = new a<>();

    /* renamed from: b  reason: collision with root package name */
    private final Map<K, a<K, V>> f15890b = new HashMap();

    private static class a<K, V> {

        /* renamed from: a  reason: collision with root package name */
        final K f15891a;

        /* renamed from: b  reason: collision with root package name */
        private List<V> f15892b;

        /* renamed from: c  reason: collision with root package name */
        a<K, V> f15893c;

        /* renamed from: d  reason: collision with root package name */
        a<K, V> f15894d;

        a() {
            this((Object) null);
        }

        public void a(V v10) {
            if (this.f15892b == null) {
                this.f15892b = new ArrayList();
            }
            this.f15892b.add(v10);
        }

        @Nullable
        public V b() {
            int c10 = c();
            if (c10 > 0) {
                return this.f15892b.remove(c10 - 1);
            }
            return null;
        }

        public int c() {
            List<V> list = this.f15892b;
            if (list != null) {
                return list.size();
            }
            return 0;
        }

        a(K k10) {
            this.f15894d = this;
            this.f15893c = this;
            this.f15891a = k10;
        }
    }

    g() {
    }

    private void b(a<K, V> aVar) {
        e(aVar);
        a<K, V> aVar2 = this.f15889a;
        aVar.f15894d = aVar2;
        aVar.f15893c = aVar2.f15893c;
        g(aVar);
    }

    private void c(a<K, V> aVar) {
        e(aVar);
        a<K, V> aVar2 = this.f15889a;
        aVar.f15894d = aVar2.f15894d;
        aVar.f15893c = aVar2;
        g(aVar);
    }

    private static <K, V> void e(a<K, V> aVar) {
        a<K, V> aVar2 = aVar.f15894d;
        aVar2.f15893c = aVar.f15893c;
        aVar.f15893c.f15894d = aVar2;
    }

    private static <K, V> void g(a<K, V> aVar) {
        aVar.f15893c.f15894d = aVar;
        aVar.f15894d.f15893c = aVar;
    }

    @Nullable
    public V a(K k10) {
        a aVar = this.f15890b.get(k10);
        if (aVar == null) {
            aVar = new a(k10);
            this.f15890b.put(k10, aVar);
        } else {
            k10.a();
        }
        b(aVar);
        return aVar.b();
    }

    public void d(K k10, V v10) {
        a aVar = this.f15890b.get(k10);
        if (aVar == null) {
            aVar = new a(k10);
            c(aVar);
            this.f15890b.put(k10, aVar);
        } else {
            k10.a();
        }
        aVar.a(v10);
    }

    @Nullable
    public V f() {
        for (a<K, V> aVar = this.f15889a.f15894d; !aVar.equals(this.f15889a); aVar = aVar.f15894d) {
            V b10 = aVar.b();
            if (b10 != null) {
                return b10;
            }
            e(aVar);
            this.f15890b.remove(aVar.f15891a);
            ((l) aVar.f15891a).a();
        }
        return null;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("GroupedLinkedMap( ");
        boolean z10 = false;
        for (a<K, V> aVar = this.f15889a.f15893c; !aVar.equals(this.f15889a); aVar = aVar.f15893c) {
            z10 = true;
            sb2.append('{');
            sb2.append(aVar.f15891a);
            sb2.append(':');
            sb2.append(aVar.c());
            sb2.append("}, ");
        }
        if (z10) {
            sb2.delete(sb2.length() - 2, sb2.length());
        }
        sb2.append(" )");
        return sb2.toString();
    }
}
