package on;

import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.d;
import kotlin.coroutines.jvm.internal.f;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;

final class q0<T> implements b0<T> {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final b0<T> f44541a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final Function2<g<? super T>, d<? super Unit>, Object> f44542b;

    @f(c = "kotlinx.coroutines.flow.SubscribedSharedFlow", f = "Share.kt", l = {409}, m = "collect")
    static final class a extends kotlin.coroutines.jvm.internal.d {

        /* renamed from: q  reason: collision with root package name */
        /* synthetic */ Object f44543q;

        /* renamed from: r  reason: collision with root package name */
        final /* synthetic */ q0<T> f44544r;

        /* renamed from: s  reason: collision with root package name */
        int f44545s;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        a(q0<T> q0Var, d<? super a> dVar) {
            super(dVar);
            this.f44544r = q0Var;
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            this.f44543q = obj;
            this.f44545s |= Integer.MIN_VALUE;
            return this.f44544r.collect((g) null, this);
        }
    }

    public q0(@NotNull b0<? extends T> b0Var, @NotNull Function2<? super g<? super T>, ? super d<? super Unit>, ? extends Object> function2) {
        this.f44541a = b0Var;
        this.f44542b = function2;
    }

    @NotNull
    public List<T> b() {
        return this.f44541a.b();
    }

    /* JADX WARNING: Removed duplicated region for block: B:12:0x0031  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0023  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public java.lang.Object collect(@org.jetbrains.annotations.NotNull on.g<? super T> r6, @org.jetbrains.annotations.NotNull kotlin.coroutines.d<?> r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof on.q0.a
            if (r0 == 0) goto L_0x0013
            r0 = r7
            on.q0$a r0 = (on.q0.a) r0
            int r1 = r0.f44545s
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.f44545s = r1
            goto L_0x0018
        L_0x0013:
            on.q0$a r0 = new on.q0$a
            r0.<init>(r5, r7)
        L_0x0018:
            java.lang.Object r7 = r0.f44543q
            java.lang.Object r1 = vk.d.f()
            int r2 = r0.f44545s
            r3 = 1
            if (r2 == 0) goto L_0x0031
            if (r2 == r3) goto L_0x002d
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L_0x002d:
            sk.u.b(r7)
            goto L_0x0046
        L_0x0031:
            sk.u.b(r7)
            on.b0<T> r7 = r5.f44541a
            on.p0 r2 = new on.p0
            kotlin.jvm.functions.Function2<on.g<? super T>, kotlin.coroutines.d<? super kotlin.Unit>, java.lang.Object> r4 = r5.f44542b
            r2.<init>(r6, r4)
            r0.f44545s = r3
            java.lang.Object r6 = r7.collect(r2, r0)
            if (r6 != r1) goto L_0x0046
            return r1
        L_0x0046:
            sk.i r6 = new sk.i
            r6.<init>()
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: on.q0.collect(on.g, kotlin.coroutines.d):java.lang.Object");
    }
}
