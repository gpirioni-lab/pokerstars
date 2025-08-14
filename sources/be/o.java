package be;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import be.d;
import com.google.android.exoplayer2.metadata.icy.IcyHeaders;
import com.google.android.material.textfield.TextInputLayout;
import com.google.firebase.remoteconfig.RemoteConfigConstants;
import com.google.gson.JsonObject;
import com.pokerstars.mf.MfDialogServiceDelegate;
import com.pokerstars.mf.MfLobbyService;
import com.pokerstars.mf.MfRAMService;
import com.pokerstars.mf.g3;
import com.pokerstars.mf.j4;
import com.pokerstars.mf.k1;
import com.pokerstars.mf.l1;
import com.pokerstars.mf.o8;
import com.pokerstars.mf.y6;
import com.pokerstars.mf.z2;
import com.pokerstars.mpbba.api.Navigator;
import com.pokerstars.mpsrv.UserInfo;
import hf.i;
import hf.u0;
import java.util.Iterator;
import java.util.List;
import jf.l;
import jf.s0;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.t;
import ld.f0;
import le.g;
import le.k0;
import org.jetbrains.annotations.NotNull;
import sd.d;
import sf.f;
import tf.b0;
import tf.q;
import we.a;
import we.p1;
import wf.w;

public final class o extends d {
    @NotNull

    /* renamed from: n0  reason: collision with root package name */
    public static final a f20652n0 = new a((DefaultConstructorMarker) null);

    /* renamed from: g0  reason: collision with root package name */
    private boolean f20653g0;
    @NotNull

    /* renamed from: h0  reason: collision with root package name */
    private a.C0444a f20654h0 = a.C0444a.ALL;
    /* access modifiers changed from: private */

    /* renamed from: i0  reason: collision with root package name */
    public final boolean f20655i0 = k1.UNI_CLIENT.on();
    /* access modifiers changed from: private */

    /* renamed from: j0  reason: collision with root package name */
    public MfDialogServiceDelegate f20656j0;
    /* access modifiers changed from: private */

    /* renamed from: k0  reason: collision with root package name */
    public k0 f20657k0;
    /* access modifiers changed from: private */

    /* renamed from: l0  reason: collision with root package name */
    public k0 f20658l0;
    @NotNull

    /* renamed from: m0  reason: collision with root package name */
    private final Function1<k0, Unit> f20659m0 = new e(this);

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ void c(a aVar, Function0 function0, a.C0444a aVar2, boolean z10, int i10, Object obj) {
            if ((i10 & 4) != 0) {
                z10 = false;
            }
            aVar.b(function0, aVar2, z10);
        }

        @NotNull
        public final o a(@NotNull a.C0444a aVar, boolean z10) {
            o oVar = new o();
            Bundle bundle = new Bundle();
            bundle.putString("filter_mode", aVar.name());
            bundle.putBoolean("with_confirmation", z10);
            oVar.setArguments(bundle);
            return oVar;
        }

        public final void b(@NotNull Function0<Unit> function0, @NotNull a.C0444a aVar, boolean z10) {
            d.a aVar2 = d.f20619f0;
            d.X0(a(aVar, z10), function0);
        }
    }

    public static final class b implements Navigator.OnCompletedListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ o f20660a;

        public static final class a extends o8.a {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ o f20661a;

            a(o oVar) {
                this.f20661a = oVar;
            }

            public void a(int i10, boolean z10) {
                if (i10 == 4) {
                    this.f20661a.o1();
                }
            }
        }

        b(o oVar) {
            this.f20660a = oVar;
        }

        public void onCompleted(@NotNull Navigator.ActionResult actionResult) {
            String str;
            k0 f12 = this.f20660a.f20658l0;
            if (f12 != null) {
                str = f12.a();
            } else {
                str = null;
            }
            String str2 = str;
            if (!k1.UNI_CLIENT.on() || str2 == null) {
                this.f20660a.o1();
            } else {
                o8.L(str2, new a(this.f20660a), (Function0) null, false, 12, (Object) null);
            }
        }
    }

    public static final class c extends MfDialogServiceDelegate {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ o f20662a;

        c(o oVar) {
            this.f20662a = oVar;
        }

        public void c(int i10, @NotNull String str) {
            if (i10 == 105) {
                if (!Intrinsics.a(str, "EVENT_DIALOG_RESUMED")) {
                    b();
                    this.f20662a.f20656j0 = null;
                }
                int hashCode = str.hashCode();
                if (hashCode != -976275034) {
                    if (hashCode != -965423298) {
                        if (hashCode == 1295340724 && str.equals("EVENT_LEAVE_ACCEPTED")) {
                            MfRAMService.R1().y6(this.f20662a.f20658l0);
                            o8.f31506c.G(true);
                            this.f20662a.m1();
                            return;
                        }
                        return;
                    } else if (!str.equals("EVENT_DIALOG_CLOSED")) {
                        return;
                    }
                } else if (!str.equals("EVENT_LEAVE_CANCELED")) {
                    return;
                }
                MfRAMService.R1().y6(this.f20662a.f20657k0);
                o oVar = this.f20662a;
                oVar.f20658l0 = oVar.f20657k0;
                o oVar2 = this.f20662a;
                oVar2.t1(oVar2.f20658l0);
            }
        }
    }

    public static final class d extends MfDialogServiceDelegate {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ o f20663a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ String f20664b;

        d(o oVar, String str) {
            this.f20663a = oVar;
            this.f20664b = str;
        }

        public void c(int i10, @NotNull String str) {
            q b10;
            if (i10 == 106) {
                if (!Intrinsics.a(str, "EVENT_DIALOG_RESUMED")) {
                    b();
                    this.f20663a.f20656j0 = null;
                }
                int hashCode = str.hashCode();
                if (hashCode != -976275034) {
                    if (hashCode != -965423298) {
                        if (hashCode == 1295340724 && str.equals("EVENT_LEAVE_ACCEPTED") && (b10 = q.f39874p0.b(this.f20664b)) != null) {
                            String D1 = MfLobbyService.n1().D1(b10.o());
                            if (p1.u(D1)) {
                                f0.A0().w1(D1);
                                return;
                            }
                            return;
                        }
                        return;
                    } else if (!str.equals("EVENT_DIALOG_CLOSED")) {
                        return;
                    }
                } else if (!str.equals("EVENT_LEAVE_CANCELED")) {
                    return;
                }
                MfRAMService.R1().y6(this.f20663a.f20657k0);
                o oVar = this.f20663a;
                oVar.f20658l0 = oVar.f20657k0;
                o oVar2 = this.f20663a;
                oVar2.t1(oVar2.f20658l0);
            }
        }
    }

    static final class e extends t implements Function1<k0, Unit> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ o f20665l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        e(o oVar) {
            super(1);
            this.f20665l = oVar;
        }

        public final void a(@NotNull k0 k0Var) {
            String str;
            g gVar;
            Object obj;
            String str2;
            this.f20665l.f20658l0 = k0Var;
            if (!this.f20665l.f20655i0) {
                MfRAMService R1 = MfRAMService.R1();
                R1.y6(k0Var);
                g p22 = R1.p2();
                if (p22 != null) {
                    str = p22.a();
                } else {
                    str = null;
                }
                if (str != null) {
                    Iterator it = w.b(w.f40773a, MfRAMService.R1().G2(), k0Var.a(), false, 4, (Object) null).iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            obj = null;
                            break;
                        }
                        obj = it.next();
                        String a10 = ((g) obj).a();
                        g p23 = R1.p2();
                        if (p23 != null) {
                            str2 = p23.a();
                        } else {
                            str2 = null;
                        }
                        if (Intrinsics.a(a10, str2)) {
                            break;
                        }
                    }
                    gVar = (g) obj;
                } else {
                    gVar = null;
                }
                R1.t6(gVar);
            }
            sd.c.f28159a.z("province", d.a.kBEInputType_dropdown, k0Var.b(), (List<String>) null, (List<String>) null);
            if (this.f20665l.f20655i0) {
                o oVar = this.f20665l;
                oVar.t1(oVar.f20658l0);
                return;
            }
            g3.f(this.f20665l, Navigator.AnimationType.SYMMETRIC, (Navigator.OnCompletedListener) null);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((k0) obj);
            return Unit.f39065a;
        }
    }

    /* access modifiers changed from: private */
    public final void m1() {
        f0.M.post(new n(this));
    }

    /* access modifiers changed from: private */
    public static final void n1(o oVar) {
        g3.f(oVar, Navigator.AnimationType.SYMMETRIC, new b(oVar));
    }

    /* access modifiers changed from: private */
    public final void o1() {
        if (this.f20653g0) {
            l.f38944o.a().Y();
        }
    }

    private final void p1() {
        this.f20656j0 = new c(this);
    }

    private final void q1(String str) {
        this.f20656j0 = new d(this, str);
    }

    /* access modifiers changed from: private */
    public static final void r1(o oVar, View view) {
        k0 k0Var = oVar.f20658l0;
        if (k0Var != null) {
            oVar.s1(k0Var.a());
        }
    }

    private final void s1(String str) {
        String str2;
        int i10;
        Fragment m10 = g3.m();
        if (m10 != null) {
            boolean contains = q.f39874p0.c().n().contains(str);
            if (contains) {
                str2 = "sn.prompt-confirm-state";
            } else {
                str2 = "sn.prompt-unsupported-state";
            }
            JsonObject J = u0.J(str2, y6.b.DIALOG);
            if (contains) {
                i10 = 105;
            } else {
                i10 = 106;
            }
            J.addProperty("caller_id", (Number) Integer.valueOf(i10));
            JsonObject jsonObject = new JsonObject();
            jsonObject.addProperty(RemoteConfigConstants.ResponseFieldKey.STATE, str);
            Unit unit = Unit.f39065a;
            J.add("ngData", jsonObject);
            if (!contains && Intrinsics.a(str, b0.F0.o()) && Intrinsics.a(l1.f(), "SC")) {
                J.addProperty("switch_brand_to", IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE);
            }
            i.j().g(m10, J);
            if (contains) {
                p1();
            } else {
                q1(str);
            }
        }
    }

    /* access modifiers changed from: private */
    public final void t1(Object obj) {
        od.b<?> R0;
        od.b<?> O0 = O0();
        O0.P(obj);
        O0.notifyDataSetChanged();
        if (!this.f20655i0 && (R0 = R0()) != null) {
            R0.P(obj);
            R0.notifyDataSetChanged();
        }
    }

    @NotNull
    public Class<s0> getStateToFinishOnDismiss() {
        return s0.class;
    }

    @NotNull
    public String getTitleText() {
        UserInfo F2 = MfRAMService.R1().F2();
        if (f.c(F2)) {
            return z2.r("TXTMOB_Select_County", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null);
        }
        if (f.b(F2)) {
            return z2.r("TXTMOB_Select_State", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null);
        }
        if (f.a(F2)) {
            return z2.r("TXTMOB_Select_Department", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null);
        }
        if (f.d(F2)) {
            return z2.r("TXTMOB_Select_Province", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null);
        }
        return y6.f(i0());
    }

    @NotNull
    public String i0() {
        if (k1.UNI_CLIENT.on()) {
            return "sn.native.signup.states";
        }
        if (j4.f31247a.T()) {
            return "sn.r2d.county";
        }
        return "sn.native.signup.provinces";
    }

    /* access modifiers changed from: protected */
    @NotNull
    /* renamed from: k1 */
    public od.g I0() {
        k0 k0Var;
        String str;
        T t10;
        if (this.f20655i0) {
            Iterator<T> it = we.a.g(MfRAMService.R1().q2().c(), this.f20654h0).iterator();
            while (true) {
                if (!it.hasNext()) {
                    t10 = null;
                    break;
                }
                t10 = it.next();
                if (Intrinsics.a(((k0) t10).a(), q.f39874p0.c().o())) {
                    break;
                }
            }
            k0Var = (k0) t10;
            MfRAMService.R1().y6(k0Var);
        } else {
            k0Var = MfRAMService.R1().u2();
        }
        this.f20657k0 = k0Var;
        if (this.f20655i0) {
            str = q.f39874p0.c().G();
        } else {
            str = MfRAMService.R1().G2();
        }
        if (r.E(str)) {
            str = MfRAMService.R1().q2().c();
        }
        this.f20658l0 = this.f20657k0;
        return new od.g(w.f40773a.s(str, this.f20654h0), MfRAMService.R1().u2(), this.f20659m0);
    }

    /* access modifiers changed from: protected */
    @NotNull
    /* renamed from: l1 */
    public od.g J0() {
        return new od.g(w.f40773a.q(), MfRAMService.R1().u2(), this.f20659m0);
    }

    public void onAttach(@NotNull Context context) {
        super.onAttach(context);
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.f20654h0 = a.C0444a.valueOf(arguments.getString("filter_mode", "ALL"));
            this.f20653g0 = arguments.getBoolean("with_confirmation", false);
        }
    }

    public View onCreateView(@NotNull LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        RecyclerView Q0;
        View onCreateView = super.onCreateView(layoutInflater, viewGroup, bundle);
        if (this.f20653g0) {
            TextView T0 = T0();
            if (T0 != null) {
                T0.setText(z2.r("TXTMOB_What_State_are_you_playing_fro_ELL", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null));
                T0.setVisibility(0);
            }
            Button K0 = K0();
            if (K0 != null) {
                K0.setText(z2.r("TXTCLI_Confirm", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null));
                K0.setVisibility(0);
                K0.setOnClickListener(new m(this));
            }
            TextView L0 = L0();
            if (L0 != null) {
                L0.setVisibility(8);
            }
            TextInputLayout S0 = S0();
            if (S0 != null) {
                S0.setVisibility(8);
            }
            if (this.f20655i0 && (Q0 = Q0()) != null) {
                Q0.setVisibility(8);
            }
        }
        return onCreateView;
    }

    public void onDestroyView() {
        MfDialogServiceDelegate mfDialogServiceDelegate = this.f20656j0;
        if (mfDialogServiceDelegate != null) {
            mfDialogServiceDelegate.b();
        }
        this.f20656j0 = null;
        super.onDestroyView();
    }
}
