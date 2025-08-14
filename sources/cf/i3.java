package cf;

import ae.d3;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.google.android.exoplayer2.C;
import com.google.gson.JsonObject;
import com.pokerstars.mf.MfLobbyService;
import com.pokerstars.mf.a1;
import com.pokerstars.mf.e1;
import com.pokerstars.mf.o3;
import com.pokerstars.mf.w1;
import com.pokerstars.mpsrv.Error;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import ld.f0;
import le.e0;
import le.s;
import le.t;
import le.u;
import le.v;
import org.jetbrains.annotations.NotNull;
import se.r0;
import tf.q;
import we.h;

public final class i3 extends z2 implements View.OnAttachStateChangeListener {
    @NotNull
    public static final a C = new a((DefaultConstructorMarker) null);
    /* access modifiers changed from: private */
    @NotNull
    public static final List<String> D = r.m("USD", "EUR", "GBP", "SEK");
    /* access modifiers changed from: private */
    @NotNull
    public static String E = q.f39874p0.c().p().name();
    private final boolean A = true;
    @NotNull
    private final b B = new b(this);
    @NotNull

    /* renamed from: w  reason: collision with root package name */
    private final String f29714w;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: x  reason: collision with root package name */
    public final d3 f29715x;
    /* access modifiers changed from: private */

    /* renamed from: y  reason: collision with root package name */
    public boolean f29716y;
    @NotNull

    /* renamed from: z  reason: collision with root package name */
    private final Map<String, String> f29717z = new LinkedHashMap();

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final String a() {
            return i3.E;
        }
    }

    public static final class b implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ i3 f29718a;

        public static final class a implements a1 {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ i3 f29719a;

            a(i3 i3Var) {
                this.f29719a = i3Var;
            }

            public void a(Object obj, Object obj2, Error error) {
                List<e0> list;
                t a10;
                v a11;
                d3 j02 = this.f29719a.f29715x;
                if (error != null || obj2 == null || !(obj2 instanceof JsonObject)) {
                    j02.b().setVisibility(8);
                    return;
                }
                u uVar = (u) w1.l(((JsonObject) obj2).toString(), u.class);
                if (uVar == null || (a10 = uVar.a()) == null || (a11 = a10.a()) == null || (list = a11.a()) == null) {
                    list = r.j();
                }
                if (list.size() > 2 && q.f39874p0.c().v()) {
                    j02.f19373c.o(list.get(s.DAILY.ordinal()));
                    j02.f19379i.o(list.get(s.HOURLY.ordinal()));
                    j02.f19380j.o(list.get(s.SUPER.ordinal()));
                    j02.b().setVisibility(0);
                } else if (list.size() > 1) {
                    j02.f19379i.o(list.get(s.DAILY.ordinal()));
                    j02.f19380j.o(list.get(s.SUPER.ordinal()));
                    j02.b().setVisibility(0);
                } else {
                    j02.b().setVisibility(8);
                    String simpleName = d3.class.getSimpleName();
                    h.x("JackpotMustGo Jackpots response is empty - check what is the reason!", simpleName + " / getJackpotMustGoJackpots() callback", (String) null, 4, (Object) null);
                }
            }
        }

        b(i3 i3Var) {
            this.f29718a = i3Var;
        }

        public void run() {
            String str;
            this.f29718a.f29716y = true;
            List k02 = i3.D;
            a aVar = i3.C;
            if (k02.contains(aVar.a())) {
                str = aVar.a();
            } else {
                str = "USD";
            }
            this.f29718a.n0().put("currency", str);
            r0.o0(MfLobbyService.n1().o1(), this.f29718a.n0(), new a(this.f29718a));
            f0.M.postDelayed(this, C.DEFAULT_SEEK_FORWARD_INCREMENT_MS);
        }
    }

    public i3(@NotNull View view, @NotNull String str, @NotNull Fragment fragment) {
        super(view, str, fragment);
        this.f29714w = str;
        d3 a10 = d3.a(view);
        this.f29715x = a10;
        a10.b().addOnAttachStateChangeListener(this);
        a10.b().setId(View.generateViewId());
        a10.b().setVisibility(8);
        if (q.f39874p0.c().v()) {
            a10.f19373c.m(s.DAILY);
            a10.f19379i.m(s.HOURLY);
            a10.f19380j.m(s.SUPER);
        } else {
            a10.f19373c.setVisibility(8);
            a10.f19379i.m(s.SUPER);
            a10.f19380j.m(s.DAILY);
        }
        a10.f19378h.w();
    }

    /* access modifiers changed from: protected */
    public boolean K() {
        return this.A;
    }

    public void X(@NotNull JsonObject jsonObject, int i10) {
        String str;
        e1 f10;
        super.X(jsonObject, i10);
        List<o3> I = I("must_drop_games");
        o3 o3Var = (o3) z.j0(I);
        if (o3Var == null || (f10 = o3Var.f()) == null || (str = f10.name()) == null) {
            str = "USD";
        }
        E = str;
        if ((!I.isEmpty()) && !this.f29716y) {
            f0.M.post(this.B);
        }
    }

    @NotNull
    public final Map<String, String> n0() {
        return this.f29717z;
    }

    public void onViewAttachedToWindow(@NotNull View view) {
    }

    public void onViewDetachedFromWindow(@NotNull View view) {
        f0.M.removeCallbacks(this.B);
        this.f29716y = false;
    }

    public void s(boolean z10) {
        super.s(z10);
        if (!z10) {
            f0.M.removeCallbacks(this.B);
            this.f29716y = false;
        } else if (!this.f29716y && (!I("must_drop_games").isEmpty())) {
            f0.M.post(this.B);
        }
    }
}
