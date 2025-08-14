package cf;

import android.view.View;
import android.widget.CompoundButton;
import android.widget.TextView;
import androidx.appcompat.widget.SwitchCompat;
import androidx.fragment.app.Fragment;
import com.google.gson.JsonObject;
import com.pokerstars.mf.z2;
import ld.m1;
import le.l0;
import org.jetbrains.annotations.NotNull;

public final class d6 extends i0 {

    /* renamed from: l  reason: collision with root package name */
    private final TextView f29545l;

    /* renamed from: m  reason: collision with root package name */
    private final SwitchCompat f29546m;

    public d6(@NotNull View view, String str, @NotNull Fragment fragment) {
        super(view, str, fragment);
        this.f29545l = (TextView) view.findViewById(m1.tvSwitchLabel);
        this.f29546m = (SwitchCompat) view.findViewById(m1.scNoLimits);
    }

    /* access modifiers changed from: private */
    public static final void V(d6 d6Var, CompoundButton compoundButton, boolean z10) {
        l0 w10 = d6Var.w();
        if (w10 != null) {
            w10.U0(z10);
        }
    }

    private final boolean W() {
        String p10;
        l0 w10 = w();
        if (!(w10 != null ? w10.N() : false)) {
            l0 w11 = w();
            return (w11 == null || (p10 = w11.p()) == null) ? false : r.E(p10) ^ true;
        }
    }

    public boolean T() {
        return W();
    }

    public void m(@NotNull JsonObject jsonObject, int i10) {
        super.m(jsonObject, i10);
        TextView textView = this.f29545l;
        if (textView != null) {
            textView.setText(z2.r("TXTMOB_No_Limits", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null));
        }
        SwitchCompat switchCompat = this.f29546m;
        if (switchCompat != null) {
            switchCompat.setOnCheckedChangeListener(new c6(this));
        }
    }
}
