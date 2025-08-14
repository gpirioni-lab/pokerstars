package ln;

import kotlin.Unit;
import org.jetbrains.annotations.NotNull;
import sk.t;
import sk.u;

final class q2<T> extends f2 {
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private final p<T> f43822e;

    public q2(@NotNull p<? super T> pVar) {
        this.f43822e = pVar;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        v((Throwable) obj);
        return Unit.f39065a;
    }

    public void v(Throwable th2) {
        Object j02 = w().j0();
        if (j02 instanceof c0) {
            p<T> pVar = this.f43822e;
            t.a aVar = t.f39789b;
            pVar.resumeWith(t.b(u.a(((c0) j02).f43726a)));
            return;
        }
        p<T> pVar2 = this.f43822e;
        t.a aVar2 = t.f39789b;
        pVar2.resumeWith(t.b(h2.h(j02)));
    }
}
