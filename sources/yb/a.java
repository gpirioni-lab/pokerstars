package yb;

import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J \u0010\u0006\u001a\u00020\u00052\u0016\b\u0002\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0002H&¨\u0006\u0007"}, d2 = {"Lyb/a;", "", "", "", "args", "", "execute", "monitoring_release"}, k = 1, mv = {1, 6, 0})
public interface a {

    @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
    /* renamed from: yb.a$a  reason: collision with other inner class name */
    public static final class C0449a {
        public static /* synthetic */ void a(a aVar, Map map, int i10, Object obj) {
            if (obj == null) {
                if ((i10 & 1) != 0) {
                    map = new HashMap();
                }
                aVar.execute(map);
                return;
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: execute");
        }
    }

    void execute(@NotNull Map<String, ? extends Object> map);
}
