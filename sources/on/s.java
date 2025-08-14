package on;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.m0;
import org.jetbrains.annotations.NotNull;

final /* synthetic */ class s {

    public static final class a implements g<T> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ m0 f44552a;

        public a(m0 m0Var) {
            this.f44552a = m0Var;
        }

        public Object emit(T t10, @NotNull kotlin.coroutines.d<? super Unit> dVar) {
            this.f44552a.f39149a = t10;
            throw new pn.a(this);
        }
    }

    public static final class b implements g<T> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Function2 f44553a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ m0 f44554b;

        @kotlin.coroutines.jvm.internal.f(c = "kotlinx.coroutines.flow.FlowKt__ReduceKt$first$$inlined$collectWhile$2", f = "Reduce.kt", l = {142}, m = "emit")
        public static final class a extends kotlin.coroutines.jvm.internal.d {

            /* renamed from: q  reason: collision with root package name */
            Object f44555q;

            /* renamed from: r  reason: collision with root package name */
            /* synthetic */ Object f44556r;

            /* renamed from: s  reason: collision with root package name */
            int f44557s;

            /* renamed from: t  reason: collision with root package name */
            final /* synthetic */ b f44558t;

            /* renamed from: u  reason: collision with root package name */
            Object f44559u;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            public a(b bVar, kotlin.coroutines.d dVar) {
                super(dVar);
                this.f44558t = bVar;
            }

            public final Object invokeSuspend(@NotNull Object obj) {
                this.f44556r = obj;
                this.f44557s |= Integer.MIN_VALUE;
                return this.f44558t.emit(null, this);
            }
        }

        public b(Function2 function2, m0 m0Var) {
            this.f44553a = function2;
            this.f44554b = m0Var;
        }

        /* JADX WARNING: Removed duplicated region for block: B:12:0x0037  */
        /* JADX WARNING: Removed duplicated region for block: B:18:0x005a  */
        /* JADX WARNING: Removed duplicated region for block: B:20:0x0061  */
        /* JADX WARNING: Removed duplicated region for block: B:22:0x0064  */
        /* JADX WARNING: Removed duplicated region for block: B:8:0x0023  */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public java.lang.Object emit(T r5, @org.jetbrains.annotations.NotNull kotlin.coroutines.d<? super kotlin.Unit> r6) {
            /*
                r4 = this;
                boolean r0 = r6 instanceof on.s.b.a
                if (r0 == 0) goto L_0x0013
                r0 = r6
                on.s$b$a r0 = (on.s.b.a) r0
                int r1 = r0.f44557s
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L_0x0013
                int r1 = r1 - r2
                r0.f44557s = r1
                goto L_0x0018
            L_0x0013:
                on.s$b$a r0 = new on.s$b$a
                r0.<init>(r4, r6)
            L_0x0018:
                java.lang.Object r6 = r0.f44556r
                java.lang.Object r1 = vk.d.f()
                int r2 = r0.f44557s
                r3 = 1
                if (r2 == 0) goto L_0x0037
                if (r2 != r3) goto L_0x002f
                java.lang.Object r5 = r0.f44559u
                java.lang.Object r0 = r0.f44555q
                on.s$b r0 = (on.s.b) r0
                sk.u.b(r6)
                goto L_0x0052
            L_0x002f:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r6)
                throw r5
            L_0x0037:
                sk.u.b(r6)
                kotlin.jvm.functions.Function2 r6 = r4.f44553a
                r0.f44555q = r4
                r0.f44559u = r5
                r0.f44557s = r3
                r2 = 6
                kotlin.jvm.internal.q.c(r2)
                java.lang.Object r6 = r6.invoke(r5, r0)
                r0 = 7
                kotlin.jvm.internal.q.c(r0)
                if (r6 != r1) goto L_0x0051
                return r1
            L_0x0051:
                r0 = r4
            L_0x0052:
                java.lang.Boolean r6 = (java.lang.Boolean) r6
                boolean r6 = r6.booleanValue()
                if (r6 == 0) goto L_0x005f
                kotlin.jvm.internal.m0 r6 = r0.f44554b
                r6.f39149a = r5
                r3 = 0
            L_0x005f:
                if (r3 == 0) goto L_0x0064
                kotlin.Unit r5 = kotlin.Unit.f39065a
                return r5
            L_0x0064:
                pn.a r5 = new pn.a
                r5.<init>(r0)
                throw r5
            */
            throw new UnsupportedOperationException("Method not decompiled: on.s.b.emit(java.lang.Object, kotlin.coroutines.d):java.lang.Object");
        }
    }

    @kotlin.coroutines.jvm.internal.f(c = "kotlinx.coroutines.flow.FlowKt__ReduceKt", f = "Reduce.kt", l = {183}, m = "first")
    static final class c<T> extends kotlin.coroutines.jvm.internal.d {

        /* renamed from: q  reason: collision with root package name */
        Object f44560q;

        /* renamed from: r  reason: collision with root package name */
        Object f44561r;

        /* renamed from: s  reason: collision with root package name */
        /* synthetic */ Object f44562s;

        /* renamed from: t  reason: collision with root package name */
        int f44563t;

        c(kotlin.coroutines.d<? super c> dVar) {
            super(dVar);
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            this.f44562s = obj;
            this.f44563t |= Integer.MIN_VALUE;
            return h.x((f) null, this);
        }
    }

    @kotlin.coroutines.jvm.internal.f(c = "kotlinx.coroutines.flow.FlowKt__ReduceKt", f = "Reduce.kt", l = {183}, m = "first")
    static final class d<T> extends kotlin.coroutines.jvm.internal.d {

        /* renamed from: q  reason: collision with root package name */
        Object f44564q;

        /* renamed from: r  reason: collision with root package name */
        Object f44565r;

        /* renamed from: s  reason: collision with root package name */
        Object f44566s;

        /* renamed from: t  reason: collision with root package name */
        /* synthetic */ Object f44567t;

        /* renamed from: u  reason: collision with root package name */
        int f44568u;

        d(kotlin.coroutines.d<? super d> dVar) {
            super(dVar);
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            this.f44567t = obj;
            this.f44568u |= Integer.MIN_VALUE;
            return h.y((f) null, (Function2) null, this);
        }
    }

    @kotlin.coroutines.jvm.internal.f(c = "kotlinx.coroutines.flow.FlowKt__ReduceKt", f = "Reduce.kt", l = {57}, m = "single")
    static final class e<T> extends kotlin.coroutines.jvm.internal.d {

        /* renamed from: q  reason: collision with root package name */
        Object f44569q;

        /* renamed from: r  reason: collision with root package name */
        /* synthetic */ Object f44570r;

        /* renamed from: s  reason: collision with root package name */
        int f44571s;

        e(kotlin.coroutines.d<? super e> dVar) {
            super(dVar);
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            this.f44570r = obj;
            this.f44571s |= Integer.MIN_VALUE;
            return h.N((f) null, this);
        }
    }

    static final class f<T> implements g {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ m0<Object> f44572a;

        f(m0<Object> m0Var) {
            this.f44572a = m0Var;
        }

        public final Object emit(T t10, @NotNull kotlin.coroutines.d<? super Unit> dVar) {
            boolean z10;
            m0<Object> m0Var = this.f44572a;
            if (m0Var.f39149a == pn.s.f45672a) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10) {
                m0Var.f39149a = t10;
                return Unit.f39065a;
            }
            throw new IllegalArgumentException("Flow has more than one element".toString());
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:15:0x003b  */
    /* JADX WARNING: Removed duplicated region for block: B:26:0x0068 A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:27:0x0069  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0023  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final <T> java.lang.Object a(@org.jetbrains.annotations.NotNull on.f<? extends T> r4, @org.jetbrains.annotations.NotNull kotlin.coroutines.d<? super T> r5) {
        /*
            boolean r0 = r5 instanceof on.s.c
            if (r0 == 0) goto L_0x0013
            r0 = r5
            on.s$c r0 = (on.s.c) r0
            int r1 = r0.f44563t
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.f44563t = r1
            goto L_0x0018
        L_0x0013:
            on.s$c r0 = new on.s$c
            r0.<init>(r5)
        L_0x0018:
            java.lang.Object r5 = r0.f44562s
            java.lang.Object r1 = vk.d.f()
            int r2 = r0.f44563t
            r3 = 1
            if (r2 == 0) goto L_0x003b
            if (r2 != r3) goto L_0x0033
            java.lang.Object r4 = r0.f44561r
            on.s$a r4 = (on.s.a) r4
            java.lang.Object r0 = r0.f44560q
            kotlin.jvm.internal.m0 r0 = (kotlin.jvm.internal.m0) r0
            sk.u.b(r5)     // Catch:{ a -> 0x0031 }
            goto L_0x0062
        L_0x0031:
            r5 = move-exception
            goto L_0x005f
        L_0x0033:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L_0x003b:
            sk.u.b(r5)
            kotlin.jvm.internal.m0 r5 = new kotlin.jvm.internal.m0
            r5.<init>()
            qn.h0 r2 = pn.s.f45672a
            r5.f39149a = r2
            on.s$a r2 = new on.s$a
            r2.<init>(r5)
            r0.f44560q = r5     // Catch:{ a -> 0x005b }
            r0.f44561r = r2     // Catch:{ a -> 0x005b }
            r0.f44563t = r3     // Catch:{ a -> 0x005b }
            java.lang.Object r4 = r4.collect(r2, r0)     // Catch:{ a -> 0x005b }
            if (r4 != r1) goto L_0x0059
            return r1
        L_0x0059:
            r0 = r5
            goto L_0x0062
        L_0x005b:
            r4 = move-exception
            r0 = r5
            r5 = r4
            r4 = r2
        L_0x005f:
            pn.o.a(r5, r4)
        L_0x0062:
            T r4 = r0.f39149a
            qn.h0 r5 = pn.s.f45672a
            if (r4 == r5) goto L_0x0069
            return r4
        L_0x0069:
            java.util.NoSuchElementException r4 = new java.util.NoSuchElementException
            java.lang.String r5 = "Expected at least one element"
            r4.<init>(r5)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: on.s.a(on.f, kotlin.coroutines.d):java.lang.Object");
    }

    /* JADX WARNING: Removed duplicated region for block: B:15:0x003f  */
    /* JADX WARNING: Removed duplicated region for block: B:26:0x0070 A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:27:0x0071  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0023  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final <T> java.lang.Object b(@org.jetbrains.annotations.NotNull on.f<? extends T> r4, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function2<? super T, ? super kotlin.coroutines.d<? super java.lang.Boolean>, ? extends java.lang.Object> r5, @org.jetbrains.annotations.NotNull kotlin.coroutines.d<? super T> r6) {
        /*
            boolean r0 = r6 instanceof on.s.d
            if (r0 == 0) goto L_0x0013
            r0 = r6
            on.s$d r0 = (on.s.d) r0
            int r1 = r0.f44568u
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.f44568u = r1
            goto L_0x0018
        L_0x0013:
            on.s$d r0 = new on.s$d
            r0.<init>(r6)
        L_0x0018:
            java.lang.Object r6 = r0.f44567t
            java.lang.Object r1 = vk.d.f()
            int r2 = r0.f44568u
            r3 = 1
            if (r2 == 0) goto L_0x003f
            if (r2 != r3) goto L_0x0037
            java.lang.Object r4 = r0.f44566s
            on.s$b r4 = (on.s.b) r4
            java.lang.Object r5 = r0.f44565r
            kotlin.jvm.internal.m0 r5 = (kotlin.jvm.internal.m0) r5
            java.lang.Object r0 = r0.f44564q
            kotlin.jvm.functions.Function2 r0 = (kotlin.jvm.functions.Function2) r0
            sk.u.b(r6)     // Catch:{ a -> 0x0035 }
            goto L_0x006a
        L_0x0035:
            r6 = move-exception
            goto L_0x0067
        L_0x0037:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L_0x003f:
            sk.u.b(r6)
            kotlin.jvm.internal.m0 r6 = new kotlin.jvm.internal.m0
            r6.<init>()
            qn.h0 r2 = pn.s.f45672a
            r6.f39149a = r2
            on.s$b r2 = new on.s$b
            r2.<init>(r5, r6)
            r0.f44564q = r5     // Catch:{ a -> 0x0062 }
            r0.f44565r = r6     // Catch:{ a -> 0x0062 }
            r0.f44566s = r2     // Catch:{ a -> 0x0062 }
            r0.f44568u = r3     // Catch:{ a -> 0x0062 }
            java.lang.Object r4 = r4.collect(r2, r0)     // Catch:{ a -> 0x0062 }
            if (r4 != r1) goto L_0x005f
            return r1
        L_0x005f:
            r0 = r5
            r5 = r6
            goto L_0x006a
        L_0x0062:
            r4 = move-exception
            r0 = r5
            r5 = r6
            r6 = r4
            r4 = r2
        L_0x0067:
            pn.o.a(r6, r4)
        L_0x006a:
            T r4 = r5.f39149a
            qn.h0 r5 = pn.s.f45672a
            if (r4 == r5) goto L_0x0071
            return r4
        L_0x0071:
            java.util.NoSuchElementException r4 = new java.util.NoSuchElementException
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            java.lang.String r6 = "Expected at least one element matching the predicate "
            r5.append(r6)
            r5.append(r0)
            java.lang.String r5 = r5.toString()
            r4.<init>(r5)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: on.s.b(on.f, kotlin.jvm.functions.Function2, kotlin.coroutines.d):java.lang.Object");
    }

    /* JADX WARNING: Removed duplicated region for block: B:12:0x0035  */
    /* JADX WARNING: Removed duplicated region for block: B:18:0x0058 A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:19:0x0059  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0023  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final <T> java.lang.Object c(@org.jetbrains.annotations.NotNull on.f<? extends T> r4, @org.jetbrains.annotations.NotNull kotlin.coroutines.d<? super T> r5) {
        /*
            boolean r0 = r5 instanceof on.s.e
            if (r0 == 0) goto L_0x0013
            r0 = r5
            on.s$e r0 = (on.s.e) r0
            int r1 = r0.f44571s
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.f44571s = r1
            goto L_0x0018
        L_0x0013:
            on.s$e r0 = new on.s$e
            r0.<init>(r5)
        L_0x0018:
            java.lang.Object r5 = r0.f44570r
            java.lang.Object r1 = vk.d.f()
            int r2 = r0.f44571s
            r3 = 1
            if (r2 == 0) goto L_0x0035
            if (r2 != r3) goto L_0x002d
            java.lang.Object r4 = r0.f44569q
            kotlin.jvm.internal.m0 r4 = (kotlin.jvm.internal.m0) r4
            sk.u.b(r5)
            goto L_0x0052
        L_0x002d:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L_0x0035:
            sk.u.b(r5)
            kotlin.jvm.internal.m0 r5 = new kotlin.jvm.internal.m0
            r5.<init>()
            qn.h0 r2 = pn.s.f45672a
            r5.f39149a = r2
            on.s$f r2 = new on.s$f
            r2.<init>(r5)
            r0.f44569q = r5
            r0.f44571s = r3
            java.lang.Object r4 = r4.collect(r2, r0)
            if (r4 != r1) goto L_0x0051
            return r1
        L_0x0051:
            r4 = r5
        L_0x0052:
            T r4 = r4.f39149a
            qn.h0 r5 = pn.s.f45672a
            if (r4 == r5) goto L_0x0059
            return r4
        L_0x0059:
            java.util.NoSuchElementException r4 = new java.util.NoSuchElementException
            java.lang.String r5 = "Flow is empty"
            r4.<init>(r5)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: on.s.c(on.f, kotlin.coroutines.d):java.lang.Object");
    }
}
