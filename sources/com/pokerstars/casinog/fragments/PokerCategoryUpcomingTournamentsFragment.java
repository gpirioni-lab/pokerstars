package com.pokerstars.casinog.fragments;

import ae.o2;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Bundle;
import android.text.style.CharacterStyle;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.FrameLayout;
import androidx.lifecycle.f0;
import androidx.lifecycle.m;
import androidx.lifecycle.u;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.v;
import cf.o;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.pokerstars.casinog.fragments.xa;
import com.pokerstars.casinog.views.ImageViewWithNudge;
import com.pokerstars.casinog.views.MfGridLayoutManager;
import com.pokerstars.casinog.views.RangeSlider;
import com.pokerstars.mf.MfLobbyService;
import com.pokerstars.mf.MfPokerDelegate;
import com.pokerstars.mf.b4;
import com.pokerstars.mf.e1;
import com.pokerstars.mf.g3;
import com.pokerstars.mf.q3;
import com.pokerstars.mf.w1;
import com.pokerstars.mf.x3;
import com.pokerstars.mf.y7;
import com.pokerstars.mpbba.impl.styler.StyleConstants;
import com.pokerstars.mppoker.GameItem;
import com.pokerstars.mppoker.ListProvider;
import com.pokerstars.mppoker.Lobby;
import com.pokerstars.mppoker.VectorString;
import de.m;
import hf.i;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Set;
import kotlin.jvm.internal.DefaultConstructorMarker;
import ld.k1;
import nd.h0;
import org.jetbrains.annotations.NotNull;
import vf.q;
import we.g0;
import we.p1;
import ze.c0;
import ze.i;

public final class PokerCategoryUpcomingTournamentsFragment extends m implements u, xa {
    @NotNull
    public static final a D0 = new a((DefaultConstructorMarker) null);
    @NotNull
    private final b A0 = new b(this);
    @NotNull
    private final h B0 = new h(this);
    @NotNull
    private final ArrayList<o> C0 = new ArrayList<>();
    /* access modifiers changed from: private */

    /* renamed from: r0  reason: collision with root package name */
    public JsonObject f23788r0;
    /* access modifiers changed from: private */

    /* renamed from: s0  reason: collision with root package name */
    public h0 f23789s0;

    /* renamed from: t0  reason: collision with root package name */
    private c0 f23790t0;
    /* access modifiers changed from: private */

    /* renamed from: u0  reason: collision with root package name */
    public long f23791u0;
    /* access modifiers changed from: private */

    /* renamed from: v0  reason: collision with root package name */
    public long f23792v0 = Long.MAX_VALUE;
    /* access modifiers changed from: private */

    /* renamed from: w0  reason: collision with root package name */
    public boolean f23793w0;
    /* access modifiers changed from: private */

    /* renamed from: x0  reason: collision with root package name */
    public boolean f23794x0;
    /* access modifiers changed from: private */

    /* renamed from: y0  reason: collision with root package name */
    public String f23795y0;

    /* renamed from: z0  reason: collision with root package name */
    private o2 f23796z0;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final PokerCategoryUpcomingTournamentsFragment a(String str, String str2, String str3) {
            PokerCategoryUpcomingTournamentsFragment pokerCategoryUpcomingTournamentsFragment = new PokerCategoryUpcomingTournamentsFragment();
            Bundle bundle = new Bundle();
            bundle.putString("ARG_CATEGORY_ID", str);
            bundle.putString("ARG_PAGE_ID", str2);
            bundle.putString("ARG_STYLE_ID", str3);
            pokerCategoryUpcomingTournamentsFragment.setArguments(bundle);
            return pokerCategoryUpcomingTournamentsFragment;
        }
    }

    public static final class b implements q.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ PokerCategoryUpcomingTournamentsFragment f23797a;

        b(PokerCategoryUpcomingTournamentsFragment pokerCategoryUpcomingTournamentsFragment) {
            this.f23797a = pokerCategoryUpcomingTournamentsFragment;
        }

        public void a() {
            h0 M1 = this.f23797a.f23789s0;
            if (M1 != null) {
                M1.y0(q.f40310c.w().get(this.f23797a.f23795y0));
            }
        }

        public void b() {
            this.f23797a.f23794x0 = true;
            h0 M1 = this.f23797a.f23789s0;
            if (M1 != null) {
                M1.i0();
            }
        }
    }

    public static final class c implements h0.d {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ PokerCategoryUpcomingTournamentsFragment f23798a;

        c(PokerCategoryUpcomingTournamentsFragment pokerCategoryUpcomingTournamentsFragment) {
            this.f23798a = pokerCategoryUpcomingTournamentsFragment;
        }

        public void a(String str, @NotNull q3 q3Var, @NotNull ListProvider.ItemListInfo itemListInfo, @NotNull String str2) {
            String J1;
            x3 x3Var = this.f23798a.I;
            boolean z10 = false;
            if (x3Var != null) {
                x3Var.E(false);
            }
            long totalCount = itemListInfo.getTotalCount();
            q qVar = q.f40310c;
            qVar.R(q3Var, totalCount);
            int i10 = (totalCount > 0 ? 1 : (totalCount == 0 ? 0 : -1));
            if (i10 > 0) {
                if (this.f23798a.f23793w0 || (J1 = this.f23798a.f23795y0) == null) {
                    ListProvider.ItemListInfo itemListInfo2 = itemListInfo;
                } else {
                    q.f0(J1, itemListInfo);
                }
                this.f23798a.Z1(totalCount, itemListInfo.getAvailableRanges().getMinBuyIn(), itemListInfo.getAvailableRanges().getMaxBuyIn(), q3Var.g(), q3Var.c(), str2);
                h0 M1 = this.f23798a.f23789s0;
                if (M1 != null) {
                    PokerCategoryUpcomingTournamentsFragment pokerCategoryUpcomingTournamentsFragment = this.f23798a;
                    if (M1.m0() == 0) {
                        M1.z0(qVar.w().get(pokerCategoryUpcomingTournamentsFragment.f23795y0), 30);
                        return;
                    }
                    if (i10 == 0) {
                        z10 = true;
                    }
                    pokerCategoryUpcomingTournamentsFragment.X1(z10);
                }
            }
        }

        public void b(@NotNull List<GameItem> list) {
            sd.c.f28159a.m(list);
        }
    }

    public static final class d implements RangeSlider.b {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ PokerCategoryUpcomingTournamentsFragment f23799a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ List<Long> f23800b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ e1 f23801c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ RangeSlider f23802d;

        d(PokerCategoryUpcomingTournamentsFragment pokerCategoryUpcomingTournamentsFragment, List<Long> list, e1 e1Var, RangeSlider rangeSlider) {
            this.f23799a = pokerCategoryUpcomingTournamentsFragment;
            this.f23800b = list;
            this.f23801c = e1Var;
            this.f23802d = rangeSlider;
        }

        public void a(int i10, int i11) {
            JsonObject jsonObject;
            JsonObject jsonObject2;
            this.f23799a.f23791u0 = this.f23800b.get(i10).longValue();
            this.f23799a.f23792v0 = this.f23800b.get(i11).longValue();
            PokerCategoryUpcomingTournamentsFragment pokerCategoryUpcomingTournamentsFragment = this.f23799a;
            long L1 = pokerCategoryUpcomingTournamentsFragment.f23791u0;
            e1 e1Var = this.f23801c;
            JsonObject O1 = this.f23799a.f23788r0;
            if (O1 == null) {
                jsonObject = null;
            } else {
                jsonObject = O1;
            }
            CharSequence d10 = xa.a.d(pokerCategoryUpcomingTournamentsFragment, "TXTCLI_Min", L1, e1Var, jsonObject, false, 16, (Object) null);
            PokerCategoryUpcomingTournamentsFragment pokerCategoryUpcomingTournamentsFragment2 = this.f23799a;
            long K1 = pokerCategoryUpcomingTournamentsFragment2.f23792v0;
            e1 e1Var2 = this.f23801c;
            JsonObject O12 = this.f23799a.f23788r0;
            if (O12 == null) {
                jsonObject2 = null;
            } else {
                jsonObject2 = O12;
            }
            this.f23802d.f(d10, xa.a.d(pokerCategoryUpcomingTournamentsFragment2, "TXTCLI_Max", K1, e1Var2, jsonObject2, false, 16, (Object) null));
        }

        public void b() {
            x3 x3Var = this.f23799a.I;
            if (x3Var != null) {
                x3Var.E(true);
            }
            PokerCategoryUpcomingTournamentsFragment pokerCategoryUpcomingTournamentsFragment = this.f23799a;
            pokerCategoryUpcomingTournamentsFragment.e2(pokerCategoryUpcomingTournamentsFragment.f23795y0, this.f23802d.getContext(), this.f23799a.f23791u0, this.f23799a.f23792v0);
        }
    }

    public static final class e implements View.OnTouchListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ o2 f23803a;

        e(o2 o2Var) {
            this.f23803a = o2Var;
        }

        public boolean onTouch(View view, MotionEvent motionEvent) {
            o2 o2Var = this.f23803a;
            o2Var.f19971k.setNestedScrollingEnabled(!o2Var.f19973m.canScrollVertically(-1));
            return false;
        }
    }

    public static final class f extends c0 {

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ o2 f23804e;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        f(MfGridLayoutManager mfGridLayoutManager, o2 o2Var) {
            super(30, mfGridLayoutManager);
            this.f23804e = o2Var;
        }

        public void b() {
            this.f23804e.f19964d.setVisibility(0);
        }
    }

    public static final class g implements View.OnTouchListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ o2 f23805a;

        g(o2 o2Var) {
            this.f23805a = o2Var;
        }

        public boolean onTouch(View view, MotionEvent motionEvent) {
            if (this.f23805a.f19973m.canScrollVertically(-1)) {
                this.f23805a.f19971k.setNestedScrollingEnabled(false);
            }
            return false;
        }
    }

    public static final class h extends MfPokerDelegate {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ PokerCategoryUpcomingTournamentsFragment f23806a;

        h(PokerCategoryUpcomingTournamentsFragment pokerCategoryUpcomingTournamentsFragment) {
            this.f23806a = pokerCategoryUpcomingTournamentsFragment;
        }

        public void i(int i10, @NotNull List<String> list, List<String> list2, boolean z10) {
            String J1;
            if (this.f23806a.isResumed() && (J1 = this.f23806a.f23795y0) != null) {
                q.p0(J1, i10, list, list2, z10);
            }
        }
    }

    private final String V1() {
        String str = this.f23795y0;
        return str == null ? "" : str;
    }

    /* access modifiers changed from: private */
    public final void X1(boolean z10) {
        o2 o2Var = this.f23796z0;
        if (o2Var != null && this.f23793w0) {
            int i10 = 0;
            if (!z10) {
                o2Var.f19967g.setVisibility(8);
                o2Var.f19975o.setVisibility(0);
                String str = this.f23795y0;
                if (str != null) {
                    i2(str);
                    h2(q.J(str));
                    return;
                }
                return;
            }
            o2Var.f19967g.setVisibility(0);
            String str2 = this.f23795y0;
            if (str2 == null) {
                str2 = "FakeNoCategory";
            }
            boolean J = q.J(str2);
            Button button = o2Var.f19965e;
            if (!J) {
                i10 = 8;
            }
            button.setVisibility(i10);
            h2(J);
            o2Var.f19964d.setVisibility(8);
        }
    }

    /* access modifiers changed from: private */
    public final void Z1(long j10, long j11, long j12, boolean z10, String str, String str2) {
        boolean z11;
        e1 e1Var;
        if (!this.f23793w0 && ((long) MfLobbyService.n1().c3()) <= j10) {
            if (z10) {
                e1Var = e1.PLAY;
            } else {
                if (str2.length() > 0) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                if (z11) {
                    e1Var = e1.Companion.a(str2);
                } else {
                    e1Var = e1.USD;
                }
            }
            e1 e1Var2 = e1Var;
            List<Long> U1 = U1(str, e1Var2, j11, j12);
            if (U1 != null && 3 < U1.size()) {
                a2(U1, e1Var2);
                this.f23793w0 = true;
            }
        }
    }

    private final void a2(List<Long> list, e1 e1Var) {
        RangeSlider rangeSlider;
        com.pokerstars.casinog.views.d dVar = com.pokerstars.casinog.views.d.f30691a;
        JsonObject jsonObject = this.f23788r0;
        if (jsonObject == null) {
            jsonObject = null;
        }
        Set<CharacterStyle> b02 = dVar.b0(w1.u(jsonObject, "label"));
        o2 o2Var = this.f23796z0;
        if (o2Var != null && (rangeSlider = o2Var.f19975o) != null) {
            rangeSlider.setValueSeparator(p1.d(" - ", b02));
            rangeSlider.setThickness(3.0f);
            rangeSlider.setThumbsColor(0);
            rangeSlider.setThumb(androidx.core.content.res.h.f(rangeSlider.getResources(), k1.ic_pkr_thumb_padding, (Resources.Theme) null));
            rangeSlider.setStepsApart(2);
            rangeSlider.setMin(0);
            rangeSlider.setMax(list.size() - 1);
            rangeSlider.setRangeChangeListener(new d(this, list, e1Var, rangeSlider));
            rangeSlider.g();
        }
    }

    /* access modifiers changed from: private */
    public static final void b2(o2 o2Var, PokerCategoryUpcomingTournamentsFragment pokerCategoryUpcomingTournamentsFragment, View view) {
        o2Var.f19973m.p(33);
        o2Var.f19971k.setNestedScrollingEnabled(true);
        pokerCategoryUpcomingTournamentsFragment.f2();
    }

    /* access modifiers changed from: private */
    public static final void c2(PokerCategoryUpcomingTournamentsFragment pokerCategoryUpcomingTournamentsFragment, o2 o2Var, View view) {
        int i10;
        h0 h0Var = pokerCategoryUpcomingTournamentsFragment.f23789s0;
        if (h0Var != null) {
            c0 c0Var = pokerCategoryUpcomingTournamentsFragment.f23790t0;
            if (c0Var != null) {
                i10 = c0Var.a();
            } else {
                i10 = 30;
            }
            h0Var.x0(i10);
        }
        view.setVisibility(8);
        o2Var.f19973m.p(33);
        o2Var.f19971k.setNestedScrollingEnabled(true);
    }

    /* access modifiers changed from: private */
    public static final void d2(o2 o2Var, PokerCategoryUpcomingTournamentsFragment pokerCategoryUpcomingTournamentsFragment, View view) {
        o2Var.f19964d.setVisibility(8);
        i.j().g(g3.m(), pokerCategoryUpcomingTournamentsFragment.W1(pokerCategoryUpcomingTournamentsFragment.f23795y0));
        o2Var.f19973m.p(33);
        o2Var.f19971k.setNestedScrollingEnabled(true);
    }

    private final void f2() {
        String str = this.f23795y0;
        if (str != null) {
            h2(false);
            q.Y(str);
            x3 x3Var = this.I;
            if (x3Var != null) {
                x3Var.E(true);
            }
            e2(this.f23795y0, getContext(), this.f23791u0, this.f23792v0);
        }
    }

    private final void g2(boolean z10) {
        if (isResumed()) {
            if (this.f23794x0 && z10) {
                if (q.f40310c.b0(V1())) {
                    h0 h0Var = this.f23789s0;
                    if (h0Var != null) {
                        h0Var.z0((ListProvider.Filter) null, 0);
                    }
                } else {
                    h0 h0Var2 = this.f23789s0;
                    if (h0Var2 != null) {
                        h0Var2.y0((ListProvider.Filter) null);
                    }
                }
                this.f23793w0 = false;
                this.f23794x0 = false;
            }
            h0 h0Var3 = this.f23789s0;
            if (h0Var3 != null) {
                h0Var3.C0(z10, false);
            }
        }
    }

    private final void h2(boolean z10) {
        ae.e eVar;
        View view;
        o2 o2Var = this.f23796z0;
        if (o2Var != null && (eVar = o2Var.f19969i) != null && (view = eVar.f19390b) != null) {
            view.setSelected(z10);
            if (view instanceof ImageViewWithNudge) {
                ((ImageViewWithNudge) view).setNudgeVisible(z10);
            }
        }
    }

    private final void i2(String str) {
        q.h0(str);
        q.H(str);
        o2 o2Var = this.f23796z0;
        if (o2Var != null) {
            o2Var.f19970j.setVisibility(0);
            o2Var.f19969i.f19390b.setVisibility(0);
            o2Var.f19970j.removeAllViews();
            int i10 = 0;
            for (Object next : w1.H(MfLobbyService.n1().C0().get("pkr-branded-lobby-category-filter"))) {
                int i11 = i10 + 1;
                if (i10 < 0) {
                    r.t();
                }
                JsonObject L = w1.L((JsonElement) next);
                if (ag.g.c(L.get("visibility"), false, 2, (Object) null)) {
                    String O = w1.O(L.get(TtmlNode.TAG_STYLE), "");
                    i.a aVar = ze.i.f40865a;
                    o d10 = aVar.d(w1.O(L.get("uuid"), StyleConstants.SystemFontNames.DEFAULT), O, o2Var.f19970j, this);
                    aVar.a(d10, L, i10);
                    d10.itemView.setId(View.generateViewId());
                    this.C0.add(d10);
                    o2Var.f19970j.addView(d10.itemView, i10);
                }
                i10 = i11;
            }
        }
    }

    public List<Long> U1(String str, @NotNull e1 e1Var, long j10, long j11) {
        return xa.a.a(this, str, e1Var, j10, j11);
    }

    @NotNull
    public JsonObject W1(String str) {
        return xa.a.b(this, str);
    }

    public final void Y1(@NotNull String str) {
        int i10;
        boolean z10;
        String str2 = str;
        c cVar = new c(this);
        q qVar = q.f40310c;
        if (!qVar.b0(str2)) {
            i10 = 30;
        } else {
            i10 = 0;
        }
        JsonObject jsonObject = this.f23788r0;
        if (jsonObject == null) {
            jsonObject = null;
        }
        JsonObject jsonObject2 = jsonObject;
        if (getLifecycle().b() == m.b.RESUMED) {
            z10 = true;
        } else {
            z10 = false;
        }
        h0 h0Var = r1;
        h0 h0Var2 = new h0(str, i10, jsonObject2, (oe.d) null, z10, cVar, (BigInteger) null, (Lobby.WizardRequestData) null, (VectorString) null, (Integer) null, (JsonArray) null, 1984, (DefaultConstructorMarker) null);
        this.f23789s0 = h0Var;
        qVar.W(str2, this.A0);
    }

    public final void e2(String str, Context context, long j10, long j11) {
        if (str != null) {
            q.g0(str, j10, j11, false);
        }
        h0 h0Var = this.f23789s0;
        if (h0Var != null) {
            h0Var.y0(q.f40310c.w().get(str));
        }
    }

    @NotNull
    public String i0() {
        return "sn.poker-mtt";
    }

    @NotNull
    public String n1() {
        return "pokerTournaments";
    }

    /* access modifiers changed from: protected */
    @NotNull
    public String o1() {
        return "rows_poker_tournaments";
    }

    public void onConfigurationChanged(@NotNull Configuration configuration) {
        RecyclerView.p pVar;
        RecyclerView recyclerView;
        super.onConfigurationChanged(configuration);
        int j10 = g0.j(getResources());
        o2 o2Var = this.f23796z0;
        GridLayoutManager gridLayoutManager = null;
        if (o2Var == null || (recyclerView = o2Var.f19971k) == null) {
            pVar = null;
        } else {
            pVar = recyclerView.getLayoutManager();
        }
        if (pVar instanceof GridLayoutManager) {
            gridLayoutManager = (GridLayoutManager) pVar;
        }
        if (gridLayoutManager != null) {
            gridLayoutManager.r(j10);
        }
    }

    public void onCreate(Bundle bundle) {
        String str;
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        if (arguments != null) {
            str = arguments.getString("ARG_CATEGORY_ID");
        } else {
            str = null;
        }
        this.f23795y0 = str;
        this.f23788r0 = w1.L(y7.e().h("poker-category-trn-style"));
        getLifecycle().a(this);
    }

    @NotNull
    public View onCreateView(@NotNull LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        o2 c10 = o2.c(layoutInflater, viewGroup, false);
        this.f23796z0 = c10;
        FrameLayout b10 = c10.b();
        x3 x3Var = new x3(i0(), (b4) null, 2, (DefaultConstructorMarker) null);
        this.I = x3Var;
        x3Var.x(b10, getLayoutInflater(), bundle);
        return b10;
    }

    public void onDestroy() {
        String str = this.f23795y0;
        if (str != null) {
            q.n(str);
        }
        super.onDestroy();
    }

    public void onDestroyView() {
        q.f40310c.q0(this.f23795y0, this.A0);
        h0 h0Var = this.f23789s0;
        if (h0Var != null) {
            h0Var.i0();
        }
        this.f23789s0 = null;
        this.f23796z0 = null;
        super.onDestroyView();
    }

    @f0(m.a.ON_ANY)
    public final void onLifecycleEvent() {
        g2(getLifecycle().b() == m.b.RESUMED);
    }

    public void onPause() {
        super.onPause();
        x3 x3Var = this.I;
        if (x3Var != null) {
            x3Var.E(false);
        }
    }

    public void onViewCreated(@NotNull View view, Bundle bundle) {
        String str;
        int i10;
        super.onViewCreated(view, bundle);
        String V1 = V1();
        Bundle arguments = getArguments();
        JsonObject jsonObject = null;
        if (arguments != null) {
            str = arguments.getString("ARG_STYLE_ID");
        } else {
            str = null;
        }
        w1.L(y7.e().h(str));
        Y1(V1);
        JsonObject jsonObject2 = this.f23788r0;
        if (jsonObject2 == null) {
            jsonObject2 = null;
        }
        int[] g02 = com.pokerstars.casinog.views.d.g0(w1.O(w1.L(w1.u(jsonObject2, "collection")).get("gap"), SessionDescription.SUPPORTED_SDP_VERSION));
        o2 o2Var = this.f23796z0;
        if (o2Var != null) {
            RecyclerView recyclerView = o2Var.f19971k;
            ViewGroup.LayoutParams layoutParams = recyclerView.getLayoutParams();
            layoutParams.height = g0.t(ld.f0.y0()).y - g0.e(ld.f0.y0(), 235.0f);
            recyclerView.setLayoutParams(layoutParams);
            MfGridLayoutManager mfGridLayoutManager = new MfGridLayoutManager(getActivity(), g0.j(getResources()));
            o2Var.f19971k.setLayoutManager(mfGridLayoutManager);
            RecyclerView.m itemAnimator = o2Var.f19971k.getItemAnimator();
            if (itemAnimator instanceof v) {
                ((v) itemAnimator).Q(false);
            }
            o2Var.f19971k.setAdapter(this.f23789s0);
            RecyclerView recyclerView2 = o2Var.f19971k;
            if (g0.F()) {
                i10 = 30;
            } else {
                i10 = 10;
            }
            recyclerView2.setItemViewCacheSize(i10);
            o2Var.f19971k.setHasFixedSize(true);
            o2Var.f19971k.addItemDecoration(new qd.d(Arrays.copyOf(g02, g02.length)));
            o2Var.f19965e.setOnClickListener(new ya(o2Var, this));
            o2Var.f19973m.setOnTouchListener(new e(o2Var));
            f fVar = new f(mfGridLayoutManager, o2Var);
            o2Var.f19971k.addOnScrollListener(fVar);
            this.f23790t0 = fVar;
            o2Var.f19964d.setOnClickListener(new za(this, o2Var));
            o2Var.f19969i.f19390b.setOnClickListener(new ab(o2Var, this));
            o2Var.f19971k.setOnTouchListener(new g(o2Var));
        }
        JsonObject jsonObject3 = this.f23788r0;
        if (jsonObject3 != null) {
            jsonObject = jsonObject3;
        }
        com.pokerstars.casinog.views.d.K(view, jsonObject);
    }

    @NotNull
    public CharSequence q(@NotNull String str, long j10, @NotNull e1 e1Var, @NotNull JsonObject jsonObject, boolean z10) {
        return xa.a.c(this, str, j10, e1Var, jsonObject, z10);
    }
}
