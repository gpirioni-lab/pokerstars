package f5;

import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u001a\u0014\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001¨\u0006\u0005"}, d2 = {"Lf5/g;", "", "value", "", "a", "apollo-api"}, k = 2, mv = {1, 5, 1})
public final class b {
    public static final void a(@NotNull g gVar, Object obj) {
        if (obj == null) {
            gVar.R0();
        } else if (obj instanceof Map) {
            gVar.f();
            for (Map.Entry entry : ((Map) obj).entrySet()) {
                Object key = entry.getKey();
                Object value = entry.getValue();
                gVar.i0(String.valueOf(key));
                a(gVar, value);
            }
            gVar.j();
        } else if (obj instanceof List) {
            gVar.i();
            for (Object a10 : (Iterable) obj) {
                a(gVar, a10);
            }
            gVar.h();
        } else if (obj instanceof Boolean) {
            gVar.M(((Boolean) obj).booleanValue());
        } else if (obj instanceof Integer) {
            gVar.s(((Number) obj).intValue());
        } else if (obj instanceof Long) {
            gVar.r(((Number) obj).longValue());
        } else if (obj instanceof Double) {
            gVar.w(((Number) obj).doubleValue());
        } else if (obj instanceof e) {
            gVar.I0((e) obj);
        } else if (obj instanceof String) {
            gVar.s0((String) obj);
        } else {
            throw new IllegalStateException(("Cannot write " + obj + " to Json").toString());
        }
    }
}
