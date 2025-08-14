package ln;

import kotlin.coroutines.d;
import org.jetbrains.annotations.NotNull;
import sn.h;

public abstract class z0<T> extends h {

    /* renamed from: c  reason: collision with root package name */
    public int f43848c;

    public z0(int i10) {
        this.f43848c = i10;
    }

    public void a(Object obj, @NotNull Throwable th2) {
    }

    @NotNull
    public abstract d<T> d();

    public Throwable g(Object obj) {
        c0 c0Var = obj instanceof c0 ? (c0) obj : null;
        if (c0Var != null) {
            return c0Var.f43726a;
        }
        return null;
    }

    public <T> T j(Object obj) {
        return obj;
    }

    public final void k(Throwable th2, Throwable th3) {
        if (th2 != null || th3 != null) {
            if (!(th2 == null || th3 == null)) {
                f.a(th2, th3);
            }
            if (th2 == null) {
                th2 = th3;
            }
            l0.a(d().getContext(), new p0("Fatal exception in coroutines machinery for " + this + ". Please read KDoc to 'handleFatalException' method and report this incident to maintainers", th2));
        }
    }

    public abstract Object l();

    /* JADX WARNING: Code restructure failed: missing block: B:24:0x0081, code lost:
        if (r4.V0() != false) goto L_0x0083;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:35:0x00aa, code lost:
        if (r4.V0() != false) goto L_0x00ac;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void run() {
        /*
            r10 = this;
            sn.i r0 = r10.f46455b
            kotlin.coroutines.d r1 = r10.d()     // Catch:{ all -> 0x00b0 }
            qn.j r1 = (qn.j) r1     // Catch:{ all -> 0x00b0 }
            kotlin.coroutines.d<T> r2 = r1.f45857e     // Catch:{ all -> 0x00b0 }
            java.lang.Object r1 = r1.f45859g     // Catch:{ all -> 0x00b0 }
            kotlin.coroutines.CoroutineContext r3 = r2.getContext()     // Catch:{ all -> 0x00b0 }
            java.lang.Object r1 = qn.l0.c(r3, r1)     // Catch:{ all -> 0x00b0 }
            qn.h0 r4 = qn.l0.f45864a     // Catch:{ all -> 0x00b0 }
            r5 = 0
            if (r1 == r4) goto L_0x001e
            ln.e3 r4 = ln.i0.g(r2, r3, r1)     // Catch:{ all -> 0x00b0 }
            goto L_0x001f
        L_0x001e:
            r4 = r5
        L_0x001f:
            kotlin.coroutines.CoroutineContext r6 = r2.getContext()     // Catch:{ all -> 0x00a3 }
            java.lang.Object r7 = r10.l()     // Catch:{ all -> 0x00a3 }
            java.lang.Throwable r8 = r10.g(r7)     // Catch:{ all -> 0x00a3 }
            if (r8 != 0) goto L_0x003e
            int r9 = r10.f43848c     // Catch:{ all -> 0x00a3 }
            boolean r9 = ln.a1.b(r9)     // Catch:{ all -> 0x00a3 }
            if (r9 == 0) goto L_0x003e
            ln.y1$b r9 = ln.y1.f43843c0     // Catch:{ all -> 0x00a3 }
            kotlin.coroutines.CoroutineContext$Element r6 = r6.get(r9)     // Catch:{ all -> 0x00a3 }
            ln.y1 r6 = (ln.y1) r6     // Catch:{ all -> 0x00a3 }
            goto L_0x003f
        L_0x003e:
            r6 = r5
        L_0x003f:
            if (r6 == 0) goto L_0x005c
            boolean r9 = r6.isActive()     // Catch:{ all -> 0x00a3 }
            if (r9 != 0) goto L_0x005c
            java.util.concurrent.CancellationException r6 = r6.D()     // Catch:{ all -> 0x00a3 }
            r10.a(r7, r6)     // Catch:{ all -> 0x00a3 }
            sk.t$a r7 = sk.t.f39789b     // Catch:{ all -> 0x00a3 }
            java.lang.Object r6 = sk.u.a(r6)     // Catch:{ all -> 0x00a3 }
            java.lang.Object r6 = sk.t.b(r6)     // Catch:{ all -> 0x00a3 }
            r2.resumeWith(r6)     // Catch:{ all -> 0x00a3 }
            goto L_0x0079
        L_0x005c:
            if (r8 == 0) goto L_0x006c
            sk.t$a r6 = sk.t.f39789b     // Catch:{ all -> 0x00a3 }
            java.lang.Object r6 = sk.u.a(r8)     // Catch:{ all -> 0x00a3 }
            java.lang.Object r6 = sk.t.b(r6)     // Catch:{ all -> 0x00a3 }
            r2.resumeWith(r6)     // Catch:{ all -> 0x00a3 }
            goto L_0x0079
        L_0x006c:
            sk.t$a r6 = sk.t.f39789b     // Catch:{ all -> 0x00a3 }
            java.lang.Object r6 = r10.j(r7)     // Catch:{ all -> 0x00a3 }
            java.lang.Object r6 = sk.t.b(r6)     // Catch:{ all -> 0x00a3 }
            r2.resumeWith(r6)     // Catch:{ all -> 0x00a3 }
        L_0x0079:
            kotlin.Unit r2 = kotlin.Unit.f39065a     // Catch:{ all -> 0x00a3 }
            if (r4 == 0) goto L_0x0083
            boolean r2 = r4.V0()     // Catch:{ all -> 0x00b0 }
            if (r2 == 0) goto L_0x0086
        L_0x0083:
            qn.l0.a(r3, r1)     // Catch:{ all -> 0x00b0 }
        L_0x0086:
            r0.a()     // Catch:{ all -> 0x0090 }
            kotlin.Unit r0 = kotlin.Unit.f39065a     // Catch:{ all -> 0x0090 }
            java.lang.Object r0 = sk.t.b(r0)     // Catch:{ all -> 0x0090 }
            goto L_0x009b
        L_0x0090:
            r0 = move-exception
            sk.t$a r1 = sk.t.f39789b
            java.lang.Object r0 = sk.u.a(r0)
            java.lang.Object r0 = sk.t.b(r0)
        L_0x009b:
            java.lang.Throwable r0 = sk.t.e(r0)
            r10.k(r5, r0)
            goto L_0x00cf
        L_0x00a3:
            r2 = move-exception
            if (r4 == 0) goto L_0x00ac
            boolean r4 = r4.V0()     // Catch:{ all -> 0x00b0 }
            if (r4 == 0) goto L_0x00af
        L_0x00ac:
            qn.l0.a(r3, r1)     // Catch:{ all -> 0x00b0 }
        L_0x00af:
            throw r2     // Catch:{ all -> 0x00b0 }
        L_0x00b0:
            r1 = move-exception
            sk.t$a r2 = sk.t.f39789b     // Catch:{ all -> 0x00bd }
            r0.a()     // Catch:{ all -> 0x00bd }
            kotlin.Unit r0 = kotlin.Unit.f39065a     // Catch:{ all -> 0x00bd }
            java.lang.Object r0 = sk.t.b(r0)     // Catch:{ all -> 0x00bd }
            goto L_0x00c8
        L_0x00bd:
            r0 = move-exception
            sk.t$a r2 = sk.t.f39789b
            java.lang.Object r0 = sk.u.a(r0)
            java.lang.Object r0 = sk.t.b(r0)
        L_0x00c8:
            java.lang.Throwable r0 = sk.t.e(r0)
            r10.k(r1, r0)
        L_0x00cf:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: ln.z0.run():void");
    }
}
