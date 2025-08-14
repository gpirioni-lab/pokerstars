package yf;

import android.view.View;
import androidx.fragment.app.Fragment;
import com.pokerstars.casinog.fragments.be;
import com.pokerstars.mf.MfRAMService;
import com.pokerstars.mf.y6;
import com.pokerstars.mpbba.api.components.starsweb.BaseStarsWebModule;
import hf.i;
import hf.u0;
import java.util.Map;
import jf.a;
import jf.l;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.p;
import org.jetbrains.annotations.NotNull;
import sk.y;

public final class g extends BaseStarsWebModule {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final a f40814a = new a((DefaultConstructorMarker) null);
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public static boolean f40815b = true;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final boolean a() {
            return g.f40815b;
        }
    }

    /* synthetic */ class b extends p implements Function2<String, String[], Boolean> {
        b(Object obj) {
            super(2, obj, g.class, "homeButtonTapped", "homeButtonTapped(Ljava/lang/String;[Ljava/lang/String;)Z", 0);
        }

        @NotNull
        public final Boolean invoke(@NotNull String str, @NotNull String[] strArr) {
            return Boolean.valueOf(((g) this.receiver).h(str, strArr));
        }
    }

    /* synthetic */ class c extends p implements Function2<String, String[], Boolean> {
        c(Object obj) {
            super(2, obj, g.class, "cashierTapped", "cashierTapped(Ljava/lang/String;[Ljava/lang/String;)Z", 0);
        }

        @NotNull
        public final Boolean invoke(@NotNull String str, @NotNull String[] strArr) {
            return Boolean.valueOf(((g) this.receiver).g(str, strArr));
        }
    }

    /* synthetic */ class d extends p implements Function2<String, String[], Boolean> {
        d(Object obj) {
            super(2, obj, g.class, "autoSpin", "autoSpin(Ljava/lang/String;[Ljava/lang/String;)Z", 0);
        }

        @NotNull
        public final Boolean invoke(@NotNull String str, @NotNull String[] strArr) {
            return Boolean.valueOf(((g) this.receiver).f(str, strArr));
        }
    }

    /* synthetic */ class e extends p implements Function2<String, String[], Boolean> {
        e(Object obj) {
            super(2, obj, g.class, "inLobby", "inLobby(Ljava/lang/String;[Ljava/lang/String;)Z", 0);
        }

        @NotNull
        public final Boolean invoke(@NotNull String str, @NotNull String[] strArr) {
            return Boolean.valueOf(((g) this.receiver).i(str, strArr));
        }
    }

    public static final class f implements a.C0674a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ g f40816a;

        f(g gVar) {
            this.f40816a = gVar;
        }

        public void a() {
            a.C0674a.C0675a.a(this);
        }

        public void onCompleted() {
            i.j().g(this.f40816a.getFragment(), u0.J("sn.freemium", y6.b.OVERLAY));
        }
    }

    /* access modifiers changed from: private */
    public final boolean f(String str, String[] strArr) {
        be beVar;
        if (strArr.length > 1) {
            boolean parseBoolean = Boolean.parseBoolean(strArr[1]);
            Fragment fragment = getFragment();
            View view = null;
            if (fragment instanceof be) {
                beVar = (be) fragment;
            } else {
                beVar = null;
            }
            if (beVar != null) {
                view = beVar.getView();
            }
            if (view != null) {
                view.setKeepScreenOn(parseBoolean);
            }
        }
        return true;
    }

    /* access modifiers changed from: private */
    public final boolean g(String str, String[] strArr) {
        if (MfRAMService.R1().B3()) {
            i.j().g(getFragment(), u0.J("sn.freemium", y6.b.PUSHED));
            return true;
        }
        l.f38944o.a().Q(false, new f(this));
        return true;
    }

    /* access modifiers changed from: private */
    public final boolean h(String str, String[] strArr) {
        Fragment fragment = getFragment();
        be beVar = fragment instanceof be ? (be) fragment : null;
        if (beVar == null) {
            return true;
        }
        beVar.close();
        return true;
    }

    /* access modifiers changed from: private */
    public final boolean i(String str, String[] strArr) {
        if (strArr.length > 1) {
            f40815b = Boolean.parseBoolean(strArr[1]);
        }
        return true;
    }

    public void buildFunctions(@NotNull Map<String, Function2<String, String[], Boolean>> map) {
        map.putAll(n0.k(y.a("homeButtonTapped", new b(this))));
        map.putAll(n0.k(y.a("cashierTapped", new c(this))));
        map.putAll(n0.k(y.a("autoSpin", new d(this))));
        map.putAll(n0.k(y.a("inLobby", new e(this))));
        super.buildFunctions(map);
    }

    @NotNull
    public String objectName() {
        return "starsweb.socialcasino";
    }
}
