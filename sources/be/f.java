package be;

import androidx.recyclerview.widget.RecyclerView;
import be.d;
import com.pokerstars.mf.MfRAMService;
import com.pokerstars.mf.g3;
import com.pokerstars.mf.j4;
import com.pokerstars.mpbba.api.Navigator;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.t;
import le.g;
import le.k0;
import le.n0;
import org.jetbrains.annotations.NotNull;
import qd.c;
import we.a;
import wf.w;

public final class f extends d {
    @NotNull

    /* renamed from: h0  reason: collision with root package name */
    public static final a f20629h0 = new a((DefaultConstructorMarker) null);
    @NotNull

    /* renamed from: g0  reason: collision with root package name */
    private final Function1<g, Unit> f20630g0 = new b(this);

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void a(@NotNull Function0<Unit> function0) {
            d.a aVar = d.f20619f0;
            d.X0(new f(), function0);
        }
    }

    static final class b extends t implements Function1<g, Unit> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ f f20631l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        b(f fVar) {
            super(1);
            this.f20631l = fVar;
        }

        public final void a(@NotNull g gVar) {
            String c10;
            Object obj;
            MfRAMService.R1().t6(gVar);
            if (j4.f31247a.t() && (c10 = gVar.c()) != null) {
                MfRAMService R1 = MfRAMService.R1();
                Iterator it = we.a.h((String) null, (a.C0444a) null, 3, (Object) null).iterator();
                while (true) {
                    if (!it.hasNext()) {
                        obj = null;
                        break;
                    }
                    obj = it.next();
                    if (Intrinsics.a(((k0) obj).a(), c10)) {
                        break;
                    }
                }
                R1.y6((k0) obj);
            }
            g3.f(this.f20631l, Navigator.AnimationType.SYMMETRIC, (Navigator.OnCompletedListener) null);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((g) obj);
            return Unit.f39065a;
        }
    }

    /* access modifiers changed from: protected */
    @NotNull
    public RecyclerView.o P0() {
        return new c((od.c) O0());
    }

    /* access modifiers changed from: protected */
    @NotNull
    /* renamed from: a1 */
    public od.c I0() {
        String str;
        boolean z10;
        List list;
        k0 u22 = MfRAMService.R1().u2();
        if (u22 != null) {
            str = u22.a();
        } else {
            str = null;
        }
        String str2 = str;
        if (str2 == null || str2.length() == 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            List<n0> u10 = w.f40773a.u();
            list = new ArrayList();
            for (n0 n0Var : u10) {
                list.addAll(w.f40773a.a(n0Var.b(), n0Var.a(), j4.f31247a.t()));
            }
        } else {
            list = w.b(w.f40773a, MfRAMService.R1().G2(), str2, false, 4, (Object) null);
        }
        return new od.c(list, MfRAMService.R1().p2(), this.f20630g0);
    }

    /* access modifiers changed from: protected */
    @NotNull
    /* renamed from: b1 */
    public od.c J0() {
        return new od.c(r.n(MfRAMService.R1().p2()), MfRAMService.R1().p2(), this.f20630g0);
    }

    @NotNull
    public String i0() {
        return "sn.r2d.city";
    }
}
