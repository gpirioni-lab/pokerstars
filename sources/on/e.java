package on;

import kotlin.Unit;
import kotlin.coroutines.jvm.internal.d;
import kotlin.coroutines.jvm.internal.f;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.m0;
import org.jetbrains.annotations.NotNull;
import pn.s;

final class e<T> implements f<T> {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final f<T> f44398a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    public final Function1<T, Object> f44399b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    public final Function2<Object, Object, Boolean> f44400c;

    static final class a<T> implements g {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ e<T> f44401a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ m0<Object> f44402b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ g<T> f44403c;

        @f(c = "kotlinx.coroutines.flow.DistinctFlowImpl$collect$2", f = "Distinct.kt", l = {77}, m = "emit")
        /* renamed from: on.e$a$a  reason: collision with other inner class name */
        static final class C0826a extends d {

            /* renamed from: q  reason: collision with root package name */
            /* synthetic */ Object f44404q;

            /* renamed from: r  reason: collision with root package name */
            final /* synthetic */ a<T> f44405r;

            /* renamed from: s  reason: collision with root package name */
            int f44406s;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            C0826a(a<? super T> aVar, kotlin.coroutines.d<? super C0826a> dVar) {
                super(dVar);
                this.f44405r = aVar;
            }

            public final Object invokeSuspend(@NotNull Object obj) {
                this.f44404q = obj;
                this.f44406s |= Integer.MIN_VALUE;
                return this.f44405r.emit(null, this);
            }
        }

        a(e<T> eVar, m0<Object> m0Var, g<? super T> gVar) {
            this.f44401a = eVar;
            this.f44402b = m0Var;
            this.f44403c = gVar;
        }

        /* JADX WARNING: Removed duplicated region for block: B:12:0x0031  */
        /* JADX WARNING: Removed duplicated region for block: B:8:0x0023  */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final java.lang.Object emit(T r6, @org.jetbrains.annotations.NotNull kotlin.coroutines.d<? super kotlin.Unit> r7) {
            /*
                r5 = this;
                boolean r0 = r7 instanceof on.e.a.C0826a
                if (r0 == 0) goto L_0x0013
                r0 = r7
                on.e$a$a r0 = (on.e.a.C0826a) r0
                int r1 = r0.f44406s
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L_0x0013
                int r1 = r1 - r2
                r0.f44406s = r1
                goto L_0x0018
            L_0x0013:
                on.e$a$a r0 = new on.e$a$a
                r0.<init>(r5, r7)
            L_0x0018:
                java.lang.Object r7 = r0.f44404q
                java.lang.Object r1 = vk.d.f()
                int r2 = r0.f44406s
                r3 = 1
                if (r2 == 0) goto L_0x0031
                if (r2 != r3) goto L_0x0029
                sk.u.b(r7)
                goto L_0x0067
            L_0x0029:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r7)
                throw r6
            L_0x0031:
                sk.u.b(r7)
                on.e<T> r7 = r5.f44401a
                kotlin.jvm.functions.Function1<T, java.lang.Object> r7 = r7.f44399b
                java.lang.Object r7 = r7.invoke(r6)
                kotlin.jvm.internal.m0<java.lang.Object> r2 = r5.f44402b
                T r2 = r2.f39149a
                qn.h0 r4 = pn.s.f45672a
                if (r2 == r4) goto L_0x0058
                on.e<T> r4 = r5.f44401a
                kotlin.jvm.functions.Function2<java.lang.Object, java.lang.Object, java.lang.Boolean> r4 = r4.f44400c
                java.lang.Object r2 = r4.invoke(r2, r7)
                java.lang.Boolean r2 = (java.lang.Boolean) r2
                boolean r2 = r2.booleanValue()
                if (r2 != 0) goto L_0x0055
                goto L_0x0058
            L_0x0055:
                kotlin.Unit r6 = kotlin.Unit.f39065a
                return r6
            L_0x0058:
                kotlin.jvm.internal.m0<java.lang.Object> r2 = r5.f44402b
                r2.f39149a = r7
                on.g<T> r7 = r5.f44403c
                r0.f44406s = r3
                java.lang.Object r6 = r7.emit(r6, r0)
                if (r6 != r1) goto L_0x0067
                return r1
            L_0x0067:
                kotlin.Unit r6 = kotlin.Unit.f39065a
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: on.e.a.emit(java.lang.Object, kotlin.coroutines.d):java.lang.Object");
        }
    }

    public e(@NotNull f<? extends T> fVar, @NotNull Function1<? super T, ? extends Object> function1, @NotNull Function2<Object, Object, Boolean> function2) {
        this.f44398a = fVar;
        this.f44399b = function1;
        this.f44400c = function2;
    }

    public Object collect(@NotNull g<? super T> gVar, @NotNull kotlin.coroutines.d<? super Unit> dVar) {
        m0 m0Var = new m0();
        m0Var.f39149a = s.f45672a;
        Object collect = this.f44398a.collect(new a(this, m0Var, gVar), dVar);
        if (collect == d.f()) {
            return collect;
        }
        return Unit.f39065a;
    }
}
