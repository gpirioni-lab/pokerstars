package ln;

import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.d;
import org.jetbrains.annotations.NotNull;
import qn.d0;
import qn.l0;
import sk.y;

public final class e3<T> extends d0<T> {
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private final ThreadLocal<Pair<CoroutineContext, Object>> f43749e;
    private volatile boolean threadLocalIsSet;

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public e3(@org.jetbrains.annotations.NotNull kotlin.coroutines.CoroutineContext r3, @org.jetbrains.annotations.NotNull kotlin.coroutines.d<? super T> r4) {
        /*
            r2 = this;
            ln.f3 r0 = ln.f3.f43752a
            kotlin.coroutines.CoroutineContext$Element r1 = r3.get(r0)
            if (r1 != 0) goto L_0x000d
            kotlin.coroutines.CoroutineContext r0 = r3.plus(r0)
            goto L_0x000e
        L_0x000d:
            r0 = r3
        L_0x000e:
            r2.<init>(r0, r4)
            java.lang.ThreadLocal r0 = new java.lang.ThreadLocal
            r0.<init>()
            r2.f43749e = r0
            kotlin.coroutines.CoroutineContext r4 = r4.getContext()
            kotlin.coroutines.e$b r0 = kotlin.coroutines.e.V
            kotlin.coroutines.CoroutineContext$Element r4 = r4.get(r0)
            boolean r4 = r4 instanceof ln.j0
            if (r4 != 0) goto L_0x0031
            r4 = 0
            java.lang.Object r4 = qn.l0.c(r3, r4)
            qn.l0.a(r3, r4)
            r2.W0(r3, r4)
        L_0x0031:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: ln.e3.<init>(kotlin.coroutines.CoroutineContext, kotlin.coroutines.d):void");
    }

    /* access modifiers changed from: protected */
    public void Q0(Object obj) {
        if (this.threadLocalIsSet) {
            Pair pair = this.f43749e.get();
            if (pair != null) {
                l0.a((CoroutineContext) pair.a(), pair.b());
            }
            this.f43749e.remove();
        }
        Object a10 = g0.a(obj, this.f45843d);
        d<T> dVar = this.f45843d;
        CoroutineContext context = dVar.getContext();
        e3<?> e3Var = null;
        Object c10 = l0.c(context, e3Var);
        if (c10 != l0.f45864a) {
            e3Var = i0.g(dVar, context, c10);
        }
        try {
            this.f45843d.resumeWith(a10);
            Unit unit = Unit.f39065a;
        } finally {
            if (e3Var == null || e3Var.V0()) {
                l0.a(context, c10);
            }
        }
    }

    public final boolean V0() {
        boolean z10;
        if (!this.threadLocalIsSet || this.f43749e.get() != null) {
            z10 = false;
        } else {
            z10 = true;
        }
        this.f43749e.remove();
        return !z10;
    }

    public final void W0(@NotNull CoroutineContext coroutineContext, Object obj) {
        this.threadLocalIsSet = true;
        this.f43749e.set(y.a(coroutineContext, obj));
    }
}
