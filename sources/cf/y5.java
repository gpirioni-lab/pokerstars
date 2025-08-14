package cf;

import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import be.o;
import com.google.gson.JsonObject;
import com.pokerstars.casinog.views.MfCountryPickerView;
import com.pokerstars.casinog.views.MfErrorView;
import com.pokerstars.casinog.views.MfSelectionView;
import com.pokerstars.mf.MfRAMService;
import com.pokerstars.mf.k1;
import com.pokerstars.mf.l1;
import com.pokerstars.mf.z2;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.t;
import ld.f0;
import ld.m1;
import le.k0;
import org.jetbrains.annotations.NotNull;
import sd.c;
import tf.q;
import we.a;
import we.h;
import we.p1;

public final class y5 extends i0 {

    /* renamed from: l  reason: collision with root package name */
    private final MfCountryPickerView f30264l;
    /* access modifiers changed from: private */

    /* renamed from: m  reason: collision with root package name */
    public final MfSelectionView f30265m;
    /* access modifiers changed from: private */

    /* renamed from: n  reason: collision with root package name */
    public final MfErrorView f30266n;
    /* access modifiers changed from: private */

    /* renamed from: o  reason: collision with root package name */
    public final RelativeLayout f30267o;

    /* renamed from: p  reason: collision with root package name */
    private final TextView f30268p;

    /* renamed from: q  reason: collision with root package name */
    private final TextView f30269q;

    static final class a extends t implements Function0<Unit> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ y5 f30270l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        a(y5 y5Var) {
            super(0);
            this.f30270l = y5Var;
        }

        public final void invoke() {
            MfErrorView V = this.f30270l.f30266n;
            if (V != null) {
                V.a();
            }
        }
    }

    static final class b extends t implements Function0<Unit> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ y5 f30271l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        b(y5 y5Var) {
            super(0);
            this.f30271l = y5Var;
        }

        public final void invoke() {
            MfSelectionView X = this.f30271l.f30265m;
            if (X != null) {
                X.setEnabled(true);
            }
            RelativeLayout W = this.f30271l.f30267o;
            if (W != null) {
                W.setEnabled(true);
            }
            MfErrorView V = this.f30271l.f30266n;
            if (V != null) {
                V.a();
            }
        }
    }

    public y5(@NotNull View view, String str, @NotNull Fragment fragment) {
        super(view, str, fragment);
        this.f30264l = (MfCountryPickerView) view.findViewById(m1.cpvCountryPickerView);
        this.f30265m = (MfSelectionView) view.findViewById(m1.svProvince);
        this.f30266n = (MfErrorView) view.findViewById(m1.errorView);
        this.f30267o = (RelativeLayout) view.findViewById(m1.rlStateView);
        this.f30268p = (TextView) view.findViewById(m1.stateLabel);
        this.f30269q = (TextView) view.findViewById(m1.stateName);
    }

    /* access modifiers changed from: private */
    public static final void Y(y5 y5Var, View view) {
        a.C0444a aVar;
        MfSelectionView mfSelectionView = y5Var.f30265m;
        if (mfSelectionView != null) {
            mfSelectionView.setEnabled(false);
        }
        RelativeLayout relativeLayout = y5Var.f30267o;
        if (relativeLayout != null) {
            relativeLayout.setEnabled(false);
        }
        if (k1.UNI_CLIENT.on()) {
            aVar = a.C0444a.CURRENT_CLUSTER;
        } else {
            aVar = a.C0444a.ALL;
        }
        o.a.c(o.f20652n0, new b(y5Var), aVar, false, 4, (Object) null);
    }

    private final void Z() {
        Object obj;
        String str;
        MfSelectionView mfSelectionView;
        String str2;
        int i10;
        String c10 = MfRAMService.R1().q2().c();
        if (!we.a.a(c10, MfRAMService.R1().u2())) {
            MfRAMService.R1().y6((k0) null);
        }
        boolean n42 = MfRAMService.R1().n4(c10);
        boolean z10 = true;
        int i11 = 0;
        if (!(!we.a.h(c10, (a.C0444a) null, 2, (Object) null).isEmpty()) || !n42) {
            z10 = false;
        }
        boolean on2 = k1.UNI_CLIENT.on();
        MfSelectionView mfSelectionView2 = this.f30265m;
        if (mfSelectionView2 != null) {
            if (z10) {
                i10 = 0;
            } else {
                i10 = 8;
            }
            mfSelectionView2.setVisibility(i10);
        }
        RelativeLayout relativeLayout = this.f30267o;
        if (relativeLayout != null) {
            if (!on2) {
                i11 = 8;
            }
            relativeLayout.setVisibility(i11);
        }
        if (z10 && (mfSelectionView = this.f30265m) != null) {
            k0 u22 = MfRAMService.R1().u2();
            if (u22 != null) {
                str2 = u22.b();
            } else {
                str2 = null;
            }
            MfSelectionView.c(mfSelectionView, str2, (String) null, 2, (Object) null);
            mfSelectionView.setHint(z2.r("TXTCLI_Province", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null));
        }
        if (on2) {
            TextView textView = this.f30268p;
            if (textView != null) {
                textView.setText(z2.r("TXTCLI_State_territory", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null));
            }
            if (MfRAMService.R1().u2() != null) {
                TextView textView2 = this.f30269q;
                if (textView2 != null) {
                    k0 u23 = MfRAMService.R1().u2();
                    if (u23 != null) {
                        str = u23.b();
                    } else {
                        str = null;
                    }
                    textView2.setText(str);
                }
            } else {
                Iterator it = we.a.h((String) null, (a.C0444a) null, 3, (Object) null).iterator();
                while (true) {
                    if (!it.hasNext()) {
                        obj = null;
                        break;
                    }
                    obj = it.next();
                    if (Intrinsics.a(((k0) obj).a(), q.f39874p0.c().o())) {
                        break;
                    }
                }
                k0 k0Var = (k0) obj;
                if (k0Var != null) {
                    TextView textView3 = this.f30269q;
                    if (textView3 != null) {
                        textView3.setText(k0Var.b());
                    }
                    MfRAMService.R1().y6(k0Var);
                }
            }
        }
        if (!z10 && !on2) {
            MfRAMService.R1().y6((k0) null);
        }
    }

    public boolean T() {
        String c10 = MfRAMService.R1().q2().c();
        k0 u22 = MfRAMService.R1().u2();
        boolean u10 = p1.u(c10);
        boolean n42 = MfRAMService.R1().n4(c10);
        String str = null;
        boolean z10 = true;
        if (!(!we.a.h(c10, (a.C0444a) null, 2, (Object) null).isEmpty()) || !n42) {
            z10 = false;
        }
        boolean on2 = k1.UNI_CLIENT.on();
        if (u10 && (z10 || on2)) {
            u10 = we.a.a(c10, u22);
            if (u10) {
                MfErrorView mfErrorView = this.f30266n;
                if (mfErrorView != null) {
                    mfErrorView.a();
                }
            } else {
                String r10 = z2.r("TXTCLI_A_State_Province_is_required_f_ELL", MfRAMService.R1().q2().d(f0.y0()), (String) null, (String) null, (String) null, (String) null, 60, (Object) null);
                MfErrorView mfErrorView2 = this.f30266n;
                if (mfErrorView2 != null) {
                    mfErrorView2.b(r10);
                }
            }
        }
        if (u10) {
            q c11 = q.f39874p0.c();
            if (u22 != null) {
                str = u22.a();
            }
            if (!c11.d(c10, str)) {
                h.j(z2.r("TXTWCL_SorryX_this_version_of_XXBrand_ELL", l1.c(), (String) null, (String) null, (String) null, (String) null, 60, (Object) null) + "\n\n" + z2.r("TXTMOB_Please_check_the_PokerStarsX_s_ELL", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null), (Fragment) null, true, (Runnable) null, (List) null, 0, (String) null, 120, (Object) null);
                return false;
            }
        }
        return u10;
    }

    public void m(@NotNull JsonObject jsonObject, int i10) {
        super.m(jsonObject, i10);
        MfCountryPickerView mfCountryPickerView = this.f30264l;
        if (mfCountryPickerView != null) {
            mfCountryPickerView.o();
        }
        Z();
        x5 x5Var = new x5(this);
        MfCountryPickerView mfCountryPickerView2 = this.f30264l;
        if (mfCountryPickerView2 != null) {
            mfCountryPickerView2.g(false, A(), new a(this));
        }
        MfSelectionView mfSelectionView = this.f30265m;
        if (mfSelectionView != null) {
            mfSelectionView.setOnClickListener(x5Var);
        }
        RelativeLayout relativeLayout = this.f30267o;
        if (relativeLayout != null) {
            relativeLayout.setOnClickListener(x5Var);
        }
    }

    @NotNull
    public String q() {
        return "sn.r2d.country";
    }

    public void s(boolean z10) {
        if (z10) {
            sd.a.h(q());
            c.f28159a.C(q());
            MfCountryPickerView mfCountryPickerView = this.f30264l;
            if (mfCountryPickerView != null) {
                mfCountryPickerView.o();
            }
            Z();
        }
    }
}
