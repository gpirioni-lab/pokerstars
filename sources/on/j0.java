package on;

import kotlin.Unit;
import kotlin.coroutines.d;
import kotlin.coroutines.jvm.internal.f;
import kotlin.coroutines.jvm.internal.l;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.i0;
import org.jetbrains.annotations.NotNull;
import sk.i;
import sk.u;

final class j0 implements h0 {

    @f(c = "kotlinx.coroutines.flow.StartedLazily$command$1", f = "SharingStarted.kt", l = {155}, m = "invokeSuspend")
    static final class a extends l implements Function2<g<? super f0>, d<? super Unit>, Object> {

        /* renamed from: q  reason: collision with root package name */
        int f44424q;

        /* renamed from: r  reason: collision with root package name */
        private /* synthetic */ Object f44425r;

        /* renamed from: s  reason: collision with root package name */
        final /* synthetic */ l0<Integer> f44426s;

        /* renamed from: on.j0$a$a  reason: collision with other inner class name */
        static final class C0827a<T> implements g {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ i0 f44427a;

            /* renamed from: b  reason: collision with root package name */
            final /* synthetic */ g<f0> f44428b;

            @f(c = "kotlinx.coroutines.flow.StartedLazily$command$1$1", f = "SharingStarted.kt", l = {158}, m = "emit")
            /* renamed from: on.j0$a$a$a  reason: collision with other inner class name */
            static final class C0828a extends kotlin.coroutines.jvm.internal.d {

                /* renamed from: q  reason: collision with root package name */
                /* synthetic */ Object f44429q;

                /* renamed from: r  reason: collision with root package name */
                final /* synthetic */ C0827a<T> f44430r;

                /* renamed from: s  reason: collision with root package name */
                int f44431s;

                /* JADX INFO: super call moved to the top of the method (can break code semantics) */
                C0828a(C0827a<? super T> aVar, d<? super C0828a> dVar) {
                    super(dVar);
                    this.f44430r = aVar;
                }

                public final Object invokeSuspend(@NotNull Object obj) {
                    this.f44429q = obj;
                    this.f44431s |= Integer.MIN_VALUE;
                    return this.f44430r.b(0, this);
                }
            }

            C0827a(i0 i0Var, g<? super f0> gVar) {
                this.f44427a = i0Var;
                this.f44428b = gVar;
            }

            /* JADX WARNING: Removed duplicated region for block: B:12:0x0031  */
            /* JADX WARNING: Removed duplicated region for block: B:8:0x0023  */
            /* Code decompiled incorrectly, please refer to instructions dump. */
            public final java.lang.Object b(int r5, @org.jetbrains.annotations.NotNull kotlin.coroutines.d<? super kotlin.Unit> r6) {
                /*
                    r4 = this;
                    boolean r0 = r6 instanceof on.j0.a.C0827a.C0828a
                    if (r0 == 0) goto L_0x0013
                    r0 = r6
                    on.j0$a$a$a r0 = (on.j0.a.C0827a.C0828a) r0
                    int r1 = r0.f44431s
                    r2 = -2147483648(0xffffffff80000000, float:-0.0)
                    r3 = r1 & r2
                    if (r3 == 0) goto L_0x0013
                    int r1 = r1 - r2
                    r0.f44431s = r1
                    goto L_0x0018
                L_0x0013:
                    on.j0$a$a$a r0 = new on.j0$a$a$a
                    r0.<init>(r4, r6)
                L_0x0018:
                    java.lang.Object r6 = r0.f44429q
                    java.lang.Object r1 = vk.d.f()
                    int r2 = r0.f44431s
                    r3 = 1
                    if (r2 == 0) goto L_0x0031
                    if (r2 != r3) goto L_0x0029
                    sk.u.b(r6)
                    goto L_0x004b
                L_0x0029:
                    java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                    java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                    r5.<init>(r6)
                    throw r5
                L_0x0031:
                    sk.u.b(r6)
                    if (r5 <= 0) goto L_0x004e
                    kotlin.jvm.internal.i0 r5 = r4.f44427a
                    boolean r6 = r5.f39142a
                    if (r6 != 0) goto L_0x004e
                    r5.f39142a = r3
                    on.g<on.f0> r5 = r4.f44428b
                    on.f0 r6 = on.f0.START
                    r0.f44431s = r3
                    java.lang.Object r5 = r5.emit(r6, r0)
                    if (r5 != r1) goto L_0x004b
                    return r1
                L_0x004b:
                    kotlin.Unit r5 = kotlin.Unit.f39065a
                    return r5
                L_0x004e:
                    kotlin.Unit r5 = kotlin.Unit.f39065a
                    return r5
                */
                throw new UnsupportedOperationException("Method not decompiled: on.j0.a.C0827a.b(int, kotlin.coroutines.d):java.lang.Object");
            }

            public /* bridge */ /* synthetic */ Object emit(Object obj, d dVar) {
                return b(((Number) obj).intValue(), dVar);
            }
        }

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        a(l0<Integer> l0Var, d<? super a> dVar) {
            super(2, dVar);
            this.f44426s = l0Var;
        }

        @NotNull
        public final d<Unit> create(Object obj, @NotNull d<?> dVar) {
            a aVar = new a(this.f44426s, dVar);
            aVar.f44425r = obj;
            return aVar;
        }

        public final Object invoke(@NotNull g<? super f0> gVar, d<? super Unit> dVar) {
            return ((a) create(gVar, dVar)).invokeSuspend(Unit.f39065a);
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            Object f10 = d.f();
            int i10 = this.f44424q;
            if (i10 == 0) {
                u.b(obj);
                i0 i0Var = new i0();
                l0<Integer> l0Var = this.f44426s;
                C0827a aVar = new C0827a(i0Var, (g) this.f44425r);
                this.f44424q = 1;
                if (l0Var.collect(aVar, this) == f10) {
                    return f10;
                }
            } else if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            } else {
                u.b(obj);
            }
            throw new i();
        }
    }

    @NotNull
    public f<f0> a(@NotNull l0<Integer> l0Var) {
        return h.z(new a(l0Var, (d<? super a>) null));
    }

    @NotNull
    public String toString() {
        return "SharingStarted.Lazily";
    }
}
