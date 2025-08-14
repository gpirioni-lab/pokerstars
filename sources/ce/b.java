package ce;

import ae.g0;
import android.os.Bundle;
import android.text.method.LinkMovementMethod;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import com.pokerstars.casinog.fragments.o;
import com.pokerstars.casinog.views.MfCountryPickerView;
import com.pokerstars.casinog.views.d;
import com.pokerstars.mf.MfLobbyService;
import com.pokerstars.mf.g3;
import com.pokerstars.mf.w1;
import com.pokerstars.mf.y7;
import com.pokerstars.mf.z2;
import com.pokerstars.mpbba.api.Navigator;
import kotlin.jvm.functions.Function0;
import kotlin.text.Regex;
import org.jetbrains.annotations.NotNull;
import sd.c;
import we.m0;

public final class b extends o {
    private boolean O = true;
    private g0 P;

    /* access modifiers changed from: private */
    public static final void G0(b bVar, View view) {
        bVar.dismiss();
    }

    /* access modifiers changed from: protected */
    public boolean B0() {
        return this.O;
    }

    public void D0() {
        if (!g3.W(A0())) {
            g3.A(this, (Fragment) null, Navigator.DialogPriority.TOP, Navigator.AnimationType.NONE, (Navigator.OnCompletedListener) null);
        }
    }

    @NotNull
    public View onCreateView(@NotNull LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        g0 c10 = g0.c(layoutInflater, viewGroup, false);
        this.P = c10;
        return c10.b();
    }

    public void onDestroyView() {
        this.P = null;
        super.onDestroyView();
    }

    public void onViewCreated(@NotNull View view, Bundle bundle) {
        Regex regex;
        super.onViewCreated(view, bundle);
        c.f28159a.C("sn.address_info");
        g0 g0Var = this.P;
        if (g0Var != null) {
            String r10 = z2.r("TXTMOB_In_order_to_change_this_inform_ELL", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null);
            TextView textView = g0Var.f19520h;
            m0 m0Var = m0.f28724a;
            String O1 = MfLobbyService.n1().O1();
            if (O1 != null) {
                regex = new Regex(O1);
            } else {
                regex = null;
            }
            textView.setText(m0Var.h((Fragment) null, r10, regex));
            g0Var.f19520h.setMovementMethod(LinkMovementMethod.getInstance());
            MfCountryPickerView.h(g0Var.f19517e, false, (String) null, (Function0) null, 4, (Object) null);
            g0Var.f19514b.setOnClickListener(new a(this));
        }
    }

    public void z0(@NotNull View view) {
        d.K(view, w1.L(y7.e().h("@r2d-address-info-style")));
    }
}
