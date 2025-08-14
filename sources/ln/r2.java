package ln;

import kotlin.Unit;
import kotlin.coroutines.d;
import org.jetbrains.annotations.NotNull;
import sk.t;

final class r2 extends f2 {
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private final d<Unit> f43826e;

    public r2(@NotNull d<? super Unit> dVar) {
        this.f43826e = dVar;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        v((Throwable) obj);
        return Unit.f39065a;
    }

    public void v(Throwable th2) {
        d<Unit> dVar = this.f43826e;
        t.a aVar = t.f39789b;
        dVar.resumeWith(t.b(Unit.f39065a));
    }
}
