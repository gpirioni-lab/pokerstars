package ee;

import com.pokerstars.mf.t6;
import com.pokerstars.mpsrv.Authentication;
import com.pokerstars.mpsrv.Error;
import com.pokerstars.mpsrv.PYRLoginAction;
import org.jetbrains.annotations.NotNull;

public class k extends t6 {

    /* renamed from: a  reason: collision with root package name */
    private boolean f25266a;

    public void H(@NotNull String str) {
        super.H(str);
        this.f25266a = false;
    }

    public void J() {
        super.J();
        this.f25266a = false;
    }

    public void b0(@NotNull Error error, @NotNull PYRLoginAction pYRLoginAction, @NotNull String str) {
        boolean z10;
        super.b0(error, pYRLoginAction, str);
        if (pYRLoginAction == PYRLoginAction.PYRLA_MitId) {
            z10 = true;
        } else {
            z10 = false;
        }
        this.f25266a = z10;
    }

    public void c0(@NotNull String str) {
        super.c0(str);
        if (this.f25266a) {
            this.f25266a = false;
            Authentication.relogin();
        }
    }
}
