package on;

import kotlin.Unit;
import kotlin.coroutines.d;
import kotlin.coroutines.jvm.internal.f;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;

public final class p0<T> implements g<T> {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final g<T> f44516a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final Function2<g<? super T>, d<? super Unit>, Object> f44517b;

    @f(c = "kotlinx.coroutines.flow.SubscribedFlowCollector", f = "Share.kt", l = {419, 423}, m = "onSubscription")
    static final class a extends kotlin.coroutines.jvm.internal.d {

        /* renamed from: q  reason: collision with root package name */
        Object f44518q;

        /* renamed from: r  reason: collision with root package name */
        Object f44519r;

        /* renamed from: s  reason: collision with root package name */
        /* synthetic */ Object f44520s;

        /* renamed from: t  reason: collision with root package name */
        final /* synthetic */ p0<T> f44521t;

        /* renamed from: u  reason: collision with root package name */
        int f44522u;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        a(p0<T> p0Var, d<? super a> dVar) {
            super(dVar);
            this.f44521t = p0Var;
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            this.f44520s = obj;
            this.f44522u |= Integer.MIN_VALUE;
            return this.f44521t.b(this);
        }
    }

    public p0(@NotNull g<? super T> gVar, @NotNull Function2<? super g<? super T>, ? super d<? super Unit>, ? extends Object> function2) {
        this.f44516a = gVar;
        this.f44517b = function2;
    }

    /* JADX WARNING: Removed duplicated region for block: B:16:0x0040  */
    /* JADX WARNING: Removed duplicated region for block: B:24:0x0067  */
    /* JADX WARNING: Removed duplicated region for block: B:29:0x007a  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0024  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object b(@org.jetbrains.annotations.NotNull kotlin.coroutines.d<? super kotlin.Unit> r7) {
        /*
            r6 = this;
            boolean r0 = r7 instanceof on.p0.a
            if (r0 == 0) goto L_0x0013
            r0 = r7
            on.p0$a r0 = (on.p0.a) r0
            int r1 = r0.f44522u
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.f44522u = r1
            goto L_0x0018
        L_0x0013:
            on.p0$a r0 = new on.p0$a
            r0.<init>(r6, r7)
        L_0x0018:
            java.lang.Object r7 = r0.f44520s
            java.lang.Object r1 = vk.d.f()
            int r2 = r0.f44522u
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L_0x0040
            if (r2 == r4) goto L_0x0034
            if (r2 != r3) goto L_0x002c
            sk.u.b(r7)
            goto L_0x0077
        L_0x002c:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r0)
            throw r7
        L_0x0034:
            java.lang.Object r2 = r0.f44519r
            pn.t r2 = (pn.t) r2
            java.lang.Object r4 = r0.f44518q
            on.p0 r4 = (on.p0) r4
            sk.u.b(r7)     // Catch:{ all -> 0x007d }
            goto L_0x005e
        L_0x0040:
            sk.u.b(r7)
            pn.t r2 = new pn.t
            on.g<T> r7 = r6.f44516a
            kotlin.coroutines.CoroutineContext r5 = r0.getContext()
            r2.<init>(r7, r5)
            kotlin.jvm.functions.Function2<on.g<? super T>, kotlin.coroutines.d<? super kotlin.Unit>, java.lang.Object> r7 = r6.f44517b     // Catch:{ all -> 0x007d }
            r0.f44518q = r6     // Catch:{ all -> 0x007d }
            r0.f44519r = r2     // Catch:{ all -> 0x007d }
            r0.f44522u = r4     // Catch:{ all -> 0x007d }
            java.lang.Object r7 = r7.invoke(r2, r0)     // Catch:{ all -> 0x007d }
            if (r7 != r1) goto L_0x005d
            return r1
        L_0x005d:
            r4 = r6
        L_0x005e:
            r2.releaseIntercepted()
            on.g<T> r7 = r4.f44516a
            boolean r2 = r7 instanceof on.p0
            if (r2 == 0) goto L_0x007a
            on.p0 r7 = (on.p0) r7
            r2 = 0
            r0.f44518q = r2
            r0.f44519r = r2
            r0.f44522u = r3
            java.lang.Object r7 = r7.b(r0)
            if (r7 != r1) goto L_0x0077
            return r1
        L_0x0077:
            kotlin.Unit r7 = kotlin.Unit.f39065a
            return r7
        L_0x007a:
            kotlin.Unit r7 = kotlin.Unit.f39065a
            return r7
        L_0x007d:
            r7 = move-exception
            r2.releaseIntercepted()
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: on.p0.b(kotlin.coroutines.d):java.lang.Object");
    }

    public Object emit(T t10, @NotNull d<? super Unit> dVar) {
        return this.f44516a.emit(t10, dVar);
    }
}
