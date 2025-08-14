package cf;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.google.gson.JsonObject;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import com.pokerstars.casinog.fragments.a0;
import com.pokerstars.casinog.fragments.m0;
import com.pokerstars.mf.MfLobbyService;
import com.pokerstars.mf.MfRAMService;
import com.pokerstars.mf.e1;
import com.pokerstars.mf.f1;
import com.pokerstars.mf.g3;
import com.pokerstars.mf.k1;
import com.pokerstars.mf.m3;
import com.pokerstars.mf.n1;
import com.pokerstars.mf.o3;
import com.pokerstars.mf.w1;
import com.pokerstars.mpbba.api.Navigator;
import com.pokerstars.mpbba.impl.styler.StyleConstants;
import hf.i;
import hf.u0;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.t;
import ld.m1;
import le.e;
import org.jetbrains.annotations.NotNull;
import se.r0;
import tf.q;
import vf.k0;
import we.o;
import we.p1;
import we.z;

public abstract class d extends f {
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private final JsonObject f29524e;

    /* renamed from: f  reason: collision with root package name */
    public final TextView f29525f;

    /* renamed from: g  reason: collision with root package name */
    public TextView[] f29526g;

    /* renamed from: h  reason: collision with root package name */
    private final ImageView f29527h;

    /* renamed from: i  reason: collision with root package name */
    private final ImageView f29528i;

    /* renamed from: j  reason: collision with root package name */
    private final ImageView f29529j;

    /* renamed from: k  reason: collision with root package name */
    private final TextView f29530k;

    /* renamed from: l  reason: collision with root package name */
    private String f29531l;

    static final class a extends t implements Function0<Unit> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ d f29532l;

        /* renamed from: m  reason: collision with root package name */
        final /* synthetic */ String f29533m;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        a(d dVar, String str) {
            super(0);
            this.f29532l = dVar;
            this.f29533m = str;
        }

        public final void invoke() {
            this.f29532l.itemView.setTag(m1.tag_key_uuid, this.f29533m);
        }
    }

    public d(@NotNull View view, @NotNull JsonObject jsonObject, @NotNull e eVar) {
        super(view);
        this.f29524e = jsonObject;
        com.pokerstars.casinog.views.d.K(view, jsonObject);
        this.f29525f = (TextView) view.findViewById(m1.jackpot);
        this.f29527h = (ImageView) view.findViewById(m1.multiplayerIcon);
        this.f29528i = (ImageView) view.findViewById(m1.freeSpinsIcon);
        this.f29530k = (TextView) view.findViewById(m1.betLimits);
        this.f29529j = (ImageView) view.findViewById(m1.marketingIcon);
    }

    private final void B(o3 o3Var) {
        this.itemView.setOnLongClickListener(new a(o3Var, this));
    }

    /* access modifiers changed from: private */
    public static final boolean C(o3 o3Var, d dVar, View view) {
        boolean z10;
        JsonObject I = u0.I("sn.casino.game.card");
        long x10 = o3Var.x();
        long v10 = o3Var.v();
        e1 f10 = o3Var.f();
        if (f10 != null) {
            String l10 = f1.l(x10, f10, 2, 1, (q) null, false, 48, (Object) null);
            String l11 = f1.l(v10, f10, 2, 1, (q) null, false, 48, (Object) null);
            I.addProperty("minBet", l10);
            I.addProperty("maxBet", l11);
        }
        I.addProperty(AppMeasurementSdk.ConditionalUserProperty.NAME, o3Var.o().k());
        I.addProperty("imageUrl", dVar.x(o3Var.o(), 2));
        I.addProperty(OTUXParamsKeys.OT_UX_DESCRIPTION, o3Var.g());
        I.addProperty("gameUUID", o3Var.E());
        I.addProperty("catId", o3Var.l());
        I.addProperty("isNew", Boolean.valueOf(o3Var.o().p("New")));
        I.addProperty("isHot", Boolean.valueOf(o3Var.o().p("Hot")));
        I.addProperty("isExclusive", Boolean.valueOf(o3Var.o().p("Exclusive")));
        I.addProperty("multiplier", Boolean.valueOf(o3Var.R()));
        I.addProperty("isHighRoller", Boolean.valueOf(o3Var.o().p("High Roller")));
        I.addProperty("isWithMarketingIcon", Boolean.valueOf(o3Var.o().p("o_Exclusive")));
        I.addProperty("isJackpotGame", Boolean.valueOf(o3Var.P()));
        I.addProperty("vId", (Number) Long.valueOf(o3Var.G()));
        I.addProperty("hasFreeSpins", Boolean.valueOf(o3Var.O()));
        I.addProperty("hasBonusRound", Boolean.valueOf(o3Var.L()));
        I.addProperty("lines", o3Var.u());
        I.addProperty("gameId", (Number) Long.valueOf(o3Var.G()));
        I.addProperty("hasWilds", Boolean.valueOf(o3Var.q()));
        I.addProperty("hasMultiplier", Boolean.valueOf(o3Var.p()));
        I.addProperty("hasBonusRound", Boolean.valueOf(o3Var.L()));
        if (o3Var.r() != null) {
            I.addProperty("jackpotCurrency", String.valueOf(o3Var.r()));
        }
        I.addProperty("jackpotValue", (Number) Long.valueOf(o3Var.t()));
        String str = dVar.f29531l;
        if (str == null || r.E(str)) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (!z10) {
            I.addProperty("raceId", dVar.f29531l);
        }
        i.j().g((Fragment) null, I);
        return false;
    }

    private final void D(String str, long j10) {
        if (k1.DEEP_INFO.on()) {
            this.itemView.setOnLongClickListener(new b(str, j10));
        }
    }

    /* access modifiers changed from: private */
    public static final boolean E(String str, long j10, View view) {
        g3.F(m0.Y1(MfLobbyService.n1().V(), str, j10), Navigator.AnimationType.FADE_IN_OUT, (Navigator.OnCompletedListener) null);
        return false;
    }

    private final void G(o3 o3Var) {
        this.itemView.setOnClickListener(new c(this, o3Var));
    }

    /* access modifiers changed from: private */
    public static final void H(d dVar, o3 o3Var, View view) {
        Fragment m10 = g3.m();
        String w10 = dVar.w();
        if (m10 instanceof a0) {
            w10 = ((a0) m10).b1();
        }
        k0.Z();
        r0.y1(new n1(o3Var, w10));
    }

    public static /* synthetic */ String y(d dVar, m3 m3Var, int i10, int i11, Object obj) {
        if (obj == null) {
            if ((i11 & 2) != 0) {
                i10 = 1;
            }
            return dVar.x(m3Var, i10);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getImageUrl");
    }

    @NotNull
    public final String A(@NotNull m3 m3Var) {
        return p1.C(m3Var.m(w1.K(this.f29524e.get("ar"), 0)));
    }

    public final void I(String str) {
        this.f29531l = str;
    }

    public void v(int i10, o3 o3Var, int i11) {
        int i12;
        int i13;
        if (o3Var != null) {
            String E = o3Var.E();
            boolean p10 = o3Var.o().p("New");
            boolean p11 = o3Var.o().p("Exclusive");
            boolean p12 = o3Var.o().p("Hot");
            boolean p13 = o3Var.o().p("High Roller");
            int r10 = o3Var.o().r();
            boolean R = o3Var.R();
            boolean z10 = o3Var.F;
            long G = o3Var.G();
            boolean p14 = o3Var.o().p("o_Exclusive");
            TextView[] textViewArr = this.f29526g;
            if (textViewArr != null) {
                o.b(textViewArr, p10, p11, p12, p13, r10);
            }
            ImageView imageView = this.f29528i;
            int i14 = 0;
            if (imageView != null) {
                if (z10) {
                    i13 = 0;
                } else {
                    i13 = 8;
                }
                imageView.setVisibility(i13);
            }
            ImageView imageView2 = this.f29529j;
            if (imageView2 != null) {
                if (p14) {
                    i12 = 0;
                } else {
                    i12 = 8;
                }
                imageView2.setVisibility(i12);
            }
            JsonObject L = w1.L(this.f29524e.get("multiplayerIcon"));
            ImageView imageView3 = this.f29527h;
            if (imageView3 != null) {
                if (!R || w1.I(L.get(StyleConstants.PropertyNames.HIDDEN), false)) {
                    i14 = 8;
                }
                imageView3.setVisibility(i14);
            }
            TextView textView = this.f29530k;
            if (textView != null) {
                textView.setVisibility(8);
            }
            z.b(new a(this, E));
            G(o3Var);
            if (MfRAMService.R1().Q6()) {
                B(o3Var);
            } else {
                D(E, G);
            }
        }
    }

    @NotNull
    public String w() {
        return "internal.deep-link";
    }

    @NotNull
    public final String x(@NotNull m3 m3Var, int i10) {
        return p1.C(m3Var.c(w1.K(this.f29524e.get("ar"), i10)));
    }

    @NotNull
    public final JsonObject z() {
        return this.f29524e;
    }
}
