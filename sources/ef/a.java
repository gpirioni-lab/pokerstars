package ef;

import b5.b;
import b5.d;
import b5.i;
import df.a;
import f5.f;
import java.util.List;
import org.jetbrains.annotations.NotNull;

public final class a implements b<a.b> {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final a f38284a = new a();
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private static final List<String> f38285b = q.e("getLargePrizeNotifications");

    private a() {
    }

    @NotNull
    /* renamed from: b */
    public a.b a(@NotNull f fVar, @NotNull i iVar) {
        a.c cVar = null;
        while (fVar.N0(f38285b) == 0) {
            cVar = (a.c) d.d(b.f38286a, false, 1, (Object) null).a(fVar, iVar);
        }
        return new a.b(cVar);
    }
}
