package com.pokerstars.casinog.fragments;

import ae.b1;
import ag.e;
import android.graphics.Point;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.fragment.app.Fragment;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.google.gson.JsonObject;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import com.pokerstars.casinog.views.d;
import com.pokerstars.mf.w1;
import com.pokerstars.mf.y7;
import com.pokerstars.mpbba.api.FragmentDelegate;
import com.pokerstars.mpbba.api.NavigationBarDelegate;
import com.pokerstars.mpbba.api.b;
import com.pokerstars.mpbba.api.g;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import we.o;
import we.o0;

public final class f0 extends Fragment implements FragmentDelegate {
    @NotNull

    /* renamed from: s0  reason: collision with root package name */
    public static final a f23997s0 = new a((DefaultConstructorMarker) null);
    private b1 I;
    private String K;
    private Long L;
    private String O;
    private String P;
    private String Q;
    private String R;
    @NotNull
    private String S = "";
    private String T;
    @NotNull
    private String X = "";
    @NotNull
    private String Y = "";
    private TextView[] Z;

    /* renamed from: a0  reason: collision with root package name */
    private boolean f23998a0;

    /* renamed from: f0  reason: collision with root package name */
    private boolean f23999f0;

    /* renamed from: g0  reason: collision with root package name */
    private boolean f24000g0;

    /* renamed from: h0  reason: collision with root package name */
    private boolean f24001h0;

    /* renamed from: i0  reason: collision with root package name */
    private boolean f24002i0;

    /* renamed from: j0  reason: collision with root package name */
    private int f24003j0;

    /* renamed from: k0  reason: collision with root package name */
    private boolean f24004k0;

    /* renamed from: l0  reason: collision with root package name */
    private boolean f24005l0;

    /* renamed from: m0  reason: collision with root package name */
    private boolean f24006m0;

    /* renamed from: n0  reason: collision with root package name */
    private boolean f24007n0;

    /* renamed from: o0  reason: collision with root package name */
    private boolean f24008o0;

    /* renamed from: p0  reason: collision with root package name */
    private long f24009p0;

    /* renamed from: q0  reason: collision with root package name */
    private long f24010q0 = -1;
    @NotNull

    /* renamed from: r0  reason: collision with root package name */
    private String f24011r0 = "";

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final f0 a() {
            return new f0();
        }
    }

    /* access modifiers changed from: private */
    public static final void A0(f0 f0Var, View view) {
        ((d1) f0Var.getParentFragment()).L0();
    }

    private final void z0() {
        int i10;
        int i11;
        int i12;
        int i13;
        b1 b1Var = this.I;
        if (b1Var != null) {
            LinearLayout linearLayout = b1Var.f19267u;
            int i14 = 0;
            if (this.f24005l0) {
                i10 = 0;
            } else {
                i10 = 8;
            }
            linearLayout.setVisibility(i10);
            LinearLayout linearLayout2 = b1Var.f19265s;
            if (this.f24006m0) {
                i11 = 0;
            } else {
                i11 = 8;
            }
            linearLayout2.setVisibility(i11);
            LinearLayout linearLayout3 = b1Var.f19269w;
            if (this.f24007n0) {
                i12 = 0;
            } else {
                i12 = 8;
            }
            linearLayout3.setVisibility(i12);
            LinearLayout linearLayout4 = b1Var.f19270x;
            if (this.f24008o0) {
                i13 = 0;
            } else {
                i13 = 8;
            }
            linearLayout4.setVisibility(i13);
            LinearLayout linearLayout5 = b1Var.f19257k;
            if (!this.f24005l0 && !this.f24006m0 && !this.f24007n0 && !this.f24008o0) {
                i14 = 8;
            }
            linearLayout5.setVisibility(i14);
        }
    }

    public /* synthetic */ void computeMinimumSizes(Point point) {
        b.a(this, point);
    }

    public /* synthetic */ boolean forceDialogPresentationOfChildren() {
        return b.b(this);
    }

    public /* synthetic */ Fragment getDrawerFragment(FragmentDelegate.DrawerType drawerType) {
        return b.c(this, drawerType);
    }

    public /* synthetic */ NavigationBarDelegate getNavigationBarDelegate() {
        return b.d(this);
    }

    public /* synthetic */ float getRequestedMinimumHeightPercent() {
        return b.e(this);
    }

    public /* synthetic */ float getRequestedMinimumWidthPercent() {
        return b.f(this);
    }

    @NotNull
    public String getScreenName() {
        return "sn.casino.game.info";
    }

    public /* synthetic */ FragmentDelegate.ScreenOrientation getScreenOrientation() {
        return b.g(this);
    }

    public /* synthetic */ Class getStateToFinishOnDismiss() {
        return g.a(this);
    }

    public /* synthetic */ String getStyleName() {
        return b.h(this);
    }

    public /* synthetic */ boolean isTabBarVisible() {
        return b.i(this);
    }

    public /* synthetic */ boolean onBackPressed() {
        return b.j(this);
    }

    @NotNull
    public View onCreateView(@NotNull LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        b1 c10 = b1.c(layoutInflater, viewGroup, false);
        this.I = c10;
        return c10.b();
    }

    public void onDestroyView() {
        this.I = null;
        super.onDestroyView();
    }

    public /* synthetic */ void onFragmentFocusChanged(boolean z10) {
        b.k(this, z10);
    }

    public /* synthetic */ void onNavigationElementsUpdated() {
        b.l(this);
    }

    public void onViewCreated(@NotNull View view, Bundle bundle) {
        int i10;
        String string;
        super.onViewCreated(view, bundle);
        d.K(view, w1.L(y7.e().h("@game-detail-info-style")));
        b1 b1Var = this.I;
        if (b1Var != null) {
            int i11 = 0;
            this.Z = new TextView[]{b1Var.f19271y, b1Var.f19272z, b1Var.A};
            Bundle arguments = getArguments();
            if (!(arguments == null || (string = arguments.getString("action-payload")) == null)) {
                JsonObject G = w1.G(string);
                this.O = w1.O(G.get("imageUrl"), "");
                this.K = w1.O(G.get(AppMeasurementSdk.ConditionalUserProperty.NAME), "");
                this.P = w1.O(G.get("minBet"), "");
                this.Q = w1.O(G.get("maxBet"), "");
                this.T = w1.O(G.get("raceId"), "");
                this.R = w1.O(G.get(OTUXParamsKeys.OT_UX_DESCRIPTION), "");
                this.S = w1.O(G.get("gameUUID"), "");
                this.X = w1.O(G.get("catId"), "");
                this.T = w1.O(G.get("raceId"), "");
                this.f23998a0 = w1.I(G.get("isNew"), false);
                this.f23999f0 = w1.I(G.get("isExclusive"), false);
                this.f24000g0 = w1.I(G.get("isHot"), false);
                this.f24001h0 = w1.I(G.get("isHighRoller"), false);
                this.f24003j0 = w1.K(G.get("multiplier"), 0);
                this.f24002i0 = w1.I(G.get("isWithMarketingIcon"), false);
                this.f24004k0 = w1.I(G.get("isJackpotGame"), false);
                this.f24005l0 = w1.I(G.get("hasFreeSpins"), false);
                this.f24006m0 = w1.I(G.get("hasBonusRound"), false);
                this.Y = w1.O(G.get("lines"), "");
                this.f24009p0 = w1.M(G.get("jackpotValue"), 0);
                this.f24011r0 = w1.O(G.get("jackpotCurrency"), "");
                this.f24007n0 = w1.I(G.get("hasMultiplier"), false);
                this.f24008o0 = w1.I(G.get("hasWilds"), false);
                this.f24010q0 = w1.M(G.get("vId"), -1);
                this.L = Long.valueOf(w1.M(G.get("gameId"), -1));
            }
            TextView[] textViewArr = this.Z;
            if (textViewArr != null) {
                o.b(textViewArr, this.f23998a0, this.f23999f0, this.f24000g0, this.f24001h0, this.f24003j0);
            }
            ImageView imageView = b1Var.f19264r;
            if (this.f24002i0) {
                i10 = 0;
            } else {
                i10 = 8;
            }
            imageView.setVisibility(i10);
            b1Var.f19253g.setOnClickListener(new e0(this));
            AppCompatTextView appCompatTextView = b1Var.f19256j;
            if (!this.f24004k0) {
                i11 = 8;
            }
            appCompatTextView.setVisibility(i11);
            if (this.f24004k0) {
                e.b(b1Var.f19256j, this.f24011r0, this.f24009p0, 0, 4, (Object) null);
            }
            z0();
            b1Var.F.setText(this.K);
            b1Var.E.setText(this.R);
            b1Var.H.setText(this.Q);
            b1Var.J.setText(this.P);
            AppCompatTextView appCompatTextView2 = b1Var.M;
            String str = this.Y;
            if (r.E(str)) {
                str = "---";
            }
            appCompatTextView2.setText(str);
            o0.s(o0.f28741a, b1Var.f19249c, this.O, o0.c(this.L), (Function1) null, 17, false, false, 96, (Object) null);
        }
    }

    public /* synthetic */ boolean shouldClose() {
        return b.m(this);
    }

    public /* synthetic */ boolean showBackButtonInsteadOfLeftDrawerIcon() {
        return b.n(this);
    }

    public /* synthetic */ boolean showLeftBackButton() {
        return b.o(this);
    }

    public /* synthetic */ boolean useParentForDeepLink() {
        return b.p(this);
    }
}
