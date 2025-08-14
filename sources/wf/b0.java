package wf;

import androidx.fragment.app.Fragment;
import com.google.gson.JsonObject;
import com.pokerstars.mf.a1;
import com.pokerstars.mf.a3;
import com.pokerstars.mf.j4;
import com.pokerstars.mpsrv.Error;
import hf.i;
import hf.u0;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.h;
import kotlin.coroutines.jvm.internal.l;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.p;
import kotlin.jvm.internal.t;
import kotlin.reflect.g;
import le.m;
import ln.c1;
import ln.m0;
import ln.n0;
import ln.o0;
import ln.y1;
import org.jetbrains.annotations.NotNull;
import sk.t;
import sk.u;

public final class b0 {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final b0 f40588a = new b0();
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private static final g<Unit> f40589b = new f(u.f40749a);
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private static final g<Unit> f40590c = new b(z.f40782a);
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private static final g<Unit> f40591d = new c(g0.f40636a);
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private static final g<Unit> f40592e = new a(v.f40767a);

    /* renamed from: f  reason: collision with root package name */
    private static boolean f40593f;

    /* synthetic */ class a extends p implements Function1<a1, Unit> {
        a(Object obj) {
            super(1, obj, v.class, "loadChallengeQuestions", "loadChallengeQuestions(Lcom/pokerstars/mf/MfCompletionFn;)V", 0);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            j((a1) obj);
            return Unit.f39065a;
        }

        public final void j(@NotNull a1 a1Var) {
            ((v) this.receiver).h(a1Var);
        }
    }

    /* synthetic */ class b extends p implements Function1<a1, Unit> {
        b(Object obj) {
            super(1, obj, z.class, "loadLimits", "loadLimits(Lcom/pokerstars/mf/MfCompletionFn;)V", 0);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            j((a1) obj);
            return Unit.f39065a;
        }

        public final void j(@NotNull a1 a1Var) {
            ((z) this.receiver).j(a1Var);
        }
    }

    /* synthetic */ class c extends p implements Function1<a1, Unit> {
        c(Object obj) {
            super(1, obj, g0.class, "loadLimits", "loadLimits(Lcom/pokerstars/mf/MfCompletionFn;)V", 0);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            j((a1) obj);
            return Unit.f39065a;
        }

        public final void j(@NotNull a1 a1Var) {
            ((g0) this.receiver).h(a1Var);
        }
    }

    @kotlin.coroutines.jvm.internal.f(c = "com.pokerstars.mf.r2d.MfR2DFactory$load$1", f = "MfR2DFactory.kt", l = {100}, m = "invokeSuspend")
    static final class d extends l implements Function2<m0, kotlin.coroutines.d<? super Unit>, Object> {

        /* renamed from: q  reason: collision with root package name */
        int f40594q;

        /* renamed from: r  reason: collision with root package name */
        private /* synthetic */ Object f40595r;

        /* renamed from: s  reason: collision with root package name */
        final /* synthetic */ List<Function1<a1, Unit>> f40596s;

        /* renamed from: t  reason: collision with root package name */
        final /* synthetic */ e0 f40597t;

        /* renamed from: u  reason: collision with root package name */
        final /* synthetic */ Function1<Fragment, Unit> f40598u;

        @kotlin.coroutines.jvm.internal.f(c = "com.pokerstars.mf.r2d.MfR2DFactory$load$1$1$1", f = "MfR2DFactory.kt", l = {100}, m = "invokeSuspend")
        static final class a extends l implements Function2<m0, kotlin.coroutines.d<? super Boolean>, Object> {

            /* renamed from: q  reason: collision with root package name */
            int f40599q;

            /* renamed from: r  reason: collision with root package name */
            final /* synthetic */ Function1<a1, Unit> f40600r;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            a(Function1<? super a1, Unit> function1, kotlin.coroutines.d<? super a> dVar) {
                super(2, dVar);
                this.f40600r = function1;
            }

            @NotNull
            public final kotlin.coroutines.d<Unit> create(Object obj, @NotNull kotlin.coroutines.d<?> dVar) {
                return new a(this.f40600r, dVar);
            }

            public final Object invoke(@NotNull m0 m0Var, kotlin.coroutines.d<? super Boolean> dVar) {
                return ((a) create(m0Var, dVar)).invokeSuspend(Unit.f39065a);
            }

            public final Object invokeSuspend(@NotNull Object obj) {
                Object f10 = d.f();
                int i10 = this.f40599q;
                if (i10 == 0) {
                    u.b(obj);
                    b0 b0Var = b0.f40588a;
                    Function1<a1, Unit> function1 = this.f40600r;
                    this.f40599q = 1;
                    obj = b0Var.e(function1, this);
                    if (obj == f10) {
                        return f10;
                    }
                } else if (i10 == 1) {
                    u.b(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                return obj;
            }
        }

        static final class b extends t implements Function0<String> {

            /* renamed from: l  reason: collision with root package name */
            final /* synthetic */ e0 f40601l;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            b(e0 e0Var) {
                super(0);
                this.f40601l = e0Var;
            }

            @NotNull
            public final String invoke() {
                e0 e0Var = this.f40601l;
                return "Start R2D " + e0Var;
            }
        }

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        d(List<? extends Function1<? super a1, Unit>> list, e0 e0Var, Function1<? super Fragment, Unit> function1, kotlin.coroutines.d<? super d> dVar) {
            super(2, dVar);
            this.f40596s = list;
            this.f40597t = e0Var;
            this.f40598u = function1;
        }

        @NotNull
        public final kotlin.coroutines.d<Unit> create(Object obj, @NotNull kotlin.coroutines.d<?> dVar) {
            d dVar2 = new d(this.f40596s, this.f40597t, this.f40598u, dVar);
            dVar2.f40595r = obj;
            return dVar2;
        }

        public final Object invoke(@NotNull m0 m0Var, kotlin.coroutines.d<? super Unit> dVar) {
            return ((d) create(m0Var, dVar)).invokeSuspend(Unit.f39065a);
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            m0 m0Var;
            Object f10 = d.f();
            int i10 = this.f40594q;
            if (i10 == 0) {
                u.b(obj);
                m0 m0Var2 = (m0) this.f40595r;
                List<Function1<a1, Unit>> list = this.f40596s;
                ArrayList arrayList = new ArrayList(s.u(list, 10));
                for (Function1 aVar : list) {
                    arrayList.add(k.b(m0Var2, (CoroutineContext) null, (o0) null, new a(aVar, (kotlin.coroutines.d<? super a>) null), 3, (Object) null));
                }
                this.f40595r = m0Var2;
                this.f40594q = 1;
                if (ln.f.a(arrayList, this) == f10) {
                    return f10;
                }
                m0Var = m0Var2;
            } else if (i10 == 1) {
                u.b(obj);
                m0Var = (m0) this.f40595r;
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            if (this.f40597t == e0.DepositLimits && z.f40782a.h() && j4.f31247a.p() == m.LegacyCashier) {
                f0.f40628a.c(this.f40597t);
                this.f40598u.invoke(null);
                JsonObject I = u0.I("sn.deposit");
                I.addProperty("IS_FROM_R2D", kotlin.coroutines.jvm.internal.b.a(true));
                i.j().g((Fragment) null, I);
                return Unit.f39065a;
            }
            a3.f(a3.f30956a, m0Var, (com.pokerstars.mf.f) null, (com.pokerstars.mf.e) null, (com.pokerstars.mf.f[]) null, new b(this.f40597t), 7, (Object) null);
            this.f40598u.invoke(ge.e.f26014m0.a(this.f40597t));
            return Unit.f39065a;
        }
    }

    public static final class e implements a1 {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ kotlin.coroutines.d<Boolean> f40602a;

        e(kotlin.coroutines.d<? super Boolean> dVar) {
            this.f40602a = dVar;
        }

        public void a(Object obj, Object obj2, Error error) {
            kotlin.coroutines.d<Boolean> dVar = this.f40602a;
            t.a aVar = sk.t.f39789b;
            dVar.resumeWith(sk.t.b(Boolean.TRUE));
        }
    }

    /* synthetic */ class f extends p implements Function1<a1, Unit> {
        f(Object obj) {
            super(1, obj, u.class, "authenticateAndFetchWelcomeBonus", "authenticateAndFetchWelcomeBonus(Lcom/pokerstars/mf/MfCompletionFn;)V", 0);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            j((a1) obj);
            return Unit.f39065a;
        }

        public final void j(@NotNull a1 a1Var) {
            ((u) this.receiver).f(a1Var);
        }
    }

    private b0() {
    }

    public static final void b(@NotNull Function1<? super Fragment, Unit> function1) {
        g(f40588a, e0.ChangeAddress, (List) null, function1, 2, (Object) null);
    }

    public static final void c(@NotNull Function1<? super Fragment, Unit> function1) {
        j4 j4Var = j4.f31247a;
        if (j4Var.m0()) {
            i(function1);
        } else if (j4Var.J()) {
            f40588a.f(e0.DepositLimits, r.m(f40589b, f40590c), function1);
        } else {
            f40588a.f(e0.Deposit, q.e(f40589b), function1);
        }
    }

    /* access modifiers changed from: private */
    public final Object e(Function1<? super a1, Unit> function1, kotlin.coroutines.d<? super Boolean> dVar) {
        h hVar = new h(c.d(dVar));
        function1.invoke(new e(hVar));
        Object a10 = hVar.a();
        if (a10 == d.f()) {
            kotlin.coroutines.jvm.internal.h.c(dVar);
        }
        return a10;
    }

    private final void f(e0 e0Var, List<? extends Function1<? super a1, Unit>> list, Function1<? super Fragment, Unit> function1) {
        if (!j4.f31247a.b0() || !f0.f40628a.a(e0Var)) {
            f0.f40628a.b(e0Var);
            y1 unused = k.d(n0.a(c1.c()), (CoroutineContext) null, (o0) null, new d(list, e0Var, function1, (kotlin.coroutines.d<? super d>) null), 3, (Object) null);
            return;
        }
        function1.invoke(null);
    }

    static /* synthetic */ void g(b0 b0Var, e0 e0Var, List list, Function1 function1, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            list = r.j();
        }
        b0Var.f(e0Var, list, function1);
    }

    public static final void h(@NotNull Function1<? super Fragment, Unit> function1) {
        g(f40588a, e0.NativeRSAToken, (List) null, function1, 2, (Object) null);
    }

    public static final void i(@NotNull Function1<? super Fragment, Unit> function1) {
        f40588a.f(e0.RMF, r.m(f40589b, f40590c, f40591d, f40592e), function1);
    }

    public static final void j(@NotNull Function1<? super Fragment, Unit> function1) {
        f40588a.f(e0.RMFCashier, r.m(f40590c, f40591d, f40592e), function1);
    }

    public static final void m(@NotNull Function1<? super Fragment, Unit> function1) {
        g(f40588a, e0.SignUp, (List) null, function1, 2, (Object) null);
    }

    public final boolean d() {
        return f40593f;
    }

    public final void k(@NotNull Function1<? super Fragment, Unit> function1) {
        f(e0.RMFSignUp, r.m(f40589b, f40590c, f40591d, f40592e), function1);
    }

    public final void l(boolean z10) {
        f40593f = z10;
    }
}
