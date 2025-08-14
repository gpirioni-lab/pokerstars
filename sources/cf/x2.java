package cf;

import android.annotation.SuppressLint;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.google.gson.JsonObject;
import com.pokerstars.casinog.views.viewholders.WidgetLobbyWebHolder;
import com.pokerstars.mf.t6;
import com.pokerstars.mf.w1;
import me.a;
import org.jetbrains.annotations.NotNull;

@SuppressLint({"ClickableViewAccessibility"})
public final class x2 extends WidgetLobbyWebHolder {

    /* renamed from: j  reason: collision with root package name */
    private String f30217j;

    /* renamed from: k  reason: collision with root package name */
    private boolean f30218k;
    @NotNull

    /* renamed from: l  reason: collision with root package name */
    private final a f30219l = new a(this);

    public static final class a extends t6 {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ x2 f30220a;

        a(x2 x2Var) {
            this.f30220a = x2Var;
        }

        public void w() {
            this.f30220a.N();
            this.f30220a.Q();
        }
    }

    public x2(@NotNull View view, @NotNull String str, @NotNull Fragment fragment) {
        super(view, str, fragment);
    }

    public void m(@NotNull JsonObject jsonObject, int i10) {
        this.f30217j = w1.N(w1.L(jsonObject.get("data")).get("zone"));
        boolean I = w1.I(w1.L(jsonObject.get("data")).get("topCell"), false);
        this.f30218k = I;
        String str = this.f30217j;
        if (str != null) {
            K(str, I);
        }
    }

    public void o(@NotNull me.a aVar, int i10) {
        String str;
        boolean z10;
        Boolean a10;
        a.C0393a d10 = aVar.d();
        if (d10 != null) {
            str = d10.b();
        } else {
            str = null;
        }
        this.f30217j = str;
        a.C0393a d11 = aVar.d();
        if (d11 == null || (a10 = d11.a()) == null) {
            z10 = false;
        } else {
            z10 = a10.booleanValue();
        }
        this.f30218k = z10;
        String str2 = this.f30217j;
        if (str2 != null) {
            K(str2, z10);
        }
    }
}
