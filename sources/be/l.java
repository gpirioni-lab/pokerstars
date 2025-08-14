package be;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import com.pokerstars.casinog.views.d;
import com.pokerstars.mf.MfRAMService;
import com.pokerstars.mf.g3;
import com.pokerstars.mf.w1;
import com.pokerstars.mf.y7;
import com.pokerstars.mf.z2;
import com.pokerstars.mpbba.api.Navigator;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.t;
import le.j0;
import od.f;
import org.jetbrains.annotations.NotNull;
import wf.h0;

public final class l extends d {
    @NotNull

    /* renamed from: h0  reason: collision with root package name */
    public static final a f20647h0 = new a((DefaultConstructorMarker) null);
    @NotNull

    /* renamed from: g0  reason: collision with root package name */
    private final Function1<j0, Unit> f20648g0 = new b(this);

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final l a() {
            return new l();
        }
    }

    static final class b extends t implements Function1<j0, Unit> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ l f20649l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        b(l lVar) {
            super(1);
            this.f20649l = lVar;
        }

        public final void a(@NotNull j0 j0Var) {
            MfRAMService.R1().x6(j0Var);
            g3.f(this.f20649l, Navigator.AnimationType.SYMMETRIC, (Navigator.OnCompletedListener) null);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((j0) obj);
            return Unit.f39065a;
        }
    }

    /* access modifiers changed from: protected */
    @NotNull
    /* renamed from: a1 */
    public f I0() {
        return new f(h0.f40645a.j(), MfRAMService.R1().t2(), this.f20648g0);
    }

    /* access modifiers changed from: protected */
    @NotNull
    /* renamed from: b1 */
    public f J0() {
        j0 t22 = MfRAMService.R1().t2();
        return new f(h0.f40645a.k(t22), t22, this.f20648g0);
    }

    @NotNull
    public String i0() {
        return "sn.r2d.sms_phonecodes";
    }

    public View onCreateView(@NotNull LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View onCreateView = super.onCreateView(layoutInflater, viewGroup, bundle);
        EditText M0 = M0();
        if (M0 != null) {
            M0.setHint(z2.r("TXTMOB_Search_Country", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null));
        }
        return onCreateView;
    }

    public void y0(@NotNull View view) {
        super.y0(view);
        d.K(view, w1.L(y7.e().h("@base-choice-style")));
    }
}
