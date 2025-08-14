package nn;

import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.d;
import kotlin.jvm.functions.Function1;
import ln.a;
import ln.g2;
import ln.z1;
import org.jetbrains.annotations.NotNull;
import tn.f;

public class e<E> extends a<Unit> implements d<E> {
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private final d<E> f44191d;

    public e(@NotNull CoroutineContext coroutineContext, @NotNull d<E> dVar, boolean z10, boolean z11) {
        super(coroutineContext, z10, z11);
        this.f44191d = dVar;
    }

    public void J(@NotNull Throwable th2) {
        CancellationException J0 = g2.J0(this, th2, (String) null, 1, (Object) null);
        this.f44191d.a(J0);
        H(J0);
    }

    @NotNull
    public final d<E> V0() {
        return this;
    }

    /* access modifiers changed from: protected */
    @NotNull
    public final d<E> W0() {
        return this.f44191d;
    }

    public final void a(CancellationException cancellationException) {
        if (!isCancelled()) {
            if (cancellationException == null) {
                cancellationException = new z1(N(), (Throwable) null, this);
            }
            J(cancellationException);
        }
    }

    public Object c(@NotNull d<? super E> dVar) {
        return this.f44191d.c(dVar);
    }

    @NotNull
    public f<E> iterator() {
        return this.f44191d.iterator();
    }

    public void j(@NotNull Function1<? super Throwable, Unit> function1) {
        this.f44191d.j(function1);
    }

    @NotNull
    public Object k(E e10) {
        return this.f44191d.k(e10);
    }

    @NotNull
    public f<h<E>> l() {
        return this.f44191d.l();
    }

    @NotNull
    public Object n() {
        return this.f44191d.n();
    }

    public Object q(@NotNull d<? super h<? extends E>> dVar) {
        Object q10 = this.f44191d.q(dVar);
        Object unused = d.f();
        return q10;
    }

    public boolean s(Throwable th2) {
        return this.f44191d.s(th2);
    }

    public Object t(E e10, @NotNull d<? super Unit> dVar) {
        return this.f44191d.t(e10, dVar);
    }

    public boolean v() {
        return this.f44191d.v();
    }
}
