package c5;

import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000\u0010\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\u001a\u001a\u0010\u0004\u001a\u0004\u0018\u00010\u0002*\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u0003\u001a\u00020\u0002¨\u0006\u0005"}, d2 = {"", "Lc5/e;", "", "name", "a", "apollo-api"}, k = 2, mv = {1, 5, 1})
public final class f {
    public static final String a(@NotNull List<e> list, @NotNull String str) {
        T t10;
        Iterator<T> it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                t10 = null;
                break;
            }
            t10 = it.next();
            if (r.B(((e) t10).a(), str, true)) {
                break;
            }
        }
        e eVar = (e) t10;
        if (eVar != null) {
            return eVar.b();
        }
        return null;
    }
}
