package jf;

import android.os.Bundle;
import com.pokerstars.mf.MfRAMService;
import ee.b;
import jf.a;
import org.jetbrains.annotations.NotNull;

public final class q0 extends a {
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final String f38985c;
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private final String f38986d;

    public q0(@NotNull String str, @NotNull String str2, a.C0674a aVar) {
        super(aVar);
        this.f38985c = str;
        this.f38986d = str2;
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
        bundle.putString("starsId", this.f38985c);
        bundle.putString("password", this.f38986d);
        b.S.h(b.a.MODE_RSA, bundle);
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
