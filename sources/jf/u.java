package jf;

import android.support.v4.media.session.PlaybackStateCompat;
import androidx.fragment.app.Fragment;
import com.google.gson.JsonObject;
import com.pokerstars.casinog.fragments.c7;
import com.pokerstars.casinog.fragments.p9;
import com.pokerstars.casinog.fragments.zd;
import com.pokerstars.mf.MfCashierServiceDelegate;
import com.pokerstars.mf.MfLobbyService;
import com.pokerstars.mf.MfRAMService;
import com.pokerstars.mf.a3;
import com.pokerstars.mf.d1;
import com.pokerstars.mf.e;
import com.pokerstars.mf.f;
import com.pokerstars.mf.f4;
import com.pokerstars.mf.g3;
import com.pokerstars.mf.k1;
import com.pokerstars.mf.w1;
import com.pokerstars.mpbba.api.components.MessageBoxFragment;
import com.pokerstars.mpsrv.BalanceInfo;
import com.pokerstars.mpsrv.UserInfo;
import com.pokerstars.mpsrv.VectorLimitInfo;
import hf.i;
import hf.u0;
import jf.a;
import jf.l;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.t;
import ld.f0;
import org.jetbrains.annotations.NotNull;
import vf.q;
import we.x0;

public final class u extends a {

    /* renamed from: c  reason: collision with root package name */
    private final boolean f38995c;

    /* renamed from: d  reason: collision with root package name */
    private final boolean f38996d = l.f38944o.a().n0();
    /* access modifiers changed from: private */

    /* renamed from: e  reason: collision with root package name */
    public MfCashierServiceDelegate f38997e;

    public static final class a extends MfCashierServiceDelegate {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ u f38998a;

        a(u uVar) {
            this.f38998a = uVar;
        }

        public void d(@NotNull BalanceInfo balanceInfo) {
            UserInfo F2;
            MfCashierServiceDelegate O = this.f38998a.f38997e;
            if (O != null) {
                O.b();
            }
            this.f38998a.f38997e = null;
            if (balanceInfo.getRealMoneyBalance() < MfLobbyService.n1().H2() && (F2 = MfRAMService.R1().F2()) != null && F2.getIsRealMoneyOk()) {
                l.f38944o.a().O();
            }
        }
    }

    static final class b extends t implements Function0<String> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ String f38999l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        b(String str) {
            super(0);
            this.f38999l = str;
        }

        @NotNull
        public final String invoke() {
            return String.valueOf(this.f38999l);
        }
    }

    public u(boolean z10, a.C0674a aVar) {
        super(aVar);
        this.f38995c = z10;
    }

    /* access modifiers changed from: private */
    public static final void Q(u uVar) {
        if (uVar.R(true)) {
            l.f38944o.a().z0(new i(), true);
        }
    }

    private final boolean R(boolean z10) {
        Fragment r10 = g3.r();
        l.a aVar = l.f38944o;
        if ((aVar.a().i0() == this || (aVar.a().i0() instanceof i)) && ((z10 || !(r10 instanceof MessageBoxFragment)) && !(r10 instanceof p9) && !(r10 instanceof zd) && !c7.f23898j0.b() && (!MfRAMService.R1().P4() || !q.f40310c.y()))) {
            return true;
        }
        return false;
    }

    static /* synthetic */ boolean S(u uVar, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = false;
        }
        return uVar.R(z10);
    }

    /* access modifiers changed from: private */
    public static final void T(u uVar) {
        if (S(uVar, false, 1, (Object) null)) {
            l.f38944o.a().z0(new h0(), true);
        }
    }

    private final void U() {
        if (tf.q.f39874p0.c().m0()) {
            l.f38944o.a().E();
        }
    }

    private final void V() {
        f0.M.postDelayed(new q(), 1200);
    }

    /* access modifiers changed from: private */
    public static final void W() {
        i.j().g((Fragment) null, u0.I("sn.rmf"));
    }

    /* access modifiers changed from: private */
    public static final void X(u uVar, String str) {
        if (S(uVar, false, 1, (Object) null)) {
            l.f38944o.a().z0(new z0(str), true);
        }
    }

    public boolean B(@NotNull String str, @NotNull String str2, VectorLimitInfo vectorLimitInfo) {
        l.f38944o.a().z0(new f0(str, str2, vectorLimitInfo), true);
        return true;
    }

    public boolean G() {
        l.f38944o.a().z0(new u0(l()), true);
        return true;
    }

    public boolean H() {
        l.f38944o.a().z0(new w0(), true);
        return true;
    }

    public boolean J(@NotNull String str) {
        if (!this.f38996d) {
            return true;
        }
        f0.M.postDelayed(new r(this, str), 400);
        return true;
    }

    public boolean a() {
        boolean z10;
        boolean E = tf.q.f39874p0.c().E();
        if (!MfRAMService.R1().R2() || !E) {
            z10 = false;
        } else {
            z10 = true;
        }
        if (z10) {
            V();
        } else {
            l.f38944o.a().z0(new d(l()), true);
        }
        return true;
    }

    public boolean b() {
        l.f38944o.a().z0(new f(), true);
        return true;
    }

    public boolean c() {
        return false;
    }

    public boolean f() {
        if (!this.f38996d) {
            return true;
        }
        f0.M.postDelayed(new t(this), 100);
        return true;
    }

    public void finish() {
    }

    public boolean h() {
        l.f38944o.a().z0(new p(), true);
        return true;
    }

    public boolean i(@NotNull String str) {
        l.f38944o.a().z0(new j(str), true);
        return true;
    }

    public void m() {
        f4 a10 = f4.f31157e.a();
        if (!this.f38995c) {
            U();
            if (this.f38996d && a10.n("mfprefs_app_login_counter") > 1) {
                if (f4.k(a10, "mfprefs_show_new_featured_games", false, 2, (Object) null) && x0.a() >= PlaybackStateCompat.ACTION_PLAY_FROM_SEARCH) {
                    a10.z("mfprefs_show_new_featured_games", false);
                    l.f38944o.a().e0("sn.newgames");
                } else if (k1.PLP.on()) {
                    this.f38997e = new a(this);
                }
            }
        } else if (!k1.ACCOUNT_CREATED_POP_UP.on()) {
            U();
        } else if (!tf.q.f39874p0.c().n0()) {
            l.f38944o.a().x();
        }
        ee.b.S.e();
    }

    public boolean q() {
        l.f38944o.a().z0(new w(true), false);
        return true;
    }

    public boolean t() {
        if (!this.f38996d) {
            return true;
        }
        f0.M.postDelayed(new s(this), 1200);
        return true;
    }

    public boolean x(@NotNull JsonObject jsonObject) {
        if (!MfRAMService.R1().B3()) {
            String z10 = w1.z(jsonObject, "d");
            if (z10 == null) {
                z10 = "No direction";
            }
            String str = "ramPopup skipped -> " + z10;
            a3.J(a3.f30956a, this, (f) null, (e) null, (f[]) null, new b(str), 7, (Object) null);
            d1.f(new Throwable(str));
            return true;
        } else if (!S(this, false, 1, (Object) null)) {
            return false;
        } else {
            l.f38944o.a().z0(new o0(jsonObject), true);
            return true;
        }
    }
}
