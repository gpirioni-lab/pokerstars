package androidx.lifecycle;

import androidx.lifecycle.m;
import java.util.concurrent.CancellationException;
import ln.y1;
import org.jetbrains.annotations.NotNull;

public final class o {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final m f5964a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final m.b f5965b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final i f5966c;
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private final s f5967d;

    public o(@NotNull m mVar, @NotNull m.b bVar, @NotNull i iVar, @NotNull y1 y1Var) {
        this.f5964a = mVar;
        this.f5965b = bVar;
        this.f5966c = iVar;
        n nVar = new n(this, y1Var);
        this.f5967d = nVar;
        if (mVar.b() == m.b.DESTROYED) {
            y1.a.a(y1Var, (CancellationException) null, 1, (Object) null);
            b();
            return;
        }
        mVar.a(nVar);
    }

    /* access modifiers changed from: private */
    public static final void c(o oVar, y1 y1Var, v vVar, m.a aVar) {
        if (vVar.getLifecycle().b() == m.b.DESTROYED) {
            y1.a.a(y1Var, (CancellationException) null, 1, (Object) null);
            oVar.b();
        } else if (vVar.getLifecycle().b().compareTo(oVar.f5965b) < 0) {
            oVar.f5966c.h();
        } else {
            oVar.f5966c.i();
        }
    }

    public final void b() {
        this.f5964a.d(this.f5967d);
        this.f5966c.g();
    }
}
