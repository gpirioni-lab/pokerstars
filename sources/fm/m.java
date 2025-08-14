package fm;

import gm.z;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.IndexedValue;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;
import sk.y;
import um.e;

final class m {
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public final Map<String, k> f41577a = new LinkedHashMap();

    public final class a {
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        private final String f41578a;

        /* renamed from: fm.m$a$a  reason: collision with other inner class name */
        public final class C0746a {
            @NotNull

            /* renamed from: a  reason: collision with root package name */
            private final String f41580a;
            @NotNull

            /* renamed from: b  reason: collision with root package name */
            private final List<Pair<String, q>> f41581b = new ArrayList();
            @NotNull

            /* renamed from: c  reason: collision with root package name */
            private Pair<String, q> f41582c = y.a("V", null);

            public C0746a(@NotNull String str) {
                this.f41580a = str;
            }

            @NotNull
            public final Pair<String, k> a() {
                z zVar = z.f41716a;
                String b10 = a.this.b();
                String str = this.f41580a;
                List<Pair<String, q>> list = this.f41581b;
                ArrayList arrayList = new ArrayList(s.u(list, 10));
                for (Pair c10 : list) {
                    arrayList.add((String) c10.c());
                }
                String k10 = zVar.k(b10, zVar.j(str, arrayList, this.f41582c.c()));
                q d10 = this.f41582c.d();
                List<Pair<String, q>> list2 = this.f41581b;
                ArrayList arrayList2 = new ArrayList(s.u(list2, 10));
                for (Pair d11 : list2) {
                    arrayList2.add((q) d11.d());
                }
                return y.a(k10, new k(d10, arrayList2));
            }

            public final void b(@NotNull String str, @NotNull e... eVarArr) {
                boolean z10;
                q qVar;
                List<Pair<String, q>> list = this.f41581b;
                if (eVarArr.length == 0) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (z10) {
                    qVar = null;
                } else {
                    Iterable<IndexedValue> F0 = m.F0(eVarArr);
                    LinkedHashMap linkedHashMap = new LinkedHashMap(m.d(m0.e(s.u(F0, 10)), 16));
                    for (IndexedValue indexedValue : F0) {
                        linkedHashMap.put(Integer.valueOf(indexedValue.c()), (e) indexedValue.d());
                    }
                    qVar = new q(linkedHashMap);
                }
                list.add(y.a(str, qVar));
            }

            public final void c(@NotNull String str, @NotNull e... eVarArr) {
                Iterable<IndexedValue> F0 = m.F0(eVarArr);
                LinkedHashMap linkedHashMap = new LinkedHashMap(m.d(m0.e(s.u(F0, 10)), 16));
                for (IndexedValue indexedValue : F0) {
                    linkedHashMap.put(Integer.valueOf(indexedValue.c()), (e) indexedValue.d());
                }
                this.f41582c = y.a(str, new q(linkedHashMap));
            }

            public final void d(@NotNull e eVar) {
                this.f41582c = y.a(eVar.getDesc(), null);
            }
        }

        public a(@NotNull String str) {
            this.f41578a = str;
        }

        public final void a(@NotNull String str, @NotNull Function1<? super C0746a, Unit> function1) {
            Map a10 = m.this.f41577a;
            C0746a aVar = new C0746a(str);
            function1.invoke(aVar);
            Pair<String, k> a11 = aVar.a();
            a10.put(a11.c(), a11.d());
        }

        @NotNull
        public final String b() {
            return this.f41578a;
        }
    }

    @NotNull
    public final Map<String, k> b() {
        return this.f41577a;
    }
}
