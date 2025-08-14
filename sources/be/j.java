package be;

import be.d;
import com.pokerstars.mf.g3;
import com.pokerstars.mpbba.api.Navigator;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.t;
import org.jetbrains.annotations.NotNull;
import wf.a0;
import wf.i;

public final class j extends d {
    @NotNull

    /* renamed from: h0  reason: collision with root package name */
    public static final a f20641h0 = new a((DefaultConstructorMarker) null);
    @NotNull

    /* renamed from: g0  reason: collision with root package name */
    private final Function1<i, Unit> f20642g0 = new b(this);

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void a(@NotNull Function0<Unit> function0) {
            d.a aVar = d.f20619f0;
            d.X0(new j(), function0);
        }
    }

    static final class b extends t implements Function1<i, Unit> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ j f20643l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        b(j jVar) {
            super(1);
            this.f20643l = jVar;
        }

        public final void a(@NotNull i iVar) {
            a0 a0Var = a0.f40584a;
            a0Var.h(iVar);
            a0Var.f();
            g3.f(this.f20643l, Navigator.AnimationType.SYMMETRIC, (Navigator.OnCompletedListener) null);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((i) obj);
            return Unit.f39065a;
        }
    }

    public boolean Z0() {
        return false;
    }

    /* access modifiers changed from: protected */
    @NotNull
    /* renamed from: a1 */
    public od.i<i> I0() {
        return new od.i(m.r0(i.values()), a0.f40584a.c(), (Object) null, this.f20642g0, 4, (DefaultConstructorMarker) null);
    }

    /* access modifiers changed from: protected */
    /* renamed from: b1 */
    public od.i<i> J0() {
        return null;
    }

    @NotNull
    public String i0() {
        return "sn.r2d.document_type";
    }
}
