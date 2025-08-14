package cf;

import android.text.Spanned;
import android.text.method.LinkMovementMethod;
import android.view.View;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import com.google.gson.JsonObject;
import com.pokerstars.mf.MfRAMService;
import com.pokerstars.mf.a1;
import com.pokerstars.mf.g9;
import com.pokerstars.mf.z2;
import com.pokerstars.mpsrv.Error;
import com.pokerstars.mpsrv.PYRWebTokenType;
import org.jetbrains.annotations.NotNull;
import tf.q;
import we.p1;

public final class s6 extends r6 {
    /* access modifiers changed from: private */

    /* renamed from: n  reason: collision with root package name */
    public String f30052n;

    public static final class a implements a1 {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ s6 f30053a;

        a(s6 s6Var) {
            this.f30053a = s6Var;
        }

        public void a(Object obj, Object obj2, Error error) {
            String str;
            if (error == null) {
                s6 s6Var = this.f30053a;
                if (obj2 != null) {
                    str = obj2.toString();
                } else {
                    str = null;
                }
                s6Var.f30052n = str;
                this.f30053a.X();
            }
        }
    }

    public s6(@NotNull View view, String str, @NotNull Fragment fragment) {
        super(view, str, fragment);
    }

    /* access modifiers changed from: private */
    public final void X() {
        String str;
        if (q.f39874p0.c().P()) {
            str = "TXTCLI_I_am_at_least_N0_years_of_age__ELL_1";
        } else {
            str = "TXTMOB_By_creating_accountX_I_confirm_ELL";
        }
        Spanned n10 = p1.n(z2.r(str, MfRAMService.R1().p1(), p1.C(this.f30052n), (String) null, (String) null, (String) null, 56, (Object) null));
        TextView U = U();
        if (U != null) {
            U.setText(n10);
        }
        TextView U2 = U();
        if (U2 != null) {
            U2.setMovementMethod(LinkMovementMethod.getInstance());
        }
    }

    public boolean T() {
        return true;
    }

    public void m(@NotNull JsonObject jsonObject, int i10) {
        super.m(jsonObject, i10);
        if (this.f30052n == null) {
            g9.n().x("mc_eula", PYRWebTokenType.PYRT_None, new a(this));
        } else {
            X();
        }
    }
}
