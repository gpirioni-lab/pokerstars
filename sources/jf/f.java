package jf;

import android.os.Bundle;
import androidx.annotation.RequiresApi;
import com.pokerstars.mf.g3;
import com.pokerstars.mpbba.api.Navigator;
import com.pokerstars.mpsrv.PYRLoginAction;
import ee.b;
import jf.a;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

public final class f extends a {
    public f() {
        super((a.C0674a) null, 1, (DefaultConstructorMarker) null);
    }

    /* access modifiers changed from: private */
    public static final void L() {
        b.C0359b.i(b.S, b.a.MODE_FINGERPRINT_ACTIVATE, (Bundle) null, 2, (Object) null);
    }

    @RequiresApi
    public void j() {
        g3.Q(new e(), (Navigator.OnCompletedListener) null, 2, (Object) null);
    }

    public boolean o(boolean z10) {
        l.f38944o.a().z0(new u(z10, l()), false);
        return true;
    }

    public boolean q() {
        l.f38944o.a().z0(new w(true), false);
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

    public boolean z(@NotNull String str, @NotNull String str2) {
        l.f38944o.a().z0(new q0(str, str2, l()), false);
        return true;
    }
}
