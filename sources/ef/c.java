package ef;

import b5.b;
import b5.d;
import b5.i;
import df.b;
import f5.f;
import java.util.List;
import org.jetbrains.annotations.NotNull;

public final class c implements b<b.C0659b> {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final c f38288a = new c();
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private static final List<String> f38289b = q.e("getUnreadNotifications");

    private c() {
    }

    @NotNull
    /* renamed from: b */
    public b.C0659b a(@NotNull f fVar, @NotNull i iVar) {
        List list = null;
        while (fVar.N0(f38289b) == 0) {
            list = d.a(d.d(d.f38290a, false, 1, (Object) null)).a(fVar, iVar);
        }
        return new b.C0659b(list);
    }
}
