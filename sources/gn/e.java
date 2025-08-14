package gn;

import kotlin.reflect.d;
import org.jetbrains.annotations.NotNull;

public abstract class e<K, T> extends a<K, T> {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private c<T> f41725a;

    protected e(@NotNull c<T> cVar) {
        this.f41725a = cVar;
    }

    /* access modifiers changed from: protected */
    @NotNull
    public final c<T> b() {
        return this.f41725a;
    }

    /* access modifiers changed from: protected */
    public final void d(@NotNull d<? extends K> dVar, @NotNull T t10) {
        int d10 = c().d(dVar);
        int b10 = this.f41725a.b();
        if (b10 != 0) {
            if (b10 == 1) {
                o oVar = (o) this.f41725a;
                if (oVar.d() == d10) {
                    this.f41725a = new o(t10, d10);
                    return;
                }
                d dVar2 = new d();
                this.f41725a = dVar2;
                dVar2.c(oVar.d(), oVar.e());
            }
            this.f41725a.c(d10, t10);
            return;
        }
        this.f41725a = new o(t10, d10);
    }

    public e() {
        this(i.f41738a);
    }
}
