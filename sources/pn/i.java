package pn;

import cl.n;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.d;
import kotlin.coroutines.jvm.internal.f;
import kotlin.coroutines.jvm.internal.l;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import ln.m0;
import ln.n0;
import ln.y1;
import on.g;
import org.jetbrains.annotations.NotNull;
import sk.u;

public final class i<T, R> extends g<T, R> {
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    public final n<g<? super R>, T, d<? super Unit>, Object> f45623e;

    @f(c = "kotlinx.coroutines.flow.internal.ChannelFlowTransformLatest$flowCollect$3", f = "Merge.kt", l = {27}, m = "invokeSuspend")
    static final class a extends l implements Function2<m0, d<? super Unit>, Object> {

        /* renamed from: q  reason: collision with root package name */
        int f45624q;

        /* renamed from: r  reason: collision with root package name */
        private /* synthetic */ Object f45625r;

        /* renamed from: s  reason: collision with root package name */
        final /* synthetic */ i<T, R> f45626s;

        /* renamed from: t  reason: collision with root package name */
        final /* synthetic */ g<R> f45627t;

        /* renamed from: pn.i$a$a  reason: collision with other inner class name */
        static final class C0844a<T> implements g {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ kotlin.jvm.internal.m0<y1> f45628a;

            /* renamed from: b  reason: collision with root package name */
            final /* synthetic */ m0 f45629b;

            /* renamed from: c  reason: collision with root package name */
            final /* synthetic */ i<T, R> f45630c;

            /* renamed from: d  reason: collision with root package name */
            final /* synthetic */ g<R> f45631d;

            @f(c = "kotlinx.coroutines.flow.internal.ChannelFlowTransformLatest$flowCollect$3$1$2", f = "Merge.kt", l = {34}, m = "invokeSuspend")
            /* renamed from: pn.i$a$a$a  reason: collision with other inner class name */
            static final class C0845a extends l implements Function2<m0, d<? super Unit>, Object> {

                /* renamed from: q  reason: collision with root package name */
                int f45632q;

                /* renamed from: r  reason: collision with root package name */
                final /* synthetic */ i<T, R> f45633r;

                /* renamed from: s  reason: collision with root package name */
                final /* synthetic */ g<R> f45634s;

                /* renamed from: t  reason: collision with root package name */
                final /* synthetic */ T f45635t;

                /* JADX INFO: super call moved to the top of the method (can break code semantics) */
                C0845a(i<T, R> iVar, g<? super R> gVar, T t10, d<? super C0845a> dVar) {
                    super(2, dVar);
                    this.f45633r = iVar;
                    this.f45634s = gVar;
                    this.f45635t = t10;
                }

                @NotNull
                public final d<Unit> create(Object obj, @NotNull d<?> dVar) {
                    return new C0845a(this.f45633r, this.f45634s, this.f45635t, dVar);
                }

                public final Object invoke(@NotNull m0 m0Var, d<? super Unit> dVar) {
                    return ((C0845a) create(m0Var, dVar)).invokeSuspend(Unit.f39065a);
                }

                public final Object invokeSuspend(@NotNull Object obj) {
                    Object f10 = d.f();
                    int i10 = this.f45632q;
                    if (i10 == 0) {
                        u.b(obj);
                        n s10 = this.f45633r.f45623e;
                        g<R> gVar = this.f45634s;
                        T t10 = this.f45635t;
                        this.f45632q = 1;
                        if (s10.invoke(gVar, t10, this) == f10) {
                            return f10;
                        }
                    } else if (i10 == 1) {
                        u.b(obj);
                    } else {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    return Unit.f39065a;
                }
            }

            @f(c = "kotlinx.coroutines.flow.internal.ChannelFlowTransformLatest$flowCollect$3$1", f = "Merge.kt", l = {30}, m = "emit")
            /* renamed from: pn.i$a$a$b */
            static final class b extends kotlin.coroutines.jvm.internal.d {

                /* renamed from: q  reason: collision with root package name */
                Object f45636q;

                /* renamed from: r  reason: collision with root package name */
                Object f45637r;

                /* renamed from: s  reason: collision with root package name */
                Object f45638s;

                /* renamed from: t  reason: collision with root package name */
                /* synthetic */ Object f45639t;

                /* renamed from: u  reason: collision with root package name */
                final /* synthetic */ C0844a<T> f45640u;

                /* renamed from: v  reason: collision with root package name */
                int f45641v;

                /* JADX INFO: super call moved to the top of the method (can break code semantics) */
                b(C0844a<? super T> aVar, d<? super b> dVar) {
                    super(dVar);
                    this.f45640u = aVar;
                }

                public final Object invokeSuspend(@NotNull Object obj) {
                    this.f45639t = obj;
                    this.f45641v |= Integer.MIN_VALUE;
                    return this.f45640u.emit(null, this);
                }
            }

            C0844a(kotlin.jvm.internal.m0<y1> m0Var, m0 m0Var2, i<T, R> iVar, g<? super R> gVar) {
                this.f45628a = m0Var;
                this.f45629b = m0Var2;
                this.f45630c = iVar;
                this.f45631d = gVar;
            }

            /* JADX WARNING: Removed duplicated region for block: B:12:0x003b  */
            /* JADX WARNING: Removed duplicated region for block: B:8:0x0023  */
            /* Code decompiled incorrectly, please refer to instructions dump. */
            public final java.lang.Object emit(T r8, @org.jetbrains.annotations.NotNull kotlin.coroutines.d<? super kotlin.Unit> r9) {
                /*
                    r7 = this;
                    boolean r0 = r9 instanceof pn.i.a.C0844a.b
                    if (r0 == 0) goto L_0x0013
                    r0 = r9
                    pn.i$a$a$b r0 = (pn.i.a.C0844a.b) r0
                    int r1 = r0.f45641v
                    r2 = -2147483648(0xffffffff80000000, float:-0.0)
                    r3 = r1 & r2
                    if (r3 == 0) goto L_0x0013
                    int r1 = r1 - r2
                    r0.f45641v = r1
                    goto L_0x0018
                L_0x0013:
                    pn.i$a$a$b r0 = new pn.i$a$a$b
                    r0.<init>(r7, r9)
                L_0x0018:
                    java.lang.Object r9 = r0.f45639t
                    java.lang.Object r1 = vk.d.f()
                    int r2 = r0.f45641v
                    r3 = 1
                    if (r2 == 0) goto L_0x003b
                    if (r2 != r3) goto L_0x0033
                    java.lang.Object r8 = r0.f45638s
                    ln.y1 r8 = (ln.y1) r8
                    java.lang.Object r8 = r0.f45637r
                    java.lang.Object r0 = r0.f45636q
                    pn.i$a$a r0 = (pn.i.a.C0844a) r0
                    sk.u.b(r9)
                    goto L_0x005e
                L_0x0033:
                    java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
                    java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
                    r8.<init>(r9)
                    throw r8
                L_0x003b:
                    sk.u.b(r9)
                    kotlin.jvm.internal.m0<ln.y1> r9 = r7.f45628a
                    T r9 = r9.f39149a
                    ln.y1 r9 = (ln.y1) r9
                    if (r9 == 0) goto L_0x005d
                    pn.j r2 = new pn.j
                    r2.<init>()
                    r9.a(r2)
                    r0.f45636q = r7
                    r0.f45637r = r8
                    r0.f45638s = r9
                    r0.f45641v = r3
                    java.lang.Object r9 = r9.q0(r0)
                    if (r9 != r1) goto L_0x005d
                    return r1
                L_0x005d:
                    r0 = r7
                L_0x005e:
                    kotlin.jvm.internal.m0<ln.y1> r9 = r0.f45628a
                    ln.m0 r1 = r0.f45629b
                    r2 = 0
                    ln.o0 r3 = ln.o0.UNDISPATCHED
                    pn.i$a$a$a r4 = new pn.i$a$a$a
                    pn.i<T, R> r5 = r0.f45630c
                    on.g<R> r0 = r0.f45631d
                    r6 = 0
                    r4.<init>(r5, r0, r8, r6)
                    r5 = 1
                    ln.y1 r8 = ln.k.d(r1, r2, r3, r4, r5, r6)
                    r9.f39149a = r8
                    kotlin.Unit r8 = kotlin.Unit.f39065a
                    return r8
                */
                throw new UnsupportedOperationException("Method not decompiled: pn.i.a.C0844a.emit(java.lang.Object, kotlin.coroutines.d):java.lang.Object");
            }
        }

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        a(i<T, R> iVar, g<? super R> gVar, d<? super a> dVar) {
            super(2, dVar);
            this.f45626s = iVar;
            this.f45627t = gVar;
        }

        @NotNull
        public final d<Unit> create(Object obj, @NotNull d<?> dVar) {
            a aVar = new a(this.f45626s, this.f45627t, dVar);
            aVar.f45625r = obj;
            return aVar;
        }

        public final Object invoke(@NotNull m0 m0Var, d<? super Unit> dVar) {
            return ((a) create(m0Var, dVar)).invokeSuspend(Unit.f39065a);
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            Object f10 = d.f();
            int i10 = this.f45624q;
            if (i10 == 0) {
                u.b(obj);
                kotlin.jvm.internal.m0 m0Var = new kotlin.jvm.internal.m0();
                i<T, R> iVar = this.f45626s;
                on.f<S> fVar = iVar.f45619d;
                C0844a aVar = new C0844a(m0Var, (m0) this.f45625r, iVar, this.f45627t);
                this.f45624q = 1;
                if (fVar.collect(aVar, this) == f10) {
                    return f10;
                }
            } else if (i10 == 1) {
                u.b(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            return Unit.f39065a;
        }
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ i(n nVar, on.f fVar, CoroutineContext coroutineContext, int i10, nn.a aVar, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(nVar, fVar, (i11 & 4) != 0 ? kotlin.coroutines.g.f39114a : coroutineContext, (i11 & 8) != 0 ? -2 : i10, (i11 & 16) != 0 ? nn.a.SUSPEND : aVar);
    }

    /* access modifiers changed from: protected */
    @NotNull
    public e<R> h(@NotNull CoroutineContext coroutineContext, int i10, @NotNull nn.a aVar) {
        return new i(this.f45623e, this.f45619d, coroutineContext, i10, aVar);
    }

    /* access modifiers changed from: protected */
    public Object r(@NotNull g<? super R> gVar, @NotNull d<? super Unit> dVar) {
        Object f10 = n0.f(new a(this, gVar, (d<? super a>) null), dVar);
        return f10 == d.f() ? f10 : Unit.f39065a;
    }

    public i(@NotNull n<? super g<? super R>, ? super T, ? super d<? super Unit>, ? extends Object> nVar, @NotNull on.f<? extends T> fVar, @NotNull CoroutineContext coroutineContext, int i10, @NotNull nn.a aVar) {
        super(fVar, coroutineContext, i10, aVar);
        this.f45623e = nVar;
    }
}
