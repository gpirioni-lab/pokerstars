package jf;

import android.os.Bundle;
import com.google.gson.JsonObject;
import com.pokerstars.mf.MfRAMService;
import com.pokerstars.mpsrv.PYRLoginAction;
import ee.b;
import jf.a;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

public final class x extends a {

    /* renamed from: c  reason: collision with root package name */
    private final boolean f39003c = MfRAMService.R1().W2();

    public x(a.C0674a aVar) {
        super(aVar);
    }

    public boolean D() {
        if (this.f39003c) {
            return super.D();
        }
        l.f38944o.a().z0(new k0(l()), true);
        return true;
    }

    public boolean E() {
        l.f38944o.a().z0(new s0(l()), true);
        return true;
    }

    public boolean d() {
        l.f38944o.a().z0(new g(l()), false);
        return true;
    }

    public boolean e() {
        if (!this.f39003c) {
            return super.e();
        }
        l.f38944o.a().z0(new h(l()), true);
        return true;
    }

    public void finish() {
        super.finish();
        a.C0674a l10 = l();
        if (l10 != null) {
            l10.a();
        }
        MfRAMService.R1().l1();
    }

    public boolean g(String str, String str2, String str3) {
        l.f38944o.a().z0(new m(str, str2, str3, l()), false);
        return true;
    }

    public void j() {
        b.C0359b.i(b.S, b.a.MODE_LOGIN, (Bundle) null, 2, (Object) null);
    }

    public boolean o(boolean z10) {
        l.f38944o.a().z0(new u(z10, l()), false);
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
        String str;
        if (jsonObject.has("d")) {
            str = jsonObject.get("d").getAsString();
        } else {
            str = null;
        }
        if (!Intrinsics.a(str, "sn.block-self-exclusion-login")) {
            return false;
        }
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
