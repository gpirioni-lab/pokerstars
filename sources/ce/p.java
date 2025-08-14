package ce;

import ae.x0;
import android.annotation.SuppressLint;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.pokerstars.casinog.fragments.o;
import com.pokerstars.casinog.views.d;
import com.pokerstars.mf.w1;
import com.pokerstars.mf.y7;
import com.pokerstars.mf.z2;
import java.util.ArrayList;
import le.l;
import org.jetbrains.annotations.NotNull;

public final class p extends o {
    private x0 O;

    /* access modifiers changed from: private */
    public static final void G0(p pVar, View view) {
        pVar.dismissAllowingStateLoss();
    }

    @NotNull
    @SuppressLint({"ClickableViewAccessibility"})
    public View onCreateView(@NotNull LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        x0 c10 = x0.c(layoutInflater, viewGroup, false);
        this.O = c10;
        return c10.b();
    }

    public void onDestroyView() {
        this.O = null;
        super.onDestroyView();
    }

    public void onViewCreated(@NotNull View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        x0 x0Var = this.O;
        if (x0Var != null) {
            Button button = x0Var.f20306b;
            button.setText(z2.r("TXTCLI_OK", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null));
            button.setOnClickListener(new o(this));
            x0Var.f20314j.setText(z2.r("TXTWCL_Deposit_limits_explained", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null));
            ArrayList arrayList = new ArrayList();
            arrayList.add(new l(z2.r("TXTWCL_What_is_a_deposit_limitX", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null), z2.r("TXTWCL_A_cap_on_how_much_you_put_into_ELL", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null)));
            arrayList.add(new l(z2.r("TXTWCL_Why_do_people_use_themX", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null), z2.r("TXTWCL_To_help_you_control_your_spend_ELL", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null)));
            arrayList.add(new l(z2.r("TXTWCL_Can_I_change_my_deposit_limits_ELL", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null), z2.r("TXTWCL_YesX_Head_to_your_account_sett_ELL", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null)));
            arrayList.add(new l(z2.r("", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null), z2.r("TXTWCL_Just_so_you_knowX_there_may_be_ELL", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null)));
            RecyclerView recyclerView = x0Var.f20313i;
            recyclerView.setAdapter(new nd.p(arrayList));
            recyclerView.setLayoutManager(new LinearLayoutManager(getActivity(), 1, false));
        }
    }

    public void z0(@NotNull View view) {
        d.K(view, w1.L(y7.e().h("@r2d-deposit-limits-explained-style")));
    }
}
