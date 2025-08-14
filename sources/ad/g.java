package ad;

import com.nimbusds.jose.shaded.gson.e;
import com.nimbusds.jose.shaded.gson.i;
import com.nimbusds.jose.shaded.gson.n;
import com.nimbusds.jose.shaded.gson.u;
import com.nimbusds.jose.shaded.gson.v;
import ed.b;
import java.io.IOException;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Map;
import zc.c;
import zc.h;
import zc.l;

public final class g implements v {

    /* renamed from: a  reason: collision with root package name */
    private final c f19069a;

    /* renamed from: b  reason: collision with root package name */
    final boolean f19070b;

    private final class a<K, V> extends u<Map<K, V>> {

        /* renamed from: a  reason: collision with root package name */
        private final u<K> f19071a;

        /* renamed from: b  reason: collision with root package name */
        private final u<V> f19072b;

        /* renamed from: c  reason: collision with root package name */
        private final h<? extends Map<K, V>> f19073c;

        public a(e eVar, Type type, u<K> uVar, Type type2, u<V> uVar2, h<? extends Map<K, V>> hVar) {
            this.f19071a = new m(eVar, uVar, type);
            this.f19072b = new m(eVar, uVar2, type2);
            this.f19073c = hVar;
        }

        private String d(i iVar) {
            if (iVar.h()) {
                n d10 = iVar.d();
                if (d10.o()) {
                    return String.valueOf(d10.j());
                }
                if (d10.l()) {
                    return Boolean.toString(d10.i());
                }
                if (d10.q()) {
                    return d10.k();
                }
                throw new AssertionError();
            } else if (iVar.f()) {
                return "null";
            } else {
                throw new AssertionError();
            }
        }

        /* renamed from: e */
        public void c(b bVar, Map<K, V> map) throws IOException {
            boolean z10;
            if (map == null) {
                bVar.X();
            } else if (!g.this.f19070b) {
                bVar.g();
                for (Map.Entry next : map.entrySet()) {
                    bVar.V(String.valueOf(next.getKey()));
                    this.f19072b.c(bVar, next.getValue());
                }
                bVar.u();
            } else {
                ArrayList arrayList = new ArrayList(map.size());
                ArrayList arrayList2 = new ArrayList(map.size());
                int i10 = 0;
                boolean z11 = false;
                for (Map.Entry next2 : map.entrySet()) {
                    i b10 = this.f19071a.b(next2.getKey());
                    arrayList.add(b10);
                    arrayList2.add(next2.getValue());
                    if (b10.e() || b10.g()) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    z11 |= z10;
                }
                if (z11) {
                    bVar.d();
                    int size = arrayList.size();
                    while (i10 < size) {
                        bVar.d();
                        l.a((i) arrayList.get(i10), bVar);
                        this.f19072b.c(bVar, arrayList2.get(i10));
                        bVar.p();
                        i10++;
                    }
                    bVar.p();
                    return;
                }
                bVar.g();
                int size2 = arrayList.size();
                while (i10 < size2) {
                    bVar.V(d((i) arrayList.get(i10)));
                    this.f19072b.c(bVar, arrayList2.get(i10));
                    i10++;
                }
                bVar.u();
            }
        }
    }

    public g(c cVar, boolean z10) {
        this.f19069a = cVar;
        this.f19070b = z10;
    }

    private u<?> b(e eVar, Type type) {
        if (type == Boolean.TYPE || type == Boolean.class) {
            return n.f19124f;
        }
        return eVar.f(dd.a.b(type));
    }

    public <T> u<T> a(e eVar, dd.a<T> aVar) {
        Type d10 = aVar.d();
        Class<? super T> c10 = aVar.c();
        if (!Map.class.isAssignableFrom(c10)) {
            return null;
        }
        Type[] j10 = zc.b.j(d10, c10);
        return new a(eVar, j10[0], b(eVar, j10[0]), j10[1], eVar.f(dd.a.b(j10[1])), this.f19069a.b(aVar));
    }
}
