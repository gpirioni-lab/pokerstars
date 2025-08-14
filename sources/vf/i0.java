package vf;

import com.pokerstars.mf.MfLobbyService;
import com.pokerstars.mf.MfRAMService;
import com.pokerstars.mf.k1;
import com.pokerstars.mf.l1;
import org.jetbrains.annotations.NotNull;
import tf.q;
import uf.e;

public final class i0 {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final i0 f40201a = new i0();

    /* renamed from: b  reason: collision with root package name */
    private static final int f40202b = MfLobbyService.n1().G2();

    /* renamed from: c  reason: collision with root package name */
    private static final int f40203c = MfLobbyService.n1().E2();

    /* renamed from: d  reason: collision with root package name */
    private static final int f40204d = MfLobbyService.n1().F2();

    private i0() {
    }

    private final boolean b() {
        return k0.f40255a.m(0) < f40202b;
    }

    public final boolean a() {
        if (!MfRAMService.R1().g3() || !b() || k0.f40255a.m(2) >= f40203c) {
            return false;
        }
        return true;
    }

    public final boolean c() {
        if (!MfRAMService.R1().P4() || !b() || k0.f40255a.m(1) >= f40204d) {
            return false;
        }
        return true;
    }

    public final int d() {
        return f40202b;
    }

    public final boolean e() {
        return !l1.h() && a();
    }

    public final boolean f() {
        return MfRAMService.R1().v3() && k1.CHALLENGES_ON_TABLE.on();
    }

    public final boolean g() {
        e eVar = e.f40058a;
        return eVar.h() && eVar.d().c();
    }

    public final boolean h() {
        return l1.h() && c();
    }

    public final boolean i() {
        return q.f39874p0.c().f0();
    }

    public final boolean j() {
        return MfRAMService.R1().x4() && k1.TABLE_SPORTS_BUTTON.on();
    }

    public final boolean k() {
        return false;
    }
}
