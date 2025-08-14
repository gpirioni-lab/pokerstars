package on;

import cl.n;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.f;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.m0;
import org.jetbrains.annotations.NotNull;

final /* synthetic */ class u {

    public static final class a implements f<T> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ f f44586a;

        /* renamed from: on.u$a$a  reason: collision with other inner class name */
        public static final class C0834a<T> implements g {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ g f44587a;

            @f(c = "kotlinx.coroutines.flow.FlowKt__TransformKt$filterNotNull$$inlined$unsafeTransform$1$2", f = "Transform.kt", l = {223}, m = "emit")
            /* renamed from: on.u$a$a$a  reason: collision with other inner class name */
            public static final class C0835a extends kotlin.coroutines.jvm.internal.d {

                /* renamed from: q  reason: collision with root package name */
                /* synthetic */ Object f44588q;

                /* renamed from: r  reason: collision with root package name */
                int f44589r;

                /* renamed from: s  reason: collision with root package name */
                final /* synthetic */ C0834a f44590s;

                /* JADX INFO: super call moved to the top of the method (can break code semantics) */
                public C0835a(C0834a aVar, kotlin.coroutines.d dVar) {
                    super(dVar);
                    this.f44590s = aVar;
                }

                public final Object invokeSuspend(@NotNull Object obj) {
                    this.f44588q = obj;
                    this.f44589r |= Integer.MIN_VALUE;
                    return this.f44590s.emit(null, this);
                }
            }

            public C0834a(g gVar) {
                this.f44587a = gVar;
            }

            /* JADX WARNING: Removed duplicated region for block: B:12:0x0031  */
            /* JADX WARNING: Removed duplicated region for block: B:8:0x0023  */
            /* Code decompiled incorrectly, please refer to instructions dump. */
            public final java.lang.Object emit(T r5, @org.jetbrains.annotations.NotNull kotlin.coroutines.d<? super kotlin.Unit> r6) {
                /*
                    r4 = this;
                    boolean r0 = r6 instanceof on.u.a.C0834a.C0835a
                    if (r0 == 0) goto L_0x0013
                    r0 = r6
                    on.u$a$a$a r0 = (on.u.a.C0834a.C0835a) r0
                    int r1 = r0.f44589r
                    r2 = -2147483648(0xffffffff80000000, float:-0.0)
                    r3 = r1 & r2
                    if (r3 == 0) goto L_0x0013
                    int r1 = r1 - r2
                    r0.f44589r = r1
                    goto L_0x0018
                L_0x0013:
                    on.u$a$a$a r0 = new on.u$a$a$a
                    r0.<init>(r4, r6)
                L_0x0018:
                    java.lang.Object r6 = r0.f44588q
                    java.lang.Object r1 = vk.d.f()
                    int r2 = r0.f44589r
                    r3 = 1
                    if (r2 == 0) goto L_0x0031
                    if (r2 != r3) goto L_0x0029
                    sk.u.b(r6)
                    goto L_0x0041
                L_0x0029:
                    java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                    java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                    r5.<init>(r6)
                    throw r5
                L_0x0031:
                    sk.u.b(r6)
                    on.g r6 = r4.f44587a
                    if (r5 == 0) goto L_0x0041
                    r0.f44589r = r3
                    java.lang.Object r5 = r6.emit(r5, r0)
                    if (r5 != r1) goto L_0x0041
                    return r1
                L_0x0041:
                    kotlin.Unit r5 = kotlin.Unit.f39065a
                    return r5
                */
                throw new UnsupportedOperationException("Method not decompiled: on.u.a.C0834a.emit(java.lang.Object, kotlin.coroutines.d):java.lang.Object");
            }
        }

        public a(f fVar) {
            this.f44586a = fVar;
        }

        public Object collect(@NotNull g gVar, @NotNull kotlin.coroutines.d dVar) {
            Object collect = this.f44586a.collect(new C0834a(gVar), dVar);
            if (collect == d.f()) {
                return collect;
            }
            return Unit.f39065a;
        }
    }

    public static final class b implements f<T> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ f f44591a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ Function2 f44592b;

        public static final class a<T> implements g {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ g f44593a;

            /* renamed from: b  reason: collision with root package name */
            final /* synthetic */ Function2 f44594b;

            @f(c = "kotlinx.coroutines.flow.FlowKt__TransformKt$onEach$$inlined$unsafeTransform$1$2", f = "Transform.kt", l = {223, 224}, m = "emit")
            /* renamed from: on.u$b$a$a  reason: collision with other inner class name */
            public static final class C0836a extends kotlin.coroutines.jvm.internal.d {

                /* renamed from: q  reason: collision with root package name */
                /* synthetic */ Object f44595q;

                /* renamed from: r  reason: collision with root package name */
                int f44596r;

                /* renamed from: s  reason: collision with root package name */
                final /* synthetic */ a f44597s;

                /* renamed from: t  reason: collision with root package name */
                Object f44598t;

                /* renamed from: u  reason: collision with root package name */
                Object f44599u;

                /* JADX INFO: super call moved to the top of the method (can break code semantics) */
                public C0836a(a aVar, kotlin.coroutines.d dVar) {
                    super(dVar);
                    this.f44597s = aVar;
                }

                public final Object invokeSuspend(@NotNull Object obj) {
                    this.f44595q = obj;
                    this.f44596r |= Integer.MIN_VALUE;
                    return this.f44597s.emit(null, this);
                }
            }

            public a(g gVar, Function2 function2) {
                this.f44593a = gVar;
                this.f44594b = function2;
            }

            /* JADX WARNING: Removed duplicated region for block: B:14:0x003e  */
            /* JADX WARNING: Removed duplicated region for block: B:20:0x0069 A[RETURN] */
            /* JADX WARNING: Removed duplicated region for block: B:8:0x0024  */
            /* Code decompiled incorrectly, please refer to instructions dump. */
            public final java.lang.Object emit(T r6, @org.jetbrains.annotations.NotNull kotlin.coroutines.d<? super kotlin.Unit> r7) {
                /*
                    r5 = this;
                    boolean r0 = r7 instanceof on.u.b.a.C0836a
                    if (r0 == 0) goto L_0x0013
                    r0 = r7
                    on.u$b$a$a r0 = (on.u.b.a.C0836a) r0
                    int r1 = r0.f44596r
                    r2 = -2147483648(0xffffffff80000000, float:-0.0)
                    r3 = r1 & r2
                    if (r3 == 0) goto L_0x0013
                    int r1 = r1 - r2
                    r0.f44596r = r1
                    goto L_0x0018
                L_0x0013:
                    on.u$b$a$a r0 = new on.u$b$a$a
                    r0.<init>(r5, r7)
                L_0x0018:
                    java.lang.Object r7 = r0.f44595q
                    java.lang.Object r1 = vk.d.f()
                    int r2 = r0.f44596r
                    r3 = 2
                    r4 = 1
                    if (r2 == 0) goto L_0x003e
                    if (r2 == r4) goto L_0x0034
                    if (r2 != r3) goto L_0x002c
                    sk.u.b(r7)
                    goto L_0x006a
                L_0x002c:
                    java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                    java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                    r6.<init>(r7)
                    throw r6
                L_0x0034:
                    java.lang.Object r6 = r0.f44599u
                    on.g r6 = (on.g) r6
                    java.lang.Object r2 = r0.f44598t
                    sk.u.b(r7)
                    goto L_0x005c
                L_0x003e:
                    sk.u.b(r7)
                    on.g r7 = r5.f44593a
                    kotlin.jvm.functions.Function2 r2 = r5.f44594b
                    r0.f44598t = r6
                    r0.f44599u = r7
                    r0.f44596r = r4
                    r4 = 6
                    kotlin.jvm.internal.q.c(r4)
                    java.lang.Object r2 = r2.invoke(r6, r0)
                    r4 = 7
                    kotlin.jvm.internal.q.c(r4)
                    if (r2 != r1) goto L_0x005a
                    return r1
                L_0x005a:
                    r2 = r6
                    r6 = r7
                L_0x005c:
                    r7 = 0
                    r0.f44598t = r7
                    r0.f44599u = r7
                    r0.f44596r = r3
                    java.lang.Object r6 = r6.emit(r2, r0)
                    if (r6 != r1) goto L_0x006a
                    return r1
                L_0x006a:
                    kotlin.Unit r6 = kotlin.Unit.f39065a
                    return r6
                */
                throw new UnsupportedOperationException("Method not decompiled: on.u.b.a.emit(java.lang.Object, kotlin.coroutines.d):java.lang.Object");
            }
        }

        public b(f fVar, Function2 function2) {
            this.f44591a = fVar;
            this.f44592b = function2;
        }

        public Object collect(@NotNull g gVar, @NotNull kotlin.coroutines.d dVar) {
            Object collect = this.f44591a.collect(new a(gVar, this.f44592b), dVar);
            if (collect == d.f()) {
                return collect;
            }
            return Unit.f39065a;
        }
    }

    public static final class c implements f<R> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Object f44600a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ f f44601b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ n f44602c;

        @f(c = "kotlinx.coroutines.flow.FlowKt__TransformKt$runningFold$$inlined$unsafeFlow$1", f = "Transform.kt", l = {114, 115}, m = "collect")
        public static final class a extends kotlin.coroutines.jvm.internal.d {

            /* renamed from: q  reason: collision with root package name */
            /* synthetic */ Object f44603q;

            /* renamed from: r  reason: collision with root package name */
            int f44604r;

            /* renamed from: s  reason: collision with root package name */
            final /* synthetic */ c f44605s;

            /* renamed from: t  reason: collision with root package name */
            Object f44606t;

            /* renamed from: u  reason: collision with root package name */
            Object f44607u;

            /* renamed from: v  reason: collision with root package name */
            Object f44608v;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            public a(c cVar, kotlin.coroutines.d dVar) {
                super(dVar);
                this.f44605s = cVar;
            }

            public final Object invokeSuspend(@NotNull Object obj) {
                this.f44603q = obj;
                this.f44604r |= Integer.MIN_VALUE;
                return this.f44605s.collect((g) null, this);
            }
        }

        public c(Object obj, f fVar, n nVar) {
            this.f44600a = obj;
            this.f44601b = fVar;
            this.f44602c = nVar;
        }

        /* JADX WARNING: Removed duplicated region for block: B:14:0x0044  */
        /* JADX WARNING: Removed duplicated region for block: B:20:0x007a A[RETURN] */
        /* JADX WARNING: Removed duplicated region for block: B:8:0x0024  */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public java.lang.Object collect(@org.jetbrains.annotations.NotNull on.g<? super R> r7, @org.jetbrains.annotations.NotNull kotlin.coroutines.d<? super kotlin.Unit> r8) {
            /*
                r6 = this;
                boolean r0 = r8 instanceof on.u.c.a
                if (r0 == 0) goto L_0x0013
                r0 = r8
                on.u$c$a r0 = (on.u.c.a) r0
                int r1 = r0.f44604r
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L_0x0013
                int r1 = r1 - r2
                r0.f44604r = r1
                goto L_0x0018
            L_0x0013:
                on.u$c$a r0 = new on.u$c$a
                r0.<init>(r6, r8)
            L_0x0018:
                java.lang.Object r8 = r0.f44603q
                java.lang.Object r1 = vk.d.f()
                int r2 = r0.f44604r
                r3 = 2
                r4 = 1
                if (r2 == 0) goto L_0x0044
                if (r2 == r4) goto L_0x0034
                if (r2 != r3) goto L_0x002c
                sk.u.b(r8)
                goto L_0x007b
            L_0x002c:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r8)
                throw r7
            L_0x0034:
                java.lang.Object r7 = r0.f44608v
                kotlin.jvm.internal.m0 r7 = (kotlin.jvm.internal.m0) r7
                java.lang.Object r2 = r0.f44607u
                on.g r2 = (on.g) r2
                java.lang.Object r4 = r0.f44606t
                on.u$c r4 = (on.u.c) r4
                sk.u.b(r8)
                goto L_0x0062
            L_0x0044:
                sk.u.b(r8)
                kotlin.jvm.internal.m0 r8 = new kotlin.jvm.internal.m0
                r8.<init>()
                java.lang.Object r2 = r6.f44600a
                r8.f39149a = r2
                r0.f44606t = r6
                r0.f44607u = r7
                r0.f44608v = r8
                r0.f44604r = r4
                java.lang.Object r2 = r7.emit(r2, r0)
                if (r2 != r1) goto L_0x005f
                return r1
            L_0x005f:
                r4 = r6
                r2 = r7
                r7 = r8
            L_0x0062:
                on.f r8 = r4.f44601b
                on.u$d r5 = new on.u$d
                cl.n r4 = r4.f44602c
                r5.<init>(r7, r4, r2)
                r7 = 0
                r0.f44606t = r7
                r0.f44607u = r7
                r0.f44608v = r7
                r0.f44604r = r3
                java.lang.Object r7 = r8.collect(r5, r0)
                if (r7 != r1) goto L_0x007b
                return r1
            L_0x007b:
                kotlin.Unit r7 = kotlin.Unit.f39065a
                return r7
            */
            throw new UnsupportedOperationException("Method not decompiled: on.u.c.collect(on.g, kotlin.coroutines.d):java.lang.Object");
        }
    }

    static final class d<T> implements g {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ m0<R> f44609a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ n<R, T, kotlin.coroutines.d<? super R>, Object> f44610b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ g<R> f44611c;

        @f(c = "kotlinx.coroutines.flow.FlowKt__TransformKt$runningFold$1$1", f = "Transform.kt", l = {109, 110}, m = "emit")
        static final class a extends kotlin.coroutines.jvm.internal.d {

            /* renamed from: q  reason: collision with root package name */
            Object f44612q;

            /* renamed from: r  reason: collision with root package name */
            Object f44613r;

            /* renamed from: s  reason: collision with root package name */
            /* synthetic */ Object f44614s;

            /* renamed from: t  reason: collision with root package name */
            final /* synthetic */ d<T> f44615t;

            /* renamed from: u  reason: collision with root package name */
            int f44616u;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            a(d<? super T> dVar, kotlin.coroutines.d<? super a> dVar2) {
                super(dVar2);
                this.f44615t = dVar;
            }

            public final Object invokeSuspend(@NotNull Object obj) {
                this.f44614s = obj;
                this.f44616u |= Integer.MIN_VALUE;
                return this.f44615t.emit(null, this);
            }
        }

        d(m0<R> m0Var, n<? super R, ? super T, ? super kotlin.coroutines.d<? super R>, ? extends Object> nVar, g<? super R> gVar) {
            this.f44609a = m0Var;
            this.f44610b = nVar;
            this.f44611c = gVar;
        }

        /* JADX WARNING: Removed duplicated region for block: B:14:0x0040  */
        /* JADX WARNING: Removed duplicated region for block: B:20:0x006f A[RETURN] */
        /* JADX WARNING: Removed duplicated region for block: B:8:0x0024  */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final java.lang.Object emit(T r8, @org.jetbrains.annotations.NotNull kotlin.coroutines.d<? super kotlin.Unit> r9) {
            /*
                r7 = this;
                boolean r0 = r9 instanceof on.u.d.a
                if (r0 == 0) goto L_0x0013
                r0 = r9
                on.u$d$a r0 = (on.u.d.a) r0
                int r1 = r0.f44616u
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L_0x0013
                int r1 = r1 - r2
                r0.f44616u = r1
                goto L_0x0018
            L_0x0013:
                on.u$d$a r0 = new on.u$d$a
                r0.<init>(r7, r9)
            L_0x0018:
                java.lang.Object r9 = r0.f44614s
                java.lang.Object r1 = vk.d.f()
                int r2 = r0.f44616u
                r3 = 2
                r4 = 1
                if (r2 == 0) goto L_0x0040
                if (r2 == r4) goto L_0x0034
                if (r2 != r3) goto L_0x002c
                sk.u.b(r9)
                goto L_0x0070
            L_0x002c:
                java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
                java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
                r8.<init>(r9)
                throw r8
            L_0x0034:
                java.lang.Object r8 = r0.f44613r
                kotlin.jvm.internal.m0 r8 = (kotlin.jvm.internal.m0) r8
                java.lang.Object r2 = r0.f44612q
                on.u$d r2 = (on.u.d) r2
                sk.u.b(r9)
                goto L_0x005a
            L_0x0040:
                sk.u.b(r9)
                kotlin.jvm.internal.m0<R> r9 = r7.f44609a
                cl.n<R, T, kotlin.coroutines.d<? super R>, java.lang.Object> r2 = r7.f44610b
                T r5 = r9.f39149a
                r0.f44612q = r7
                r0.f44613r = r9
                r0.f44616u = r4
                java.lang.Object r8 = r2.invoke(r5, r8, r0)
                if (r8 != r1) goto L_0x0056
                return r1
            L_0x0056:
                r2 = r7
                r6 = r9
                r9 = r8
                r8 = r6
            L_0x005a:
                r8.f39149a = r9
                on.g<R> r8 = r2.f44611c
                kotlin.jvm.internal.m0<R> r9 = r2.f44609a
                T r9 = r9.f39149a
                r2 = 0
                r0.f44612q = r2
                r0.f44613r = r2
                r0.f44616u = r3
                java.lang.Object r8 = r8.emit(r9, r0)
                if (r8 != r1) goto L_0x0070
                return r1
            L_0x0070:
                kotlin.Unit r8 = kotlin.Unit.f39065a
                return r8
            */
            throw new UnsupportedOperationException("Method not decompiled: on.u.d.emit(java.lang.Object, kotlin.coroutines.d):java.lang.Object");
        }
    }

    @NotNull
    public static final <T> f<T> a(@NotNull f<? extends T> fVar) {
        return new a(fVar);
    }

    @NotNull
    public static final <T> f<T> b(@NotNull f<? extends T> fVar, @NotNull Function2<? super T, ? super kotlin.coroutines.d<? super Unit>, ? extends Object> function2) {
        return new b(fVar, function2);
    }

    @NotNull
    public static final <T, R> f<R> c(@NotNull f<? extends T> fVar, R r10, @NotNull n<? super R, ? super T, ? super kotlin.coroutines.d<? super R>, ? extends Object> nVar) {
        return new c(r10, fVar, nVar);
    }
}
