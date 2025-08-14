package xl;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import nm.b;
import nm.c;
import nm.i;
import org.jetbrains.annotations.NotNull;
import sk.y;

public final class m {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final m f46845a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private static final Map<b, b> f46846b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private static final Map<c, c> f46847c;

    static {
        m mVar = new m();
        f46845a = mVar;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        f46846b = linkedHashMap;
        i iVar = i.f44081a;
        mVar.c(iVar.l(), mVar.a("java.util.ArrayList", "java.util.LinkedList"));
        mVar.c(iVar.n(), mVar.a("java.util.HashSet", "java.util.TreeSet", "java.util.LinkedHashSet"));
        mVar.c(iVar.m(), mVar.a("java.util.HashMap", "java.util.TreeMap", "java.util.LinkedHashMap", "java.util.concurrent.ConcurrentHashMap", "java.util.concurrent.ConcurrentSkipListMap"));
        mVar.c(b.m(new c("java.util.function.Function")), mVar.a("java.util.function.UnaryOperator"));
        mVar.c(b.m(new c("java.util.function.BiFunction")), mVar.a("java.util.function.BinaryOperator"));
        ArrayList arrayList = new ArrayList(linkedHashMap.size());
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            arrayList.add(y.a(((b) entry.getKey()).b(), ((b) entry.getValue()).b()));
        }
        f46847c = n0.t(arrayList);
    }

    private m() {
    }

    private final List<b> a(String... strArr) {
        ArrayList arrayList = new ArrayList(strArr.length);
        for (String cVar : strArr) {
            arrayList.add(b.m(new c(cVar)));
        }
        return arrayList;
    }

    private final void c(b bVar, List<b> list) {
        Map<b, b> map = f46846b;
        for (T next : list) {
            b bVar2 = (b) next;
            map.put(next, bVar);
        }
    }

    public final c b(@NotNull c cVar) {
        return f46847c.get(cVar);
    }
}
