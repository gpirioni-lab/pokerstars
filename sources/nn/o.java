package nn;

import kotlin.Unit;
import kotlin.coroutines.d;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.n0;
import ln.g3;
import nn.h;
import org.jetbrains.annotations.NotNull;
import qn.h0;
import qn.q0;
import qn.z;

public class o<E> extends b<E> {

    /* renamed from: m  reason: collision with root package name */
    private final int f44202m;
    @NotNull

    /* renamed from: n  reason: collision with root package name */
    private final a f44203n;

    public o(int i10, @NotNull a aVar, Function1<? super E, Unit> function1) {
        super(i10, function1);
        boolean z10;
        this.f44202m = i10;
        this.f44203n = aVar;
        boolean z11 = false;
        if (aVar != a.SUSPEND) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            if (!(i10 >= 1 ? true : z11)) {
                throw new IllegalArgumentException(("Buffered channel capacity must be at least 1, but " + i10 + " was specified").toString());
            }
            return;
        }
        throw new IllegalArgumentException(("This implementation does not support suspension for senders, use " + n0.b(b.class).n() + " instead").toString());
    }

    static /* synthetic */ <E> Object U0(o<E> oVar, E e10, d<? super Unit> dVar) {
        q0 d10;
        Object X0 = oVar.X0(e10, true);
        if (!(X0 instanceof h.a)) {
            return Unit.f39065a;
        }
        h.e(X0);
        Function1<E, Unit> function1 = oVar.f44145b;
        if (function1 == null || (d10 = z.d(function1, e10, (q0) null, 2, (Object) null)) == null) {
            throw oVar.U();
        }
        f.a(d10, oVar.U());
        throw d10;
    }

    private final Object V0(E e10, boolean z10) {
        Function1<E, Unit> function1;
        q0 d10;
        Object k10 = super.k(e10);
        if (h.i(k10) || h.h(k10)) {
            return k10;
        }
        if (!z10 || (function1 = this.f44145b) == null || (d10 = z.d(function1, e10, (q0) null, 2, (Object) null)) == null) {
            return h.f44192b.c(Unit.f39065a);
        }
        throw d10;
    }

    private final Object W0(E e10) {
        i iVar;
        g3 g3Var;
        h0 h0Var = c.f44171d;
        i iVar2 = (i) b.f44139h.get(this);
        while (true) {
            long andIncrement = b.f44135d.getAndIncrement(this);
            long j10 = andIncrement & 1152921504606846975L;
            boolean o10 = e0(andIncrement);
            int i10 = c.f44169b;
            long j11 = j10 / ((long) i10);
            int i11 = (int) (j10 % ((long) i10));
            if (iVar2.f45847c != j11) {
                i e11 = P(j11, iVar2);
                if (e11 != null) {
                    iVar = e11;
                } else if (o10) {
                    return h.f44192b.a(U());
                }
            } else {
                iVar = iVar2;
            }
            int C = P0(iVar, i11, e10, j10, h0Var, o10);
            if (C == 0) {
                iVar.b();
                return h.f44192b.c(Unit.f39065a);
            } else if (C == 1) {
                return h.f44192b.c(Unit.f39065a);
            } else {
                if (C != 2) {
                    if (C == 3) {
                        throw new IllegalStateException("unexpected".toString());
                    } else if (C != 4) {
                        if (C == 5) {
                            iVar.b();
                        }
                        iVar2 = iVar;
                    } else {
                        if (j10 < T()) {
                            iVar.b();
                        }
                        return h.f44192b.a(U());
                    }
                } else if (o10) {
                    iVar.p();
                    return h.f44192b.a(U());
                } else {
                    if (h0Var instanceof g3) {
                        g3Var = (g3) h0Var;
                    } else {
                        g3Var = null;
                    }
                    if (g3Var != null) {
                        v0(g3Var, iVar, i11);
                    }
                    L((iVar.f45847c * ((long) i10)) + ((long) i11));
                    return h.f44192b.c(Unit.f39065a);
                }
            }
        }
    }

    private final Object X0(E e10, boolean z10) {
        if (this.f44203n == a.DROP_LATEST) {
            return V0(e10, z10);
        }
        return W0(e10);
    }

    /* access modifiers changed from: protected */
    public boolean f0() {
        return this.f44203n == a.DROP_OLDEST;
    }

    @NotNull
    public Object k(E e10) {
        return X0(e10, false);
    }

    public Object t(E e10, @NotNull d<? super Unit> dVar) {
        return U0(this, e10, dVar);
    }
}
