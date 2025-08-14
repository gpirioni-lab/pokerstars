package jf;

import android.os.Bundle;
import androidx.annotation.RequiresApi;
import com.google.gson.JsonObject;
import com.pokerstars.mpsrv.PYRLoginAction;
import ee.b;
import jf.a;
import org.jetbrains.annotations.NotNull;

public final class g extends a {
    public g(a.C0674a aVar) {
        super(aVar);
    }

    public boolean D() {
        l.f38944o.a().z0(new k0(l()), true);
        return true;
    }

    public boolean g(String str, String str2, String str3) {
        l.f38944o.a().z0(new m(str, str2, str3, l()), false);
        return true;
    }

    @RequiresApi
    public void j() {
        b.C0359b.i(b.S, b.a.MODE_FINGERPRINT_AUTHENTICATE, (Bundle) null, 2, (Object) null);
    }

    public boolean o(boolean z10) {
        l.f38944o.a().z0(new u(z10, l()), false);
        return true;
    }

    public boolean p() {
        l.f38944o.a().z0(new x(l()), false);
        return true;
    }

    public boolean r(@NotNull String str) {
        l.f38944o.a().z0(new y(str, l()), false);
        return true;
    }

    public boolean s(@NotNull String str, @NotNull String str2, @NotNull PYRLoginAction pYRLoginAction) {
        l.f38944o.a().z0(new g0(str, str2, pYRLoginAction, l()), false);
        return true;
    }

    public boolean u(a.C0674a aVar) {
        l.f38944o.a().u0(aVar);
        return true;
    }

    public boolean x(@NotNull JsonObject jsonObject) {
        l.f38944o.a().z0(new o0(jsonObject), true);
        return true;
    }

    public boolean y() {
        l.f38944o.a().z0(new p0(l()), true);
        return true;
    }

    public boolean z(@NotNull String str, @NotNull String str2) {
        l.f38944o.a().z0(new q0(str, str2, l()), false);
        return true;
    }
}
