package hf;

import androidx.fragment.app.Fragment;
import com.google.gson.JsonObject;
import com.pokerstars.casinog.fragments.x7;
import com.pokerstars.mf.w1;
import com.pokerstars.mf.y6;
import org.jetbrains.annotations.NotNull;

public class w0 extends a {
    public w0(@NotNull JsonObject jsonObject) {
        super(jsonObject);
    }

    public void a(Fragment fragment) {
        JsonObject J = u0.J(c(), y6.b.PUSHED);
        J.add("wizardQuery", w1.T(this.f38569b));
        i.j().g(x7.A0.c(), J);
    }

    /* access modifiers changed from: protected */
    @NotNull
    public String c() {
        return "sn.branded.lobby/wizard-results";
    }
}
