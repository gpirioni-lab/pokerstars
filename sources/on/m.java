package on;

import cl.n;
import kotlin.Unit;
import kotlin.coroutines.d;
import kotlin.coroutines.jvm.internal.f;
import kotlin.coroutines.jvm.internal.l;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.t;
import ln.m0;
import nn.h;
import nn.r;
import org.jetbrains.annotations.NotNull;
import pn.s;
import sk.u;

final /* synthetic */ class m {

    static final class a extends t implements Function1<T, Long> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ long f44442l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        a(long j10) {
            super(1);
            this.f44442l = j10;
        }

        @NotNull
        /* renamed from: a */
        public final Long invoke(T t10) {
            return Long.valueOf(this.f44442l);
        }
    }

    @f(c = "kotlinx.coroutines.flow.FlowKt__DelayKt$debounceInternal$1", f = "Delay.kt", l = {221, 416}, m = "invokeSuspend")
    static final class b extends l implements n<m0, g<? super T>, d<? super Unit>, Object> {

        /* renamed from: q  reason: collision with root package name */
        Object f44443q;

        /* renamed from: r  reason: collision with root package name */
        Object f44444r;

        /* renamed from: s  reason: collision with root package name */
        int f44445s;

        /* renamed from: t  reason: collision with root package name */
        private /* synthetic */ Object f44446t;

        /* renamed from: u  reason: collision with root package name */
        /* synthetic */ Object f44447u;

        /* renamed from: v  reason: collision with root package name */
        final /* synthetic */ Function1<T, Long> f44448v;

        /* renamed from: w  reason: collision with root package name */
        final /* synthetic */ f<T> f44449w;

        @f(c = "kotlinx.coroutines.flow.FlowKt__DelayKt$debounceInternal$1$3$1", f = "Delay.kt", l = {232}, m = "invokeSuspend")
        static final class a extends l implements Function1<d<? super Unit>, Object> {

            /* renamed from: q  reason: collision with root package name */
            int f44450q;

            /* renamed from: r  reason: collision with root package name */
            final /* synthetic */ g<T> f44451r;

            /* renamed from: s  reason: collision with root package name */
            final /* synthetic */ kotlin.jvm.internal.m0<Object> f44452s;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            a(g<? super T> gVar, kotlin.jvm.internal.m0<Object> m0Var, d<? super a> dVar) {
                super(1, dVar);
                this.f44451r = gVar;
                this.f44452s = m0Var;
            }

            @NotNull
            public final d<Unit> create(@NotNull d<?> dVar) {
                return new a(this.f44451r, this.f44452s, dVar);
            }

            public final Object invokeSuspend(@NotNull Object obj) {
                Object f10 = d.f();
                int i10 = this.f44450q;
                if (i10 == 0) {
                    u.b(obj);
                    g<T> gVar = this.f44451r;
                    T t10 = s.f45672a;
                    T t11 = this.f44452s.f39149a;
                    if (t11 == t10) {
                        t11 = null;
                    }
                    this.f44450q = 1;
                    if (gVar.emit(t11, this) == f10) {
                        return f10;
                    }
                } else if (i10 == 1) {
                    u.b(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                this.f44452s.f39149a = null;
                return Unit.f39065a;
            }

            /* renamed from: l */
            public final Object invoke(d<? super Unit> dVar) {
                return ((a) create(dVar)).invokeSuspend(Unit.f39065a);
            }
        }

        @f(c = "kotlinx.coroutines.flow.FlowKt__DelayKt$debounceInternal$1$3$2", f = "Delay.kt", l = {242}, m = "invokeSuspend")
        /* renamed from: on.m$b$b  reason: collision with other inner class name */
        static final class C0829b extends l implements Function2<h<? extends Object>, d<? super Unit>, Object> {

            /* renamed from: q  reason: collision with root package name */
            Object f44453q;

            /* renamed from: r  reason: collision with root package name */
            int f44454r;

            /* renamed from: s  reason: collision with root package name */
            /* synthetic */ Object f44455s;

            /* renamed from: t  reason: collision with root package name */
            final /* synthetic */ kotlin.jvm.internal.m0<Object> f44456t;

            /* renamed from: u  reason: collision with root package name */
            final /* synthetic */ g<T> f44457u;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            C0829b(kotlin.jvm.internal.m0<Object> m0Var, g<? super T> gVar, d<? super C0829b> dVar) {
                super(2, dVar);
                this.f44456t = m0Var;
                this.f44457u = gVar;
            }

            @NotNull
            public final d<Unit> create(Object obj, @NotNull d<?> dVar) {
                C0829b bVar = new C0829b(this.f44456t, this.f44457u, dVar);
                bVar.f44455s = obj;
                return bVar;
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                return l(((h) obj).k(), (d) obj2);
            }

            public final Object invokeSuspend(@NotNull Object obj) {
                kotlin.jvm.internal.m0<Object> m0Var;
                kotlin.jvm.internal.m0<Object> m0Var2;
                Object f10 = d.f();
                int i10 = this.f44454r;
                if (i10 == 0) {
                    u.b(obj);
                    T k10 = ((h) this.f44455s).k();
                    m0Var = this.f44456t;
                    boolean z10 = k10 instanceof h.c;
                    if (!z10) {
                        m0Var.f39149a = k10;
                    }
                    g<T> gVar = this.f44457u;
                    if (z10) {
                        Throwable e10 = h.e(k10);
                        if (e10 == null) {
                            T t10 = m0Var.f39149a;
                            if (t10 != null) {
                                if (t10 == s.f45672a) {
                                    t10 = null;
                                }
                                this.f44455s = k10;
                                this.f44453q = m0Var;
                                this.f44454r = 1;
                                if (gVar.emit(t10, this) == f10) {
                                    return f10;
                                }
                                m0Var2 = m0Var;
                            }
                            m0Var.f39149a = s.f45674c;
                        } else {
                            throw e10;
                        }
                    }
                    return Unit.f39065a;
                } else if (i10 == 1) {
                    m0Var2 = (kotlin.jvm.internal.m0) this.f44453q;
                    u.b(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                m0Var = m0Var2;
                m0Var.f39149a = s.f45674c;
                return Unit.f39065a;
            }

            public final Object l(@NotNull Object obj, d<? super Unit> dVar) {
                return ((C0829b) create(h.b(obj), dVar)).invokeSuspend(Unit.f39065a);
            }
        }

        @f(c = "kotlinx.coroutines.flow.FlowKt__DelayKt$debounceInternal$1$values$1", f = "Delay.kt", l = {210}, m = "invokeSuspend")
        static final class c extends l implements Function2<r<? super Object>, d<? super Unit>, Object> {

            /* renamed from: q  reason: collision with root package name */
            int f44458q;

            /* renamed from: r  reason: collision with root package name */
            private /* synthetic */ Object f44459r;

            /* renamed from: s  reason: collision with root package name */
            final /* synthetic */ f<T> f44460s;

            static final class a<T> implements g {

                /* renamed from: a  reason: collision with root package name */
                final /* synthetic */ r<Object> f44461a;

                @f(c = "kotlinx.coroutines.flow.FlowKt__DelayKt$debounceInternal$1$values$1$1", f = "Delay.kt", l = {210}, m = "emit")
                /* renamed from: on.m$b$c$a$a  reason: collision with other inner class name */
                static final class C0830a extends kotlin.coroutines.jvm.internal.d {

                    /* renamed from: q  reason: collision with root package name */
                    /* synthetic */ Object f44462q;

                    /* renamed from: r  reason: collision with root package name */
                    final /* synthetic */ a<T> f44463r;

                    /* renamed from: s  reason: collision with root package name */
                    int f44464s;

                    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
                    C0830a(a<? super T> aVar, d<? super C0830a> dVar) {
                        super(dVar);
                        this.f44463r = aVar;
                    }

                    public final Object invokeSuspend(@NotNull Object obj) {
                        this.f44462q = obj;
                        this.f44464s |= Integer.MIN_VALUE;
                        return this.f44463r.emit(null, this);
                    }
                }

                a(r<Object> rVar) {
                    this.f44461a = rVar;
                }

                /* JADX WARNING: Removed duplicated region for block: B:12:0x0031  */
                /* JADX WARNING: Removed duplicated region for block: B:8:0x0023  */
                /* Code decompiled incorrectly, please refer to instructions dump. */
                public final java.lang.Object emit(T r5, @org.jetbrains.annotations.NotNull kotlin.coroutines.d<? super kotlin.Unit> r6) {
                    /*
                        r4 = this;
                        boolean r0 = r6 instanceof on.m.b.c.a.C0830a
                        if (r0 == 0) goto L_0x0013
                        r0 = r6
                        on.m$b$c$a$a r0 = (on.m.b.c.a.C0830a) r0
                        int r1 = r0.f44464s
                        r2 = -2147483648(0xffffffff80000000, float:-0.0)
                        r3 = r1 & r2
                        if (r3 == 0) goto L_0x0013
                        int r1 = r1 - r2
                        r0.f44464s = r1
                        goto L_0x0018
                    L_0x0013:
                        on.m$b$c$a$a r0 = new on.m$b$c$a$a
                        r0.<init>(r4, r6)
                    L_0x0018:
                        java.lang.Object r6 = r0.f44462q
                        java.lang.Object r1 = vk.d.f()
                        int r2 = r0.f44464s
                        r3 = 1
                        if (r2 == 0) goto L_0x0031
                        if (r2 != r3) goto L_0x0029
                        sk.u.b(r6)
                        goto L_0x0043
                    L_0x0029:
                        java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                        java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                        r5.<init>(r6)
                        throw r5
                    L_0x0031:
                        sk.u.b(r6)
                        nn.r<java.lang.Object> r6 = r4.f44461a
                        if (r5 != 0) goto L_0x003a
                        qn.h0 r5 = pn.s.f45672a
                    L_0x003a:
                        r0.f44464s = r3
                        java.lang.Object r5 = r6.t(r5, r0)
                        if (r5 != r1) goto L_0x0043
                        return r1
                    L_0x0043:
                        kotlin.Unit r5 = kotlin.Unit.f39065a
                        return r5
                    */
                    throw new UnsupportedOperationException("Method not decompiled: on.m.b.c.a.emit(java.lang.Object, kotlin.coroutines.d):java.lang.Object");
                }
            }

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            c(f<? extends T> fVar, d<? super c> dVar) {
                super(2, dVar);
                this.f44460s = fVar;
            }

            @NotNull
            public final d<Unit> create(Object obj, @NotNull d<?> dVar) {
                c cVar = new c(this.f44460s, dVar);
                cVar.f44459r = obj;
                return cVar;
            }

            public final Object invoke(@NotNull r<Object> rVar, d<? super Unit> dVar) {
                return ((c) create(rVar, dVar)).invokeSuspend(Unit.f39065a);
            }

            public final Object invokeSuspend(@NotNull Object obj) {
                Object f10 = d.f();
                int i10 = this.f44458q;
                if (i10 == 0) {
                    u.b(obj);
                    f<T> fVar = this.f44460s;
                    a aVar = new a((r) this.f44459r);
                    this.f44458q = 1;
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

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        b(Function1<? super T, Long> function1, f<? extends T> fVar, d<? super b> dVar) {
            super(3, dVar);
            this.f44448v = function1;
            this.f44449w = fVar;
        }

        /* JADX WARNING: Removed duplicated region for block: B:35:0x00d3  */
        /* JADX WARNING: Removed duplicated region for block: B:39:0x00fa  */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r18) {
            /*
                r17 = this;
                r0 = r17
                java.lang.Object r1 = vk.d.f()
                int r2 = r0.f44445s
                r3 = 2
                r4 = 1
                r5 = 0
                if (r2 == 0) goto L_0x0044
                if (r2 == r4) goto L_0x002d
                if (r2 != r3) goto L_0x0025
                java.lang.Object r2 = r0.f44443q
                kotlin.jvm.internal.m0 r2 = (kotlin.jvm.internal.m0) r2
                java.lang.Object r6 = r0.f44447u
                nn.t r6 = (nn.t) r6
                java.lang.Object r7 = r0.f44446t
                on.g r7 = (on.g) r7
                sk.u.b(r18)
                r8 = r7
                r7 = r6
                r6 = r2
                r2 = r0
                goto L_0x006b
            L_0x0025:
                java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
                java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
                r1.<init>(r2)
                throw r1
            L_0x002d:
                java.lang.Object r2 = r0.f44444r
                kotlin.jvm.internal.l0 r2 = (kotlin.jvm.internal.l0) r2
                java.lang.Object r6 = r0.f44443q
                kotlin.jvm.internal.m0 r6 = (kotlin.jvm.internal.m0) r6
                java.lang.Object r7 = r0.f44447u
                nn.t r7 = (nn.t) r7
                java.lang.Object r8 = r0.f44446t
                on.g r8 = (on.g) r8
                sk.u.b(r18)
                r9 = r2
                r2 = r0
                goto L_0x00b2
            L_0x0044:
                sk.u.b(r18)
                java.lang.Object r2 = r0.f44446t
                r6 = r2
                ln.m0 r6 = (ln.m0) r6
                java.lang.Object r2 = r0.f44447u
                on.g r2 = (on.g) r2
                r7 = 0
                r8 = 0
                on.m$b$c r9 = new on.m$b$c
                on.f<T> r10 = r0.f44449w
                r9.<init>(r10, r5)
                r10 = 3
                r11 = 0
                nn.t r6 = nn.p.d(r6, r7, r8, r9, r10, r11)
                kotlin.jvm.internal.m0 r7 = new kotlin.jvm.internal.m0
                r7.<init>()
                r8 = r2
                r2 = r0
                r16 = r7
                r7 = r6
                r6 = r16
            L_0x006b:
                T r9 = r6.f39149a
                qn.h0 r10 = pn.s.f45674c
                if (r9 == r10) goto L_0x0101
                kotlin.jvm.internal.l0 r9 = new kotlin.jvm.internal.l0
                r9.<init>()
                T r10 = r6.f39149a
                if (r10 == 0) goto L_0x00b4
                kotlin.jvm.functions.Function1<T, java.lang.Long> r11 = r2.f44448v
                qn.h0 r12 = pn.s.f45672a
                if (r10 != r12) goto L_0x0081
                r10 = r5
            L_0x0081:
                java.lang.Object r10 = r11.invoke(r10)
                java.lang.Number r10 = (java.lang.Number) r10
                long r10 = r10.longValue()
                r9.f39148a = r10
                r13 = 0
                int r15 = (r10 > r13 ? 1 : (r10 == r13 ? 0 : -1))
                if (r15 < 0) goto L_0x0095
                r15 = 1
                goto L_0x0096
            L_0x0095:
                r15 = 0
            L_0x0096:
                if (r15 == 0) goto L_0x00ba
                int r15 = (r10 > r13 ? 1 : (r10 == r13 ? 0 : -1))
                if (r15 != 0) goto L_0x00b4
                T r10 = r6.f39149a
                if (r10 != r12) goto L_0x00a1
                r10 = r5
            L_0x00a1:
                r2.f44446t = r8
                r2.f44447u = r7
                r2.f44443q = r6
                r2.f44444r = r9
                r2.f44445s = r4
                java.lang.Object r10 = r8.emit(r10, r2)
                if (r10 != r1) goto L_0x00b2
                return r1
            L_0x00b2:
                r6.f39149a = r5
            L_0x00b4:
                r16 = r6
                r6 = r2
                r2 = r16
                goto L_0x00c6
            L_0x00ba:
                java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
                java.lang.String r2 = "Debounce timeout should not be negative"
                java.lang.String r2 = r2.toString()
                r1.<init>(r2)
                throw r1
            L_0x00c6:
                tn.i r10 = new tn.i
                kotlin.coroutines.CoroutineContext r11 = r6.getContext()
                r10.<init>(r11)
                T r11 = r2.f39149a
                if (r11 == 0) goto L_0x00dd
                long r11 = r9.f39148a
                on.m$b$a r9 = new on.m$b$a
                r9.<init>(r8, r2, r5)
                tn.b.a(r10, r11, r9)
            L_0x00dd:
                tn.f r9 = r7.l()
                on.m$b$b r11 = new on.m$b$b
                r11.<init>(r2, r8, r5)
                r10.h(r9, r11)
                r6.f44446t = r8
                r6.f44447u = r7
                r6.f44443q = r2
                r6.f44444r = r5
                r6.f44445s = r3
                java.lang.Object r9 = r10.s(r6)
                if (r9 != r1) goto L_0x00fa
                return r1
            L_0x00fa:
                r16 = r6
                r6 = r2
                r2 = r16
                goto L_0x006b
            L_0x0101:
                kotlin.Unit r1 = kotlin.Unit.f39065a
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: on.m.b.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        /* renamed from: l */
        public final Object invoke(@NotNull m0 m0Var, @NotNull g<? super T> gVar, d<? super Unit> dVar) {
            b bVar = new b(this.f44448v, this.f44449w, dVar);
            bVar.f44446t = m0Var;
            bVar.f44447u = gVar;
            return bVar.invokeSuspend(Unit.f39065a);
        }
    }

    @NotNull
    public static final <T> f<T> a(@NotNull f<? extends T> fVar, long j10) {
        boolean z10;
        int i10 = (j10 > 0 ? 1 : (j10 == 0 ? 0 : -1));
        if (i10 >= 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (!z10) {
            throw new IllegalArgumentException("Debounce timeout should not be negative".toString());
        } else if (i10 == 0) {
            return fVar;
        } else {
            return c(fVar, new a(j10));
        }
    }

    @NotNull
    public static final <T> f<T> b(@NotNull f<? extends T> fVar, @NotNull Function1<? super T, Long> function1) {
        return c(fVar, function1);
    }

    private static final <T> f<T> c(f<? extends T> fVar, Function1<? super T, Long> function1) {
        return pn.n.b(new b(function1, fVar, (d<? super b>) null));
    }
}
