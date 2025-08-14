package ao;

import ao.v;
import java.lang.annotation.Annotation;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.p;
import kotlinx.serialization.descriptors.f;
import org.jetbrains.annotations.NotNull;
import wn.k;
import zn.q;

@Metadata(bv = {}, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\u001a\u0018\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001*\u00020\u0000H\u0000\u001a\u001c\u0010\b\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002H\u0000\u001a&\u0010\n\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u00022\b\b\u0002\u0010\t\u001a\u00020\u0002H\u0000\"2\u0010\u0011\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00010\u000b8\u0000X\u0004¢\u0006\u0012\n\u0004\b\u0004\u0010\f\u0012\u0004\b\u000f\u0010\u0010\u001a\u0004\b\r\u0010\u000e¨\u0006\u0012"}, d2 = {"Lkotlinx/serialization/descriptors/f;", "", "", "", "a", "Lzn/a;", "json", "name", "d", "suffix", "e", "Lao/v$a;", "Lao/v$a;", "c", "()Lao/v$a;", "getJsonAlternativeNamesKey$annotations", "()V", "JsonAlternativeNamesKey", "kotlinx-serialization-json"}, k = 2, mv = {1, 7, 1})
public final class c0 {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private static final v.a<Map<String, Integer>> f41176a = new v.a<>();

    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    /* synthetic */ class a extends p implements Function0<Map<String, ? extends Integer>> {
        a(Object obj) {
            super(0, obj, c0.class, "buildAlternativeNamesMap", "buildAlternativeNamesMap(Lkotlinx/serialization/descriptors/SerialDescriptor;)Ljava/util/Map;", 1);
        }

        @NotNull
        /* renamed from: j */
        public final Map<String, Integer> invoke() {
            return c0.a((f) this.receiver);
        }
    }

    @NotNull
    public static final Map<String, Integer> a(@NotNull f fVar) {
        String[] names;
        int d10 = fVar.d();
        Map<String, Integer> map = null;
        for (int i10 = 0; i10 < d10; i10++) {
            List<Annotation> f10 = fVar.f(i10);
            ArrayList arrayList = new ArrayList();
            for (T next : f10) {
                if (next instanceof q) {
                    arrayList.add(next);
                }
            }
            q qVar = (q) z.J0(arrayList);
            if (!(qVar == null || (names = qVar.names()) == null)) {
                for (String str : names) {
                    if (map == null) {
                        map = u.a(fVar.d());
                    }
                    b(map, fVar, str, i10);
                }
            }
        }
        if (map == null) {
            return n0.i();
        }
        return map;
    }

    private static final void b(Map<String, Integer> map, f fVar, String str, int i10) {
        if (!map.containsKey(str)) {
            map.put(str, Integer.valueOf(i10));
            return;
        }
        throw new a0("The suggested name '" + str + "' for property " + fVar.e(i10) + " is already one of the names for property " + fVar.e(((Number) n0.j(map, str)).intValue()) + " in " + fVar);
    }

    @NotNull
    public static final v.a<Map<String, Integer>> c() {
        return f41176a;
    }

    public static final int d(@NotNull f fVar, @NotNull zn.a aVar, @NotNull String str) {
        int c10 = fVar.c(str);
        if (c10 != -3 || !aVar.f().j()) {
            return c10;
        }
        Integer num = (Integer) ((Map) zn.v.a(aVar).b(fVar, f41176a, new a(fVar))).get(str);
        if (num != null) {
            return num.intValue();
        }
        return -3;
    }

    public static final int e(@NotNull f fVar, @NotNull zn.a aVar, @NotNull String str, @NotNull String str2) {
        int d10 = d(fVar, aVar, str);
        if (d10 != -3) {
            return d10;
        }
        throw new k(fVar.h() + " does not contain element with name '" + str + '\'' + str2);
    }

    public static /* synthetic */ int f(f fVar, zn.a aVar, String str, String str2, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            str2 = "";
        }
        return e(fVar, aVar, str, str2);
    }
}
