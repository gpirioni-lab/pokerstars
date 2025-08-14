package d4;

import androidx.core.view.n0;
import androidx.lifecycle.m;
import androidx.lifecycle.u;
import coil.memory.BaseRequestDelegate;
import coil.memory.RequestDelegate;
import coil.memory.ViewTargetRequestDelegate;
import f4.h;
import h4.b;
import k4.e;
import k4.k;
import kotlin.Metadata;
import ln.y1;
import org.jetbrains.annotations.NotNull;
import v3.d;
import x3.c;

@Metadata(bv = {}, d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0013\u001a\u00020\u0011\u0012\u0006\u0010\u0016\u001a\u00020\u0014\u0012\b\u0010\u001a\u001a\u0004\u0018\u00010\u0017¢\u0006\u0004\b\u001b\u0010\u001cJ\"\u0010\t\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007J \u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\rH\u0007R\u0014\u0010\u0013\u001a\u00020\u00118\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0012R\u0014\u0010\u0016\u001a\u00020\u00148\u0002X\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0015R\u0016\u0010\u001a\u001a\u0004\u0018\u00010\u00178\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019¨\u0006\u001d"}, d2 = {"Ld4/a;", "", "Lh4/b;", "target", "", "type", "Lv3/c;", "eventListener", "Ld4/u;", "b", "Lf4/h;", "request", "targetDelegate", "Lln/y1;", "job", "Lcoil/memory/RequestDelegate;", "a", "Lv3/d;", "Lv3/d;", "imageLoader", "Lx3/c;", "Lx3/c;", "referenceCounter", "Lk4/k;", "c", "Lk4/k;", "logger", "<init>", "(Lv3/d;Lx3/c;Lk4/k;)V", "coil-base_release"}, k = 1, mv = {1, 4, 0})
public final class a {

    /* renamed from: a  reason: collision with root package name */
    private final d f10864a;

    /* renamed from: b  reason: collision with root package name */
    private final c f10865b;

    /* renamed from: c  reason: collision with root package name */
    private final k f10866c;

    public a(@NotNull d dVar, @NotNull c cVar, k kVar) {
        this.f10864a = dVar;
        this.f10865b = cVar;
        this.f10866c = kVar;
    }

    @NotNull
    public final RequestDelegate a(@NotNull h hVar, @NotNull u uVar, @NotNull y1 y1Var) {
        m v10 = hVar.v();
        b G = hVar.G();
        if (G instanceof h4.c) {
            ViewTargetRequestDelegate viewTargetRequestDelegate = new ViewTargetRequestDelegate(this.f10864a, hVar, uVar, y1Var);
            v10.a(viewTargetRequestDelegate);
            if (G instanceof u) {
                v10.a((u) G);
            }
            h4.c cVar = (h4.c) G;
            e.g(cVar.getView()).e(viewTargetRequestDelegate);
            if (n0.Y(cVar.getView())) {
                return viewTargetRequestDelegate;
            }
            e.g(cVar.getView()).onViewDetachedFromWindow(cVar.getView());
            return viewTargetRequestDelegate;
        }
        BaseRequestDelegate baseRequestDelegate = new BaseRequestDelegate(v10, y1Var);
        v10.a(baseRequestDelegate);
        return baseRequestDelegate;
    }

    @NotNull
    public final u b(b bVar, int i10, @NotNull v3.c cVar) {
        u jVar;
        if (i10 != 0) {
            if (i10 != 1) {
                throw new IllegalStateException("Invalid type.".toString());
            } else if (bVar == null) {
                return new i(this.f10865b);
            } else {
                jVar = new j(bVar, this.f10865b, cVar, this.f10866c);
            }
        } else if (bVar == null) {
            return c.f10868a;
        } else {
            if (bVar instanceof h4.a) {
                jVar = new n((h4.a) bVar, this.f10865b, cVar, this.f10866c);
            } else {
                jVar = new j(bVar, this.f10865b, cVar, this.f10866c);
            }
        }
        return jVar;
    }
}
