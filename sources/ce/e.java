package ce;

import ae.d;
import android.annotation.SuppressLint;
import android.os.Bundle;
import android.text.method.LinkMovementMethod;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import com.pokerstars.casinog.fragments.o;
import com.pokerstars.mf.MfLobbyService;
import com.pokerstars.mf.w1;
import com.pokerstars.mf.y7;
import com.pokerstars.mf.z2;
import com.pokerstars.mpbba.impl.utils.HtmlCompat;
import kotlin.text.Regex;
import ld.k1;
import org.jetbrains.annotations.NotNull;
import qe.b;
import we.m0;
import we.o0;
import we.p1;
import wf.u;

public final class e extends o {
    private final String O;
    private final Boolean P;
    private boolean Q = true;
    private d R;

    public e(String str, Boolean bool) {
        this.O = str;
        this.P = bool;
    }

    /* access modifiers changed from: private */
    public static final void G0(e eVar, View view) {
        eVar.dismissAllowingStateLoss();
    }

    /* access modifiers changed from: protected */
    public boolean B0() {
        return this.Q;
    }

    @NotNull
    @SuppressLint({"ClickableViewAccessibility"})
    public View onCreateView(@NotNull LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        d c10 = d.c(layoutInflater, viewGroup, false);
        this.R = c10;
        return c10.b();
    }

    public void onDestroyView() {
        this.R = null;
        super.onDestroyView();
    }

    public void onViewCreated(@NotNull View view, Bundle bundle) {
        String str;
        String str2;
        boolean z10;
        String str3;
        String str4;
        super.onViewCreated(view, bundle);
        d dVar = this.R;
        if (dVar != null) {
            b k10 = u.f40749a.k(this.O, this.P);
            ImageView imageView = dVar.f19331c;
            Regex regex = null;
            if (k10 != null) {
                str = k10.b();
            } else {
                str = null;
            }
            o0.i(imageView, p1.C(str), k1.r2d_bonus_gift);
            TextView textView = dVar.f19335g;
            if (k10 == null || (str2 = k10.d()) == null) {
                str2 = "";
            }
            textView.setText(str2);
            int i10 = 0;
            if (str2.length() > 0) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (!z10) {
                i10 = 8;
            }
            textView.setVisibility(i10);
            TextView textView2 = dVar.f19334f;
            if (k10 != null) {
                str3 = k10.c();
            } else {
                str3 = null;
            }
            textView2.setText(HtmlCompat.fromHtml((Fragment) null, str3));
            textView2.setMovementMethod(LinkMovementMethod.getInstance());
            dVar.f19337i.setText(z2.r("TXTCLI_Terms_X_Conditions", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null));
            TextView textView3 = dVar.f19336h;
            m0 m0Var = m0.f28724a;
            if (k10 != null) {
                str4 = k10.e();
            } else {
                str4 = null;
            }
            String O1 = MfLobbyService.n1().O1();
            if (O1 != null) {
                regex = new Regex(O1);
            }
            textView3.setText(m0Var.h(this, str4, regex));
            textView3.setMovementMethod(LinkMovementMethod.getInstance());
            Button button = dVar.f19330b;
            button.setText(z2.r("TXTCLI_OK", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null));
            button.setOnClickListener(new d(this));
        }
    }

    public void z0(@NotNull View view) {
        com.pokerstars.casinog.views.d.K(view, w1.L(y7.e().h("@r2d-bonus-summary-style")));
    }
}
