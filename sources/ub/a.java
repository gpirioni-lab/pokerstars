package ub;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000\u0014\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0001\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\u001a\u0012\u0010\u0003\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\u0000\u001a\u0010\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0000¨\u0006\u0007"}, d2 = {"", "any", "", "b", "", "message", "a", "messaging_release"}, k = 2, mv = {1, 6, 0})
public final class a {
    @NotNull
    public static final Void a(@NotNull String str) {
        throw new b(str);
    }

    @NotNull
    public static final Void b(Object obj) {
        Class<?> cls;
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Type of ");
        if (obj != null) {
            cls = obj.getClass();
        } else {
            cls = null;
        }
        sb2.append(cls);
        sb2.append(" is not supported");
        throw new b(sb2.toString());
    }
}
