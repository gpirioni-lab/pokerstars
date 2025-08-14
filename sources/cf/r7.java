package cf;

import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import com.google.gson.JsonObject;
import com.pokerstars.mf.z2;
import ge.m;
import ld.m1;
import org.jetbrains.annotations.NotNull;
import sd.a;
import sd.c;
import we.i2;

public final class r7 extends i0 {

    /* renamed from: l  reason: collision with root package name */
    private final TextView f30034l;

    /* renamed from: m  reason: collision with root package name */
    private final Button f30035m;

    /* renamed from: n  reason: collision with root package name */
    private final TextView f30036n;

    /* renamed from: o  reason: collision with root package name */
    private final Button f30037o;

    /* renamed from: p  reason: collision with root package name */
    private final Button f30038p;

    public r7(@NotNull View view, String str, @NotNull Fragment fragment) {
        super(view, str, fragment);
        this.f30034l = (TextView) view.findViewById(m1.tvMessage);
        this.f30035m = (Button) view.findViewById(m1.btnAction1);
        this.f30036n = (TextView) view.findViewById(m1.tvDisclaimer);
        this.f30037o = (Button) view.findViewById(m1.btnAction2);
        this.f30038p = (Button) view.findViewById(m1.btnAction3);
    }

    /* access modifiers changed from: private */
    public static final void X(r7 r7Var, View view) {
        m z10 = r7Var.z();
        if (z10 != null) {
            z10.i(true);
            z10.g(r.m("UPDATE_GAMING_LIMITS", "UPDATE_USER_DATA_RMF", "DISMISS"));
        }
    }

    /* access modifiers changed from: private */
    public static final void Y(r7 r7Var, View view) {
        m z10 = r7Var.z();
        if (z10 != null) {
            z10.d();
        }
    }

    /* access modifiers changed from: private */
    public static final void Z(r7 r7Var, View view) {
        m z10 = r7Var.z();
        if (z10 != null) {
            z10.i(true);
            z10.g(r.m("UPDATE_GAMING_LIMITS", "UPDATE_USER_DATA_RMF", "DEPOSIT", "SKIP_STEP"));
        }
    }

    public boolean T() {
        return true;
    }

    public void m(@NotNull JsonObject jsonObject, int i10) {
        super.m(jsonObject, i10);
        TextView textView = this.f30034l;
        if (textView != null) {
            textView.setText(z2.r("TXTMOB_We_offer_a_range_of_tools_to_h_ELL", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null));
        }
        TextView textView2 = this.f30036n;
        if (textView2 != null) {
            textView2.setText(z2.r("TXTMOB_Responsible_Gaming_Settings_ca_ELL", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null));
        }
        Button button = this.f30035m;
        if (button != null) {
            button.setText(z2.r("TXTCLI_Explore_PokerStars", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null));
            button.setOnClickListener(new o7(this));
        }
        Button button2 = this.f30037o;
        if (button2 != null) {
            button2.setText(z2.r("TXTMOB_Set_deposit_limits", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null));
            button2.setOnClickListener(new p7(this));
        }
        Button button3 = this.f30038p;
        if (button3 != null) {
            button3.setText(z2.r("TXTWCL_Continue_to_deposit", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null));
            button3.setOnClickListener(new q7(this));
        }
    }

    @NotNull
    public String q() {
        return "sn.r2d.responsible-gaming";
    }

    public void s(boolean z10) {
        super.s(z10);
        if (z10) {
            i2.l(this.f30034l);
            a.h(q());
            c.f28159a.C(q());
        }
    }
}
