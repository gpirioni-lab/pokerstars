package de;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import com.pokerstars.casinog.fragments.c3;
import com.pokerstars.casinog.fragments.g3;
import com.pokerstars.casinog.fragments.hb;
import com.pokerstars.casinog.fragments.ib;
import com.pokerstars.casinog.fragments.q;
import com.pokerstars.casinog.fragments.yc;
import com.pokerstars.mf.d1;
import com.pokerstars.mf.t6;
import com.pokerstars.mf.v1;
import com.pokerstars.mf.y6;
import com.pokerstars.mf.z2;
import com.urbanairship.analytics.AccountEventTemplate;
import de.a0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

public final class h0 {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final h0 f25008a = new h0();

    public static final class a extends q {
        @NotNull
        public static final a O = new a();

        private a() {
        }

        /* access modifiers changed from: protected */
        public Void E0() {
            return null;
        }

        @NotNull
        public String i0() {
            return "sn.gai.dontsend";
        }

        public /* bridge */ /* synthetic */ t6 z0() {
            return (t6) E0();
        }
    }

    private h0() {
    }

    @NotNull
    public final Fragment a(String str) {
        String str2;
        if (str != null) {
            switch (str.hashCode()) {
                case -2074605704:
                    if (str.equals("sn.livedealer")) {
                        return c3.f23892g0.a();
                    }
                    break;
                case -2074192574:
                    if (str.equals("sn.sports-your.bets")) {
                        return new b("sn.sports-your.bets");
                    }
                    break;
                case -1988521358:
                    if (str.equals("sn.sports")) {
                        return new u0();
                    }
                    break;
                case -1175329114:
                    if (str.equals("sn.poker")) {
                        return m0.f25033u0.a();
                    }
                    break;
                case -1029996315:
                    if (str.equals("sn.casino-launcher")) {
                        return r.f25086r0.a();
                    }
                    break;
                case -1006786558:
                    if (str.equals("sn.social-casino")) {
                        return new b("sn.social-casino");
                    }
                    break;
                case -693166694:
                    if (str.equals("sn.account")) {
                        return g3.p1("TXTCLI_Account", AccountEventTemplate.ACCOUNT_EVENT_TEMPLATE, true, "sn.account", g3.i.NONE);
                    }
                    break;
                case 76990183:
                    if (str.equals("sn.poker-launcher")) {
                        return n0.f25059r0.a();
                    }
                    break;
                case 197672966:
                    if (str.equals("sn.poker-mtt")) {
                        return hb.P.a();
                    }
                    break;
                case 197678533:
                    if (str.equals("sn.poker-sng")) {
                        return p0.f25083r0.a();
                    }
                    break;
                case 356679410:
                    if (str.equals("sn.promo.rewards")) {
                        return ib.a.b(ib.I, (y6.b) null, (String) null, 3, (Object) null);
                    }
                    break;
                case 443279555:
                    if (str.equals("sn.casino.lobbybar")) {
                        return x.f25131z0.a();
                    }
                    break;
                case 772000218:
                    if (str.equals("sn.casinoraces")) {
                        return f0.f24979h0.c(true);
                    }
                    break;
                case 884797522:
                    if (str.equals("sn.sports-a.z")) {
                        return new b("sn.sports-a.z");
                    }
                    break;
                case 1659333330:
                    if (str.equals("sn.sports-mini")) {
                        return yc.M1("", z2.r("TXTCLI_Sports", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null), "sn.sports-mini");
                    }
                    break;
                case 1759718633:
                    if (str.equals("sn.custom-launcher")) {
                        return g0.f24989r0.a();
                    }
                    break;
                case 1832578554:
                    if (str.equals("sn.poker-cash")) {
                        return i0.f25012r0.a();
                    }
                    break;
                case 1833803687:
                    if (str.equals("sn.poker.menu")) {
                        return o0.f25061s0.a();
                    }
                    break;
                case 1834637032:
                    if (str.equals("sn.casino")) {
                        return a0.a.d(a0.f24935z0, (String) null, 1, (Object) null);
                    }
                    break;
                case 1949040251:
                    if (str.equals("sn.one.lobby")) {
                        return n.f25039t0.a();
                    }
                    break;
                case 2011690402:
                    if (str.equals("sn.mystars")) {
                        if (v1.d("Loyalty_Mobile_MyRewards", false, 2, (Object) null)) {
                            str2 = "mystars_categorized";
                        } else {
                            str2 = "mystarsV2";
                        }
                        return g3.p1("TXTCLI_My_Stars", str2, true, "sn.mystars", g3.i.NONE);
                    }
                    break;
            }
        }
        d1.f(new IllegalArgumentException("Unrecognized Lobby Fragment Screen name: " + str));
        return a.O;
    }

    public static final class b extends q {
        @NotNull
        public static final a P = new a((DefaultConstructorMarker) null);
        @NotNull
        private String O;

        public static final class a {
            private a() {
            }

            public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }
        }

        public b() {
            this.O = "sn.gai.dontsend";
        }

        /* access modifiers changed from: protected */
        public Void E0() {
            return null;
        }

        @NotNull
        public String i0() {
            return this.O;
        }

        public void onCreate(Bundle bundle) {
            String string;
            super.onCreate(bundle);
            if (bundle != null && (string = bundle.getString("scrName")) != null) {
                this.O = string;
            }
        }

        public void onSaveInstanceState(@NotNull Bundle bundle) {
            super.onSaveInstanceState(bundle);
            bundle.putString("scrName", this.O);
        }

        public /* bridge */ /* synthetic */ t6 z0() {
            return (t6) E0();
        }

        public b(@NotNull String str) {
            this.O = str;
        }
    }
}
