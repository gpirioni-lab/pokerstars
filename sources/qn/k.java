package qn;

import kotlin.Unit;
import kotlin.coroutines.d;
import kotlin.jvm.functions.Function1;
import ln.i1;
import ln.x2;
import org.jetbrains.annotations.NotNull;

public final class k {
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final h0 f45861a = new h0("UNDEFINED");
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    public static final h0 f45862b = new h0("REUSABLE_CLAIMED");

    /* JADX WARNING: Code restructure failed: missing block: B:26:0x008f, code lost:
        if (r8.V0() != false) goto L_0x0091;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final <T> void b(@org.jetbrains.annotations.NotNull kotlin.coroutines.d<? super T> r6, @org.jetbrains.annotations.NotNull java.lang.Object r7, kotlin.jvm.functions.Function1<? super java.lang.Throwable, kotlin.Unit> r8) {
        /*
            boolean r0 = r6 instanceof qn.j
            if (r0 == 0) goto L_0x00b6
            qn.j r6 = (qn.j) r6
            java.lang.Object r8 = ln.g0.b(r7, r8)
            ln.j0 r0 = r6.f45856d
            kotlin.coroutines.CoroutineContext r1 = r6.getContext()
            boolean r0 = r0.Z0(r1)
            r1 = 1
            if (r0 == 0) goto L_0x0026
            r6.f45858f = r8
            r6.f43848c = r1
            ln.j0 r7 = r6.f45856d
            kotlin.coroutines.CoroutineContext r8 = r6.getContext()
            r7.X0(r8, r6)
            goto L_0x00b9
        L_0x0026:
            ln.x2 r0 = ln.x2.f43840a
            ln.i1 r0 = r0.b()
            boolean r2 = r0.i1()
            if (r2 == 0) goto L_0x003b
            r6.f45858f = r8
            r6.f43848c = r1
            r0.e1(r6)
            goto L_0x00b9
        L_0x003b:
            r0.g1(r1)
            r2 = 0
            kotlin.coroutines.CoroutineContext r3 = r6.getContext()     // Catch:{ all -> 0x00a9 }
            ln.y1$b r4 = ln.y1.f43843c0     // Catch:{ all -> 0x00a9 }
            kotlin.coroutines.CoroutineContext$Element r3 = r3.get(r4)     // Catch:{ all -> 0x00a9 }
            ln.y1 r3 = (ln.y1) r3     // Catch:{ all -> 0x00a9 }
            if (r3 == 0) goto L_0x0069
            boolean r4 = r3.isActive()     // Catch:{ all -> 0x00a9 }
            if (r4 != 0) goto L_0x0069
            java.util.concurrent.CancellationException r3 = r3.D()     // Catch:{ all -> 0x00a9 }
            r6.a(r8, r3)     // Catch:{ all -> 0x00a9 }
            sk.t$a r8 = sk.t.f39789b     // Catch:{ all -> 0x00a9 }
            java.lang.Object r8 = sk.u.a(r3)     // Catch:{ all -> 0x00a9 }
            java.lang.Object r8 = sk.t.b(r8)     // Catch:{ all -> 0x00a9 }
            r6.resumeWith(r8)     // Catch:{ all -> 0x00a9 }
            r8 = 1
            goto L_0x006a
        L_0x0069:
            r8 = 0
        L_0x006a:
            if (r8 != 0) goto L_0x00a2
            kotlin.coroutines.d<T> r8 = r6.f45857e     // Catch:{ all -> 0x00a9 }
            java.lang.Object r3 = r6.f45859g     // Catch:{ all -> 0x00a9 }
            kotlin.coroutines.CoroutineContext r4 = r8.getContext()     // Catch:{ all -> 0x00a9 }
            java.lang.Object r3 = qn.l0.c(r4, r3)     // Catch:{ all -> 0x00a9 }
            qn.h0 r5 = qn.l0.f45864a     // Catch:{ all -> 0x00a9 }
            if (r3 == r5) goto L_0x0081
            ln.e3 r8 = ln.i0.g(r8, r4, r3)     // Catch:{ all -> 0x00a9 }
            goto L_0x0082
        L_0x0081:
            r8 = r2
        L_0x0082:
            kotlin.coroutines.d<T> r5 = r6.f45857e     // Catch:{ all -> 0x0095 }
            r5.resumeWith(r7)     // Catch:{ all -> 0x0095 }
            kotlin.Unit r7 = kotlin.Unit.f39065a     // Catch:{ all -> 0x0095 }
            if (r8 == 0) goto L_0x0091
            boolean r7 = r8.V0()     // Catch:{ all -> 0x00a9 }
            if (r7 == 0) goto L_0x00a2
        L_0x0091:
            qn.l0.a(r4, r3)     // Catch:{ all -> 0x00a9 }
            goto L_0x00a2
        L_0x0095:
            r7 = move-exception
            if (r8 == 0) goto L_0x009e
            boolean r8 = r8.V0()     // Catch:{ all -> 0x00a9 }
            if (r8 == 0) goto L_0x00a1
        L_0x009e:
            qn.l0.a(r4, r3)     // Catch:{ all -> 0x00a9 }
        L_0x00a1:
            throw r7     // Catch:{ all -> 0x00a9 }
        L_0x00a2:
            boolean r7 = r0.l1()     // Catch:{ all -> 0x00a9 }
            if (r7 != 0) goto L_0x00a2
            goto L_0x00ad
        L_0x00a9:
            r7 = move-exception
            r6.k(r7, r2)     // Catch:{ all -> 0x00b1 }
        L_0x00ad:
            r0.b1(r1)
            goto L_0x00b9
        L_0x00b1:
            r6 = move-exception
            r0.b1(r1)
            throw r6
        L_0x00b6:
            r6.resumeWith(r7)
        L_0x00b9:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: qn.k.b(kotlin.coroutines.d, java.lang.Object, kotlin.jvm.functions.Function1):void");
    }

    public static /* synthetic */ void c(d dVar, Object obj, Function1 function1, int i10, Object obj2) {
        if ((i10 & 2) != 0) {
            function1 = null;
        }
        b(dVar, obj, function1);
    }

    public static final boolean d(@NotNull j<? super Unit> jVar) {
        Unit unit = Unit.f39065a;
        i1 b10 = x2.f43840a.b();
        if (b10.j1()) {
            return false;
        }
        if (b10.i1()) {
            jVar.f45858f = unit;
            jVar.f43848c = 1;
            b10.e1(jVar);
            return true;
        }
        b10.g1(true);
        try {
            jVar.run();
            do {
            } while (b10.l1());
        } catch (Throwable th2) {
            b10.b1(true);
            throw th2;
        }
        b10.b1(true);
        return false;
    }
}
