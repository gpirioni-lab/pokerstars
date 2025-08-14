package cf;

import ae.i;
import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TableLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.android.exoplayer2.metadata.icy.IcyHeaders;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.pokerstars.casinog.views.d;
import com.pokerstars.mf.MfRAMService;
import com.pokerstars.mf.c8;
import com.pokerstars.mf.casinoraces.MfCasinoRacesProvider;
import com.pokerstars.mf.e1;
import com.pokerstars.mf.g3;
import com.pokerstars.mf.m3;
import com.pokerstars.mf.o3;
import com.pokerstars.mf.t9;
import com.pokerstars.mf.w1;
import com.pokerstars.mf.y7;
import com.pokerstars.mf.z2;
import com.pokerstars.mpbba.impl.styler.StyleConstants;
import com.pokerstars.mpsrv.UserInfo;
import com.squareup.picasso.u;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import jf.a;
import jf.l;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.s0;
import kotlin.jvm.internal.t;
import ld.j1;
import ld.k1;
import nd.h;
import org.jetbrains.annotations.NotNull;
import qd.g;
import rk.a;
import sf.e;
import tf.p;
import tf.q;
import we.g0;
import we.n;
import we.o0;

public final class r0 extends t implements t9 {
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private final View f29988e;
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    private final g.a f29989f;
    @NotNull

    /* renamed from: g  reason: collision with root package name */
    private final List<mf.a> f29990g;

    /* renamed from: h  reason: collision with root package name */
    private final boolean f29991h;
    @NotNull

    /* renamed from: i  reason: collision with root package name */
    private final Function0<Unit> f29992i;
    @NotNull

    /* renamed from: j  reason: collision with root package name */
    private final ae.g f29993j;
    @NotNull

    /* renamed from: k  reason: collision with root package name */
    private final JsonObject f29994k = w1.L(y7.e().h("races_active"));

    /* renamed from: l  reason: collision with root package name */
    private final int f29995l = w1.K(y7.e().h("race_active_main_layout_padding"), 4);
    @NotNull

    /* renamed from: m  reason: collision with root package name */
    private final z2 f29996m = z2.f31909a;

    /* renamed from: n  reason: collision with root package name */
    private boolean f29997n;

    /* renamed from: o  reason: collision with root package name */
    private final float f29998o = w1.J(y7.e().h("races_divider_height"), 1.0f);

    /* renamed from: p  reason: collision with root package name */
    private final int f29999p = d.f30691a.c0(y7.e().h("races_divider_color"));

    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f30000a;

        /* JADX WARNING: Can't wrap try/catch for region: R(9:0|1|2|3|4|5|6|7|9) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0010 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x0019 */
        static {
            /*
                mf.e[] r0 = mf.e.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                mf.e r1 = mf.e.CASH     // Catch:{ NoSuchFieldError -> 0x0010 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0010 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0010 }
            L_0x0010:
                mf.e r1 = mf.e.IB     // Catch:{ NoSuchFieldError -> 0x0019 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0019 }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0019 }
            L_0x0019:
                mf.e r1 = mf.e.FSB     // Catch:{ NoSuchFieldError -> 0x0022 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0022 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0022 }
            L_0x0022:
                f30000a = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: cf.r0.a.<clinit>():void");
        }
    }

    public static final class b implements a.C0674a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ r0 f30001a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ mf.a f30002b;

        b(r0 r0Var, mf.a aVar) {
            this.f30001a = r0Var;
            this.f30002b = aVar;
        }

        public void a() {
            a.C0674a.C0675a.a(this);
        }

        public void onCompleted() {
            this.f30001a.J(this.f30002b);
        }
    }

    static final class c extends t implements Function0<Unit> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ ae.g f30003l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        c(ae.g gVar) {
            super(0);
            this.f30003l = gVar;
        }

        public final void invoke() {
            this.f30003l.f19476b.callOnClick();
        }
    }

    public r0(@NotNull View view, @NotNull g.a aVar, @NotNull List<mf.a> list, boolean z10, @NotNull Function0<Unit> function0) {
        super(view);
        this.f29988e = view;
        this.f29989f = aVar;
        this.f29990g = list;
        this.f29991h = z10;
        this.f29992i = function0;
        ae.g a10 = ae.g.a(view);
        this.f29993j = a10;
        a10.f19489h0.setText(z2.r("TXTMOB_Total_Prizes", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null));
        a10.P.setText(z2.r("TXTCLI_Duration", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null));
        a10.f19475a0.setText(z2.r("TXTMOB_Min_Bet", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null));
        a10.f19485f0.setText(z2.r("TXTMOB_Prize_Information", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null));
        a10.f19487g0.setText(z2.r("TXTMOB_Prize_Information", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null));
    }

    /* access modifiers changed from: private */
    public static final void B(mf.a aVar, View view) {
        n.f28733a.b(aVar.l());
    }

    /* access modifiers changed from: private */
    public static final void C(ae.g gVar, mf.a aVar, r0 r0Var, View view) {
        gVar.f19476b.setEnabled(!aVar.x());
        if (!MfRAMService.R1().B3() || xf.d.n()) {
            l.f38944o.a().Q(false, new b(r0Var, aVar));
        } else {
            r0Var.J(aVar);
        }
    }

    /* access modifiers changed from: private */
    public static final void D(mf.a aVar, ae.g gVar, View view) {
        if ((aVar.w() || aVar.q()) && !aVar.s()) {
            e.l(view, new c(gVar)).start();
            Button button = gVar.f19476b;
            button.startAnimation(e.e(button, 0, 1, (Object) null));
        }
    }

    /* access modifiers changed from: private */
    public static final void E(mf.a aVar, View view) {
        h.f27271l.a(aVar);
    }

    private final View G(Context context) {
        View view = new View(context);
        view.setLayoutParams(new ViewGroup.LayoutParams(-2, g0.e(context, this.f29998o)));
        view.setBackgroundColor(this.f29999p);
        return view;
    }

    private final void H(mf.a aVar, TextView textView) {
        String str;
        if (aVar.x()) {
            str = "race_timer_color_running";
        } else {
            str = "race_timer_color_normal";
        }
        textView.setTextColor(d.f30691a.c0(y7.e().h(str)));
        F();
    }

    private final void I(TableLayout tableLayout) {
        int childCount = tableLayout.getChildCount();
        if (childCount > 3) {
            tableLayout.removeViews(3, childCount - 3);
        }
    }

    /* access modifiers changed from: private */
    public final void J(mf.a aVar) {
        boolean z10;
        UserInfo F2 = MfRAMService.R1().F2();
        if (F2 != null) {
            z10 = F2.getIsSelfExcluded();
        } else {
            z10 = false;
        }
        if (z10) {
            MfCasinoRacesProvider.f31049a.C0(false);
            we.h.j(z2.r("TXTCLI_Your_account_is_currently_unde_ELL_1", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null), g3.m(), true, (Runnable) null, (List) null, 0, (String) null, 120, (Object) null);
        } else if (aVar.x() || !aVar.w()) {
            MfCasinoRacesProvider.h0(MfCasinoRacesProvider.f31049a, aVar, (String) null, 2, (Object) null);
        }
        if (!g0.F() || z10) {
        } else {
            this.f29992i.invoke();
        }
    }

    private final void K(mf.a aVar) {
        int i10;
        int i11;
        ae.g gVar = this.f29993j;
        Context context = this.itemView.getContext();
        gVar.N.setBackground((Drawable) null);
        gVar.N.setBackgroundColor(androidx.core.content.a.getColor(context, j1.panel));
        ImageView imageView = gVar.f19503q;
        int i12 = 0;
        if (this.f29991h) {
            i10 = 4;
        } else {
            i10 = 0;
        }
        imageView.setVisibility(i10);
        gVar.f19502p.setVisibility(8);
        N(aVar);
        ConstraintLayout constraintLayout = gVar.f19480d;
        if (this.f29997n) {
            i11 = 8;
        } else {
            i11 = 0;
        }
        constraintLayout.setVisibility(i11);
        ConstraintLayout constraintLayout2 = gVar.f19478c;
        if (!this.f29997n) {
            i12 = 8;
        }
        constraintLayout2.setVisibility(i12);
        gVar.f19500n.setOnClickListener(new p0(gVar, this));
        gVar.f19501o.setOnClickListener(new q0(gVar, this));
    }

    /* access modifiers changed from: private */
    public static final void L(ae.g gVar, r0 r0Var, View view) {
        gVar.f19480d.setVisibility(8);
        gVar.f19478c.setVisibility(0);
        r0Var.f29997n = true;
    }

    /* access modifiers changed from: private */
    public static final void M(ae.g gVar, r0 r0Var, View view) {
        gVar.f19480d.setVisibility(0);
        gVar.f19478c.setVisibility(8);
        r0Var.f29997n = false;
    }

    @SuppressLint({"SetTextI18n"})
    private final void N(mf.a aVar) {
        e1 e1Var;
        String str;
        String str2;
        ae.g gVar = this.f29993j;
        mf.e c10 = aVar.k().c();
        o3 j10 = aVar.j();
        if (j10 == null || (e1Var = j10.f()) == null) {
            e1Var = q.f39874p0.c().p();
        }
        gVar.f19493j0.setText(z2.r("TXTMOB_Valid_for", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null));
        char decimalSeparator = e1Var.getDecimalSeparator();
        q.a aVar2 = q.f39874p0;
        boolean z10 = aVar2.c() instanceof p;
        boolean z11 = aVar2.c() instanceof tf.t;
        int i10 = a.f30000a[c10.ordinal()];
        if (i10 == 1) {
            gVar.f19481d0.setText(z2.r("TXTMOB_What_is_a_cash_bonusX_How_do_I_ELL", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null));
            gVar.f19479c0.setText(z2.r("TXTMOB_Is_credited_to_your_Stars_Acco_ELL", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null));
            gVar.f19507u.setImageResource(k1.races_info_cash_small);
            gVar.f19506t.setImageResource(k1.races_info_cash_big);
            TextView textView = gVar.f19483e0;
            if (z10 || z11) {
                str = "TXTCLI_Bonus";
            } else {
                str = "TXTCLI_Cash";
            }
            textView.setText(z2.r(str, (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null));
            Q(8);
        } else if (i10 == 2) {
            gVar.f19481d0.setText(z2.r("TXTMOB_What_is_an_instant_bonusX_How__ELL", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null));
            gVar.f19479c0.setText(z2.r("TXTWCL_Carry_an_expiry_date_and_must__ELL", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null));
            gVar.f19507u.setImageResource(k1.races_ic_diamond);
            gVar.f19506t.setImageResource(k1.races_info_instantbonus_big);
            gVar.f19483e0.setText(z2.r("TXTCLI_Instant_Bonuses", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null));
            gVar.f19497l0.setText(z2.r("TXTMOB_Wagering_Requirements", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null));
            TextView textView2 = gVar.f19499m0;
            if (z10) {
                str2 = IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE;
            } else {
                str2 = SessionDescription.SUPPORTED_SDP_VERSION + decimalSeparator + IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE;
            }
            textView2.setText(z2.r("TXTMOB_N0_Redemption_Point_per_N1", str2, e1Var.getSymbol() + IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE, (String) null, (String) null, (String) null, 56, (Object) null));
            gVar.f19495k0.setText(z2.r("TXTCLI_7_days", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null));
            Q(0);
        } else if (i10 != 3) {
            gVar.f19480d.setVisibility(8);
            gVar.f19478c.setVisibility(8);
        } else {
            String str3 = e1Var.getSymbol() + SessionDescription.SUPPORTED_SDP_VERSION + decimalSeparator + "10 " + e1Var.name();
            String r10 = z2.r("TXTWCL_Carry_an_expiry_date_and_all_s_ELL", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null);
            String r11 = z2.r("TXTWCL_Credited_Free_Spins_will_carry_ELL", str3, (String) null, (String) null, (String) null, (String) null, 60, (Object) null);
            gVar.f19481d0.setText(z2.r("TXTMOB_What_is_a_freespin_bonusX_How__ELL", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null));
            gVar.f19479c0.setText(r10 + StyleConstants.SpecialSymbols.STRING_ARRAY_DELIM_REGEX + r11);
            gVar.f19507u.setImageResource(k1.races_ic_freespins);
            gVar.f19506t.setImageResource(k1.races_info_freespin_big);
            gVar.f19483e0.setText(z2.r("TXTCLI_Free_Spins", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null));
            gVar.f19497l0.setText(z2.r("TXTMOB_Winning_paid_as", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null));
            gVar.f19499m0.setText(z2.r("TXTCLI_Cash", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null));
            gVar.f19495k0.setText(z2.r("TXTCLI_7_days", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null));
            Q(0);
        }
    }

    private final void O(mf.a aVar) {
        rk.a aVar2;
        m3 o10;
        int d10 = o0.d(aVar.c());
        boolean z10 = false;
        if (this.f29991h) {
            aVar2 = new rk.a(0, 0, a.b.TOP_LEFT);
        } else {
            aVar2 = new rk.a(25, 0, a.b.TOP_LEFT);
        }
        String a10 = n.f28733a.a(aVar);
        if (a10 == null) {
            o3 j10 = aVar.j();
            if (j10 == null || (o10 = j10.o()) == null) {
                a10 = null;
            } else {
                a10 = o10.c(1);
            }
        }
        if (a10 == null || a10.length() == 0) {
            z10 = true;
        }
        if (!z10) {
            o0.h(a10).r(d10).x(aVar2).l(this.f29993j.A, o0.e(a10));
        } else {
            u.i().m(d10).x(aVar2).k(this.f29993j.A);
        }
    }

    private final void P() {
        Context context = this.itemView.getContext();
        int e10 = g0.e(context, (float) w1.K(y7.e().h("race_image_top_left_margin_normal"), 2));
        int e11 = g0.e(context, (float) w1.K(y7.e().h("race_image_top_left_margin_lb_screen"), 0));
        ViewGroup.LayoutParams layoutParams = this.f29993j.A.getLayoutParams();
        if (layoutParams != null && (layoutParams instanceof ConstraintLayout.b)) {
            if (this.f29991h) {
                ((ConstraintLayout.b) layoutParams).setMargins(e11, e11, 0, 0);
            } else {
                ((ConstraintLayout.b) layoutParams).setMargins(e10, e10, 0, 0);
            }
            this.f29993j.A.setLayoutParams(layoutParams);
        }
    }

    private final void Q(int i10) {
        ae.g gVar = this.f29993j;
        gVar.D.setVisibility(i10);
        gVar.C.setVisibility(i10);
        gVar.f19497l0.setVisibility(i10);
        gVar.f19499m0.setVisibility(i10);
        gVar.f19493j0.setVisibility(i10);
        gVar.f19495k0.setVisibility(i10);
    }

    private final void z(View view, mf.a aVar) {
        int i10;
        int i11;
        String str;
        int i12;
        boolean z10;
        boolean z11;
        mf.b bVar;
        boolean z12;
        String str2;
        int i13;
        int i14;
        int i15;
        String str3;
        int i16;
        int i17;
        int i18;
        int i19;
        i iVar;
        int i20;
        int i21;
        String str4;
        Drawable drawable;
        boolean z13;
        int i22;
        mf.a aVar2 = aVar;
        ae.g gVar = this.f29993j;
        Context context = view.getContext();
        TableLayout tableLayout = gVar.O;
        char c10 = 0;
        gVar.f19482e.setVisibility(0);
        View view2 = gVar.f19494k;
        if (this.f29991h) {
            i10 = 0;
        } else {
            i10 = 8;
        }
        view2.setVisibility(i10);
        View view3 = gVar.f19492j;
        if (this.f29991h) {
            i11 = 0;
        } else {
            i11 = 8;
        }
        view3.setVisibility(i11);
        if (this.f29991h) {
            str = "race_leaderboard_padding_lb_screen";
        } else {
            str = "race_leaderboard_padding_normal";
        }
        int i23 = 4;
        int e10 = g0.e(context, (float) w1.K(y7.e().h(str), 4));
        gVar.X.setText(z2.r("TXTCLI_Rank", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null));
        gVar.V.setText(z2.r("TXTCLI_Player", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null));
        char c11 = 1;
        char c12 = 2;
        int i24 = 3;
        ArrayList f10 = r.f(gVar.X, gVar.V, gVar.Y, gVar.W);
        int size = f10.size();
        for (int i25 = 0; i25 < size; i25++) {
            ((TextView) f10.get(i25)).setPadding(0, e10, 0, e10);
        }
        I(gVar.O);
        gVar.Y.setText(z2.r("TXTCLI_Score", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null));
        gVar.W.setText(z2.r("TXTCLI_Prize", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null));
        LayoutInflater from = LayoutInflater.from(context);
        mf.b p10 = p(aVar2);
        int b10 = p10.b();
        int size2 = aVar.e().size();
        if (this.f29991h) {
            if (size2 < b10) {
                i22 = 1;
            } else {
                i22 = 0;
            }
            i12 = size2 + i22;
        } else {
            i12 = m.g(size2, 3);
        }
        int i26 = i12;
        if (i26 <= b10) {
            z10 = true;
        } else {
            z10 = false;
        }
        int i27 = 0;
        while (i27 < i26) {
            i c13 = i.c(from);
            TextView[] textViewArr = new TextView[i23];
            textViewArr[c10] = c13.f19633h;
            textViewArr[c11] = c13.f19631f;
            textViewArr[c12] = c13.f19634i;
            textViewArr[i24] = c13.f19632g;
            if (i27 == i26 - 1) {
                z11 = true;
            } else {
                z11 = false;
            }
            if (!z11 || !z10) {
                bVar = aVar.e().get(i27);
            } else {
                bVar = p10;
            }
            if (b10 == bVar.b()) {
                z12 = true;
            } else {
                z12 = false;
            }
            if (z12 && this.f29991h) {
                c13.b().setBackgroundColor(androidx.core.content.a.getColor(context, j1.lobby_tile_background));
                this.f29989f.r(c13.b());
            }
            JsonObject jsonObject = this.f29994k;
            if (z12) {
                str2 = "userPrize";
            } else if (!this.f29991h || bVar.b() > i24) {
                str2 = "otherPrize";
            } else {
                str2 = "topPrize";
            }
            JsonElement jsonElement = jsonObject.get(str2);
            int i28 = 0;
            for (int i29 = 4; i28 < i29; i29 = 4) {
                d.h(textViewArr[i28], jsonElement);
                i28++;
            }
            ImageView imageView = c13.f19628c;
            if (this.f29991h) {
                i13 = 0;
            } else {
                i13 = 8;
            }
            imageView.setVisibility(i13);
            int b11 = bVar.b();
            if (b11 == 1) {
                i14 = k1.races_trophy_gold;
            } else if (b11 == 2) {
                i14 = k1.races_trophy_silver;
            } else if (b11 != 3) {
                i14 = k1.races_ic_medalplayer;
            } else {
                i14 = k1.races_trophy_bronze;
            }
            c13.f19628c.setImageDrawable(androidx.core.content.a.getDrawable(context, i14));
            if (bVar.b() != 1 || !this.f29991h) {
                i15 = 0;
            } else {
                i15 = 0;
                c13.f19629d.setVisibility(0);
                c13.f19630e.setVisibility(0);
            }
            TextView textView = c13.f19633h;
            textView.setText(String.valueOf(bVar.b()));
            textView.setPadding(i15, e10, i15, e10);
            TextView textView2 = c13.f19631f;
            if (z12) {
                str3 = z2.r("TXTMOB_You", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null);
            } else {
                if (bVar.a().length() > 0) {
                    z13 = true;
                } else {
                    z13 = false;
                }
                if (z13) {
                    str3 = bVar.a();
                } else {
                    str3 = o();
                }
            }
            textView2.setText(str3);
            textView2.setPadding(0, e10, 0, e10);
            int i30 = j1.lobby_tile_background;
            textView2.setBackground(androidx.core.content.a.getDrawable(context, i30));
            mf.d e11 = bVar.e();
            if (e11 != null) {
                iVar = c13;
                i19 = i27;
                i18 = b10;
                i17 = i26;
                i16 = i30;
                i20 = e10;
                t.r(this, mf.e.valueOf(e11.c()), e11.b(), e11.a(), c13.f19632g, (ImageView) null, 16, (Object) null);
            } else {
                iVar = c13;
                i19 = i27;
                i18 = b10;
                i17 = i26;
                i16 = i30;
                i20 = e10;
            }
            TextView textView3 = iVar.f19634i;
            if (bVar.c() != -1) {
                s0 s0Var = s0.f39155a;
                i21 = 0;
                str4 = String.format("%,d", Arrays.copyOf(new Object[]{Long.valueOf(bVar.c())}, 1));
            } else {
                i21 = 0;
                str4 = o();
            }
            textView3.setText(str4);
            textView3.setPadding(i21, i20, i21, i20);
            ConstraintLayout constraintLayout = iVar.f19627b;
            if (z11) {
                drawable = androidx.core.content.a.getDrawable(context, k1.rounded_corner_bottom_right_gray);
            } else {
                drawable = androidx.core.content.a.getDrawable(context, i16);
            }
            constraintLayout.setBackground(drawable);
            gVar.O.addView(iVar.b());
            if (this.f29991h) {
                gVar.O.addView(G(context));
            }
            i27 = i19 + 1;
            e10 = i20;
            b10 = i18;
            i26 = i17;
            i24 = 3;
            c12 = 2;
            c11 = 1;
            c10 = 0;
            i23 = 4;
            mf.a aVar3 = aVar;
        }
        if (this.f29991h) {
            K(aVar);
            return;
        }
        gVar.f19480d.setVisibility(8);
        gVar.f19478c.setVisibility(8);
    }

    /* JADX WARNING: Removed duplicated region for block: B:16:0x0049  */
    /* JADX WARNING: Removed duplicated region for block: B:20:0x0087  */
    /* JADX WARNING: Removed duplicated region for block: B:21:0x0089  */
    /* JADX WARNING: Removed duplicated region for block: B:24:0x0095  */
    /* JADX WARNING: Removed duplicated region for block: B:25:0x0097  */
    /* JADX WARNING: Removed duplicated region for block: B:28:0x00a3  */
    /* JADX WARNING: Removed duplicated region for block: B:29:0x00a6  */
    /* JADX WARNING: Removed duplicated region for block: B:32:0x00e1  */
    /* JADX WARNING: Removed duplicated region for block: B:33:0x010f  */
    /* JADX WARNING: Removed duplicated region for block: B:36:0x0121  */
    /* JADX WARNING: Removed duplicated region for block: B:37:0x0124  */
    /* JADX WARNING: Removed duplicated region for block: B:42:0x015f  */
    /* JADX WARNING: Removed duplicated region for block: B:43:0x0161  */
    /* JADX WARNING: Removed duplicated region for block: B:46:0x016b  */
    /* JADX WARNING: Removed duplicated region for block: B:59:0x01c5  */
    /* JADX WARNING: Removed duplicated region for block: B:87:0x02ea  */
    /* JADX WARNING: Removed duplicated region for block: B:88:0x02ed  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void A(int r25) {
        /*
            r24 = this;
            r7 = r24
            ae.g r8 = r7.f29993j
            android.view.View r0 = r7.itemView
            android.content.Context r9 = r0.getContext()
            androidx.constraintlayout.widget.ConstraintLayout r0 = r8.N
            boolean r1 = r7.f29991h
            r10 = 0
            if (r1 == 0) goto L_0x0015
            r0.setPadding(r10, r10, r10, r10)
            goto L_0x001f
        L_0x0015:
            int r1 = r7.f29995l
            float r1 = (float) r1
            int r1 = we.g0.e(r9, r1)
            r0.setPadding(r1, r1, r1, r1)
        L_0x001f:
            java.util.List<mf.a> r0 = r7.f29990g
            r1 = r25
            java.lang.Object r0 = r0.get(r1)
            r11 = r0
            mf.a r11 = (mf.a) r11
            boolean r0 = r11.s()
            r12 = 0
            r13 = 1
            r14 = 4
            if (r0 != 0) goto L_0x0059
            java.lang.String r0 = r11.l()
            if (r0 == 0) goto L_0x0046
            int r0 = r0.length()
            if (r0 <= 0) goto L_0x0041
            r0 = 1
            goto L_0x0042
        L_0x0041:
            r0 = 0
        L_0x0042:
            if (r0 != r13) goto L_0x0046
            r0 = 1
            goto L_0x0047
        L_0x0046:
            r0 = 0
        L_0x0047:
            if (r0 == 0) goto L_0x0059
            androidx.appcompat.widget.AppCompatImageView r0 = r8.f19512z
            r0.setVisibility(r10)
            androidx.appcompat.widget.AppCompatImageView r0 = r8.f19512z
            cf.l0 r1 = new cf.l0
            r1.<init>(r11)
            r0.setOnClickListener(r1)
            goto L_0x0063
        L_0x0059:
            androidx.appcompat.widget.AppCompatImageView r0 = r8.f19512z
            r0.setOnClickListener(r12)
            androidx.appcompat.widget.AppCompatImageView r0 = r8.f19512z
            r0.setVisibility(r14)
        L_0x0063:
            r7.O(r11)
            mf.c r0 = r11.k()
            mf.e r1 = r0.c()
            java.lang.String r2 = r0.a()
            long r3 = r0.b()
            android.widget.TextView r5 = r8.f19491i0
            android.widget.ImageView r6 = r8.f19505s
            r0 = r24
            r0.q(r1, r2, r3, r5, r6)
            android.widget.TextView r0 = r8.R
            boolean r1 = r11.s()
            if (r1 == 0) goto L_0x0089
            r1 = 4
            goto L_0x008a
        L_0x0089:
            r1 = 0
        L_0x008a:
            r0.setVisibility(r1)
            android.widget.TextView r0 = r8.S
            boolean r1 = r11.s()
            if (r1 == 0) goto L_0x0097
            r1 = 4
            goto L_0x0098
        L_0x0097:
            r1 = 0
        L_0x0098:
            r0.setVisibility(r1)
            android.widget.TextView r0 = r8.R
            boolean r1 = r11.x()
            if (r1 == 0) goto L_0x00a6
            java.lang.String r1 = "TXTMOB_Ends_InX"
            goto L_0x00a8
        L_0x00a6:
            java.lang.String r1 = "TXTCLI_Starts_in"
        L_0x00a8:
            r15 = r1
            r16 = 0
            r17 = 0
            r18 = 0
            r19 = 0
            r20 = 0
            r21 = 62
            r22 = 0
            java.lang.String r1 = com.pokerstars.mf.z2.r(r15, r16, r17, r18, r19, r20, r21, r22)
            r0.setText(r1)
            android.widget.TextView r0 = r8.S
            r7.H(r11, r0)
            android.widget.TextView r0 = r8.Q
            we.w1 r1 = we.w1.f28803a
            long r2 = r11.m()
            long r4 = r11.a()
            r6 = 1
            java.lang.String r1 = r1.U(r2, r4, r6)
            r0.setText(r1)
            long r15 = r11.f()
            r0 = 0
            int r2 = (r0 > r15 ? 1 : (r0 == r15 ? 0 : -1))
            if (r2 >= 0) goto L_0x010f
            android.widget.TextView r2 = r8.f19477b0
            com.pokerstars.mf.e1$a r3 = com.pokerstars.mf.e1.Companion
            mf.c r4 = r11.k()
            java.lang.String r4 = r4.a()
            com.pokerstars.mf.e1 r17 = r3.a(r4)
            r18 = 1
            r19 = 0
            r20 = 0
            r21 = 0
            r22 = 56
            r23 = 0
            java.lang.String r3 = com.pokerstars.mf.f1.l(r15, r17, r18, r19, r20, r21, r22, r23)
            r2.setText(r3)
            android.widget.TextView r2 = r8.f19475a0
            r2.setVisibility(r10)
            android.widget.TextView r2 = r8.f19477b0
            r2.setVisibility(r10)
            goto L_0x0119
        L_0x010f:
            android.widget.TextView r2 = r8.f19475a0
            r2.setVisibility(r14)
            android.widget.TextView r2 = r8.f19477b0
            r2.setVisibility(r14)
        L_0x0119:
            android.widget.TextView r2 = r8.T
            boolean r3 = r11.x()
            if (r3 == 0) goto L_0x0124
            java.lang.String r3 = "TXTMOB_Playing_nowX"
            goto L_0x0126
        L_0x0124:
            java.lang.String r3 = "TXTMOB_PlayersX"
        L_0x0126:
            r15 = r3
            r16 = 0
            r17 = 0
            r18 = 0
            r19 = 0
            r20 = 0
            r21 = 62
            r22 = 0
            java.lang.String r3 = com.pokerstars.mf.z2.r(r15, r16, r17, r18, r19, r20, r21, r22)
            r2.setText(r3)
            android.widget.TextView r2 = r8.U
            int r3 = r11.h()
            java.lang.String r3 = java.lang.String.valueOf(r3)
            r2.setText(r3)
            android.widget.TextView r2 = r8.Z
            r2.setVisibility(r14)
            android.widget.Button r2 = r8.f19476b
            boolean r3 = r11.x()
            if (r3 == 0) goto L_0x0161
            com.pokerstars.mf.casinoraces.MfCasinoRacesProvider r3 = com.pokerstars.mf.casinoraces.MfCasinoRacesProvider.f31049a
            boolean r3 = r3.Y()
            if (r3 != 0) goto L_0x015f
            goto L_0x0161
        L_0x015f:
            r3 = 0
            goto L_0x0162
        L_0x0161:
            r3 = 1
        L_0x0162:
            r2.setEnabled(r3)
            boolean r2 = r11.s()
            if (r2 == 0) goto L_0x01c5
            android.widget.Button r2 = r8.f19476b
            boolean r3 = r11.r()
            if (r3 == 0) goto L_0x0185
            java.lang.Long r3 = r11.o()
            if (r3 != 0) goto L_0x017a
            goto L_0x0185
        L_0x017a:
            long r3 = r3.longValue()
            int r5 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r5 != 0) goto L_0x0185
            java.lang.String r0 = "TXTCLI_Cancelled"
            goto L_0x0187
        L_0x0185:
            java.lang.String r0 = "TXTCLI_Completed"
        L_0x0187:
            r14 = r0
            r15 = 0
            r16 = 0
            r17 = 0
            r18 = 0
            r19 = 0
            r20 = 62
            r21 = 0
            java.lang.String r0 = com.pokerstars.mf.z2.r(r14, r15, r16, r17, r18, r19, r20, r21)
            r2.setText(r0)
            android.widget.Button r0 = r8.f19476b
            boolean r1 = we.g0.d()
            if (r1 == 0) goto L_0x01a7
            int r1 = ld.j1.starsWhite
            goto L_0x01a9
        L_0x01a7:
            int r1 = ld.j1.starsGrey
        L_0x01a9:
            int r1 = androidx.core.content.a.getColor(r9, r1)
            r0.setTextColor(r1)
            android.widget.Button r0 = r8.f19476b
            r0.setBackground(r12)
            android.widget.ImageView r0 = r8.B
            int r1 = ld.k1.orange_circle
            r0.setImageResource(r1)
            android.widget.ImageView r0 = r8.f19503q
            int r1 = ld.k1.rounded_corner_stroke_gray
            r0.setImageResource(r1)
            goto L_0x02b0
        L_0x01c5:
            boolean r0 = r11.x()
            if (r0 == 0) goto L_0x0228
            com.pokerstars.mf.MfLobbyService r0 = com.pokerstars.mf.MfLobbyService.n1()
            com.google.gson.JsonObject r0 = r0.t0()
            java.lang.String r1 = "casino_races"
            java.lang.String r2 = "playLbl"
            java.lang.String[] r1 = new java.lang.String[]{r1, r2}
            java.lang.String r0 = com.pokerstars.mf.w1.A(r0, r1)
            if (r0 != 0) goto L_0x01e3
            java.lang.String r0 = ""
        L_0x01e3:
            boolean r1 = we.p1.u(r0)
            if (r1 == 0) goto L_0x01ea
            goto L_0x01fd
        L_0x01ea:
            r15 = 0
            r16 = 0
            r17 = 0
            r18 = 0
            r19 = 0
            r20 = 62
            r21 = 0
            java.lang.String r14 = "TXTCLI_Play"
            java.lang.String r0 = com.pokerstars.mf.z2.r(r14, r15, r16, r17, r18, r19, r20, r21)
        L_0x01fd:
            android.widget.Button r1 = r8.f19476b
            r1.setText(r0)
            android.widget.Button r0 = r8.f19476b
            int r1 = ld.j1.starsWhite
            int r1 = androidx.core.content.a.getColor(r9, r1)
            r0.setTextColor(r1)
            android.widget.Button r0 = r8.f19476b
            int r1 = ld.k1.btn_menu_green_bgnd_pill
            android.graphics.drawable.Drawable r1 = androidx.core.content.a.getDrawable(r9, r1)
            r0.setBackground(r1)
            android.widget.ImageView r0 = r8.B
            int r1 = ld.k1.green_circle
            r0.setImageResource(r1)
            android.widget.ImageView r0 = r8.f19503q
            int r1 = ld.k1.rounded_corner_stroke_redbull
            r0.setImageResource(r1)
            goto L_0x02b0
        L_0x0228:
            boolean r0 = r11.w()
            if (r0 == 0) goto L_0x026e
            android.widget.Button r0 = r8.f19476b
            r15 = 0
            r16 = 0
            r17 = 0
            r18 = 0
            r19 = 0
            r20 = 62
            r21 = 0
            java.lang.String r14 = "TXTCLI_Registered"
            java.lang.String r1 = com.pokerstars.mf.z2.r(r14, r15, r16, r17, r18, r19, r20, r21)
            r0.setText(r1)
            android.widget.Button r0 = r8.f19476b
            boolean r1 = we.g0.d()
            if (r1 == 0) goto L_0x0251
            int r1 = ld.j1.starsWhite
            goto L_0x0253
        L_0x0251:
            int r1 = ld.j1.starsGrey
        L_0x0253:
            int r1 = androidx.core.content.a.getColor(r9, r1)
            r0.setTextColor(r1)
            android.widget.Button r0 = r8.f19476b
            r0.setBackground(r12)
            android.widget.ImageView r0 = r8.B
            int r1 = ld.k1.orange_circle
            r0.setImageResource(r1)
            android.widget.ImageView r0 = r8.f19503q
            int r1 = ld.k1.rounded_corner_stroke_gray
            r0.setImageResource(r1)
            goto L_0x02b0
        L_0x026e:
            boolean r0 = r11.q()
            if (r0 == 0) goto L_0x02b0
            android.widget.Button r0 = r8.f19476b
            r15 = 0
            r16 = 0
            r17 = 0
            r18 = 0
            r19 = 0
            r20 = 62
            r21 = 0
            java.lang.String r14 = "TXTMOB_Register"
            java.lang.String r1 = com.pokerstars.mf.z2.r(r14, r15, r16, r17, r18, r19, r20, r21)
            r0.setText(r1)
            android.widget.Button r0 = r8.f19476b
            int r1 = ld.j1.starsGreen
            int r1 = androidx.core.content.a.getColor(r9, r1)
            r0.setTextColor(r1)
            android.widget.Button r0 = r8.f19476b
            int r1 = ld.k1.btn_menu_transparent_bgnd_pill
            android.graphics.drawable.Drawable r1 = androidx.core.content.a.getDrawable(r9, r1)
            r0.setBackground(r1)
            android.widget.ImageView r0 = r8.B
            int r1 = ld.k1.orange_circle
            r0.setImageResource(r1)
            android.widget.ImageView r0 = r8.f19503q
            int r1 = ld.k1.rounded_corner_stroke_gray
            r0.setImageResource(r1)
        L_0x02b0:
            android.widget.Button r0 = r8.f19476b
            cf.m0 r1 = new cf.m0
            r1.<init>(r8, r11, r7)
            r0.setOnClickListener(r1)
            com.google.android.material.imageview.ShapeableImageView r0 = r8.A
            cf.n0 r1 = new cf.n0
            r1.<init>(r11, r8)
            r0.setOnClickListener(r1)
            androidx.appcompat.widget.AppCompatImageView r0 = r8.f19502p
            cf.o0 r1 = new cf.o0
            r1.<init>(r11)
            r0.setOnClickListener(r1)
            boolean r0 = r11.x()
            if (r0 != 0) goto L_0x02d8
            boolean r0 = r7.f29991h
            if (r0 == 0) goto L_0x02dd
        L_0x02d8:
            android.view.View r0 = r7.f29988e
            r7.z(r0, r11)
        L_0x02dd:
            android.widget.TableLayout r0 = r8.O
            boolean r1 = r11.x()
            if (r1 != 0) goto L_0x02ed
            boolean r1 = r7.f29991h
            if (r1 == 0) goto L_0x02ea
            goto L_0x02ed
        L_0x02ea:
            r1 = 8
            goto L_0x02ee
        L_0x02ed:
            r1 = 0
        L_0x02ee:
            r0.setVisibility(r1)
            zf.p$a r0 = zf.p.f40970e
            com.google.gson.JsonObject r1 = r7.f29994k
            r0.f(r1, r13, r10)
            android.view.View r0 = r7.f29988e
            com.google.gson.JsonObject r1 = r7.f29994k
            com.pokerstars.casinog.views.d.K(r0, r1)
            r24.P()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: cf.r0.A(int):void");
    }

    public void F() {
        boolean z10;
        long j10;
        int bindingAdapterPosition = getBindingAdapterPosition();
        boolean z11 = true;
        if (bindingAdapterPosition < 0 || bindingAdapterPosition >= this.f29990g.size()) {
            z10 = false;
        } else {
            z10 = true;
        }
        if (z10) {
            mf.a aVar = this.f29990g.get(bindingAdapterPosition);
            if (aVar.x()) {
                j10 = aVar.a();
            } else {
                j10 = aVar.m();
            }
            long j11 = j10;
            TextView textView = this.f29993j.S;
            we.w1 w1Var = we.w1.f28803a;
            textView.setText(w1Var.U(w1Var.s().getTime(), j11, true));
            Button button = this.f29993j.f19476b;
            if (aVar.x() && MfCasinoRacesProvider.f31049a.Y()) {
                z11 = false;
            }
            button.setEnabled(z11);
        }
    }

    public void m() {
        c8.f31045a.b(this);
    }

    public void n() {
        c8.f31045a.d(this);
    }
}
