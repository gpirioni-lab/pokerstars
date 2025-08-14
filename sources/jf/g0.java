package jf;

import android.os.Bundle;
import com.pokerstars.mf.MfRAMService;
import com.pokerstars.mpsrv.PYRLoginAction;
import ee.b;
import jf.a;
import org.jetbrains.annotations.NotNull;

public final class g0 extends a {
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final String f38938c;
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private final String f38939d;
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private final PYRLoginAction f38940e;

    public g0(@NotNull String str, @NotNull String str2, @NotNull PYRLoginAction pYRLoginAction, a.C0674a aVar) {
        super(aVar);
        this.f38938c = str;
        this.f38939d = str2;
        this.f38940e = pYRLoginAction;
    }

    public void finish() {
        super.finish();
        MfRAMService.R1().l1();
    }

    public boolean g(String str, String str2, String str3) {
        l.f38944o.a().z0(new m(str, str2, str3, l()), false);
        return true;
    }

    public void m() {
        Bundle bundle = new Bundle();
        bundle.putString("starsId", this.f38938c);
        bundle.putString("password", this.f38939d);
        bundle.putInt("loginActionSwig", this.f38940e.swigValue());
        b.S.h(b.a.MODE_PIN, bundle);
    }

    public boolean o(boolean z10) {
        l.f38944o.a().z0(new u(z10, l()), false);
        return true;
    }

    public boolean p() {
        l.f38944o.a().z0(new x(l()), false);
        return true;
    }
}
