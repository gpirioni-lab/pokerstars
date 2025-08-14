package uf;

import androidx.fragment.app.Fragment;
import com.google.gson.Gson;
import com.google.gson.JsonObject;
import com.pokerstars.casinog.analytics.reporting.MfAppHealthClient;
import com.pokerstars.casinog.analytics.reporting.b;
import com.pokerstars.casinog.fragments.b8;
import com.pokerstars.mf.MfLobbyService;
import com.pokerstars.mf.MfRAMService;
import com.pokerstars.mf.g3;
import com.pokerstars.mf.j1;
import com.pokerstars.mf.w1;
import com.pokerstars.mf.y6;
import com.pokerstars.mf.z2;
import com.pokerstars.mpbba.api.Navigator;
import com.pokerstars.mpbba.api.PlatformApplication;
import com.pokerstars.mpbba.api.components.MessageBoxFragment;
import com.pokerstars.mpsrv.PYRPanicSelfExcludeStatus;
import com.pokerstars.mpsrv.Regulator;
import com.pokerstars.mpsrv.UserInfo;
import com.pokerstars.mpsrv.mpsrvConstants;
import hf.i;
import hf.u0;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.t;
import ld.f0;
import org.jetbrains.annotations.NotNull;
import we.p1;

public final class e {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final e f40058a = new e();

    static final class a extends t implements Function1<MfAppHealthClient, Unit> {

        /* renamed from: l  reason: collision with root package name */
        public static final a f40059l = new a();

        a() {
            super(1);
        }

        public final void a(@NotNull MfAppHealthClient mfAppHealthClient) {
            mfAppHealthClient.A(b.PanicButton, true);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((MfAppHealthClient) obj);
            return Unit.f39065a;
        }
    }

    private e() {
    }

    private final a e() {
        a aVar = (a) w1.j(w1.u(MfLobbyService.n1().t0(), "panic"), a.class);
        if (aVar != null) {
            return aVar;
        }
        return new a(false, false, false, false, 15, (DefaultConstructorMarker) null);
    }

    /* access modifiers changed from: private */
    public static final void j() {
        f0.M.post(new d());
    }

    /* access modifiers changed from: private */
    public static final void k() {
        f40058a.l();
    }

    private final void l() {
        if (g() || f()) {
            i.j().g((Fragment) null, u0.J("sn.prompt-panic-info", y6.b.OVERLAY));
            return;
        }
        Regulator.requestPanicSelfExclusion();
        MfAppHealthClient.f23736g.g(a.f40059l);
    }

    /* access modifiers changed from: private */
    public static final void o() {
        i.j().g(g3.m(), u0.J("sn.prompt-panic-info", y6.b.OVERLAY));
    }

    @NotNull
    public final a d() {
        return e();
    }

    public final boolean f() {
        UserInfo F2 = MfRAMService.R1().F2();
        boolean B3 = MfRAMService.R1().B3();
        if (F2 == null || !PlatformApplication.getInstance().isStarted() || !B3 || !F2.getIsBannedByRegulator()) {
            return false;
        }
        return true;
    }

    public final boolean g() {
        UserInfo F2 = MfRAMService.R1().F2();
        boolean B3 = MfRAMService.R1().B3();
        if (F2 == null || !PlatformApplication.getInstance().isStarted() || !B3 || !F2.getIsSelfExcluded()) {
            return false;
        }
        return true;
    }

    public final boolean h() {
        boolean z10;
        boolean B3 = MfRAMService.R1().B3();
        boolean Z6 = MfRAMService.R1().Z6();
        if (!PlatformApplication.getInstance().isStarted() || !Z6 || !B3 || !Regulator.isPanicButtonVisible()) {
            z10 = false;
        } else {
            z10 = true;
        }
        j1.d(z10, "isPanicButtonVisible");
        return z10;
    }

    public final void i() {
        if (e().b()) {
            String r10 = z2.r("TXTCLI_24h_Self_exclude", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null);
            String r11 = z2.r("TXTCLI_Cancel", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null);
            String r12 = z2.r("TXTMOB_Self_exclude_for_XiX24_hoursX__ELL", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null);
            String r13 = z2.r("TXTMOB_You_will_not_be_able_to_log_ba_ELL", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null);
            ArrayList arrayList = new ArrayList();
            arrayList.add(new MessageBoxFragment.AlertScreenButton(r10, "24h Self-exclude", new c()));
            arrayList.add(new MessageBoxFragment.AlertScreenButton(r11, mpsrvConstants.PYRBEButtonNameCancel, (Runnable) null));
            g3.F(new b8().init(p1.n(r12).toString(), r13, (List<MessageBoxFragment.AlertScreenButton>) arrayList, ""), Navigator.AnimationType.FADE_IN_OUT, (Navigator.OnCompletedListener) null);
            return;
        }
        l();
    }

    public final void m(@NotNull PYRPanicSelfExcludeStatus pYRPanicSelfExcludeStatus) {
        JsonObject J = u0.J("sn.prompt-panic-acknowledgement", y6.b.OVERLAY);
        J.addProperty("panicStatus", new Gson().toJson((Object) pYRPanicSelfExcludeStatus, (Type) PYRPanicSelfExcludeStatus.class));
        i.j().g((Fragment) null, J);
    }

    public final void n() {
        f0.M.postDelayed(new b(), 500);
    }
}
