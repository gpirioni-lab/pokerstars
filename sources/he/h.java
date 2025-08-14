package he;

import android.graphics.Point;
import android.net.Uri;
import com.google.gson.JsonObject;
import com.pokerstars.mf.MfRAMService;
import com.pokerstars.mf.MfStarsCRM;
import com.pokerstars.mf.a1;
import com.pokerstars.mf.a3;
import com.pokerstars.mf.e;
import com.pokerstars.mf.f;
import com.pokerstars.mf.i4;
import com.pokerstars.mf.w1;
import com.pokerstars.mf.z7;
import com.pokerstars.mpbba.api.FragmentTagDelegate;
import com.pokerstars.mpbba.api.components.StarsWebFragment;
import com.pokerstars.mpbba.api.utils.UrlUtils;
import com.pokerstars.mpbba.impl.components.BaseWebViewContainer;
import com.pokerstars.mpbba.impl.styler.StyleConstants;
import com.pokerstars.mpsrv.Error;
import com.pokerstars.mpsrv.PYRWebTokenType;
import java.util.Map;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.t;
import org.jetbrains.annotations.NotNull;
import we.d2;
import we.p1;
import zd.i;

public final class h extends StarsWebFragment implements i4, z7, FragmentTagDelegate {
    @NotNull
    public static final a I = new a((DefaultConstructorMarker) null);
    /* access modifiers changed from: private */
    public static boolean K;

    public static final class a {

        /* renamed from: he.h$a$a  reason: collision with other inner class name */
        public static final class C0374a implements a1 {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ MfStarsCRM f26074a;

            /* renamed from: b  reason: collision with root package name */
            final /* synthetic */ Function1<h, Unit> f26075b;

            /* renamed from: he.h$a$a$a  reason: collision with other inner class name */
            static final class C0375a extends t implements Function0<String> {

                /* renamed from: l  reason: collision with root package name */
                final /* synthetic */ Error f26076l;

                /* renamed from: m  reason: collision with root package name */
                final /* synthetic */ Object f26077m;

                /* JADX INFO: super call moved to the top of the method (can break code semantics) */
                C0375a(Error error, Object obj) {
                    super(0);
                    this.f26076l = error;
                    this.f26077m = obj;
                }

                @NotNull
                public final String invoke() {
                    Error error = this.f26076l;
                    Object obj = this.f26077m;
                    return "PPKR - kMfScreenId_PokerPowerPath resolveZone | error: " + error + ", responseObject: " + obj;
                }
            }

            /* renamed from: he.h$a$a$b */
            public static final class b implements a1 {

                /* renamed from: a  reason: collision with root package name */
                final /* synthetic */ MfStarsCRM f26078a;

                /* renamed from: b  reason: collision with root package name */
                final /* synthetic */ String f26079b;

                /* renamed from: c  reason: collision with root package name */
                final /* synthetic */ h f26080c;

                /* renamed from: d  reason: collision with root package name */
                final /* synthetic */ Function1<h, Unit> f26081d;

                /* renamed from: he.h$a$a$b$a  reason: collision with other inner class name */
                static final class C0376a extends t implements Function0<String> {

                    /* renamed from: l  reason: collision with root package name */
                    final /* synthetic */ Error f26082l;

                    /* renamed from: m  reason: collision with root package name */
                    final /* synthetic */ String f26083m;

                    /* renamed from: n  reason: collision with root package name */
                    final /* synthetic */ boolean f26084n;

                    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
                    C0376a(Error error, String str, boolean z10) {
                        super(0);
                        this.f26082l = error;
                        this.f26083m = str;
                        this.f26084n = z10;
                    }

                    @NotNull
                    public final String invoke() {
                        Error error = this.f26082l;
                        String str = this.f26083m;
                        boolean z10 = this.f26084n;
                        return "PPKR - kMfScreenId_PokerPowerPath | error: " + error + ", URL: " + str + ", perform: " + z10;
                    }
                }

                /* renamed from: he.h$a$a$b$b  reason: collision with other inner class name */
                public static final class C0377b implements a1 {

                    /* renamed from: a  reason: collision with root package name */
                    final /* synthetic */ String f26085a;

                    /* renamed from: b  reason: collision with root package name */
                    final /* synthetic */ JsonObject f26086b;

                    /* renamed from: c  reason: collision with root package name */
                    final /* synthetic */ h f26087c;

                    /* renamed from: d  reason: collision with root package name */
                    final /* synthetic */ Function1<h, Unit> f26088d;

                    C0377b(String str, JsonObject jsonObject, h hVar, Function1<? super h, Unit> function1) {
                        this.f26085a = str;
                        this.f26086b = jsonObject;
                        this.f26087c = hVar;
                        this.f26088d = function1;
                    }

                    public void a(Object obj, Object obj2, Error error) {
                        Set<Map.Entry> entrySet;
                        Uri.Builder buildUpon = UrlUtils.safeParseUri("PowerPathWebFragment", this.f26085a).buildUpon();
                        Map map = (Map) d2.b(obj2);
                        if (!(map == null || (entrySet = map.entrySet()) == null)) {
                            for (Map.Entry entry : entrySet) {
                                buildUpon.appendQueryParameter((String) entry.getKey(), (String) entry.getValue());
                            }
                        }
                        String z10 = w1.z(this.f26086b, "u");
                        String z11 = w1.z(this.f26086b, "token");
                        String z12 = w1.z(this.f26086b, "signature");
                        if (z10 == null) {
                            z10 = "";
                        }
                        buildUpon.appendQueryParameter("WBID", z10);
                        if (z11 == null) {
                            z11 = "";
                        }
                        buildUpon.appendQueryParameter("SBTK", z11);
                        if (z12 == null) {
                            z12 = "";
                        }
                        buildUpon.appendQueryParameter("SBSG", z12);
                        h unused = this.f26087c.B0(buildUpon.build().toString());
                        this.f26088d.invoke(this.f26087c);
                    }
                }

                b(MfStarsCRM mfStarsCRM, String str, h hVar, Function1<? super h, Unit> function1) {
                    this.f26078a = mfStarsCRM;
                    this.f26079b = str;
                    this.f26080c = hVar;
                    this.f26081d = function1;
                }

                public void a(Object obj, Object obj2, Error error) {
                    boolean z10;
                    if (error != null || obj2 == null) {
                        z10 = false;
                    } else {
                        z10 = true;
                    }
                    a3 a3Var = a3.f30956a;
                    a3.v(a3Var, a3Var, f.POWER_PATH, (e) null, (f[]) null, new C0376a(error, this.f26079b, z10), 6, (Object) null);
                    if (z10) {
                        this.f26078a.l("POWERPATH", false, new C0377b(this.f26079b, w1.G(String.valueOf(obj2)), this.f26080c, this.f26081d));
                    }
                }
            }

            C0374a(MfStarsCRM mfStarsCRM, Function1<? super h, Unit> function1) {
                this.f26074a = mfStarsCRM;
                this.f26075b = function1;
            }

            public void a(Object obj, Object obj2, Error error) {
                a3 a3Var = a3.f30956a;
                a3.v(a3Var, a3Var, f.POWER_PATH, (e) null, (f[]) null, new C0375a(error, obj2), 6, (Object) null);
                if (error == null && MfRAMService.R1().B3()) {
                    h hVar = new h((DefaultConstructorMarker) null);
                    MfRAMService.R1().v1(PYRWebTokenType.PYRT_RationalWebServices, true, new b(this.f26074a, p1.B(obj2), hVar, this.f26075b));
                }
            }
        }

        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final boolean a() {
            return h.K;
        }

        public final void b(boolean z10) {
            h.K = z10;
        }

        public final void c(@NotNull Function1<? super h, Unit> function1) {
            MfStarsCRM o10 = MfStarsCRM.o();
            o10.G("POWERPATH", false, (Point) null, true, new C0374a(o10, function1));
        }
    }

    private h() {
    }

    public /* synthetic */ h(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    /* access modifiers changed from: private */
    public final h B0(String str) {
        initUrl(str, "sn.poker-powerpath");
        return this;
    }

    public static final void C0(boolean z10) {
        I.b(z10);
    }

    public static final void D0(@NotNull Function1<? super h, Unit> function1) {
        I.c(function1);
    }

    @NotNull
    public String getStyleName() {
        return StyleConstants.StyleNames.PLATFORM_SCREEN_BIG_DIALOG_STYLE;
    }

    @NotNull
    public String getUniqueCustomFragmentTag() {
        return "PowerPathFragment";
    }

    @NotNull
    public BaseWebViewContainer getWebViewContainer() {
        return initStarsWebContainer(new i());
    }

    @NotNull
    public String i0() {
        return "sn.poker-powerpath";
    }

    public boolean showLeftBackButton() {
        return true;
    }
}
