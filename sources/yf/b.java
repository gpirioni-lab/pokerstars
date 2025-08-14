package yf;

import androidx.fragment.app.Fragment;
import com.google.gson.JsonObject;
import com.pokerstars.mf.y6;
import com.pokerstars.mpbba.api.components.starsweb.BaseStarsWebModule;
import com.pokerstars.mpbba.impl.components.WebComponentsConstants;
import hf.i;
import hf.u0;
import java.util.Map;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.p;
import org.jetbrains.annotations.NotNull;
import sk.y;
import we.g0;

public final class b extends BaseStarsWebModule {

    /* synthetic */ class a extends p implements Function2<String, String[], Boolean> {
        a(Object obj) {
            super(2, obj, b.class, WebComponentsConstants.SHOW_STARS_REWARDS_OPT_IN, "showStarsRewardsOptIn(Ljava/lang/String;[Ljava/lang/String;)Z", 0);
        }

        @NotNull
        public final Boolean invoke(@NotNull String str, @NotNull String[] strArr) {
            return Boolean.valueOf(((b) this.receiver).f(str, strArr));
        }
    }

    /* renamed from: yf.b$b  reason: collision with other inner class name */
    /* synthetic */ class C0722b extends p implements Function2<String, String[], Boolean> {
        C0722b(Object obj) {
            super(2, obj, b.class, WebComponentsConstants.SHOW_STARS_REWARDS_INFO, "showStarsRewardsInfo(Ljava/lang/String;[Ljava/lang/String;)Z", 0);
        }

        @NotNull
        public final Boolean invoke(@NotNull String str, @NotNull String[] strArr) {
            return Boolean.valueOf(((b) this.receiver).e(str, strArr));
        }
    }

    /* synthetic */ class c extends p implements Function2<String, String[], Boolean> {
        c(Object obj) {
            super(2, obj, b.class, "showStarsRewardsDetails", "showStarsRewardsDetails(Ljava/lang/String;[Ljava/lang/String;)Z", 0);
        }

        @NotNull
        public final Boolean invoke(@NotNull String str, @NotNull String[] strArr) {
            return Boolean.valueOf(((b) this.receiver).d(str, strArr));
        }
    }

    /* synthetic */ class d extends p implements Function2<String, String[], Boolean> {
        d(Object obj) {
            super(2, obj, b.class, "showChestOpeningWindow", "showChestOpeningWindow(Ljava/lang/String;[Ljava/lang/String;)Z", 0);
        }

        @NotNull
        public final Boolean invoke(@NotNull String str, @NotNull String[] strArr) {
            return Boolean.valueOf(((b) this.receiver).a(str, strArr));
        }
    }

    private final boolean b(String str, y6.b bVar) {
        Fragment fragment = getFragment();
        if (fragment == null) {
            return false;
        }
        i.j().g(fragment, u0.K(str, (String) null, bVar));
        return true;
    }

    static /* synthetic */ boolean c(b bVar, String str, y6.b bVar2, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            bVar2 = y6.b.DIALOG;
        }
        return bVar.b(str, bVar2);
    }

    public final boolean a(@NotNull String str, @NotNull String[] strArr) {
        String str2;
        String str3;
        Fragment fragment = getFragment();
        if (fragment == null) {
            return false;
        }
        if (strArr.length > 1) {
            str2 = strArr[1];
        } else {
            str2 = null;
        }
        JsonObject K = u0.K("sn.chest.opening.game", str2, y6.b.DIALOG);
        if (g0.F()) {
            str3 = "@wide-screen-dialog";
        } else {
            str3 = "@platform-screen-full-screen";
        }
        u0.E(K, str3);
        i.j().g(fragment, K);
        return true;
    }

    public void buildFunctions(@NotNull Map<String, Function2<String, String[], Boolean>> map) {
        super.buildFunctions(map);
        map.putAll(n0.k(y.a(WebComponentsConstants.SHOW_STARS_REWARDS_OPT_IN, new a(this))));
        map.putAll(n0.k(y.a(WebComponentsConstants.SHOW_STARS_REWARDS_INFO, new C0722b(this))));
        map.putAll(n0.k(y.a("showStarsRewardsDetails", new c(this))));
        map.putAll(n0.k(y.a("showChestOpeningWindow", new d(this))));
    }

    public final boolean d(@NotNull String str, @NotNull String[] strArr) {
        return b("sn.starsrewards.details", y6.b.PUSHED);
    }

    public final boolean e(@NotNull String str, @NotNull String[] strArr) {
        return c(this, "sn.starsrewards.info", (y6.b) null, 2, (Object) null);
    }

    public final boolean f(@NotNull String str, @NotNull String[] strArr) {
        return c(this, "sn.starsrewards.optin", (y6.b) null, 2, (Object) null);
    }

    @NotNull
    public String objectName() {
        return "starsweb.loyalty";
    }
}
