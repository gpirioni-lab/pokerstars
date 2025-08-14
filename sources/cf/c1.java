package cf;

import ae.t3;
import android.view.View;
import android.widget.TextView;
import com.google.gson.JsonObject;
import com.pokerstars.mf.z2;
import com.pokerstars.mppoker.PKRMysteryBountyType;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import vf.r0;

public final class c1 extends o {
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private final t3 f29483d;

    public c1(@NotNull View view, @NotNull String str) {
        super(view, str, false, 4, (DefaultConstructorMarker) null);
        this.f29483d = t3.a(view);
    }

    public void m(@NotNull JsonObject jsonObject, int i10) {
        boolean z10;
        String str;
        String str2;
        super.m(jsonObject, i10);
        t3 t3Var = this.f29483d;
        t3Var.f20208f.setText(z2.r("TXTMOB_Total_Prizes", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null));
        TextView textView = t3Var.f20209g;
        r0 r0Var = r0.f40477a;
        textView.setText(r0Var.g2());
        t3Var.f20212j.setText(z2.r("TXTCLI_Prize_Pool", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null));
        t3Var.f20213k.setText(r0Var.m1());
        if (r0Var.X0() != PKRMysteryBountyType.PKRMBT_None) {
            z10 = true;
        } else {
            z10 = false;
        }
        TextView textView2 = t3Var.f20205c;
        if (z10) {
            str = "TXTCLI_Mystery_Bounties_2";
        } else {
            str = "TXTCLI_Bounties";
        }
        textView2.setText(z2.r(str, (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null));
        t3Var.f20206d.setText(r0Var.G());
        TextView textView3 = t3Var.f20210h;
        if (z10) {
            str2 = "TXTCLI_Mystery_Bounty_Contribution";
        } else {
            str2 = "TXTMOB_Bounty_Contribution";
        }
        textView3.setText(z2.r(str2, (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null));
        t3Var.f20211i.setText(r0Var.E());
    }
}
