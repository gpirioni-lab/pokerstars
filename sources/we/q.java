package we;

import java.util.Map;
import org.jetbrains.annotations.NotNull;

public final class q {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final q f28763a = new q();

    private q() {
    }

    /* JADX WARNING: Code restructure failed: missing block: B:1:0x0002, code lost:
        r0 = kotlin.collections.z.v0(r0);
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final <E> E a(java.util.List<? extends E> r0, E r1) {
        /*
            if (r0 == 0) goto L_0x000a
            java.lang.Object r0 = kotlin.collections.z.v0(r0)
            if (r0 != 0) goto L_0x0009
            goto L_0x000a
        L_0x0009:
            r1 = r0
        L_0x000a:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: we.q.a(java.util.List, java.lang.Object):java.lang.Object");
    }

    public static final <K, V> V b(@NotNull Map<K, ? extends V> map, K k10) {
        V v10 = map.get(k10);
        return v10 == null ? z.g0(map.values()) : v10;
    }
}
