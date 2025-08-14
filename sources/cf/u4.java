package cf;

import android.view.View;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.gson.JsonObject;
import com.pokerstars.casinog.fragments.x7;
import com.pokerstars.casinog.views.ResponsibleGamingMessageView;
import com.pokerstars.mf.MfRAMService;
import com.pokerstars.mf.g3;
import com.pokerstars.mf.k1;
import com.pokerstars.mf.l1;
import com.pokerstars.mf.o8;
import com.pokerstars.mf.w1;
import com.pokerstars.mf.y6;
import com.pokerstars.mpbba.api.FragmentDelegate;
import com.pokerstars.mpbba.api.Navigator;
import com.pokerstars.mpbba.api.utils.UrlUtils;
import com.pokerstars.mpbba.impl.components.WebComponentsConstants;
import com.pokerstars.mpbba.impl.styler.StyleConstants;
import com.urbanairship.analytics.AccountEventTemplate;
import hf.i;
import hf.u0;
import jf.a;
import jf.l;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.t;
import ld.f0;
import le.a0;
import le.r;
import nf.d;
import org.jetbrains.annotations.NotNull;
import tf.q;
import uf.e;
import we.g0;
import we.o0;
import we.p1;
import we.z;

public class u4 extends n {
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    public static final a f30091e = new a((DefaultConstructorMarker) null);

    /* renamed from: f  reason: collision with root package name */
    private static boolean f30092f;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* access modifiers changed from: private */
        public final void b(String str, y6.b bVar) {
            y6.l(str, bVar, StyleConstants.StyleNames.PLATFORM_SCREEN_BIG_DIALOG_STYLE);
        }

        static /* synthetic */ void c(a aVar, String str, y6.b bVar, int i10, Object obj) {
            if ((i10 & 2) != 0) {
                bVar = y6.b.PUSHED;
            }
            aVar.b(str, bVar);
        }
    }

    static final class b extends t implements Function0<Unit> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ View f30093l;

        /* renamed from: m  reason: collision with root package name */
        final /* synthetic */ String f30094m;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        b(View view, String str) {
            super(0);
            this.f30093l = view;
            this.f30094m = str;
        }

        public final void invoke() {
            this.f30093l.setTag(this.f30094m);
        }
    }

    public static final class c implements a.C0674a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ u4 f30095a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ int f30096b;

        c(u4 u4Var, int i10) {
            this.f30095a = u4Var;
            this.f30096b = i10;
        }

        public void a() {
            a.C0674a.C0675a.a(this);
        }

        public void onCompleted() {
            jf.a i02 = l.f38944o.a().i0();
            if (i02 != null) {
                i02.A((a.C0674a) null);
            }
            this.f30095a.D(this.f30096b);
        }
    }

    public u4(@NotNull View view, String str, @NotNull Fragment fragment, boolean z10) {
        super(view, str, fragment, z10);
    }

    private final void B(a0 a0Var) {
        y6.b bVar;
        y6.b bVar2;
        y6.b bVar3;
        y6.b bVar4;
        sd.c.f28159a.q(a0Var.v());
        String v10 = a0Var.v();
        if (v10 != null) {
            switch (v10.hashCode()) {
                case -1537596000:
                    if (v10.equals(WebComponentsConstants.FREEMIUM)) {
                        i.j().g((Fragment) null, u0.I("sn.freemium"));
                        return;
                    }
                    return;
                case -1367569419:
                    if (!v10.equals("casino") || q.f39874p0.c().C0()) {
                        return;
                    }
                    if (k1.LOBBY_BAR.on()) {
                        a.c(f30091e, "sn.casino.lobbybar", (y6.b) null, 2, (Object) null);
                        return;
                    } else {
                        a.c(f30091e, "sn.casino", (y6.b) null, 2, (Object) null);
                        return;
                    }
                case -1348630378:
                    if (v10.equals("leaderboards")) {
                        if (k1.PROMOTION_AND_REWARDS.on()) {
                            d dVar = d.f39372a;
                            dVar.t(UrlUtils.safeParseUri("WidgetNavbarViewHolder.onActionBarButtonClicked()", dVar.c("prhub/ice/leaderboards")), u());
                            return;
                        }
                        if (g0.F()) {
                            bVar = y6.b.DIALOG;
                        } else {
                            bVar = y6.b.MODAL;
                        }
                        f30091e.b("sn.leaderboards", bVar);
                        return;
                    }
                    return;
                case -1177318867:
                    if (v10.equals(AccountEventTemplate.ACCOUNT_EVENT_TEMPLATE)) {
                        if (!l1.g("poker")) {
                            bVar2 = y6.b.PUSHED;
                        } else if (g0.F()) {
                            bVar2 = y6.b.DIALOG;
                        } else {
                            bVar2 = y6.b.MODAL;
                        }
                        f30091e.b("sn.account", bVar2);
                        return;
                    }
                    return;
                case -906336856:
                    if (v10.equals(FirebaseAnalytics.Event.SEARCH)) {
                        if (!(g3.r() instanceof x7) || !l1.i()) {
                            i.j().g((Fragment) null, u0.I("sn.games.search"));
                            return;
                        }
                        int b10 = x7.A0.b();
                        if (MfRAMService.R1().B3()) {
                            D(b10);
                            return;
                        } else {
                            l.f38944o.a().Q(false, new c(this, b10));
                            return;
                        }
                    } else {
                        return;
                    }
                case -902467304:
                    if (v10.equals("signup")) {
                        if (k1.UNI_CLIENT.on()) {
                            o8.f31506c.G(false);
                        }
                        l.f38944o.a().S();
                        return;
                    }
                    return;
                case -896354895:
                    if (v10.equals("rightBurger") && !f30092f) {
                        f30092f = true;
                        f0.M.postDelayed(new t4(), 125);
                        return;
                    }
                    return;
                case -895760513:
                    if (v10.equals("sports")) {
                        a.c(f30091e, "sn.sports", (y6.b) null, 2, (Object) null);
                        return;
                    }
                    return;
                case -891986231:
                    if (v10.equals("strict")) {
                        e.f40058a.i();
                        return;
                    }
                    return;
                case -651578131:
                    if (v10.equals("casinoraces")) {
                        a.c(f30091e, "sn.casinoraces.lobby", (y6.b) null, 2, (Object) null);
                        return;
                    }
                    return;
                case -406764240:
                    if (v10.equals(WebComponentsConstants.TOURN_TICKETS)) {
                        a.c(f30091e, "sn.tournament.tickets", (y6.b) null, 2, (Object) null);
                        return;
                    }
                    return;
                case 104075:
                    if (v10.equals(WebComponentsConstants.ICE)) {
                        if (k1.PROMOTION_AND_REWARDS.on()) {
                            d dVar2 = d.f39372a;
                            dVar2.t(UrlUtils.safeParseUri("WidgetNavbarViewHolder.onActionBarButtonClicked()", dVar2.c("prhub/ice/challenges")), u());
                            return;
                        }
                        if (g0.F()) {
                            bVar3 = y6.b.DIALOG;
                        } else {
                            bVar3 = y6.b.MODAL;
                        }
                        f30091e.b("sn.ice", bVar3);
                        return;
                    }
                    return;
                case 3492754:
                    if (v10.equals("rail")) {
                        f30091e.b("sn.the-rail", y6.b.MODAL);
                        return;
                    }
                    return;
                case 103149417:
                    if (v10.equals("login")) {
                        l.R(l.f38944o.a(), true, (a.C0674a) null, 2, (Object) null);
                        return;
                    }
                    return;
                case 106433143:
                    if (v10.equals("panic")) {
                        e.f40058a.n();
                        return;
                    }
                    return;
                case 281957045:
                    if (v10.equals("games_control_center")) {
                        i.j().g((Fragment) null, u0.I("sn.games.control.center"));
                        return;
                    }
                    return;
                case 554986179:
                    if (v10.equals(WebComponentsConstants.CASHIER)) {
                        i.j().g(u(), u0.I("sn.cashier"));
                        return;
                    }
                    return;
                case 1445087640:
                    if (v10.equals("responsible_gaming")) {
                        JsonObject n10 = a0Var.n();
                        boolean p10 = w1.p(n10, "login", false);
                        String z10 = w1.z(n10, "d");
                        if (z10 == null) {
                            return;
                        }
                        if (y6.h(z10)) {
                            if (g0.D()) {
                                bVar4 = y6.b.PUSHED;
                            } else {
                                bVar4 = y6.b.DIALOG;
                            }
                            JsonObject J = u0.J(z10, bVar4);
                            String z11 = w1.z(n10, "target");
                            u0.D(J, p10);
                            u0.F(J, z11);
                            i.j().g(u(), J);
                            return;
                        } else if (n10 != null) {
                            i.j().g(u(), hf.q.f38636c.a(n10));
                            return;
                        } else {
                            return;
                        }
                    } else {
                        return;
                    }
                case 1527538229:
                    if (v10.equals("mystars")) {
                        a.c(f30091e, "sn.mystars", (y6.b) null, 2, (Object) null);
                        return;
                    }
                    return;
                case 1730208109:
                    if (v10.equals("legal_18")) {
                        ResponsibleGamingMessageView.b.c(ResponsibleGamingMessageView.b.f30659a, (String) null, 1, (Object) null);
                        return;
                    }
                    return;
                default:
                    return;
            }
        }
    }

    /* access modifiers changed from: private */
    public static final void C() {
        f30092f = false;
        Fragment r10 = g3.r();
        if (r10 != null) {
            g3.b(r10, (Navigator.OnCompletedListener) null);
            g3.v(r10, FragmentDelegate.DrawerType.RIGHT, (Navigator.OnCompletedListener) null);
        }
    }

    /* access modifiers changed from: private */
    public final void D(int i10) {
        if (i10 == 5) {
            i.j().g((Fragment) null, u0.I(x7.A0.c().D1()));
        } else if (i10 == 6 || i10 == 14 || i10 == 15) {
            i.j().g((Fragment) null, u0.I("sn.games.search"));
        }
    }

    /* access modifiers changed from: private */
    public static final void z(u4 u4Var, a0 a0Var, View view) {
        u4Var.B(a0Var);
    }

    /* access modifiers changed from: protected */
    public View A() {
        return this.itemView;
    }

    public void n(@NotNull a0 a0Var) {
        boolean z10;
        String a10;
        TextView textView;
        View view = this.itemView;
        if (view instanceof TextView) {
            if (view instanceof TextView) {
                textView = (TextView) view;
            } else {
                textView = null;
            }
            String d10 = a0Var.d();
            if (p1.u(d10) && textView != null) {
                textView.setText(d10);
            }
        }
        String v10 = a0Var.v();
        int i10 = 0;
        boolean z11 = true;
        if (v10 == null || v10.length() == 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (!z10) {
            View A = A();
            if (A != null) {
                z.b(new b(A, v10));
                A.setOnClickListener(new s4(this, a0Var));
            }
            if (r.B(FirebaseAnalytics.Event.SEARCH, v10, true)) {
                if (!l1.g("casino") && !l1.g("poker") && !(u() instanceof de.a0) && !(u() instanceof com.pokerstars.casinog.fragments.a0)) {
                    z11 = false;
                }
                View view2 = this.itemView;
                if (!z11) {
                    i10 = 8;
                }
                view2.setVisibility(i10);
            }
        }
        r s10 = a0Var.s();
        if (s10 != null && (a10 = s10.a()) != null) {
            this.itemView.setBackground(d0.a.b(this.itemView.getContext(), o0.m(a10)));
        }
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ u4(View view, String str, Fragment fragment, boolean z10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(view, str, fragment, (i10 & 8) != 0 ? false : z10);
    }
}
