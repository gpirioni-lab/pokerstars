package on;

import cl.n;
import cl.p;
import cl.q;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.l;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.t;
import org.jetbrains.annotations.NotNull;
import pn.k;
import sk.u;

final /* synthetic */ class v {

    public static final class a implements f<R> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ f[] f44617a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ p f44618b;

        @kotlin.coroutines.jvm.internal.f(c = "kotlinx.coroutines.flow.FlowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$2$2", f = "Zip.kt", l = {333, 262}, m = "invokeSuspend")
        /* renamed from: on.v$a$a  reason: collision with other inner class name */
        public static final class C0837a extends l implements n<g<? super R>, Object[], kotlin.coroutines.d<? super Unit>, Object> {

            /* renamed from: q  reason: collision with root package name */
            int f44619q;

            /* renamed from: r  reason: collision with root package name */
            private /* synthetic */ Object f44620r;

            /* renamed from: s  reason: collision with root package name */
            /* synthetic */ Object f44621s;

            /* renamed from: t  reason: collision with root package name */
            final /* synthetic */ p f44622t;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            public C0837a(kotlin.coroutines.d dVar, p pVar) {
                super(3, dVar);
                this.f44622t = pVar;
            }

            /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v4, resolved type: java.lang.Object} */
            /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v2, resolved type: on.g} */
            /* JADX WARNING: Multi-variable type inference failed */
            /* Code decompiled incorrectly, please refer to instructions dump. */
            public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r11) {
                /*
                    r10 = this;
                    java.lang.Object r0 = vk.d.f()
                    int r1 = r10.f44619q
                    r2 = 2
                    r3 = 1
                    if (r1 == 0) goto L_0x0022
                    if (r1 == r3) goto L_0x001a
                    if (r1 != r2) goto L_0x0012
                    sk.u.b(r11)
                    goto L_0x005a
                L_0x0012:
                    java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
                    java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                    r11.<init>(r0)
                    throw r11
                L_0x001a:
                    java.lang.Object r1 = r10.f44620r
                    on.g r1 = (on.g) r1
                    sk.u.b(r11)
                    goto L_0x004e
                L_0x0022:
                    sk.u.b(r11)
                    java.lang.Object r11 = r10.f44620r
                    r1 = r11
                    on.g r1 = (on.g) r1
                    java.lang.Object r11 = r10.f44621s
                    java.lang.Object[] r11 = (java.lang.Object[]) r11
                    cl.p r4 = r10.f44622t
                    r5 = 0
                    r5 = r11[r5]
                    r6 = r11[r3]
                    r7 = r11[r2]
                    r8 = 3
                    r8 = r11[r8]
                    r10.f44620r = r1
                    r10.f44619q = r3
                    r11 = 6
                    kotlin.jvm.internal.q.c(r11)
                    r9 = r10
                    java.lang.Object r11 = r4.invoke(r5, r6, r7, r8, r9)
                    r3 = 7
                    kotlin.jvm.internal.q.c(r3)
                    if (r11 != r0) goto L_0x004e
                    return r0
                L_0x004e:
                    r3 = 0
                    r10.f44620r = r3
                    r10.f44619q = r2
                    java.lang.Object r11 = r1.emit(r11, r10)
                    if (r11 != r0) goto L_0x005a
                    return r0
                L_0x005a:
                    kotlin.Unit r11 = kotlin.Unit.f39065a
                    return r11
                */
                throw new UnsupportedOperationException("Method not decompiled: on.v.a.C0837a.invokeSuspend(java.lang.Object):java.lang.Object");
            }

            /* renamed from: l */
            public final Object invoke(@NotNull g<? super R> gVar, @NotNull Object[] objArr, kotlin.coroutines.d<? super Unit> dVar) {
                C0837a aVar = new C0837a(dVar, this.f44622t);
                aVar.f44620r = gVar;
                aVar.f44621s = objArr;
                return aVar.invokeSuspend(Unit.f39065a);
            }
        }

        public a(f[] fVarArr, p pVar) {
            this.f44617a = fVarArr;
            this.f44618b = pVar;
        }

        public Object collect(@NotNull g gVar, @NotNull kotlin.coroutines.d dVar) {
            Object a10 = k.a(gVar, this.f44617a, v.g(), new C0837a((kotlin.coroutines.d) null, this.f44618b), dVar);
            if (a10 == d.f()) {
                return a10;
            }
            return Unit.f39065a;
        }
    }

    public static final class b implements f<R> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ f[] f44623a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ q f44624b;

        @kotlin.coroutines.jvm.internal.f(c = "kotlinx.coroutines.flow.FlowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$3$2", f = "Zip.kt", l = {333, 262}, m = "invokeSuspend")
        public static final class a extends l implements n<g<? super R>, Object[], kotlin.coroutines.d<? super Unit>, Object> {

            /* renamed from: q  reason: collision with root package name */
            int f44625q;

            /* renamed from: r  reason: collision with root package name */
            private /* synthetic */ Object f44626r;

            /* renamed from: s  reason: collision with root package name */
            /* synthetic */ Object f44627s;

            /* renamed from: t  reason: collision with root package name */
            final /* synthetic */ q f44628t;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            public a(kotlin.coroutines.d dVar, q qVar) {
                super(3, dVar);
                this.f44628t = qVar;
            }

            /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v4, resolved type: java.lang.Object} */
            /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v2, resolved type: on.g} */
            /* JADX WARNING: Multi-variable type inference failed */
            /* Code decompiled incorrectly, please refer to instructions dump. */
            public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r12) {
                /*
                    r11 = this;
                    java.lang.Object r0 = vk.d.f()
                    int r1 = r11.f44625q
                    r2 = 2
                    r3 = 1
                    if (r1 == 0) goto L_0x0022
                    if (r1 == r3) goto L_0x001a
                    if (r1 != r2) goto L_0x0012
                    sk.u.b(r12)
                    goto L_0x005d
                L_0x0012:
                    java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
                    java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                    r12.<init>(r0)
                    throw r12
                L_0x001a:
                    java.lang.Object r1 = r11.f44626r
                    on.g r1 = (on.g) r1
                    sk.u.b(r12)
                    goto L_0x0051
                L_0x0022:
                    sk.u.b(r12)
                    java.lang.Object r12 = r11.f44626r
                    r1 = r12
                    on.g r1 = (on.g) r1
                    java.lang.Object r12 = r11.f44627s
                    java.lang.Object[] r12 = (java.lang.Object[]) r12
                    cl.q r4 = r11.f44628t
                    r5 = 0
                    r5 = r12[r5]
                    r6 = r12[r3]
                    r7 = r12[r2]
                    r8 = 3
                    r8 = r12[r8]
                    r9 = 4
                    r9 = r12[r9]
                    r11.f44626r = r1
                    r11.f44625q = r3
                    r12 = 6
                    kotlin.jvm.internal.q.c(r12)
                    r10 = r11
                    java.lang.Object r12 = r4.invoke(r5, r6, r7, r8, r9, r10)
                    r3 = 7
                    kotlin.jvm.internal.q.c(r3)
                    if (r12 != r0) goto L_0x0051
                    return r0
                L_0x0051:
                    r3 = 0
                    r11.f44626r = r3
                    r11.f44625q = r2
                    java.lang.Object r12 = r1.emit(r12, r11)
                    if (r12 != r0) goto L_0x005d
                    return r0
                L_0x005d:
                    kotlin.Unit r12 = kotlin.Unit.f39065a
                    return r12
                */
                throw new UnsupportedOperationException("Method not decompiled: on.v.b.a.invokeSuspend(java.lang.Object):java.lang.Object");
            }

            /* renamed from: l */
            public final Object invoke(@NotNull g<? super R> gVar, @NotNull Object[] objArr, kotlin.coroutines.d<? super Unit> dVar) {
                a aVar = new a(dVar, this.f44628t);
                aVar.f44626r = gVar;
                aVar.f44627s = objArr;
                return aVar.invokeSuspend(Unit.f39065a);
            }
        }

        public b(f[] fVarArr, q qVar) {
            this.f44623a = fVarArr;
            this.f44624b = qVar;
        }

        public Object collect(@NotNull g gVar, @NotNull kotlin.coroutines.d dVar) {
            Object a10 = k.a(gVar, this.f44623a, v.g(), new a((kotlin.coroutines.d) null, this.f44624b), dVar);
            if (a10 == d.f()) {
                return a10;
            }
            return Unit.f39065a;
        }
    }

    public static final class c implements f<R> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ f f44629a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ f f44630b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ n f44631c;

        public c(f fVar, f fVar2, n nVar) {
            this.f44629a = fVar;
            this.f44630b = fVar2;
            this.f44631c = nVar;
        }

        public Object collect(@NotNull g<? super R> gVar, @NotNull kotlin.coroutines.d<? super Unit> dVar) {
            Object a10 = k.a(gVar, new f[]{this.f44629a, this.f44630b}, v.g(), new d(this.f44631c, (kotlin.coroutines.d<? super d>) null), dVar);
            if (a10 == d.f()) {
                return a10;
            }
            return Unit.f39065a;
        }
    }

    @kotlin.coroutines.jvm.internal.f(c = "kotlinx.coroutines.flow.FlowKt__ZipKt$combine$1$1", f = "Zip.kt", l = {33, 33}, m = "invokeSuspend")
    static final class d extends l implements n<g<? super R>, Object[], kotlin.coroutines.d<? super Unit>, Object> {

        /* renamed from: q  reason: collision with root package name */
        int f44632q;

        /* renamed from: r  reason: collision with root package name */
        private /* synthetic */ Object f44633r;

        /* renamed from: s  reason: collision with root package name */
        /* synthetic */ Object f44634s;

        /* renamed from: t  reason: collision with root package name */
        final /* synthetic */ n<T1, T2, kotlin.coroutines.d<? super R>, Object> f44635t;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        d(n<? super T1, ? super T2, ? super kotlin.coroutines.d<? super R>, ? extends Object> nVar, kotlin.coroutines.d<? super d> dVar) {
            super(3, dVar);
            this.f44635t = nVar;
        }

        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v4, resolved type: java.lang.Object} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v2, resolved type: on.g} */
        /* JADX WARNING: Multi-variable type inference failed */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r7) {
            /*
                r6 = this;
                java.lang.Object r0 = vk.d.f()
                int r1 = r6.f44632q
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L_0x0022
                if (r1 == r3) goto L_0x001a
                if (r1 != r2) goto L_0x0012
                sk.u.b(r7)
                goto L_0x004c
            L_0x0012:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r0)
                throw r7
            L_0x001a:
                java.lang.Object r1 = r6.f44633r
                on.g r1 = (on.g) r1
                sk.u.b(r7)
                goto L_0x0040
            L_0x0022:
                sk.u.b(r7)
                java.lang.Object r7 = r6.f44633r
                r1 = r7
                on.g r1 = (on.g) r1
                java.lang.Object r7 = r6.f44634s
                java.lang.Object[] r7 = (java.lang.Object[]) r7
                cl.n<T1, T2, kotlin.coroutines.d<? super R>, java.lang.Object> r4 = r6.f44635t
                r5 = 0
                r5 = r7[r5]
                r7 = r7[r3]
                r6.f44633r = r1
                r6.f44632q = r3
                java.lang.Object r7 = r4.invoke(r5, r7, r6)
                if (r7 != r0) goto L_0x0040
                return r0
            L_0x0040:
                r3 = 0
                r6.f44633r = r3
                r6.f44632q = r2
                java.lang.Object r7 = r1.emit(r7, r6)
                if (r7 != r0) goto L_0x004c
                return r0
            L_0x004c:
                kotlin.Unit r7 = kotlin.Unit.f39065a
                return r7
            */
            throw new UnsupportedOperationException("Method not decompiled: on.v.d.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        /* renamed from: l */
        public final Object invoke(@NotNull g<? super R> gVar, @NotNull Object[] objArr, kotlin.coroutines.d<? super Unit> dVar) {
            d dVar2 = new d(this.f44635t, dVar);
            dVar2.f44633r = gVar;
            dVar2.f44634s = objArr;
            return dVar2.invokeSuspend(Unit.f39065a);
        }
    }

    @kotlin.coroutines.jvm.internal.f(c = "kotlinx.coroutines.flow.FlowKt__ZipKt$combineTransform$$inlined$combineTransformUnsafe$FlowKt__ZipKt$3", f = "Zip.kt", l = {273}, m = "invokeSuspend")
    public static final class e extends l implements Function2<g<? super R>, kotlin.coroutines.d<? super Unit>, Object> {

        /* renamed from: q  reason: collision with root package name */
        int f44636q;

        /* renamed from: r  reason: collision with root package name */
        private /* synthetic */ Object f44637r;

        /* renamed from: s  reason: collision with root package name */
        final /* synthetic */ f[] f44638s;

        /* renamed from: t  reason: collision with root package name */
        final /* synthetic */ p f44639t;

        @kotlin.coroutines.jvm.internal.f(c = "kotlinx.coroutines.flow.FlowKt__ZipKt$combineTransform$$inlined$combineTransformUnsafe$FlowKt__ZipKt$3$1", f = "Zip.kt", l = {333}, m = "invokeSuspend")
        public static final class a extends l implements n<g<? super R>, Object[], kotlin.coroutines.d<? super Unit>, Object> {

            /* renamed from: q  reason: collision with root package name */
            int f44640q;

            /* renamed from: r  reason: collision with root package name */
            private /* synthetic */ Object f44641r;

            /* renamed from: s  reason: collision with root package name */
            /* synthetic */ Object f44642s;

            /* renamed from: t  reason: collision with root package name */
            final /* synthetic */ p f44643t;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            public a(kotlin.coroutines.d dVar, p pVar) {
                super(3, dVar);
                this.f44643t = pVar;
            }

            public final Object invokeSuspend(@NotNull Object obj) {
                Object f10 = d.f();
                int i10 = this.f44640q;
                if (i10 == 0) {
                    u.b(obj);
                    Object[] objArr = (Object[]) this.f44642s;
                    p pVar = this.f44643t;
                    Object obj2 = objArr[0];
                    Object obj3 = objArr[1];
                    Object obj4 = objArr[2];
                    this.f44640q = 1;
                    kotlin.jvm.internal.q.c(6);
                    Object invoke = pVar.invoke((g) this.f44641r, obj2, obj3, obj4, this);
                    kotlin.jvm.internal.q.c(7);
                    if (invoke == f10) {
                        return f10;
                    }
                } else if (i10 == 1) {
                    u.b(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                return Unit.f39065a;
            }

            /* renamed from: l */
            public final Object invoke(@NotNull g<? super R> gVar, @NotNull Object[] objArr, kotlin.coroutines.d<? super Unit> dVar) {
                a aVar = new a(dVar, this.f44643t);
                aVar.f44641r = gVar;
                aVar.f44642s = objArr;
                return aVar.invokeSuspend(Unit.f39065a);
            }
        }

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public e(f[] fVarArr, kotlin.coroutines.d dVar, p pVar) {
            super(2, dVar);
            this.f44638s = fVarArr;
            this.f44639t = pVar;
        }

        @NotNull
        public final kotlin.coroutines.d<Unit> create(Object obj, @NotNull kotlin.coroutines.d<?> dVar) {
            e eVar = new e(this.f44638s, dVar, this.f44639t);
            eVar.f44637r = obj;
            return eVar;
        }

        public final Object invoke(@NotNull g<? super R> gVar, kotlin.coroutines.d<? super Unit> dVar) {
            return ((e) create(gVar, dVar)).invokeSuspend(Unit.f39065a);
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            Object f10 = d.f();
            int i10 = this.f44636q;
            if (i10 == 0) {
                u.b(obj);
                f[] fVarArr = this.f44638s;
                Function0 a10 = v.g();
                a aVar = new a((kotlin.coroutines.d) null, this.f44639t);
                this.f44636q = 1;
                if (k.a((g) this.f44637r, fVarArr, a10, aVar, this) == f10) {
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

    static final class f extends t implements Function0 {

        /* renamed from: l  reason: collision with root package name */
        public static final f f44644l = new f();

        f() {
            super(0);
        }

        /* renamed from: b */
        public final Void invoke() {
            return null;
        }
    }

    @NotNull
    public static final <T1, T2, R> f<R> b(@NotNull f<? extends T1> fVar, @NotNull f<? extends T2> fVar2, @NotNull n<? super T1, ? super T2, ? super kotlin.coroutines.d<? super R>, ? extends Object> nVar) {
        return h.A(fVar, fVar2, nVar);
    }

    @NotNull
    public static final <T1, T2, T3, T4, R> f<R> c(@NotNull f<? extends T1> fVar, @NotNull f<? extends T2> fVar2, @NotNull f<? extends T3> fVar3, @NotNull f<? extends T4> fVar4, @NotNull p<? super T1, ? super T2, ? super T3, ? super T4, ? super kotlin.coroutines.d<? super R>, ? extends Object> pVar) {
        return new a(new f[]{fVar, fVar2, fVar3, fVar4}, pVar);
    }

    @NotNull
    public static final <T1, T2, T3, T4, T5, R> f<R> d(@NotNull f<? extends T1> fVar, @NotNull f<? extends T2> fVar2, @NotNull f<? extends T3> fVar3, @NotNull f<? extends T4> fVar4, @NotNull f<? extends T5> fVar5, @NotNull q<? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? super kotlin.coroutines.d<? super R>, ? extends Object> qVar) {
        return new b(new f[]{fVar, fVar2, fVar3, fVar4, fVar5}, qVar);
    }

    @NotNull
    public static final <T1, T2, T3, R> f<R> e(@NotNull f<? extends T1> fVar, @NotNull f<? extends T2> fVar2, @NotNull f<? extends T3> fVar3, @NotNull p<? super g<? super R>, ? super T1, ? super T2, ? super T3, ? super kotlin.coroutines.d<? super Unit>, ? extends Object> pVar) {
        return h.z(new e(new f[]{fVar, fVar2, fVar3}, (kotlin.coroutines.d) null, pVar));
    }

    @NotNull
    public static final <T1, T2, R> f<R> f(@NotNull f<? extends T1> fVar, @NotNull f<? extends T2> fVar2, @NotNull n<? super T1, ? super T2, ? super kotlin.coroutines.d<? super R>, ? extends Object> nVar) {
        return new c(fVar, fVar2, nVar);
    }

    /* access modifiers changed from: private */
    public static final <T> Function0<T[]> g() {
        return f.f44644l;
    }
}
