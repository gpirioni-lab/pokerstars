package on;

import kotlin.Unit;
import kotlin.coroutines.jvm.internal.f;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.i0;
import kotlin.jvm.internal.k0;
import org.jetbrains.annotations.NotNull;

final /* synthetic */ class q {

    public static final class a implements f<T> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ f f44523a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ int f44524b;

        public a(f fVar, int i10) {
            this.f44523a = fVar;
            this.f44524b = i10;
        }

        public Object collect(@NotNull g<? super T> gVar, @NotNull kotlin.coroutines.d<? super Unit> dVar) {
            Object collect = this.f44523a.collect(new b(new k0(), this.f44524b, gVar), dVar);
            if (collect == d.f()) {
                return collect;
            }
            return Unit.f39065a;
        }
    }

    static final class b<T> implements g {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ k0 f44525a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ int f44526b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ g<T> f44527c;

        @f(c = "kotlinx.coroutines.flow.FlowKt__LimitKt$drop$2$1", f = "Limit.kt", l = {25}, m = "emit")
        static final class a extends kotlin.coroutines.jvm.internal.d {

            /* renamed from: q  reason: collision with root package name */
            /* synthetic */ Object f44528q;

            /* renamed from: r  reason: collision with root package name */
            final /* synthetic */ b<T> f44529r;

            /* renamed from: s  reason: collision with root package name */
            int f44530s;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            a(b<? super T> bVar, kotlin.coroutines.d<? super a> dVar) {
                super(dVar);
                this.f44529r = bVar;
            }

            public final Object invokeSuspend(@NotNull Object obj) {
                this.f44528q = obj;
                this.f44530s |= Integer.MIN_VALUE;
                return this.f44529r.emit(null, this);
            }
        }

        b(k0 k0Var, int i10, g<? super T> gVar) {
            this.f44525a = k0Var;
            this.f44526b = i10;
            this.f44527c = gVar;
        }

        /* JADX WARNING: Removed duplicated region for block: B:12:0x0031  */
        /* JADX WARNING: Removed duplicated region for block: B:8:0x0023  */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final java.lang.Object emit(T r6, @org.jetbrains.annotations.NotNull kotlin.coroutines.d<? super kotlin.Unit> r7) {
            /*
                r5 = this;
                boolean r0 = r7 instanceof on.q.b.a
                if (r0 == 0) goto L_0x0013
                r0 = r7
                on.q$b$a r0 = (on.q.b.a) r0
                int r1 = r0.f44530s
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L_0x0013
                int r1 = r1 - r2
                r0.f44530s = r1
                goto L_0x0018
            L_0x0013:
                on.q$b$a r0 = new on.q$b$a
                r0.<init>(r5, r7)
            L_0x0018:
                java.lang.Object r7 = r0.f44528q
                java.lang.Object r1 = vk.d.f()
                int r2 = r0.f44530s
                r3 = 1
                if (r2 == 0) goto L_0x0031
                if (r2 != r3) goto L_0x0029
                sk.u.b(r7)
                goto L_0x0047
            L_0x0029:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r7)
                throw r6
            L_0x0031:
                sk.u.b(r7)
                kotlin.jvm.internal.k0 r7 = r5.f44525a
                int r2 = r7.f39146a
                int r4 = r5.f44526b
                if (r2 < r4) goto L_0x004a
                on.g<T> r7 = r5.f44527c
                r0.f44530s = r3
                java.lang.Object r6 = r7.emit(r6, r0)
                if (r6 != r1) goto L_0x0047
                return r1
            L_0x0047:
                kotlin.Unit r6 = kotlin.Unit.f39065a
                return r6
            L_0x004a:
                int r2 = r2 + r3
                r7.f39146a = r2
                kotlin.Unit r6 = kotlin.Unit.f39065a
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: on.q.b.emit(java.lang.Object, kotlin.coroutines.d):java.lang.Object");
        }
    }

    public static final class c implements f<T> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ f f44531a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ Function2 f44532b;

        public c(f fVar, Function2 function2) {
            this.f44531a = fVar;
            this.f44532b = function2;
        }

        public Object collect(@NotNull g<? super T> gVar, @NotNull kotlin.coroutines.d<? super Unit> dVar) {
            Object collect = this.f44531a.collect(new d(new i0(), gVar, this.f44532b), dVar);
            if (collect == d.f()) {
                return collect;
            }
            return Unit.f39065a;
        }
    }

    static final class d<T> implements g {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ i0 f44533a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ g<T> f44534b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ Function2<T, kotlin.coroutines.d<? super Boolean>, Object> f44535c;

        @f(c = "kotlinx.coroutines.flow.FlowKt__LimitKt$dropWhile$1$1", f = "Limit.kt", l = {37, 38, 40}, m = "emit")
        static final class a extends kotlin.coroutines.jvm.internal.d {

            /* renamed from: q  reason: collision with root package name */
            Object f44536q;

            /* renamed from: r  reason: collision with root package name */
            Object f44537r;

            /* renamed from: s  reason: collision with root package name */
            /* synthetic */ Object f44538s;

            /* renamed from: t  reason: collision with root package name */
            final /* synthetic */ d<T> f44539t;

            /* renamed from: u  reason: collision with root package name */
            int f44540u;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            a(d<? super T> dVar, kotlin.coroutines.d<? super a> dVar2) {
                super(dVar2);
                this.f44539t = dVar;
            }

            public final Object invokeSuspend(@NotNull Object obj) {
                this.f44538s = obj;
                this.f44540u |= Integer.MIN_VALUE;
                return this.f44539t.emit(null, this);
            }
        }

        d(i0 i0Var, g<? super T> gVar, Function2<? super T, ? super kotlin.coroutines.d<? super Boolean>, ? extends Object> function2) {
            this.f44533a = i0Var;
            this.f44534b = gVar;
            this.f44535c = function2;
        }

        /* JADX WARNING: Removed duplicated region for block: B:16:0x0045  */
        /* JADX WARNING: Removed duplicated region for block: B:29:0x0074  */
        /* JADX WARNING: Removed duplicated region for block: B:34:0x008b  */
        /* JADX WARNING: Removed duplicated region for block: B:8:0x0025  */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final java.lang.Object emit(T r7, @org.jetbrains.annotations.NotNull kotlin.coroutines.d<? super kotlin.Unit> r8) {
            /*
                r6 = this;
                boolean r0 = r8 instanceof on.q.d.a
                if (r0 == 0) goto L_0x0013
                r0 = r8
                on.q$d$a r0 = (on.q.d.a) r0
                int r1 = r0.f44540u
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L_0x0013
                int r1 = r1 - r2
                r0.f44540u = r1
                goto L_0x0018
            L_0x0013:
                on.q$d$a r0 = new on.q$d$a
                r0.<init>(r6, r8)
            L_0x0018:
                java.lang.Object r8 = r0.f44538s
                java.lang.Object r1 = vk.d.f()
                int r2 = r0.f44540u
                r3 = 3
                r4 = 2
                r5 = 1
                if (r2 == 0) goto L_0x0045
                if (r2 == r5) goto L_0x0041
                if (r2 == r4) goto L_0x0037
                if (r2 != r3) goto L_0x002f
                sk.u.b(r8)
                goto L_0x0088
            L_0x002f:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r8)
                throw r7
            L_0x0037:
                java.lang.Object r7 = r0.f44537r
                java.lang.Object r2 = r0.f44536q
                on.q$d r2 = (on.q.d) r2
                sk.u.b(r8)
                goto L_0x006c
            L_0x0041:
                sk.u.b(r8)
                goto L_0x0059
            L_0x0045:
                sk.u.b(r8)
                kotlin.jvm.internal.i0 r8 = r6.f44533a
                boolean r8 = r8.f39142a
                if (r8 == 0) goto L_0x005c
                on.g<T> r8 = r6.f44534b
                r0.f44540u = r5
                java.lang.Object r7 = r8.emit(r7, r0)
                if (r7 != r1) goto L_0x0059
                return r1
            L_0x0059:
                kotlin.Unit r7 = kotlin.Unit.f39065a
                return r7
            L_0x005c:
                kotlin.jvm.functions.Function2<T, kotlin.coroutines.d<? super java.lang.Boolean>, java.lang.Object> r8 = r6.f44535c
                r0.f44536q = r6
                r0.f44537r = r7
                r0.f44540u = r4
                java.lang.Object r8 = r8.invoke(r7, r0)
                if (r8 != r1) goto L_0x006b
                return r1
            L_0x006b:
                r2 = r6
            L_0x006c:
                java.lang.Boolean r8 = (java.lang.Boolean) r8
                boolean r8 = r8.booleanValue()
                if (r8 != 0) goto L_0x008b
                kotlin.jvm.internal.i0 r8 = r2.f44533a
                r8.f39142a = r5
                on.g<T> r8 = r2.f44534b
                r2 = 0
                r0.f44536q = r2
                r0.f44537r = r2
                r0.f44540u = r3
                java.lang.Object r7 = r8.emit(r7, r0)
                if (r7 != r1) goto L_0x0088
                return r1
            L_0x0088:
                kotlin.Unit r7 = kotlin.Unit.f39065a
                return r7
            L_0x008b:
                kotlin.Unit r7 = kotlin.Unit.f39065a
                return r7
            */
            throw new UnsupportedOperationException("Method not decompiled: on.q.d.emit(java.lang.Object, kotlin.coroutines.d):java.lang.Object");
        }
    }

    @NotNull
    public static final <T> f<T> a(@NotNull f<? extends T> fVar, int i10) {
        boolean z10;
        if (i10 >= 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            return new a(fVar, i10);
        }
        throw new IllegalArgumentException(("Drop count should be non-negative, but had " + i10).toString());
    }

    @NotNull
    public static final <T> f<T> b(@NotNull f<? extends T> fVar, @NotNull Function2<? super T, ? super kotlin.coroutines.d<? super Boolean>, ? extends Object> function2) {
        return new c(fVar, function2);
    }
}
