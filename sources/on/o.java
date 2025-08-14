package on;

import cl.n;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.d;
import kotlin.coroutines.jvm.internal.f;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;

final /* synthetic */ class o {

    @f(c = "kotlinx.coroutines.flow.FlowKt__EmittersKt", f = "Emitters.kt", l = {216}, m = "invokeSafely$FlowKt__EmittersKt")
    static final class a<T> extends d {

        /* renamed from: q  reason: collision with root package name */
        Object f44481q;

        /* renamed from: r  reason: collision with root package name */
        /* synthetic */ Object f44482r;

        /* renamed from: s  reason: collision with root package name */
        int f44483s;

        a(kotlin.coroutines.d<? super a> dVar) {
            super(dVar);
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            this.f44482r = obj;
            this.f44483s |= Integer.MIN_VALUE;
            return o.c((g) null, (n) null, (Throwable) null, this);
        }
    }

    public static final class b implements f<T> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ f f44484a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ n f44485b;

        @f(c = "kotlinx.coroutines.flow.FlowKt__EmittersKt$onCompletion$$inlined$unsafeFlow$1", f = "Emitters.kt", l = {114, 121, 128}, m = "collect")
        public static final class a extends d {

            /* renamed from: q  reason: collision with root package name */
            /* synthetic */ Object f44486q;

            /* renamed from: r  reason: collision with root package name */
            int f44487r;

            /* renamed from: s  reason: collision with root package name */
            final /* synthetic */ b f44488s;

            /* renamed from: t  reason: collision with root package name */
            Object f44489t;

            /* renamed from: u  reason: collision with root package name */
            Object f44490u;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            public a(b bVar, kotlin.coroutines.d dVar) {
                super(dVar);
                this.f44488s = bVar;
            }

            public final Object invokeSuspend(@NotNull Object obj) {
                this.f44486q = obj;
                this.f44487r |= Integer.MIN_VALUE;
                return this.f44488s.collect((g) null, this);
            }
        }

        public b(f fVar, n nVar) {
            this.f44484a = fVar;
            this.f44485b = nVar;
        }

        /* JADX WARNING: Removed duplicated region for block: B:22:0x0054  */
        /* JADX WARNING: Removed duplicated region for block: B:32:0x0086 A[RETURN] */
        /* JADX WARNING: Removed duplicated region for block: B:33:0x0087  */
        /* JADX WARNING: Removed duplicated region for block: B:8:0x0026  */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public java.lang.Object collect(@org.jetbrains.annotations.NotNull on.g<? super T> r9, @org.jetbrains.annotations.NotNull kotlin.coroutines.d<? super kotlin.Unit> r10) {
            /*
                r8 = this;
                boolean r0 = r10 instanceof on.o.b.a
                if (r0 == 0) goto L_0x0013
                r0 = r10
                on.o$b$a r0 = (on.o.b.a) r0
                int r1 = r0.f44487r
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L_0x0013
                int r1 = r1 - r2
                r0.f44487r = r1
                goto L_0x0018
            L_0x0013:
                on.o$b$a r0 = new on.o$b$a
                r0.<init>(r8, r10)
            L_0x0018:
                java.lang.Object r10 = r0.f44486q
                java.lang.Object r1 = vk.d.f()
                int r2 = r0.f44487r
                r3 = 3
                r4 = 2
                r5 = 1
                r6 = 0
                if (r2 == 0) goto L_0x0054
                if (r2 == r5) goto L_0x0046
                if (r2 == r4) goto L_0x003e
                if (r2 != r3) goto L_0x0036
                java.lang.Object r9 = r0.f44489t
                pn.t r9 = (pn.t) r9
                sk.u.b(r10)     // Catch:{ all -> 0x0034 }
                goto L_0x0088
            L_0x0034:
                r10 = move-exception
                goto L_0x0092
            L_0x0036:
                java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
                java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
                r9.<init>(r10)
                throw r9
            L_0x003e:
                java.lang.Object r9 = r0.f44489t
                java.lang.Throwable r9 = (java.lang.Throwable) r9
                sk.u.b(r10)
                goto L_0x00ac
            L_0x0046:
                java.lang.Object r9 = r0.f44490u
                on.g r9 = (on.g) r9
                java.lang.Object r2 = r0.f44489t
                on.o$b r2 = (on.o.b) r2
                sk.u.b(r10)     // Catch:{ all -> 0x0052 }
                goto L_0x0067
            L_0x0052:
                r9 = move-exception
                goto L_0x0098
            L_0x0054:
                sk.u.b(r10)
                on.f r10 = r8.f44484a     // Catch:{ all -> 0x0096 }
                r0.f44489t = r8     // Catch:{ all -> 0x0096 }
                r0.f44490u = r9     // Catch:{ all -> 0x0096 }
                r0.f44487r = r5     // Catch:{ all -> 0x0096 }
                java.lang.Object r10 = r10.collect(r9, r0)     // Catch:{ all -> 0x0096 }
                if (r10 != r1) goto L_0x0066
                return r1
            L_0x0066:
                r2 = r8
            L_0x0067:
                pn.t r10 = new pn.t
                kotlin.coroutines.CoroutineContext r4 = r0.getContext()
                r10.<init>(r9, r4)
                cl.n r9 = r2.f44485b     // Catch:{ all -> 0x008e }
                r0.f44489t = r10     // Catch:{ all -> 0x008e }
                r0.f44490u = r6     // Catch:{ all -> 0x008e }
                r0.f44487r = r3     // Catch:{ all -> 0x008e }
                r2 = 6
                kotlin.jvm.internal.q.c(r2)     // Catch:{ all -> 0x008e }
                java.lang.Object r9 = r9.invoke(r10, r6, r0)     // Catch:{ all -> 0x008e }
                r0 = 7
                kotlin.jvm.internal.q.c(r0)     // Catch:{ all -> 0x008e }
                if (r9 != r1) goto L_0x0087
                return r1
            L_0x0087:
                r9 = r10
            L_0x0088:
                r9.releaseIntercepted()
                kotlin.Unit r9 = kotlin.Unit.f39065a
                return r9
            L_0x008e:
                r9 = move-exception
                r7 = r10
                r10 = r9
                r9 = r7
            L_0x0092:
                r9.releaseIntercepted()
                throw r10
            L_0x0096:
                r9 = move-exception
                r2 = r8
            L_0x0098:
                on.r0 r10 = new on.r0
                r10.<init>(r9)
                cl.n r2 = r2.f44485b
                r0.f44489t = r9
                r0.f44490u = r6
                r0.f44487r = r4
                java.lang.Object r10 = on.o.c(r10, r2, r9, r0)
                if (r10 != r1) goto L_0x00ac
                return r1
            L_0x00ac:
                throw r9
            */
            throw new UnsupportedOperationException("Method not decompiled: on.o.b.collect(on.g, kotlin.coroutines.d):java.lang.Object");
        }
    }

    public static final class c implements f<T> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Function2 f44491a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ f f44492b;

        @f(c = "kotlinx.coroutines.flow.FlowKt__EmittersKt$onStart$$inlined$unsafeFlow$1", f = "Emitters.kt", l = {116, 120}, m = "collect")
        public static final class a extends d {

            /* renamed from: q  reason: collision with root package name */
            /* synthetic */ Object f44493q;

            /* renamed from: r  reason: collision with root package name */
            int f44494r;

            /* renamed from: s  reason: collision with root package name */
            final /* synthetic */ c f44495s;

            /* renamed from: t  reason: collision with root package name */
            Object f44496t;

            /* renamed from: u  reason: collision with root package name */
            Object f44497u;

            /* renamed from: v  reason: collision with root package name */
            Object f44498v;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            public a(c cVar, kotlin.coroutines.d dVar) {
                super(dVar);
                this.f44495s = cVar;
            }

            public final Object invokeSuspend(@NotNull Object obj) {
                this.f44493q = obj;
                this.f44494r |= Integer.MIN_VALUE;
                return this.f44495s.collect((g) null, this);
            }
        }

        public c(Function2 function2, f fVar) {
            this.f44491a = function2;
            this.f44492b = fVar;
        }

        /* JADX WARNING: Removed duplicated region for block: B:17:0x0046  */
        /* JADX WARNING: Removed duplicated region for block: B:25:0x0082 A[RETURN] */
        /* JADX WARNING: Removed duplicated region for block: B:8:0x0024  */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public java.lang.Object collect(@org.jetbrains.annotations.NotNull on.g<? super T> r7, @org.jetbrains.annotations.NotNull kotlin.coroutines.d<? super kotlin.Unit> r8) {
            /*
                r6 = this;
                boolean r0 = r8 instanceof on.o.c.a
                if (r0 == 0) goto L_0x0013
                r0 = r8
                on.o$c$a r0 = (on.o.c.a) r0
                int r1 = r0.f44494r
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L_0x0013
                int r1 = r1 - r2
                r0.f44494r = r1
                goto L_0x0018
            L_0x0013:
                on.o$c$a r0 = new on.o$c$a
                r0.<init>(r6, r8)
            L_0x0018:
                java.lang.Object r8 = r0.f44493q
                java.lang.Object r1 = vk.d.f()
                int r2 = r0.f44494r
                r3 = 2
                r4 = 1
                if (r2 == 0) goto L_0x0046
                if (r2 == r4) goto L_0x0034
                if (r2 != r3) goto L_0x002c
                sk.u.b(r8)
                goto L_0x0083
            L_0x002c:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r8)
                throw r7
            L_0x0034:
                java.lang.Object r7 = r0.f44498v
                pn.t r7 = (pn.t) r7
                java.lang.Object r2 = r0.f44497u
                on.g r2 = (on.g) r2
                java.lang.Object r4 = r0.f44496t
                on.o$c r4 = (on.o.c) r4
                sk.u.b(r8)     // Catch:{ all -> 0x0044 }
                goto L_0x006e
            L_0x0044:
                r8 = move-exception
                goto L_0x008a
            L_0x0046:
                sk.u.b(r8)
                pn.t r8 = new pn.t
                kotlin.coroutines.CoroutineContext r2 = r0.getContext()
                r8.<init>(r7, r2)
                kotlin.jvm.functions.Function2 r2 = r6.f44491a     // Catch:{ all -> 0x0086 }
                r0.f44496t = r6     // Catch:{ all -> 0x0086 }
                r0.f44497u = r7     // Catch:{ all -> 0x0086 }
                r0.f44498v = r8     // Catch:{ all -> 0x0086 }
                r0.f44494r = r4     // Catch:{ all -> 0x0086 }
                r4 = 6
                kotlin.jvm.internal.q.c(r4)     // Catch:{ all -> 0x0086 }
                java.lang.Object r2 = r2.invoke(r8, r0)     // Catch:{ all -> 0x0086 }
                r4 = 7
                kotlin.jvm.internal.q.c(r4)     // Catch:{ all -> 0x0086 }
                if (r2 != r1) goto L_0x006b
                return r1
            L_0x006b:
                r4 = r6
                r2 = r7
                r7 = r8
            L_0x006e:
                r7.releaseIntercepted()
                on.f r7 = r4.f44492b
                r8 = 0
                r0.f44496t = r8
                r0.f44497u = r8
                r0.f44498v = r8
                r0.f44494r = r3
                java.lang.Object r7 = r7.collect(r2, r0)
                if (r7 != r1) goto L_0x0083
                return r1
            L_0x0083:
                kotlin.Unit r7 = kotlin.Unit.f39065a
                return r7
            L_0x0086:
                r7 = move-exception
                r5 = r8
                r8 = r7
                r7 = r5
            L_0x008a:
                r7.releaseIntercepted()
                throw r8
            */
            throw new UnsupportedOperationException("Method not decompiled: on.o.c.collect(on.g, kotlin.coroutines.d):java.lang.Object");
        }
    }

    public static final void b(@NotNull g<?> gVar) {
        if (gVar instanceof r0) {
            throw ((r0) gVar).f44551a;
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v5, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v2, resolved type: java.lang.Throwable} */
    /* access modifiers changed from: private */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:14:0x0036  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0023  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final <T> java.lang.Object c(on.g<? super T> r4, cl.n<? super on.g<? super T>, ? super java.lang.Throwable, ? super kotlin.coroutines.d<? super kotlin.Unit>, ? extends java.lang.Object> r5, java.lang.Throwable r6, kotlin.coroutines.d<? super kotlin.Unit> r7) {
        /*
            boolean r0 = r7 instanceof on.o.a
            if (r0 == 0) goto L_0x0013
            r0 = r7
            on.o$a r0 = (on.o.a) r0
            int r1 = r0.f44483s
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.f44483s = r1
            goto L_0x0018
        L_0x0013:
            on.o$a r0 = new on.o$a
            r0.<init>(r7)
        L_0x0018:
            java.lang.Object r7 = r0.f44482r
            java.lang.Object r1 = vk.d.f()
            int r2 = r0.f44483s
            r3 = 1
            if (r2 == 0) goto L_0x0036
            if (r2 != r3) goto L_0x002e
            java.lang.Object r4 = r0.f44481q
            r6 = r4
            java.lang.Throwable r6 = (java.lang.Throwable) r6
            sk.u.b(r7)     // Catch:{ all -> 0x0047 }
            goto L_0x0044
        L_0x002e:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L_0x0036:
            sk.u.b(r7)
            r0.f44481q = r6     // Catch:{ all -> 0x0047 }
            r0.f44483s = r3     // Catch:{ all -> 0x0047 }
            java.lang.Object r4 = r5.invoke(r4, r6, r0)     // Catch:{ all -> 0x0047 }
            if (r4 != r1) goto L_0x0044
            return r1
        L_0x0044:
            kotlin.Unit r4 = kotlin.Unit.f39065a
            return r4
        L_0x0047:
            r4 = move-exception
            if (r6 == 0) goto L_0x004f
            if (r6 == r4) goto L_0x004f
            sk.f.a(r4, r6)
        L_0x004f:
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: on.o.c(on.g, cl.n, java.lang.Throwable, kotlin.coroutines.d):java.lang.Object");
    }

    @NotNull
    public static final <T> f<T> d(@NotNull f<? extends T> fVar, @NotNull n<? super g<? super T>, ? super Throwable, ? super kotlin.coroutines.d<? super Unit>, ? extends Object> nVar) {
        return new b(fVar, nVar);
    }

    @NotNull
    public static final <T> f<T> e(@NotNull f<? extends T> fVar, @NotNull Function2<? super g<? super T>, ? super kotlin.coroutines.d<? super Unit>, ? extends Object> function2) {
        return new c(function2, fVar);
    }
}
