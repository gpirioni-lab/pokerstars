package on;

import cl.n;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.d;
import kotlin.coroutines.jvm.internal.f;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.m0;
import ln.y1;
import org.jetbrains.annotations.NotNull;

final /* synthetic */ class p {

    public static final class a implements f<T> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ f f44500a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ n f44501b;

        @f(c = "kotlinx.coroutines.flow.FlowKt__ErrorsKt$catch$$inlined$unsafeFlow$1", f = "Errors.kt", l = {113, 114}, m = "collect")
        /* renamed from: on.p$a$a  reason: collision with other inner class name */
        public static final class C0831a extends d {

            /* renamed from: q  reason: collision with root package name */
            /* synthetic */ Object f44502q;

            /* renamed from: r  reason: collision with root package name */
            int f44503r;

            /* renamed from: s  reason: collision with root package name */
            final /* synthetic */ a f44504s;

            /* renamed from: t  reason: collision with root package name */
            Object f44505t;

            /* renamed from: u  reason: collision with root package name */
            Object f44506u;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            public C0831a(a aVar, kotlin.coroutines.d dVar) {
                super(dVar);
                this.f44504s = aVar;
            }

            public final Object invokeSuspend(@NotNull Object obj) {
                this.f44502q = obj;
                this.f44503r |= Integer.MIN_VALUE;
                return this.f44504s.collect((g) null, this);
            }
        }

        public a(f fVar, n nVar) {
            this.f44500a = fVar;
            this.f44501b = nVar;
        }

        /* JADX WARNING: Removed duplicated region for block: B:14:0x0040  */
        /* JADX WARNING: Removed duplicated region for block: B:20:0x0057  */
        /* JADX WARNING: Removed duplicated region for block: B:8:0x0024  */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public java.lang.Object collect(@org.jetbrains.annotations.NotNull on.g<? super T> r6, @org.jetbrains.annotations.NotNull kotlin.coroutines.d<? super kotlin.Unit> r7) {
            /*
                r5 = this;
                boolean r0 = r7 instanceof on.p.a.C0831a
                if (r0 == 0) goto L_0x0013
                r0 = r7
                on.p$a$a r0 = (on.p.a.C0831a) r0
                int r1 = r0.f44503r
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L_0x0013
                int r1 = r1 - r2
                r0.f44503r = r1
                goto L_0x0018
            L_0x0013:
                on.p$a$a r0 = new on.p$a$a
                r0.<init>(r5, r7)
            L_0x0018:
                java.lang.Object r7 = r0.f44502q
                java.lang.Object r1 = vk.d.f()
                int r2 = r0.f44503r
                r3 = 2
                r4 = 1
                if (r2 == 0) goto L_0x0040
                if (r2 == r4) goto L_0x0034
                if (r2 != r3) goto L_0x002c
                sk.u.b(r7)
                goto L_0x006f
            L_0x002c:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r7)
                throw r6
            L_0x0034:
                java.lang.Object r6 = r0.f44506u
                on.g r6 = (on.g) r6
                java.lang.Object r2 = r0.f44505t
                on.p$a r2 = (on.p.a) r2
                sk.u.b(r7)
                goto L_0x0053
            L_0x0040:
                sk.u.b(r7)
                on.f r7 = r5.f44500a
                r0.f44505t = r5
                r0.f44506u = r6
                r0.f44503r = r4
                java.lang.Object r7 = on.h.g(r7, r6, r0)
                if (r7 != r1) goto L_0x0052
                return r1
            L_0x0052:
                r2 = r5
            L_0x0053:
                java.lang.Throwable r7 = (java.lang.Throwable) r7
                if (r7 == 0) goto L_0x006f
                cl.n r2 = r2.f44501b
                r4 = 0
                r0.f44505t = r4
                r0.f44506u = r4
                r0.f44503r = r3
                r3 = 6
                kotlin.jvm.internal.q.c(r3)
                java.lang.Object r6 = r2.invoke(r6, r7, r0)
                r7 = 7
                kotlin.jvm.internal.q.c(r7)
                if (r6 != r1) goto L_0x006f
                return r1
            L_0x006f:
                kotlin.Unit r6 = kotlin.Unit.f39065a
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: on.p.a.collect(on.g, kotlin.coroutines.d):java.lang.Object");
        }
    }

    @f(c = "kotlinx.coroutines.flow.FlowKt__ErrorsKt", f = "Errors.kt", l = {156}, m = "catchImpl")
    static final class b<T> extends d {

        /* renamed from: q  reason: collision with root package name */
        Object f44507q;

        /* renamed from: r  reason: collision with root package name */
        /* synthetic */ Object f44508r;

        /* renamed from: s  reason: collision with root package name */
        int f44509s;

        b(kotlin.coroutines.d<? super b> dVar) {
            super(dVar);
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            this.f44508r = obj;
            this.f44509s |= Integer.MIN_VALUE;
            return h.g((f) null, (g) null, this);
        }
    }

    static final class c<T> implements g {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ g<T> f44510a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ m0<Throwable> f44511b;

        @f(c = "kotlinx.coroutines.flow.FlowKt__ErrorsKt$catchImpl$2", f = "Errors.kt", l = {158}, m = "emit")
        static final class a extends d {

            /* renamed from: q  reason: collision with root package name */
            Object f44512q;

            /* renamed from: r  reason: collision with root package name */
            /* synthetic */ Object f44513r;

            /* renamed from: s  reason: collision with root package name */
            final /* synthetic */ c<T> f44514s;

            /* renamed from: t  reason: collision with root package name */
            int f44515t;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            a(c<? super T> cVar, kotlin.coroutines.d<? super a> dVar) {
                super(dVar);
                this.f44514s = cVar;
            }

            public final Object invokeSuspend(@NotNull Object obj) {
                this.f44513r = obj;
                this.f44515t |= Integer.MIN_VALUE;
                return this.f44514s.emit(null, this);
            }
        }

        c(g<? super T> gVar, m0<Throwable> m0Var) {
            this.f44510a = gVar;
            this.f44511b = m0Var;
        }

        /* JADX WARNING: Removed duplicated region for block: B:15:0x0037  */
        /* JADX WARNING: Removed duplicated region for block: B:8:0x0023  */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final java.lang.Object emit(T r5, @org.jetbrains.annotations.NotNull kotlin.coroutines.d<? super kotlin.Unit> r6) {
            /*
                r4 = this;
                boolean r0 = r6 instanceof on.p.c.a
                if (r0 == 0) goto L_0x0013
                r0 = r6
                on.p$c$a r0 = (on.p.c.a) r0
                int r1 = r0.f44515t
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L_0x0013
                int r1 = r1 - r2
                r0.f44515t = r1
                goto L_0x0018
            L_0x0013:
                on.p$c$a r0 = new on.p$c$a
                r0.<init>(r4, r6)
            L_0x0018:
                java.lang.Object r6 = r0.f44513r
                java.lang.Object r1 = vk.d.f()
                int r2 = r0.f44515t
                r3 = 1
                if (r2 == 0) goto L_0x0037
                if (r2 != r3) goto L_0x002f
                java.lang.Object r5 = r0.f44512q
                on.p$c r5 = (on.p.c) r5
                sk.u.b(r6)     // Catch:{ all -> 0x002d }
                goto L_0x0047
            L_0x002d:
                r6 = move-exception
                goto L_0x004c
            L_0x002f:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r6)
                throw r5
            L_0x0037:
                sk.u.b(r6)
                on.g<T> r6 = r4.f44510a     // Catch:{ all -> 0x004a }
                r0.f44512q = r4     // Catch:{ all -> 0x004a }
                r0.f44515t = r3     // Catch:{ all -> 0x004a }
                java.lang.Object r5 = r6.emit(r5, r0)     // Catch:{ all -> 0x004a }
                if (r5 != r1) goto L_0x0047
                return r1
            L_0x0047:
                kotlin.Unit r5 = kotlin.Unit.f39065a
                return r5
            L_0x004a:
                r6 = move-exception
                r5 = r4
            L_0x004c:
                kotlin.jvm.internal.m0<java.lang.Throwable> r5 = r5.f44511b
                r5.f39149a = r6
                throw r6
            */
            throw new UnsupportedOperationException("Method not decompiled: on.p.c.emit(java.lang.Object, kotlin.coroutines.d):java.lang.Object");
        }
    }

    @NotNull
    public static final <T> f<T> a(@NotNull f<? extends T> fVar, @NotNull n<? super g<? super T>, ? super Throwable, ? super kotlin.coroutines.d<? super Unit>, ? extends Object> nVar) {
        return new a(fVar, nVar);
    }

    /* JADX WARNING: Removed duplicated region for block: B:15:0x0037  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0023  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final <T> java.lang.Object b(@org.jetbrains.annotations.NotNull on.f<? extends T> r4, @org.jetbrains.annotations.NotNull on.g<? super T> r5, @org.jetbrains.annotations.NotNull kotlin.coroutines.d<? super java.lang.Throwable> r6) {
        /*
            boolean r0 = r6 instanceof on.p.b
            if (r0 == 0) goto L_0x0013
            r0 = r6
            on.p$b r0 = (on.p.b) r0
            int r1 = r0.f44509s
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.f44509s = r1
            goto L_0x0018
        L_0x0013:
            on.p$b r0 = new on.p$b
            r0.<init>(r6)
        L_0x0018:
            java.lang.Object r6 = r0.f44508r
            java.lang.Object r1 = vk.d.f()
            int r2 = r0.f44509s
            r3 = 1
            if (r2 == 0) goto L_0x0037
            if (r2 != r3) goto L_0x002f
            java.lang.Object r4 = r0.f44507q
            kotlin.jvm.internal.m0 r4 = (kotlin.jvm.internal.m0) r4
            sk.u.b(r6)     // Catch:{ all -> 0x002d }
            goto L_0x004f
        L_0x002d:
            r5 = move-exception
            goto L_0x0053
        L_0x002f:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L_0x0037:
            sk.u.b(r6)
            kotlin.jvm.internal.m0 r6 = new kotlin.jvm.internal.m0
            r6.<init>()
            on.p$c r2 = new on.p$c     // Catch:{ all -> 0x0051 }
            r2.<init>(r5, r6)     // Catch:{ all -> 0x0051 }
            r0.f44507q = r6     // Catch:{ all -> 0x0051 }
            r0.f44509s = r3     // Catch:{ all -> 0x0051 }
            java.lang.Object r4 = r4.collect(r2, r0)     // Catch:{ all -> 0x0051 }
            if (r4 != r1) goto L_0x004f
            return r1
        L_0x004f:
            r4 = 0
            return r4
        L_0x0051:
            r5 = move-exception
            r4 = r6
        L_0x0053:
            T r4 = r4.f39149a
            java.lang.Throwable r4 = (java.lang.Throwable) r4
            boolean r6 = d(r5, r4)
            if (r6 != 0) goto L_0x0076
            kotlin.coroutines.CoroutineContext r6 = r0.getContext()
            boolean r6 = c(r5, r6)
            if (r6 != 0) goto L_0x0076
            if (r4 != 0) goto L_0x006a
            return r5
        L_0x006a:
            boolean r6 = r5 instanceof java.util.concurrent.CancellationException
            if (r6 == 0) goto L_0x0072
            sk.f.a(r4, r5)
            throw r4
        L_0x0072:
            sk.f.a(r5, r4)
            throw r5
        L_0x0076:
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: on.p.b(on.f, on.g, kotlin.coroutines.d):java.lang.Object");
    }

    private static final boolean c(Throwable th2, CoroutineContext coroutineContext) {
        y1 y1Var = (y1) coroutineContext.get(y1.f43843c0);
        if (y1Var == null || !y1Var.isCancelled()) {
            return false;
        }
        return d(th2, y1Var.D());
    }

    private static final boolean d(Throwable th2, Throwable th3) {
        return th3 != null && Intrinsics.a(th3, th2);
    }
}
