package nn;

import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.g;
import kotlin.coroutines.jvm.internal.d;
import kotlin.coroutines.jvm.internal.f;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.t;
import ln.i0;
import ln.m0;
import ln.o;
import ln.o0;
import org.jetbrains.annotations.NotNull;
import sk.t;

public final class p {

    @f(c = "kotlinx.coroutines.channels.ProduceKt", f = "Produce.kt", l = {153}, m = "awaitClose")
    static final class a extends d {

        /* renamed from: q  reason: collision with root package name */
        Object f44204q;

        /* renamed from: r  reason: collision with root package name */
        Object f44205r;

        /* renamed from: s  reason: collision with root package name */
        /* synthetic */ Object f44206s;

        /* renamed from: t  reason: collision with root package name */
        int f44207t;

        a(kotlin.coroutines.d<? super a> dVar) {
            super(dVar);
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            this.f44206s = obj;
            this.f44207t |= Integer.MIN_VALUE;
            return p.a((r<?>) null, (Function0<Unit>) null, this);
        }
    }

    static final class b extends t implements Function1<Throwable, Unit> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ o<Unit> f44208l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        b(o<? super Unit> oVar) {
            super(1);
            this.f44208l = oVar;
        }

        public final void b(Throwable th2) {
            o<Unit> oVar = this.f44208l;
            t.a aVar = sk.t.f39789b;
            oVar.resumeWith(sk.t.b(Unit.f39065a));
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            b((Throwable) obj);
            return Unit.f39065a;
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v6, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v6, resolved type: kotlin.jvm.functions.Function0<kotlin.Unit>} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:15:0x003c  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0023  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final java.lang.Object a(@org.jetbrains.annotations.NotNull nn.r<?> r4, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function0<kotlin.Unit> r5, @org.jetbrains.annotations.NotNull kotlin.coroutines.d<? super kotlin.Unit> r6) {
        /*
            boolean r0 = r6 instanceof nn.p.a
            if (r0 == 0) goto L_0x0013
            r0 = r6
            nn.p$a r0 = (nn.p.a) r0
            int r1 = r0.f44207t
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.f44207t = r1
            goto L_0x0018
        L_0x0013:
            nn.p$a r0 = new nn.p$a
            r0.<init>(r6)
        L_0x0018:
            java.lang.Object r6 = r0.f44206s
            java.lang.Object r1 = vk.d.f()
            int r2 = r0.f44207t
            r3 = 1
            if (r2 == 0) goto L_0x003c
            if (r2 != r3) goto L_0x0034
            java.lang.Object r4 = r0.f44205r
            r5 = r4
            kotlin.jvm.functions.Function0 r5 = (kotlin.jvm.functions.Function0) r5
            java.lang.Object r4 = r0.f44204q
            nn.r r4 = (nn.r) r4
            sk.u.b(r6)     // Catch:{ all -> 0x0032 }
            goto L_0x007a
        L_0x0032:
            r4 = move-exception
            goto L_0x0080
        L_0x0034:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L_0x003c:
            sk.u.b(r6)
            kotlin.coroutines.CoroutineContext r6 = r0.getContext()
            ln.y1$b r2 = ln.y1.f43843c0
            kotlin.coroutines.CoroutineContext$Element r6 = r6.get(r2)
            if (r6 != r4) goto L_0x004d
            r6 = 1
            goto L_0x004e
        L_0x004d:
            r6 = 0
        L_0x004e:
            if (r6 == 0) goto L_0x0084
            r0.f44204q = r4     // Catch:{ all -> 0x0032 }
            r0.f44205r = r5     // Catch:{ all -> 0x0032 }
            r0.f44207t = r3     // Catch:{ all -> 0x0032 }
            ln.p r6 = new ln.p     // Catch:{ all -> 0x0032 }
            kotlin.coroutines.d r2 = vk.c.d(r0)     // Catch:{ all -> 0x0032 }
            r6.<init>(r2, r3)     // Catch:{ all -> 0x0032 }
            r6.C()     // Catch:{ all -> 0x0032 }
            nn.p$b r2 = new nn.p$b     // Catch:{ all -> 0x0032 }
            r2.<init>(r6)     // Catch:{ all -> 0x0032 }
            r4.j(r2)     // Catch:{ all -> 0x0032 }
            java.lang.Object r4 = r6.z()     // Catch:{ all -> 0x0032 }
            java.lang.Object r6 = vk.d.f()     // Catch:{ all -> 0x0032 }
            if (r4 != r6) goto L_0x0077
            kotlin.coroutines.jvm.internal.h.c(r0)     // Catch:{ all -> 0x0032 }
        L_0x0077:
            if (r4 != r1) goto L_0x007a
            return r1
        L_0x007a:
            r5.invoke()
            kotlin.Unit r4 = kotlin.Unit.f39065a
            return r4
        L_0x0080:
            r5.invoke()
            throw r4
        L_0x0084:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "awaitClose() can only be invoked from the producer context"
            java.lang.String r5 = r5.toString()
            r4.<init>(r5)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: nn.p.a(nn.r, kotlin.jvm.functions.Function0, kotlin.coroutines.d):java.lang.Object");
    }

    @NotNull
    public static final <E> t<E> b(@NotNull m0 m0Var, @NotNull CoroutineContext coroutineContext, int i10, @NotNull Function2<? super r<? super E>, ? super kotlin.coroutines.d<? super Unit>, ? extends Object> function2) {
        return c(m0Var, coroutineContext, i10, a.SUSPEND, o0.DEFAULT, (Function1<? super Throwable, Unit>) null, function2);
    }

    @NotNull
    public static final <E> t<E> c(@NotNull m0 m0Var, @NotNull CoroutineContext coroutineContext, int i10, @NotNull a aVar, @NotNull o0 o0Var, Function1<? super Throwable, Unit> function1, @NotNull Function2<? super r<? super E>, ? super kotlin.coroutines.d<? super Unit>, ? extends Object> function2) {
        q qVar = new q(i0.e(m0Var, coroutineContext), g.b(i10, aVar, (Function1) null, 4, (Object) null));
        if (function1 != null) {
            qVar.V(function1);
        }
        qVar.U0(o0Var, qVar, function2);
        return qVar;
    }

    public static /* synthetic */ t d(m0 m0Var, CoroutineContext coroutineContext, int i10, Function2 function2, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            coroutineContext = g.f39114a;
        }
        if ((i11 & 2) != 0) {
            i10 = 0;
        }
        return b(m0Var, coroutineContext, i10, function2);
    }

    public static /* synthetic */ t e(m0 m0Var, CoroutineContext coroutineContext, int i10, a aVar, o0 o0Var, Function1 function1, Function2 function2, int i11, Object obj) {
        int i12;
        if ((i11 & 1) != 0) {
            coroutineContext = g.f39114a;
        }
        CoroutineContext coroutineContext2 = coroutineContext;
        if ((i11 & 2) != 0) {
            i12 = 0;
        } else {
            i12 = i10;
        }
        if ((i11 & 4) != 0) {
            aVar = a.SUSPEND;
        }
        a aVar2 = aVar;
        if ((i11 & 8) != 0) {
            o0Var = o0.DEFAULT;
        }
        o0 o0Var2 = o0Var;
        if ((i11 & 16) != 0) {
            function1 = null;
        }
        return c(m0Var, coroutineContext2, i12, aVar2, o0Var2, function1, function2);
    }
}
