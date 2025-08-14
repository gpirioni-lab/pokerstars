package be;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import com.pokerstars.mf.MfRAMService;
import com.pokerstars.mf.g3;
import com.pokerstars.mf.j4;
import com.pokerstars.mf.z2;
import com.pokerstars.mpbba.api.Navigator;
import com.urbanairship.util.Attributes;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.t;
import le.i;
import org.jetbrains.annotations.NotNull;
import sd.c;
import sd.d;
import wf.w;

public final class h extends d {
    @NotNull

    /* renamed from: h0  reason: collision with root package name */
    public static final a f20635h0 = new a((DefaultConstructorMarker) null);
    @NotNull

    /* renamed from: g0  reason: collision with root package name */
    private final Function1<i, Unit> f20636g0 = new b(this);

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final h a() {
            return new h();
        }
    }

    static final class b extends t implements Function1<i, Unit> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ h f20637l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        b(h hVar) {
            super(1);
            this.f20637l = hVar;
        }

        public final void a(@NotNull i iVar) {
            MfRAMService.R1().u6(iVar);
            c.f28159a.z(Attributes.COUNTRY, d.a.kBEInputType_dropdown, iVar.c(), (List<String>) null, (List<String>) null);
            g3.f(this.f20637l, Navigator.AnimationType.SYMMETRIC, (Navigator.OnCompletedListener) null);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((i) obj);
            return Unit.f39065a;
        }
    }

    /* access modifiers changed from: protected */
    @NotNull
    /* renamed from: a1 */
    public od.d I0() {
        return new od.d(w.d(w.f40773a, (String) null, 1, (Object) null), MfRAMService.R1().q2(), this.f20636g0);
    }

    /* access modifiers changed from: protected */
    @NotNull
    /* renamed from: b1 */
    public od.d J0() {
        i q22 = MfRAMService.R1().q2();
        return new od.d(w.p(w.f40773a, q22, (String) null, 2, (Object) null), q22, this.f20636g0);
    }

    @NotNull
    public String i0() {
        return j4.f31247a.V() ? "sn.r2d.signup_countries" : "sn.native.signup.countries";
    }

    public View onCreateView(@NotNull LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View onCreateView = super.onCreateView(layoutInflater, viewGroup, bundle);
        EditText M0 = M0();
        if (M0 != null) {
            M0.setHint(z2.r("TXTMOB_Search_Country", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null));
        }
        return onCreateView;
    }
}
