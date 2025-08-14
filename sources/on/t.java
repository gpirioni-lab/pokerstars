package on;

import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.d;
import kotlin.coroutines.jvm.internal.f;
import kotlin.coroutines.jvm.internal.l;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import ln.i;
import ln.m0;
import ln.o0;
import ln.y1;
import on.h0;
import org.jetbrains.annotations.NotNull;
import sk.u;

final /* synthetic */ class t {

    @f(c = "kotlinx.coroutines.flow.FlowKt__ShareKt$launchSharing$1", f = "Share.kt", l = {214, 218, 219, 225}, m = "invokeSuspend")
    static final class a extends l implements Function2<m0, d<? super Unit>, Object> {

        /* renamed from: q  reason: collision with root package name */
        int f44573q;

        /* renamed from: r  reason: collision with root package name */
        final /* synthetic */ h0 f44574r;

        /* renamed from: s  reason: collision with root package name */
        final /* synthetic */ f<T> f44575s;

        /* renamed from: t  reason: collision with root package name */
        final /* synthetic */ w<T> f44576t;

        /* renamed from: u  reason: collision with root package name */
        final /* synthetic */ T f44577u;

        @f(c = "kotlinx.coroutines.flow.FlowKt__ShareKt$launchSharing$1$1", f = "Share.kt", l = {}, m = "invokeSuspend")
        /* renamed from: on.t$a$a  reason: collision with other inner class name */
        static final class C0832a extends l implements Function2<Integer, d<? super Boolean>, Object> {

            /* renamed from: q  reason: collision with root package name */
            int f44578q;

            /* renamed from: r  reason: collision with root package name */
            /* synthetic */ int f44579r;

            C0832a(d<? super C0832a> dVar) {
                super(2, dVar);
            }

            @NotNull
            public final d<Unit> create(Object obj, @NotNull d<?> dVar) {
                C0832a aVar = new C0832a(dVar);
                aVar.f44579r = ((Number) obj).intValue();
                return aVar;
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                return l(((Number) obj).intValue(), (d) obj2);
            }

            public final Object invokeSuspend(@NotNull Object obj) {
                Object unused = d.f();
                if (this.f44578q == 0) {
                    u.b(obj);
                    return kotlin.coroutines.jvm.internal.b.a(this.f44579r > 0);
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Object l(int i10, d<? super Boolean> dVar) {
                return ((C0832a) create(Integer.valueOf(i10), dVar)).invokeSuspend(Unit.f39065a);
            }
        }

        @f(c = "kotlinx.coroutines.flow.FlowKt__ShareKt$launchSharing$1$2", f = "Share.kt", l = {227}, m = "invokeSuspend")
        static final class b extends l implements Function2<f0, d<? super Unit>, Object> {

            /* renamed from: q  reason: collision with root package name */
            int f44580q;

            /* renamed from: r  reason: collision with root package name */
            /* synthetic */ Object f44581r;

            /* renamed from: s  reason: collision with root package name */
            final /* synthetic */ f<T> f44582s;

            /* renamed from: t  reason: collision with root package name */
            final /* synthetic */ w<T> f44583t;

            /* renamed from: u  reason: collision with root package name */
            final /* synthetic */ T f44584u;

            /* renamed from: on.t$a$b$a  reason: collision with other inner class name */
            public /* synthetic */ class C0833a {

                /* renamed from: a  reason: collision with root package name */
                public static final /* synthetic */ int[] f44585a;

                /* JADX WARNING: Can't wrap try/catch for region: R(9:0|1|2|3|4|5|6|7|9) */
                /* JADX WARNING: Failed to process nested try/catch */
                /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0010 */
                /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x0019 */
                static {
                    /*
                        on.f0[] r0 = on.f0.values()
                        int r0 = r0.length
                        int[] r0 = new int[r0]
                        on.f0 r1 = on.f0.START     // Catch:{ NoSuchFieldError -> 0x0010 }
                        int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0010 }
                        r2 = 1
                        r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0010 }
                    L_0x0010:
                        on.f0 r1 = on.f0.STOP     // Catch:{ NoSuchFieldError -> 0x0019 }
                        int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0019 }
                        r2 = 2
                        r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0019 }
                    L_0x0019:
                        on.f0 r1 = on.f0.STOP_AND_RESET_REPLAY_CACHE     // Catch:{ NoSuchFieldError -> 0x0022 }
                        int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0022 }
                        r2 = 3
                        r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0022 }
                    L_0x0022:
                        f44585a = r0
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: on.t.a.b.C0833a.<clinit>():void");
                }
            }

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            b(f<? extends T> fVar, w<T> wVar, T t10, d<? super b> dVar) {
                super(2, dVar);
                this.f44582s = fVar;
                this.f44583t = wVar;
                this.f44584u = t10;
            }

            @NotNull
            public final d<Unit> create(Object obj, @NotNull d<?> dVar) {
                b bVar = new b(this.f44582s, this.f44583t, this.f44584u, dVar);
                bVar.f44581r = obj;
                return bVar;
            }

            public final Object invokeSuspend(@NotNull Object obj) {
                Object f10 = d.f();
                int i10 = this.f44580q;
                if (i10 == 0) {
                    u.b(obj);
                    int i11 = C0833a.f44585a[((f0) this.f44581r).ordinal()];
                    if (i11 == 1) {
                        f<T> fVar = this.f44582s;
                        w<T> wVar = this.f44583t;
                        this.f44580q = 1;
                        if (fVar.collect(wVar, this) == f10) {
                            return f10;
                        }
                    } else if (i11 == 3) {
                        T t10 = this.f44584u;
                        if (t10 == d0.f44397a) {
                            this.f44583t.k();
                        } else {
                            this.f44583t.a(t10);
                        }
                    }
                } else if (i10 == 1) {
                    u.b(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                return Unit.f39065a;
            }

            /* renamed from: l */
            public final Object invoke(@NotNull f0 f0Var, d<? super Unit> dVar) {
                return ((b) create(f0Var, dVar)).invokeSuspend(Unit.f39065a);
            }
        }

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        a(h0 h0Var, f<? extends T> fVar, w<T> wVar, T t10, d<? super a> dVar) {
            super(2, dVar);
            this.f44574r = h0Var;
            this.f44575s = fVar;
            this.f44576t = wVar;
            this.f44577u = t10;
        }

        @NotNull
        public final d<Unit> create(Object obj, @NotNull d<?> dVar) {
            return new a(this.f44574r, this.f44575s, this.f44576t, this.f44577u, dVar);
        }

        public final Object invoke(@NotNull m0 m0Var, d<? super Unit> dVar) {
            return ((a) create(m0Var, dVar)).invokeSuspend(Unit.f39065a);
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            Object f10 = d.f();
            int i10 = this.f44573q;
            if (i10 != 0) {
                if (i10 != 1) {
                    if (i10 == 2) {
                        u.b(obj);
                    } else if (!(i10 == 3 || i10 == 4)) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                }
                u.b(obj);
                return Unit.f39065a;
            }
            u.b(obj);
            h0 h0Var = this.f44574r;
            h0.a aVar = h0.f44413a;
            if (h0Var == aVar.c()) {
                f<T> fVar = this.f44575s;
                w<T> wVar = this.f44576t;
                this.f44573q = 1;
                if (fVar.collect(wVar, this) == f10) {
                    return f10;
                }
            } else if (this.f44574r == aVar.d()) {
                l0<Integer> c10 = this.f44576t.c();
                C0832a aVar2 = new C0832a((d<? super C0832a>) null);
                this.f44573q = 2;
                if (h.y(c10, aVar2, this) == f10) {
                    return f10;
                }
            } else {
                f<f0> q10 = h.q(this.f44574r.a(this.f44576t.c()));
                b bVar = new b(this.f44575s, this.f44576t, this.f44577u, (d<? super b>) null);
                this.f44573q = 4;
                if (h.i(q10, bVar, this) == f10) {
                    return f10;
                }
            }
            return Unit.f39065a;
            f<T> fVar2 = this.f44575s;
            w<T> wVar2 = this.f44576t;
            this.f44573q = 3;
            if (fVar2.collect(wVar2, this) == f10) {
                return f10;
            }
            return Unit.f39065a;
        }
    }

    @NotNull
    public static final <T> b0<T> a(@NotNull w<T> wVar) {
        return new y(wVar, (y1) null);
    }

    @NotNull
    public static final <T> l0<T> b(@NotNull x<T> xVar) {
        return new z(xVar, (y1) null);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:12:0x002d, code lost:
        if (r3 == 0) goto L_0x0034;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:2:0x000f, code lost:
        r1 = (pn.e) r7;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static final <T> on.g0<T> c(on.f<? extends T> r7, int r8) {
        /*
            nn.d$a r0 = nn.d.f44188d0
            int r0 = r0.a()
            int r0 = hl.m.d(r8, r0)
            int r0 = r0 - r8
            boolean r1 = r7 instanceof pn.e
            if (r1 == 0) goto L_0x003d
            r1 = r7
            pn.e r1 = (pn.e) r1
            on.f r2 = r1.i()
            if (r2 == 0) goto L_0x003d
            on.g0 r7 = new on.g0
            int r3 = r1.f45610b
            r4 = -3
            r5 = 0
            if (r3 == r4) goto L_0x0027
            r4 = -2
            if (r3 == r4) goto L_0x0027
            if (r3 == 0) goto L_0x0027
            r0 = r3
            goto L_0x0035
        L_0x0027:
            nn.a r4 = r1.f45611c
            nn.a r6 = nn.a.SUSPEND
            if (r4 != r6) goto L_0x0030
            if (r3 != 0) goto L_0x0035
            goto L_0x0034
        L_0x0030:
            if (r8 != 0) goto L_0x0034
            r0 = 1
            goto L_0x0035
        L_0x0034:
            r0 = 0
        L_0x0035:
            nn.a r8 = r1.f45611c
            kotlin.coroutines.CoroutineContext r1 = r1.f45609a
            r7.<init>(r2, r0, r8, r1)
            return r7
        L_0x003d:
            on.g0 r8 = new on.g0
            nn.a r1 = nn.a.SUSPEND
            kotlin.coroutines.g r2 = kotlin.coroutines.g.f39114a
            r8.<init>(r7, r0, r1, r2)
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: on.t.c(on.f, int):on.g0");
    }

    private static final <T> y1 d(m0 m0Var, CoroutineContext coroutineContext, f<? extends T> fVar, w<T> wVar, h0 h0Var, T t10) {
        o0 o0Var;
        if (Intrinsics.a(h0Var, h0.f44413a.c())) {
            o0Var = o0.DEFAULT;
        } else {
            o0Var = o0.UNDISPATCHED;
        }
        return i.c(m0Var, coroutineContext, o0Var, new a(h0Var, fVar, wVar, t10, (d<? super a>) null));
    }

    @NotNull
    public static final <T> b0<T> e(@NotNull b0<? extends T> b0Var, @NotNull Function2<? super g<? super T>, ? super d<? super Unit>, ? extends Object> function2) {
        return new q0(b0Var, function2);
    }

    @NotNull
    public static final <T> b0<T> f(@NotNull f<? extends T> fVar, @NotNull m0 m0Var, @NotNull h0 h0Var, int i10) {
        g0<? extends T> c10 = c(fVar, i10);
        w a10 = d0.a(i10, c10.f44410b, c10.f44411c);
        return new y(a10, d(m0Var, c10.f44412d, c10.f44409a, a10, h0Var, d0.f44397a));
    }

    public static /* synthetic */ b0 g(f fVar, m0 m0Var, h0 h0Var, int i10, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            i10 = 0;
        }
        return h.L(fVar, m0Var, h0Var, i10);
    }

    @NotNull
    public static final <T> l0<T> h(@NotNull f<? extends T> fVar, @NotNull m0 m0Var, @NotNull h0 h0Var, T t10) {
        g0<? extends T> c10 = c(fVar, 1);
        x a10 = n0.a(t10);
        return new z(a10, d(m0Var, c10.f44412d, c10.f44409a, a10, h0Var, t10));
    }
}
