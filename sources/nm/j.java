package nm;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import org.bouncycastle.pqc.math.linearalgebra.Matrix;
import org.jetbrains.annotations.NotNull;
import sk.y;

public final class j {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private static final c f44133a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private static final c f44134b;

    static {
        c cVar = new c("java.lang");
        f44133a = cVar;
        f44134b = cVar.c(f.m("annotation"));
    }

    /* access modifiers changed from: private */
    public static final b k(String str) {
        return new b(i.f44081a.b(), f.m(str));
    }

    /* access modifiers changed from: private */
    public static final b l(String str) {
        return new b(i.f44081a.f(), f.m(str));
    }

    /* access modifiers changed from: private */
    public static final b m(String str) {
        return new b(i.f44081a.c(), f.m(str));
    }

    /* access modifiers changed from: private */
    public static final b n(String str) {
        return new b(i.f44081a.d(), f.m(str));
    }

    /* access modifiers changed from: private */
    public static final b o(String str) {
        return new b(i.f44081a.e(), f.m(str));
    }

    /* access modifiers changed from: private */
    public static final <K, V> Map<V, K> p(Map<K, ? extends V> map) {
        Set<Map.Entry<K, ? extends V>> entrySet = map.entrySet();
        LinkedHashMap linkedHashMap = new LinkedHashMap(m.d(m0.e(s.u(entrySet, 10)), 16));
        for (Map.Entry entry : entrySet) {
            Pair a10 = y.a(entry.getValue(), entry.getKey());
            linkedHashMap.put(a10.c(), a10.d());
        }
        return linkedHashMap;
    }

    /* access modifiers changed from: private */
    public static final b q(f fVar) {
        i iVar = i.f44081a;
        c h10 = iVar.a().h();
        return new b(h10, f.m(fVar.g() + iVar.a().j().g()));
    }

    /* access modifiers changed from: private */
    public static final b r(String str) {
        return new b(i.f44081a.g(), f.m(str));
    }

    /* access modifiers changed from: private */
    public static final b s(String str) {
        return new b(i.f44081a.h(), f.m(str));
    }

    /* access modifiers changed from: private */
    public static final b t(b bVar) {
        c f10 = i.f44081a.f();
        return new b(f10, f.m(Matrix.MATRIX_TYPE_RANDOM_UT + bVar.j().g()));
    }
}
