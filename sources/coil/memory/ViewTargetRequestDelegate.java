package coil.memory;

import d4.u;
import f4.h;
import f4.i;
import java.util.concurrent.CancellationException;
import k4.e;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import ln.y1;
import org.jetbrains.annotations.NotNull;
import v3.d;

@Metadata(bv = {}, d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\u0006\u0010\u000b\u001a\u00020\t\u0012\u0006\u0010\u000e\u001a\u00020\f\u0012\u0006\u0010\u0012\u001a\u00020\u000f¢\u0006\u0004\b\u0013\u0010\u0014J\b\u0010\u0003\u001a\u00020\u0002H\u0007J\b\u0010\u0004\u001a\u00020\u0002H\u0016R\u0014\u0010\b\u001a\u00020\u00058\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u0014\u0010\u000b\u001a\u00020\t8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\nR\u0014\u0010\u000e\u001a\u00020\f8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\rR\u0014\u0010\u0012\u001a\u00020\u000f8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011¨\u0006\u0015"}, d2 = {"Lcoil/memory/ViewTargetRequestDelegate;", "Lcoil/memory/RequestDelegate;", "", "c", "b", "Lv3/d;", "a", "Lv3/d;", "imageLoader", "Lf4/h;", "Lf4/h;", "request", "Ld4/u;", "Ld4/u;", "targetDelegate", "Lln/y1;", "d", "Lln/y1;", "job", "<init>", "(Lv3/d;Lf4/h;Ld4/u;Lln/y1;)V", "coil-base_release"}, k = 1, mv = {1, 4, 0})
public final class ViewTargetRequestDelegate extends RequestDelegate {

    /* renamed from: a  reason: collision with root package name */
    private final d f8553a;

    /* renamed from: b  reason: collision with root package name */
    private final h f8554b;

    /* renamed from: c  reason: collision with root package name */
    private final u f8555c;

    /* renamed from: d  reason: collision with root package name */
    private final y1 f8556d;

    public ViewTargetRequestDelegate(@NotNull d dVar, @NotNull h hVar, @NotNull u uVar, @NotNull y1 y1Var) {
        super((DefaultConstructorMarker) null);
        this.f8553a = dVar;
        this.f8554b = hVar;
        this.f8555c = uVar;
        this.f8556d = y1Var;
    }

    public void b() {
        y1.a.a(this.f8556d, (CancellationException) null, 1, (Object) null);
        this.f8555c.a();
        e.o(this.f8555c, (i.a) null);
        if (this.f8554b.G() instanceof androidx.lifecycle.u) {
            this.f8554b.v().d((androidx.lifecycle.u) this.f8554b.G());
        }
        this.f8554b.v().d(this);
    }

    public final void c() {
        this.f8553a.b(this.f8554b);
    }
}
