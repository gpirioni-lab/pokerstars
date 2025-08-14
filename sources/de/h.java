package de;

import ag.g;
import android.animation.ObjectAnimator;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.s0;
import androidx.recyclerview.widget.p;
import cf.o;
import com.google.android.flexbox.FlexboxLayout;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.pokerstars.casinog.fragments.a8;
import com.pokerstars.casinog.fragments.r;
import com.pokerstars.casinog.fragments.ud;
import com.pokerstars.mf.MfLobbyService;
import com.pokerstars.mf.MfPokerDelegate;
import com.pokerstars.mf.MfRAMService;
import com.pokerstars.mf.a3;
import com.pokerstars.mf.casinoraces.MfCasinoRacesProvider;
import com.pokerstars.mf.e;
import com.pokerstars.mf.f;
import com.pokerstars.mf.f4;
import com.pokerstars.mf.g3;
import com.pokerstars.mf.h3;
import com.pokerstars.mf.j3;
import com.pokerstars.mf.k1;
import com.pokerstars.mf.k3;
import com.pokerstars.mf.l1;
import com.pokerstars.mf.t1;
import com.pokerstars.mf.w1;
import com.pokerstars.mf.w2;
import com.pokerstars.mf.x3;
import com.pokerstars.mf.y6;
import com.pokerstars.mf.y7;
import com.pokerstars.mf.z2;
import com.pokerstars.mpbba.api.Navigator;
import com.pokerstars.mpbba.impl.styler.StyleConstants;
import com.pokerstars.mppoker.VectorLobbyListInfo;
import hf.i;
import hf.u0;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import ld.f0;
import ld.m1;
import ld.o1;
import we.g0;
import we.i2;
import we.j;
import we.p1;
import we.r0;

public abstract class h extends r implements t1.a, a8 {
    @NonNull
    protected final JsonObject Z = w1.L(y7.e().h(q1()));
    @NonNull

    /* renamed from: a0  reason: collision with root package name */
    final List<o> f24990a0 = new LinkedList();
    /* access modifiers changed from: private */

    /* renamed from: f0  reason: collision with root package name */
    public View f24991f0;
    @Nullable

    /* renamed from: g0  reason: collision with root package name */
    protected View f24992g0;

    /* renamed from: h0  reason: collision with root package name */
    protected FlexboxLayout f24993h0;

    /* renamed from: i0  reason: collision with root package name */
    protected View f24994i0;
    @Nullable

    /* renamed from: j0  reason: collision with root package name */
    private JsonArray f24995j0;
    @Nullable

    /* renamed from: k0  reason: collision with root package name */
    private w2 f24996k0 = null;
    @Nullable

    /* renamed from: l0  reason: collision with root package name */
    private MfPokerDelegate f24997l0 = null;

    /* renamed from: m0  reason: collision with root package name */
    protected boolean f24998m0 = false;

    /* renamed from: n0  reason: collision with root package name */
    private boolean f24999n0 = false;

    /* renamed from: o0  reason: collision with root package name */
    boolean f25000o0;

    /* renamed from: p0  reason: collision with root package name */
    private ViewTreeObserver.OnGlobalLayoutListener f25001p0;

    /* renamed from: q0  reason: collision with root package name */
    private ViewTreeObserver.OnScrollChangedListener f25002q0;

    class a implements ViewTreeObserver.OnGlobalLayoutListener {
        a() {
        }

        public void onGlobalLayout() {
            i2.p(h.this.f24993h0, this);
            h hVar = h.this;
            View view = hVar.f24992g0;
            if (view != null) {
                hVar.z1(view.getScrollY());
            }
        }
    }

    class b extends MfPokerDelegate {
        b() {
        }

        public void H() {
            h.this.y1(true);
        }

        public void c(long j10, @Nullable VectorLobbyListInfo vectorLobbyListInfo) {
            h.this.y1(true);
        }
    }

    class c extends w2 {
        c() {
        }

        private void k(Fragment fragment, @NonNull JsonObject jsonObject) {
            y6.b bVar;
            String str;
            String z10 = w1.z(jsonObject, "d");
            String z11 = w1.z(jsonObject, "title");
            String z12 = w1.z(jsonObject, "styleId");
            String C = p1.C(w1.z(jsonObject, "mode"));
            if (!TextUtils.isEmpty(C)) {
                bVar = y6.b.from(C);
            } else if (!k3.b(z10)) {
                bVar = y6.b.PUSHED;
            } else if (!g0.F() || !(fragment instanceof ud)) {
                bVar = y6.b.MODAL;
            } else {
                bVar = y6.b.DIALOG;
            }
            if (k3.b(z10)) {
                str = "sn.branded.lobby";
            } else {
                str = "sn.see-more-games";
            }
            JsonObject J = u0.J(str, bVar);
            J.addProperty("category_id", z10);
            J.addProperty("title", z11);
            J.addProperty("styleId", z12);
            i.j().g(fragment, J);
        }

        public void d() {
            int i02 = MfLobbyService.n1().i0();
            if (i02 == 1) {
                if (j.e(h.this.f24991f0) && h.this.D1()) {
                    h.this.f24991f0.setVisibility(8);
                    h.this.f24991f0.bringToFront();
                    h.this.y1(false);
                }
            } else if (i02 == 3) {
                if (j.e(h.this.f24991f0) && h.this.D1()) {
                    h.this.f24991f0.setVisibility(0);
                    h.this.f24991f0.bringToFront();
                }
            }
        }

        public void g(boolean z10) {
            if (!z10) {
                h.this.y1(false);
            }
        }

        public void h(@NonNull JsonObject jsonObject) {
            if (p1.j(h.this.n1(), w1.z(jsonObject, "lobby"))) {
                k(g3.r(), jsonObject);
            }
        }
    }

    class d implements p {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ JsonArray f25006a;

        d(JsonArray jsonArray) {
            this.f25006a = jsonArray;
        }

        private void i(int i10) {
            o oVar;
            if (i10 < this.f25006a.size()) {
                JsonObject L = w1.L(this.f25006a.get(i10));
                boolean a10 = g.a(L.get("visibility"));
                if (!h.this.f24998m0 && "casino-races-lobby-widget".equals(w1.N(L.get("uuid")))) {
                    h.this.f24998m0 = true;
                }
                if (a10) {
                    String O = w1.O(L.get(TtmlNode.TAG_STYLE), "");
                    String O2 = w1.O(L.get("uuid"), StyleConstants.SystemFontNames.DEFAULT);
                    h hVar = h.this;
                    oVar = ze.i.c(O2, O, hVar.f24993h0, hVar.m1());
                    ze.i.a(oVar, L, i10);
                    if (oVar.itemView.getId() == -1) {
                        oVar.itemView.setId(View.generateViewId());
                    }
                } else {
                    h hVar2 = h.this;
                    oVar = ze.i.c("common-divider-widget", "", hVar2.f24993h0, hVar2.m1());
                }
                if (h.this.f24993h0.getChildCount() >= i10) {
                    h.this.f24993h0.addView(oVar.itemView, i10);
                    h.this.f24990a0.add(i10, oVar);
                }
            }
        }

        /* access modifiers changed from: private */
        public /* synthetic */ String j(int i10, int i11, Object obj) {
            return h.this.getClass().getSimpleName() + " - onChanged position = " + i10 + ", count = " + i11 + ", payload = " + obj;
        }

        /* access modifiers changed from: private */
        public /* synthetic */ String k(int i10, int i11) {
            return h.this.getClass().getSimpleName() + " - onInserted position = " + i10 + ", count = " + i11;
        }

        /* access modifiers changed from: private */
        public /* synthetic */ String l(int i10, int i11) {
            return h.this.getClass().getSimpleName() + " - onMoved fromPosition = " + i10 + ", toPosition = " + i11;
        }

        /* access modifiers changed from: private */
        public /* synthetic */ String m(int i10, int i11) {
            return h.this.getClass().getSimpleName() + " - onRemoved " + getClass().getSimpleName() + " position = " + i10 + ", count = " + i11;
        }

        private void n(int i10) {
            View childAt = h.this.f24993h0.getChildAt(i10);
            Iterator<o> it = h.this.f24990a0.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                o next = it.next();
                if (next.itemView == childAt) {
                    h.this.f24990a0.remove(next);
                    next.t();
                    break;
                }
            }
            if (childAt != null) {
                h.this.f24993h0.removeView(childAt);
            }
        }

        public void a(int i10, int i11) {
            a3.f30956a.t(this, f.LOBBIES, new i(this, i10, i11));
            for (int i12 = 0; i12 < i11; i12++) {
                i(i10 + i12);
            }
        }

        public void b(int i10, int i11) {
            a3.f30956a.t(this, f.LOBBIES, new l(this, i10, i11));
            for (int i12 = 0; i12 < i11; i12++) {
                n(i10);
            }
        }

        public void c(int i10, int i11, @Nullable Object obj) {
            a3.f30956a.t(this, f.LOBBIES, new k(this, i10, i11, obj));
            for (int i12 = 0; i12 < i11; i12++) {
                int i13 = i10 + i12;
                n(i13);
                i(i13);
            }
        }

        public void d(int i10, int i11) {
            a3.f30956a.t(this, f.LOBBIES, new j(this, i10, i11));
            View childAt = h.this.f24993h0.getChildAt(i10);
            View childAt2 = h.this.f24993h0.getChildAt(i11);
            h.this.f24993h0.removeView(childAt);
            h.this.f24993h0.addView(childAt, i11);
            h.this.f24990a0.set(i10, h.this.f24990a0.get(i11));
            h.this.f24993h0.removeView(childAt2);
            h.this.f24993h0.addView(childAt2, i10);
            h.this.f24990a0.set(i11, h.this.f24990a0.get(i10));
        }
    }

    private void A1() {
        if (this.f24996k0 == null) {
            this.f24996k0 = new c();
        }
    }

    private void B1() {
        if (MfRAMService.R1().P4() && this.f24997l0 == null) {
            this.f24997l0 = new b();
        }
    }

    /* access modifiers changed from: private */
    public boolean D1() {
        Bundle arguments = getArguments();
        if (arguments != null) {
            return arguments.getBoolean("ARG_SHOW_MAINTENANCE", true);
        }
        return true;
    }

    private boolean E1() {
        Bundle arguments = getArguments();
        if (arguments != null) {
            return arguments.getBoolean("ARG_SHOW_OVERLAY", true);
        }
        return true;
    }

    private void i1(FragmentManager fragmentManager) {
        List<Fragment> A0 = fragmentManager.A0();
        if (!A0.isEmpty()) {
            s0 q10 = fragmentManager.q();
            for (Fragment p10 : A0) {
                q10.p(p10);
            }
            q10.i();
        }
    }

    private void j1(@NonNull LayoutInflater layoutInflater, @NonNull ViewGroup viewGroup) {
        if (this.f24991f0 == null) {
            View inflate = layoutInflater.inflate(o1.fragment_maintenance, viewGroup, false);
            this.f24991f0 = inflate;
            viewGroup.addView(inflate);
        }
        if (j.e(this.f24991f0)) {
            TextView textView = (TextView) this.f24991f0.findViewById(m1.maintenance_msg);
            if (j.e(textView)) {
                textView.setText(p1.C(z2.n("TXTMOB_Our_Servers_are_currently_unde_ELL")));
            }
            this.f24991f0.setVisibility(8);
        }
    }

    private void k1(JsonArray jsonArray) {
        androidx.recyclerview.widget.h.b(new r0(this.f24995j0, jsonArray)).b(new d(jsonArray));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void lambda$onViewCreated$0() {
        View view = this.f24992g0;
        if (view != null) {
            z1(view.getScrollY());
        }
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ String s1(boolean z10) {
        return "redrawRows(forced = " + z10 + "): same rows, do nothing";
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ String t1(boolean z10) {
        return "redrawRows(forced = " + z10 + "): rows changed, recreate views";
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String u1(boolean z10) {
        return String.format("Request redrawRows for: %s, forced: %s", new Object[]{getClass().getSimpleName(), Boolean.valueOf(z10)});
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String v1(boolean z10) {
        return String.format("Execute redrawRows for: %s, forced: %s", new Object[]{getClass().getSimpleName(), Boolean.valueOf(z10)});
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ String w1() {
        return "redrawRows: view is null";
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ String x1() {
        return "redrawRows: view is not resumed";
    }

    /* access modifiers changed from: private */
    public void z1(int i10) {
        View childAt;
        int height;
        JsonArray jsonArray = this.f24995j0;
        if (jsonArray != null && jsonArray.size() > 0) {
            JsonObject L = w1.L(this.f24995j0.get(0));
            if (w1.I(L.get("visibility"), true) && w1.p(L, "data.topCell", false) && (childAt = this.f24993h0.getChildAt(0)) != null && (height = childAt.getHeight()) != 0) {
                childAt.setAlpha(((float) (height - i10)) / ((float) height));
            }
        }
    }

    public boolean C1() {
        return true;
    }

    public void P() {
        j3 e02;
        f4 l10 = f4.l();
        if (!l10.i("mfprefs_app_started_processed")) {
            l10.z("mfprefs_app_started_processed", true);
            g3.X(this, (Navigator.OnCompletedListener) null);
            this.f25000o0 = f0.A0().y1();
            if (!l1.j() && !this.f25000o0 && l1.h() && f4.l().n("mfprefs_app_login_counter") > 2 && (e02 = MfLobbyService.n1().e0("featured_new_games")) != null) {
                h3.b(e02);
            }
        }
    }

    @Nullable
    public String getTitleText() {
        return y6.f(i0());
    }

    /* access modifiers changed from: protected */
    public void l1(boolean z10) {
        JsonArray p12 = p1();
        if (z10 || !p12.equals(this.f24995j0)) {
            a3.f30956a.u(this, new g(z10));
            this.f24998m0 = false;
            if (z10) {
                k1((JsonArray) null);
                this.f24995j0 = null;
            }
            k1(p12);
            this.f24995j0 = p12;
            return;
        }
        a3.f30956a.u(this, new f(z10));
    }

    /* access modifiers changed from: package-private */
    @NonNull
    public Fragment m1() {
        return this;
    }

    @NonNull
    public String n1() {
        String i02 = i0();
        i02.hashCode();
        char c10 = 65535;
        switch (i02.hashCode()) {
            case -1175329114:
                if (i02.equals("sn.poker")) {
                    c10 = 0;
                    break;
                }
                break;
            case -1170089865:
                if (i02.equals("sn.vegas")) {
                    c10 = 1;
                    break;
                }
                break;
            case -1006786558:
                if (i02.equals("sn.social-casino")) {
                    c10 = 2;
                    break;
                }
                break;
            case 443279555:
                if (i02.equals("sn.casino.lobbybar")) {
                    c10 = 3;
                    break;
                }
                break;
            case 1833803687:
                if (i02.equals("sn.poker.menu")) {
                    c10 = 4;
                    break;
                }
                break;
            case 1834637032:
                if (i02.equals("sn.casino")) {
                    c10 = 5;
                    break;
                }
                break;
        }
        switch (c10) {
            case 0:
            case 4:
                return "poker";
            case 1:
                return "vegas";
            case 2:
            case 5:
                return "casino";
            case 3:
                return "casino-lobby-bar";
            default:
                we.h.v("Unknown lobby kind for screen with name: " + i0(), getClass().getSimpleName() + ".getLobbyKind()");
                return "other";
        }
    }

    /* access modifiers changed from: protected */
    @NonNull
    public abstract String o1();

    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        t1.f31678a.h(this);
        A1();
        B1();
    }

    @Nullable
    public View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return layoutInflater.inflate(o1.fragment_lobby, viewGroup, false);
    }

    public void onDestroy() {
        w2 w2Var = this.f24996k0;
        if (w2Var != null) {
            w2Var.b();
            this.f24996k0 = null;
        }
        MfPokerDelegate mfPokerDelegate = this.f24997l0;
        if (mfPokerDelegate != null) {
            mfPokerDelegate.b();
            this.f24997l0 = null;
        }
        t1.f31678a.q(this);
        super.onDestroy();
    }

    public void onDestroyView() {
        i2.p(this.f24993h0, this.f25001p0);
        View view = this.f24992g0;
        if (!(view == null || view.getViewTreeObserver() == null)) {
            this.f24992g0.getViewTreeObserver().removeOnScrollChangedListener(this.f25002q0);
        }
        this.f25002q0 = null;
        this.f25001p0 = null;
        this.f24993h0 = null;
        this.f24991f0 = null;
        this.f24992g0 = null;
        this.f24994i0 = null;
        super.onDestroyView();
    }

    public void onPause() {
        super.onPause();
        for (o s10 : this.f24990a0) {
            s10.s(false);
        }
    }

    public void onResume() {
        super.onResume();
        for (o s10 : this.f24990a0) {
            s10.s(true);
        }
        if (t1.n()) {
            f0.A0().y1();
        }
        if (this.f24998m0 && MfRAMService.R1().e3()) {
            MfCasinoRacesProvider.f31049a.u0(false);
        }
        if (C1()) {
            y1(this.f24999n0);
        }
    }

    public void onViewCreated(@NonNull View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        ViewGroup viewGroup = (ViewGroup) view;
        LayoutInflater from = LayoutInflater.from(viewGroup.getContext());
        this.f24992g0 = view.findViewById(m1.scroll);
        this.f24993h0 = (FlexboxLayout) view.findViewById(m1.bodyLayout);
        this.f24991f0 = viewGroup.findViewById(m1.underMaintenanceLayer);
        this.f24994i0 = viewGroup.findViewById(m1.banneringLayer);
        this.f25002q0 = new e(this);
        View view2 = this.f24992g0;
        if (view2 != null) {
            view2.getViewTreeObserver().addOnScrollChangedListener(this.f25002q0);
        }
        j1(from, viewGroup);
        if (this.f24994i0 == null) {
            View inflate = from.inflate(o1.fragment_banner, viewGroup, false);
            this.f24994i0 = inflate;
            viewGroup.addView(inflate);
        }
        if (E1()) {
            x3 x3Var = new x3(i0());
            this.I = x3Var;
            x3Var.x(viewGroup, from, bundle);
            this.I.E(false);
        }
        if (j.e(MfRAMService.R1().C1())) {
            MfLobbyService.n1().i3();
        }
    }

    public void onViewStateRestored(@Nullable Bundle bundle) {
        super.onViewStateRestored(bundle);
        i1(getChildFragmentManager());
        y1(true);
    }

    /* access modifiers changed from: package-private */
    @NonNull
    public JsonArray p1() {
        return MfLobbyService.n1().o0(o1());
    }

    @NonNull
    public String q1() {
        return "casino-lobby-style";
    }

    /* access modifiers changed from: protected */
    public boolean r1() {
        return true;
    }

    public void v0() {
        View view = this.f24992g0;
        if (view != null) {
            ObjectAnimator.ofInt(view, "scrollY", new int[]{view.getScrollY(), 0}).setDuration(250).start();
        }
    }

    public void y0(@NonNull View view) {
        super.y0(view);
        com.pokerstars.casinog.views.d.K(view, w1.L(y7.e().h(q1())));
    }

    /* access modifiers changed from: package-private */
    public void y1(boolean z10) {
        a3 a3Var = a3.f30956a;
        f fVar = f.LOBBIES;
        e eVar = e.SUCCESS;
        a3Var.r(this, fVar, eVar, new a(this, z10));
        if (!k1.LOAD_LOBBIES_WHEN_PRESENTED.on() || r1()) {
            a3Var.r(this, fVar, eVar, new b(this, z10));
            if (getView() == null) {
                a3Var.t(this, fVar, new c());
            } else if (!isResumed()) {
                a3Var.t(this, fVar, new d());
                this.f24999n0 = z10 | this.f24999n0;
            } else {
                this.f24999n0 = false;
                l1(z10);
                x3 x3Var = this.I;
                if (x3Var != null) {
                    x3Var.E(false);
                }
                a aVar = new a();
                this.f25001p0 = aVar;
                i2.o(this.f24993h0, aVar);
            }
        }
    }
}
