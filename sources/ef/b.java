package ef;

import b5.d;
import b5.i;
import df.a;
import f5.f;
import java.util.List;
import org.jetbrains.annotations.NotNull;

public final class b implements b5.b<a.c> {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final b f38286a = new b();
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private static final List<String> f38287b = q.e(TtmlNode.ATTR_ID);

    private b() {
    }

    @NotNull
    /* renamed from: b */
    public a.c a(@NotNull f fVar, @NotNull i iVar) {
        String str = null;
        while (fVar.N0(f38287b) == 0) {
            str = d.f8042a.a(fVar, iVar);
        }
        return new a.c(str);
    }
}
