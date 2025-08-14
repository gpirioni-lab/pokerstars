package cf;

import ae.q3;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.TextView;
import com.google.gson.JsonObject;
import com.pokerstars.casinog.views.d;
import com.pokerstars.mf.w1;
import com.pokerstars.mf.y7;
import com.pokerstars.mf.z2;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import ld.o1;
import le.t0;
import org.jetbrains.annotations.NotNull;
import vf.r0;

public final class z0 extends o {
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private final q3 f30281d;
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private final JsonObject f30282e;

    /* renamed from: f  reason: collision with root package name */
    private final t0 f30283f;
    @NotNull

    /* renamed from: g  reason: collision with root package name */
    private final String f30284g;
    @NotNull

    /* renamed from: h  reason: collision with root package name */
    private final List<String> f30285h;

    public z0(@NotNull View view, @NotNull String str) {
        super(view, str, false, 4, (DefaultConstructorMarker) null);
        String str2;
        this.f30281d = q3.a(view);
        this.f30282e = y7.f(str);
        t0 t0Var = (t0) z.j0(r0.f40477a.L0());
        this.f30283f = t0Var;
        if (t0Var == null || !(t0Var.d() == 0 || t0Var.d() == t0Var.b())) {
            str2 = "TXTCLI_Blinds";
        } else {
            str2 = "TXTMOB_Button_Blind";
        }
        this.f30284g = str2;
        this.f30285h = r.m("TXTCLI_Level", str2, "TXTCLI_Ante", "TXTCLI_Time_Bank", "TXTCLI_Minutes");
    }

    private final void u(CharSequence charSequence) {
        TextView textView;
        View inflate = LayoutInflater.from(this.itemView.getContext()).inflate(o1.poker_blind_line_item, this.f30281d.f20109b, false);
        if (inflate instanceof TextView) {
            textView = (TextView) inflate;
        } else {
            textView = null;
        }
        if (textView != null) {
            textView.setText(charSequence);
        }
        d.h(inflate, w1.L(this.f30282e.get("title")));
        this.f30281d.f20109b.addView(inflate);
    }

    public void m(@NotNull JsonObject jsonObject, int i10) {
        for (String r10 : this.f30285h) {
            u(z2.r(r10, (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null));
        }
    }
}
