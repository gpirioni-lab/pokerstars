package cf;

import android.view.View;
import android.widget.CompoundButton;
import androidx.appcompat.widget.SwitchCompat;
import androidx.fragment.app.Fragment;
import com.google.gson.JsonObject;
import com.pokerstars.mf.z2;
import ld.m1;
import le.l0;
import org.jetbrains.annotations.NotNull;

public final class k6 extends i0 {

    /* renamed from: l  reason: collision with root package name */
    private final SwitchCompat f29812l;

    public k6(@NotNull View view, String str, @NotNull Fragment fragment) {
        super(view, str, fragment);
        this.f29812l = (SwitchCompat) view.findViewById(m1.scOptInPromo);
    }

    /* access modifiers changed from: private */
    public static final void V(k6 k6Var, CompoundButton compoundButton, boolean z10) {
        l0 w10 = k6Var.w();
        if (w10 != null) {
            w10.V0(z10);
        }
    }

    public boolean T() {
        return true;
    }

    public void m(@NotNull JsonObject jsonObject, int i10) {
        super.m(jsonObject, i10);
        SwitchCompat switchCompat = this.f29812l;
        if (switchCompat != null) {
            switchCompat.setText(z2.r("TXTWCL_IXd_like_you_to_email_me_with__ELL", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null));
            switchCompat.setOnCheckedChangeListener(new j6(this));
        }
    }

    public void s(boolean z10) {
        SwitchCompat switchCompat;
        boolean z11;
        super.s(z10);
        if (z10 && (switchCompat = this.f29812l) != null) {
            l0 w10 = w();
            if (w10 != null) {
                z11 = w10.O();
            } else {
                z11 = false;
            }
            switchCompat.setChecked(z11);
        }
    }
}
