package ef;

import b5.b;
import b5.i;
import df.b;
import f5.f;
import java.util.List;
import org.jetbrains.annotations.NotNull;

public final class d implements b<b.c> {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final d f38290a = new d();
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private static final List<String> f38291b = q.e(TtmlNode.ATTR_ID);

    private d() {
    }

    @NotNull
    /* renamed from: b */
    public b.c a(@NotNull f fVar, @NotNull i iVar) {
        String str = null;
        while (fVar.N0(f38291b) == 0) {
            str = b5.d.f8042a.a(fVar, iVar);
        }
        return new b.c(str);
    }
}
