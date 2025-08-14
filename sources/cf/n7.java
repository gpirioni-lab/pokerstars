package cf;

import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import com.google.gson.JsonObject;
import com.pokerstars.mf.g3;
import com.pokerstars.mf.y6;
import com.pokerstars.mf.z2;
import ge.m;
import hf.i;
import hf.u0;
import ld.m1;
import org.jetbrains.annotations.NotNull;
import sd.a;
import sd.c;
import we.g0;
import we.i2;

public final class n7 extends i0 {

    /* renamed from: l  reason: collision with root package name */
    private final TextView f29924l;

    /* renamed from: m  reason: collision with root package name */
    private final Button f29925m;

    /* renamed from: n  reason: collision with root package name */
    private final TextView f29926n;

    /* renamed from: o  reason: collision with root package name */
    private final Button f29927o;

    /* renamed from: p  reason: collision with root package name */
    private final Button f29928p;

    public n7(@NotNull View view, String str, @NotNull Fragment fragment) {
        super(view, str, fragment);
        this.f29924l = (TextView) view.findViewById(m1.tvMessage);
        this.f29925m = (Button) view.findViewById(m1.btnAction1);
        this.f29926n = (TextView) view.findViewById(m1.tvDisclaimer);
        this.f29927o = (Button) view.findViewById(m1.btnAction2);
        this.f29928p = (Button) view.findViewById(m1.btnAction3);
    }

    /* access modifiers changed from: private */
    public static final void X(n7 n7Var, View view) {
        y6.b bVar;
        if (g0.D()) {
            bVar = y6.b.MODAL;
        } else {
            bVar = y6.b.DIALOG;
        }
        i.j().g(g3.p(n7Var.A()), u0.J("sn.menu-responsible-gaming", bVar));
    }

    /* access modifiers changed from: private */
    public static final void Y(n7 n7Var, View view) {
        m z10 = n7Var.z();
        if (z10 != null) {
            z10.d();
        }
    }

    /* access modifiers changed from: private */
    public static final void Z(n7 n7Var, View view) {
        m z10 = n7Var.z();
        if (z10 != null) {
            z10.i(true);
            z10.g(r.m("DEPOSIT", "SKIP_STEP"));
        }
    }

    public boolean T() {
        return true;
    }

    public void m(@NotNull JsonObject jsonObject, int i10) {
        super.m(jsonObject, i10);
        TextView textView = this.f29924l;
        if (textView != null) {
            textView.setText(z2.r("TXTMOB_We_offer_a_range_of_tools_to_h_ELL", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null));
        }
        TextView textView2 = this.f29926n;
        if (textView2 != null) {
            textView2.setText(z2.r("TXTMOB_Accessible_via_Account_Tab", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null));
        }
        Button button = this.f29925m;
        if (button != null) {
            button.setText(z2.r("TXTMOB_Responsible_Gaming_Settings", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null));
            button.setOnClickListener(new k7(this));
        }
        Button button2 = this.f29927o;
        if (button2 != null) {
            button2.setText(z2.r("TXTMOB_Set_deposit_limits", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null));
            button2.setOnClickListener(new l7(this));
        }
        Button button3 = this.f29928p;
        if (button3 != null) {
            button3.setText(z2.r("TXTWCL_Continue_to_deposit", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null));
            button3.setOnClickListener(new m7(this));
        }
    }

    @NotNull
    public String q() {
        return "sn.r2d.responsible-gaming";
    }

    public void s(boolean z10) {
        super.s(z10);
        if (z10) {
            i2.l(this.f29924l);
            a.h(q());
            c.f28159a.C(q());
        }
    }
}
