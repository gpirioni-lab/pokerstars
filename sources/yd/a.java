package yd;

import androidx.fragment.app.Fragment;
import com.google.gson.JsonObject;
import com.pokerstars.casinog.fragments.u7;
import com.pokerstars.casinog.fragments.x7;
import com.pokerstars.mf.MfRAMService;
import com.pokerstars.mf.g3;
import com.pokerstars.mf.k1;
import com.pokerstars.mf.w1;
import com.pokerstars.mpbba.api.Navigator;
import com.pokerstars.mpbba.api.utils.UrlUtils;
import com.pokerstars.mpsrv.PYROddsFormat;
import de.h;
import hf.i;
import hf.u0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ld.f0;
import le.a0;
import org.jetbrains.annotations.NotNull;
import we.g0;
import we.p1;

public final class a extends ud.a {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final C0450a f28892a = new C0450a((DefaultConstructorMarker) null);

    /* renamed from: yd.a$a  reason: collision with other inner class name */
    public static final class C0450a {
        private C0450a() {
        }

        public /* synthetic */ C0450a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public static final class b extends hf.b {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ String f28893a;

        /* renamed from: yd.a$b$a  reason: collision with other inner class name */
        public static final class C0451a implements Navigator.OnCompletedListener {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ String f28894a;

            C0451a(String str) {
                this.f28894a = str;
            }

            /* access modifiers changed from: private */
            public static final void b(String str) {
                JsonObject I = u0.I("sn.sports");
                Fragment r10 = g3.r();
                if (r10 instanceof h) {
                    I.addProperty("lobby", ((h) r10).n1());
                }
                if (k1.DYNAMIC_TAB_BAR.on()) {
                    x7 c10 = x7.A0.c();
                    if (c10 instanceof u7) {
                        u7 u7Var = (u7) c10;
                        if (u7.s2(u7Var, 8, (a0) null, false, 6, (Object) null) && Intrinsics.a(str, "FreeBets")) {
                            u7.s2(u7Var, 10, (a0) null, false, 2, (Object) null);
                        }
                        if (!pf.a.f39427d.k(str)) {
                            of.a.n(str, false, 2, (Object) null);
                            return;
                        }
                        return;
                    }
                    return;
                }
                i.j().g(r10, I);
                if (!pf.a.f39427d.k(str)) {
                    of.a.n(str, false, 2, (Object) null);
                }
            }

            public void onCompleted(@NotNull Navigator.ActionResult actionResult) {
                Fragment r10 = g3.r();
                if ((r10 instanceof com.pokerstars.casinog.fragments.g3) && g0.F()) {
                    g3.h(r10, (Navigator.AnimationType) null, (Navigator.OnCompletedListener) null, 6, (Object) null);
                }
                f0.M.postDelayed(new b(this.f28894a), 1000);
            }
        }

        b(String str) {
            this.f28893a = str;
        }

        /* access modifiers changed from: protected */
        public void a(Fragment fragment) {
            f0.A0().r0();
            if (xf.d.n()) {
                return;
            }
            if (fragment != null) {
                g3.k(fragment, Navigator.AnimationType.SYMMETRIC, new C0451a(this.f28893a));
                return;
            }
            nf.d.A("sn.sports", (JsonObject) null, 2, (Object) null);
            if (!pf.a.f39427d.k(this.f28893a)) {
                of.a.m(this.f28893a, false);
            }
        }
    }

    public static final class c extends hf.b {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ String f28895a;

        c(String str) {
            this.f28895a = str;
        }

        /* access modifiers changed from: protected */
        public void a(Fragment fragment) {
            if (k1.DYNAMIC_TAB_BAR.on()) {
                x7 c10 = x7.A0.c();
                if (c10 instanceof u7) {
                    u7.s2((u7) c10, 8, (a0) null, false, 6, (Object) null);
                }
            }
            f0.A0().r0();
            nf.d.A("sn.sports", (JsonObject) null, 2, (Object) null);
            of.a.f39403d.j(this.f28895a, (String) null);
        }
    }

    public static final class d extends hf.b {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ int f28896a;

        d(int i10) {
            this.f28896a = i10;
        }

        /* access modifiers changed from: protected */
        public void a(Fragment fragment) {
            int i10 = this.f28896a;
            boolean z10 = false;
            if (i10 >= 0 && i10 < 4) {
                z10 = true;
            }
            if (z10) {
                MfRAMService.R1().p6(PYROddsFormat.values()[this.f28896a]);
            }
        }
    }

    public static final class e extends hf.b {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ String f28897a;

        e(String str) {
            this.f28897a = str;
        }

        /* access modifiers changed from: protected */
        public void a(Fragment fragment) {
            if (k1.DYNAMIC_TAB_BAR.on()) {
                x7 c10 = x7.A0.c();
                if (c10 instanceof u7) {
                    u7.s2((u7) c10, 8, (a0) null, false, 6, (Object) null);
                }
            }
            f0.A0().r0();
            nf.d.A("sn.sports", (JsonObject) null, 2, (Object) null);
            rf.a.f39663d.i(UrlUtils.safeParseUri("SportsAppComponent", this.f28897a));
        }
    }

    public hf.b a(@NotNull JsonObject jsonObject) {
        String z10;
        hf.b cVar;
        String z11;
        String z12;
        String C = p1.C(w1.z(jsonObject, "uuid"));
        switch (C.hashCode()) {
            case -990613087:
                if (C.equals("sb-action-sports-open-url") && (z10 = w1.z(jsonObject, "d")) != null) {
                    cVar = new c(z10);
                    break;
                } else {
                    return null;
                }
            case -448683173:
                if (!C.equals("action-set-odds-display")) {
                    return null;
                }
                return new d((int) w1.w(jsonObject, "d", -1));
            case 1484107407:
                if (C.equals("exchange-action-bets") && (z11 = w1.z(jsonObject, "d")) != null) {
                    cVar = new e(z11);
                    break;
                } else {
                    return null;
                }
                break;
            case 2009199413:
                if (C.equals("sb-action-bet-slip") && (z12 = w1.z(jsonObject, "d")) != null) {
                    cVar = new b(z12);
                    break;
                } else {
                    return null;
                }
            default:
                return null;
        }
        return cVar;
    }
}
