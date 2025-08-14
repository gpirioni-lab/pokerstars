package xl;

import gm.x;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.t;
import org.jetbrains.annotations.NotNull;
import pl.y;
import tm.c;
import xl.i0;

public final class f extends i0 {
    @NotNull

    /* renamed from: n  reason: collision with root package name */
    public static final f f46814n = new f();

    static final class a extends t implements Function1<pl.b, Boolean> {

        /* renamed from: l  reason: collision with root package name */
        public static final a f46815l = new a();

        a() {
            super(1);
        }

        @NotNull
        /* renamed from: a */
        public final Boolean invoke(@NotNull pl.b bVar) {
            return Boolean.valueOf(f.f46814n.j(bVar));
        }
    }

    static final class b extends t implements Function1<pl.b, Boolean> {

        /* renamed from: l  reason: collision with root package name */
        public static final b f46816l = new b();

        b() {
            super(1);
        }

        @NotNull
        /* renamed from: a */
        public final Boolean invoke(@NotNull pl.b bVar) {
            return Boolean.valueOf((bVar instanceof y) && f.f46814n.j(bVar));
        }
    }

    private f() {
    }

    /* access modifiers changed from: private */
    public final boolean j(pl.b bVar) {
        return z.X(i0.f46827a.e(), x.d(bVar));
    }

    public static final y k(@NotNull y yVar) {
        if (!f46814n.l(yVar.getName())) {
            return null;
        }
        return (y) c.f(yVar, false, a.f46815l, 1, (Object) null);
    }

    public static final i0.b m(@NotNull pl.b bVar) {
        pl.b f10;
        String d10;
        i0.a aVar = i0.f46827a;
        if (!aVar.d().contains(bVar.getName()) || (f10 = c.f(bVar, false, b.f46816l, 1, (Object) null)) == null || (d10 = x.d(f10)) == null) {
            return null;
        }
        return aVar.l(d10);
    }

    public final boolean l(@NotNull nm.f fVar) {
        return i0.f46827a.d().contains(fVar);
    }
}
