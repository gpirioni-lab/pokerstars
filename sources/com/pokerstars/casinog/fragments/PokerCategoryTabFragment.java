package com.pokerstars.casinog.fragments;

import ae.r0;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Bundle;
import android.text.style.CharacterStyle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.res.h;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.f0;
import androidx.lifecycle.m;
import androidx.lifecycle.u;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.v;
import cf.o;
import com.google.firebase.analytics.FirebaseAnalytics;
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
import com.pokerstars.mf.h4;
import com.pokerstars.mf.i4;
import com.pokerstars.mf.q3;
import com.pokerstars.mf.w1;
import com.pokerstars.mf.x3;
import com.pokerstars.mf.y7;
import com.pokerstars.mpbba.impl.styler.StyleConstants;
import com.pokerstars.mppoker.Error;
import com.pokerstars.mppoker.GameItem;
import com.pokerstars.mppoker.HomeGamesProvider;
import com.pokerstars.mppoker.ListProvider;
import com.pokerstars.mppoker.Lobby;
import com.pokerstars.mppoker.NGMaxTableSizeTypes;
import com.pokerstars.mppoker.NGTableHasAnteTypes;
import com.pokerstars.mppoker.NGTableHasCapTypes;
import com.pokerstars.mppoker.NGTableVariantTypes;
import com.pokerstars.mppoker.NGTournSpeedTypes;
import com.pokerstars.mppoker.NGTournVariantTypes;
import com.pokerstars.mppoker.PKRGameCategoryType;
import com.pokerstars.mppoker.PKRGameType;
import com.pokerstars.mppoker.VectorString;
import com.pokerstars.mpsrv.Translation;
import hf.i;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ld.k1;
import nd.h0;
import nd.m;
import org.jetbrains.annotations.NotNull;
import sd.d;
import vf.e0;
import vf.q;
import we.g0;
import we.p1;
import ze.c0;
import ze.i;

public final class PokerCategoryTabFragment extends Fragment implements u, xa, i4 {
    @NotNull

    /* renamed from: h0  reason: collision with root package name */
    public static final a f23771h0 = new a((DefaultConstructorMarker) null);
    @NotNull

    /* renamed from: i0  reason: collision with root package name */
    private static final List<String> f23772i0 = r.m("poker-mtt", "poker-pff-mtt", "poker-cash", "poker-pff-cash", "poker-sng", "poker-pff-sng");
    @NotNull

    /* renamed from: j0  reason: collision with root package name */
    private static final List<String> f23773j0 = r.m("carddraw", "badugi", "stud");
    @NotNull

    /* renamed from: k0  reason: collision with root package name */
    private static List<HomeGamesProvider.HgClubInfo> f23774k0 = new ArrayList();
    private JsonObject I;
    /* access modifiers changed from: private */
    public h0 K;
    private m L;
    /* access modifiers changed from: private */
    public c0 O;
    /* access modifiers changed from: private */
    public long P;
    /* access modifiers changed from: private */
    public long Q = Long.MAX_VALUE;
    /* access modifiers changed from: private */
    public boolean R;
    /* access modifiers changed from: private */
    public boolean S;
    /* access modifiers changed from: private */
    public String T;
    private MfPokerDelegate X;
    /* access modifiers changed from: private */
    public x3 Y;
    /* access modifiers changed from: private */
    public r0 Z;

    /* renamed from: a0  reason: collision with root package name */
    private vf.c f23775a0 = new c(this);
    @NotNull

    /* renamed from: f0  reason: collision with root package name */
    private final b f23776f0 = new b(this);
    @NotNull

    /* renamed from: g0  reason: collision with root package name */
    private final ArrayList<o> f23777g0 = new ArrayList<>();

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final PokerCategoryTabFragment a(String str, String str2, String str3, String str4) {
            PokerCategoryTabFragment pokerCategoryTabFragment = new PokerCategoryTabFragment();
            Bundle bundle = new Bundle();
            bundle.putString("ARG_CATEGORY_ID", str);
            bundle.putString("ARG_PAGE_ID", str2);
            bundle.putString("ARG_STYLE_ID", str3);
            bundle.putString("TOURN_ID", str4);
            pokerCategoryTabFragment.setArguments(bundle);
            return pokerCategoryTabFragment;
        }
    }

    public static final class b implements q.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ PokerCategoryTabFragment f23778a;

        b(PokerCategoryTabFragment pokerCategoryTabFragment) {
            this.f23778a = pokerCategoryTabFragment;
        }

        public void a() {
            h0 G0 = this.f23778a.K;
            if (G0 != null) {
                G0.y0(q.f40310c.w().get(this.f23778a.T));
            }
        }

        public void b() {
            this.f23778a.S = true;
            h0 G0 = this.f23778a.K;
            if (G0 != null) {
                G0.i0();
            }
        }
    }

    public static final class c implements vf.c {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ PokerCategoryTabFragment f23779a;

        c(PokerCategoryTabFragment pokerCategoryTabFragment) {
            this.f23779a = pokerCategoryTabFragment;
        }

        public void a() {
            this.f23779a.d1();
        }

        public void b(@NotNull Error error) {
        }

        public void c(long j10) {
            this.f23779a.d1();
        }
    }

    public static final class d implements h0.d {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ PokerCategoryTabFragment f23780a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ boolean f23781b;

        d(PokerCategoryTabFragment pokerCategoryTabFragment, boolean z10) {
            this.f23780a = pokerCategoryTabFragment;
            this.f23781b = z10;
        }

        public void a(String str, @NotNull q3 q3Var, @NotNull ListProvider.ItemListInfo itemListInfo, @NotNull String str2) {
            boolean z10;
            ConstraintLayout constraintLayout;
            String B0;
            x3 E0 = this.f23780a.Y;
            int i10 = 0;
            if (E0 != null) {
                E0.E(false);
            }
            long totalCount = itemListInfo.getTotalCount();
            q qVar = q.f40310c;
            qVar.R(q3Var, totalCount);
            PokerCategoryTabFragment pokerCategoryTabFragment = this.f23780a;
            boolean z11 = true;
            int i11 = (totalCount > 0 ? 1 : (totalCount == 0 ? 0 : -1));
            if (i11 == 0) {
                z10 = true;
            } else {
                z10 = false;
            }
            pokerCategoryTabFragment.k1(z10);
            if (i11 > 0) {
                if (this.f23780a.R || (B0 = this.f23780a.T) == null) {
                    ListProvider.ItemListInfo itemListInfo2 = itemListInfo;
                } else {
                    q.f0(B0, itemListInfo);
                }
                this.f23780a.V0(totalCount, itemListInfo.getAvailableRanges().getMinBuyIn(), itemListInfo.getAvailableRanges().getMaxBuyIn(), q3Var.g(), q3Var.c(), str2);
                h0 G0 = this.f23780a.K;
                if (G0 != null) {
                    PokerCategoryTabFragment pokerCategoryTabFragment2 = this.f23780a;
                    boolean z12 = this.f23781b;
                    if (G0.m0() == 0) {
                        G0.z0(qVar.w().get(pokerCategoryTabFragment2.T), 30);
                        if (z12 || i11 == 0) {
                            if (i11 != 0) {
                                z11 = false;
                            }
                            pokerCategoryTabFragment2.T0(z11);
                        }
                    } else {
                        if (i11 != 0) {
                            z11 = false;
                        }
                        pokerCategoryTabFragment2.T0(z11);
                    }
                }
            } else {
                PokerCategoryTabFragment pokerCategoryTabFragment3 = this.f23780a;
                if (i11 != 0) {
                    z11 = false;
                }
                pokerCategoryTabFragment3.T0(z11);
            }
            r0 A0 = this.f23780a.Z;
            if (A0 != null) {
                constraintLayout = A0.f20120i;
            } else {
                constraintLayout = null;
            }
            if (constraintLayout != null) {
                if (!this.f23780a.X0() || i11 != 0) {
                    i10 = 8;
                }
                constraintLayout.setVisibility(i10);
            }
        }

        public void b(@NotNull List<GameItem> list) {
            sd.c.f28159a.m(list);
        }
    }

    public static final class e implements RangeSlider.b {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ PokerCategoryTabFragment f23782a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ List<Long> f23783b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ e1 f23784c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ RangeSlider f23785d;

        e(PokerCategoryTabFragment pokerCategoryTabFragment, List<Long> list, e1 e1Var, RangeSlider rangeSlider) {
            this.f23782a = pokerCategoryTabFragment;
            this.f23783b = list;
            this.f23784c = e1Var;
            this.f23785d = rangeSlider;
        }

        public void a(int i10, int i11) {
            PokerCategoryTabFragment.i1(this.f23782a, this.f23783b.get(i10).longValue(), this.f23783b.get(i11).longValue(), this.f23784c, false, 8, (Object) null);
        }

        public void b() {
            x3 E0 = this.f23782a.Y;
            if (E0 != null) {
                E0.E(false);
            }
            PokerCategoryTabFragment pokerCategoryTabFragment = this.f23782a;
            pokerCategoryTabFragment.e1(pokerCategoryTabFragment.T, this.f23785d.getContext(), this.f23782a.P, this.f23782a.Q);
        }
    }

    public static final class f extends c0 {

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ PokerCategoryTabFragment f23786e;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        f(MfGridLayoutManager mfGridLayoutManager, PokerCategoryTabFragment pokerCategoryTabFragment) {
            super(30, mfGridLayoutManager);
            this.f23786e = pokerCategoryTabFragment;
        }

        public void b() {
            h0 G0 = this.f23786e.K;
            if (G0 != null) {
                c0 F0 = this.f23786e.O;
                G0.x0(F0 != null ? F0.a() : 30);
            }
        }
    }

    public static final class g extends MfPokerDelegate {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ PokerCategoryTabFragment f23787a;

        g(PokerCategoryTabFragment pokerCategoryTabFragment) {
            this.f23787a = pokerCategoryTabFragment;
        }

        public void H() {
            h0 G0 = this.f23787a.K;
            if (G0 != null) {
                G0.notifyDataSetChanged();
            }
        }

        public void i(int i10, @NotNull List<String> list, List<String> list2, boolean z10) {
            String B0;
            if (this.f23787a.isResumed() && (B0 = this.f23787a.T) != null) {
                q.p0(B0, i10, list, list2, z10);
            }
        }
    }

    private final boolean O0() {
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        boolean z14;
        boolean z15;
        boolean z16;
        boolean z17;
        for (JsonElement jsonElement : w1.H(MfLobbyService.n1().C0().get("pkr-branded-lobby-filter"))) {
            JsonArray n10 = w1.n(jsonElement, FirebaseAnalytics.Param.ITEMS);
            int r10 = w1.r(jsonElement, "filterMinOptions", 2);
            Iterator it = n10.iterator();
            int i10 = 0;
            while (true) {
                if (it.hasNext()) {
                    JsonObject u10 = w1.u((JsonElement) it.next(), "action");
                    if (Intrinsics.a("action-toggle-filter", w1.z(u10, "uuid"))) {
                        JsonObject u11 = w1.u(u10, "filterData");
                        int r11 = w1.r(u11, "filterType", -1);
                        String[] y10 = w1.y(u11, "filterValues");
                        ListProvider.Filter A = q.A();
                        if (A != null) {
                            if (r11 == 1) {
                                if (A.getTableVariantTypes() != null && A.getTableVariantTypes().size() > 1) {
                                    for (NGTableVariantTypes u12 : A.getTableVariantTypes()) {
                                        String u13 = e0.u(u12);
                                        if (y10 == null || !m.z(y10, u13)) {
                                            z13 = false;
                                        } else {
                                            z13 = true;
                                        }
                                        if (z13) {
                                            i10++;
                                        }
                                    }
                                }
                                if (A.getTableHasCapTypes() != null && A.getTableHasCapTypes().size() > 1) {
                                    for (NGTableHasCapTypes q10 : A.getTableHasCapTypes()) {
                                        String q11 = e0.q(q10);
                                        if (y10 == null || !m.z(y10, q11)) {
                                            z12 = false;
                                        } else {
                                            z12 = true;
                                        }
                                        if (z12) {
                                            i10++;
                                        }
                                    }
                                }
                                if (A.getTableHasAnteTypes() != null && A.getTableHasAnteTypes().size() > 1) {
                                    for (NGTableHasAnteTypes o10 : A.getTableHasAnteTypes()) {
                                        String o11 = e0.o(o10);
                                        if (y10 == null || !m.z(y10, o11)) {
                                            z11 = false;
                                        } else {
                                            z11 = true;
                                        }
                                        if (z11) {
                                            i10++;
                                        }
                                    }
                                }
                                if (A.getGameCategoryTypes() != null && A.getGameCategoryTypes().size() > 1) {
                                    for (PKRGameCategoryType e10 : A.getGameCategoryTypes()) {
                                        String e11 = e0.e(e10);
                                        if (y10 == null || !m.z(y10, e11)) {
                                            z10 = false;
                                        } else {
                                            z10 = true;
                                        }
                                        if (z10) {
                                            i10++;
                                        }
                                    }
                                }
                            } else if (r11 != 2) {
                                if (r11 != 3) {
                                    if (r11 != 4) {
                                        if ((r11 == 6 || r11 == 9) && A.getTournVariantTypes() != null && A.getTournVariantTypes().size() > 0) {
                                            for (NGTournVariantTypes l10 : A.getTournVariantTypes()) {
                                                String l11 = e0.l(l10);
                                                if (y10 == null || !m.z(y10, l11)) {
                                                    z17 = false;
                                                } else {
                                                    z17 = true;
                                                }
                                                if (z17) {
                                                    i10++;
                                                }
                                            }
                                        }
                                    } else if (A.getGameSpeeds() != null && A.getGameSpeeds().size() > 0) {
                                        for (NGTournSpeedTypes x10 : A.getGameSpeeds()) {
                                            String x11 = e0.x(x10);
                                            if (y10 == null || !m.z(y10, x11)) {
                                                z16 = false;
                                            } else {
                                                z16 = true;
                                            }
                                            if (z16) {
                                                i10++;
                                            }
                                        }
                                    }
                                } else if (A.getMaxTableSizeTypes() != null && A.getMaxTableSizeTypes().size() > 0) {
                                    for (NGMaxTableSizeTypes s10 : A.getMaxTableSizeTypes()) {
                                        String s11 = e0.s(s10);
                                        if (y10 == null || !m.z(y10, s11)) {
                                            z15 = false;
                                        } else {
                                            z15 = true;
                                        }
                                        if (z15) {
                                            i10++;
                                        }
                                    }
                                }
                            } else if (A.getGameTypes() != null && A.getGameTypes().size() > 0) {
                                for (PKRGameType j10 : A.getGameTypes()) {
                                    String j11 = e0.j(j10);
                                    if (y10 == null || !m.z(y10, j11)) {
                                        z14 = false;
                                    } else {
                                        z14 = true;
                                    }
                                    if (z14) {
                                        i10++;
                                    }
                                }
                            }
                        }
                        if (i10 >= r10) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    private final String R0() {
        String str = this.T;
        String str2 = Z0() ? "/suggested" : "";
        return str + str2;
    }

    /* access modifiers changed from: private */
    public final void T0(boolean z10) {
        RangeSlider rangeSlider;
        if (this.R) {
            r0 r0Var = this.Z;
            if (r0Var != null) {
                rangeSlider = r0Var.f20125n;
            } else {
                rangeSlider = null;
            }
            if (rangeSlider != null) {
                rangeSlider.setVisibility(0);
            }
            String str = this.T;
            if (str != null) {
                m1(str);
                l1(q.J(str));
            }
            k1(z10);
        }
    }

    /* access modifiers changed from: private */
    public final void V0(long j10, long j11, long j12, boolean z10, String str, String str2) {
        boolean z11;
        e1 e1Var;
        if (!this.R && (!Z0()) && ((long) MfLobbyService.n1().c3()) <= j10) {
            int i10 = 0;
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
            List<Long> P0 = P0(str, e1Var2, j11, j12);
            if (P0 != null && 3 < P0.size()) {
                ListProvider.Filter filter = q.f40310c.w().get(this.T);
                int size = P0.size() - 1;
                if (filter != null) {
                    int i11 = 0;
                    for (T next : P0) {
                        int i12 = i11 + 1;
                        if (i11 < 0) {
                            r.t();
                        }
                        long longValue = ((Number) next).longValue();
                        if (longValue == filter.getMinBuyIn()) {
                            i10 = i11;
                        } else if (longValue == filter.getMaxBuyIn()) {
                            size = i11;
                        }
                        i11 = i12;
                    }
                }
                W0(P0, e1Var2, i10, size);
                this.R = true;
            }
        }
    }

    private final void W0(List<Long> list, e1 e1Var, int i10, int i11) {
        RangeSlider rangeSlider;
        com.pokerstars.casinog.views.d dVar = com.pokerstars.casinog.views.d.f30691a;
        JsonObject jsonObject = this.I;
        if (jsonObject == null) {
            jsonObject = null;
        }
        Set<CharacterStyle> b02 = dVar.b0(w1.u(jsonObject, "label"));
        r0 r0Var = this.Z;
        if (r0Var != null && (rangeSlider = r0Var.f20125n) != null) {
            rangeSlider.setValueSeparator(p1.d(" - ", b02));
            rangeSlider.setThickness(3.0f);
            rangeSlider.setThumbsColor(0);
            rangeSlider.setThumb(h.f(rangeSlider.getResources(), k1.ic_pkr_thumb_padding, (Resources.Theme) null));
            rangeSlider.setStepsApart(2);
            rangeSlider.setMin(0);
            rangeSlider.setMax(list.size() - 1);
            rangeSlider.setStart(i10);
            rangeSlider.setEnd(i11);
            h1(list.get(i10).longValue(), list.get(i11).longValue(), e1Var, true);
            rangeSlider.setRangeChangeListener(new e(this, list, e1Var, rangeSlider));
            rangeSlider.g();
        }
    }

    /* access modifiers changed from: private */
    public final boolean X0() {
        String str;
        Bundle arguments = getArguments();
        if (arguments != null) {
            str = arguments.getString("ARG_PAGE_ID");
        } else {
            str = null;
        }
        if (Intrinsics.a(str, "sn.home-games-mtt") || Intrinsics.a(str, "sn.home-games-cash")) {
            return true;
        }
        return false;
    }

    private final boolean Y0() {
        String str;
        Bundle arguments = getArguments();
        if (arguments != null) {
            str = arguments.getString("ARG_PAGE_ID");
        } else {
            str = null;
        }
        return Intrinsics.a(str, "sn.home-games-clubs");
    }

    private final boolean Z0() {
        Bundle arguments = getArguments();
        return Intrinsics.a(arguments != null ? arguments.getString("ARG_PAGE_ID") : null, "suggested");
    }

    /* JADX WARNING: Removed duplicated region for block: B:17:0x0032  */
    /* JADX WARNING: Removed duplicated region for block: B:43:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final boolean a1(java.lang.String r7) {
        /*
            r6 = this;
            java.util.List<java.lang.String> r0 = f23772i0
            boolean r1 = r0 instanceof java.util.Collection
            r2 = 0
            r3 = 2
            r4 = 1
            r5 = 0
            if (r1 == 0) goto L_0x0012
            boolean r1 = r0.isEmpty()
            if (r1 == 0) goto L_0x0012
        L_0x0010:
            r0 = 0
            goto L_0x0030
        L_0x0012:
            java.util.Iterator r0 = r0.iterator()
        L_0x0016:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L_0x0010
            java.lang.Object r1 = r0.next()
            java.lang.String r1 = (java.lang.String) r1
            if (r7 == 0) goto L_0x002c
            boolean r1 = kotlin.text.r.R(r7, r1, r5, r3, r2)
            if (r1 != r4) goto L_0x002c
            r1 = 1
            goto L_0x002d
        L_0x002c:
            r1 = 0
        L_0x002d:
            if (r1 == 0) goto L_0x0016
            r0 = 1
        L_0x0030:
            if (r0 == 0) goto L_0x0061
            java.util.List<java.lang.String> r0 = f23773j0
            boolean r1 = r0 instanceof java.util.Collection
            if (r1 == 0) goto L_0x0040
            boolean r1 = r0.isEmpty()
            if (r1 == 0) goto L_0x0040
        L_0x003e:
            r7 = 0
            goto L_0x005e
        L_0x0040:
            java.util.Iterator r0 = r0.iterator()
        L_0x0044:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L_0x003e
            java.lang.Object r1 = r0.next()
            java.lang.String r1 = (java.lang.String) r1
            if (r7 == 0) goto L_0x005a
            boolean r1 = kotlin.text.r.A(r7, r1, r5, r3, r2)
            if (r1 != r4) goto L_0x005a
            r1 = 1
            goto L_0x005b
        L_0x005a:
            r1 = 0
        L_0x005b:
            if (r1 == 0) goto L_0x0044
            r7 = 1
        L_0x005e:
            if (r7 != 0) goto L_0x0061
            goto L_0x0062
        L_0x0061:
            r4 = 0
        L_0x0062:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.pokerstars.casinog.fragments.PokerCategoryTabFragment.a1(java.lang.String):boolean");
    }

    /* access modifiers changed from: private */
    public static final void b1(PokerCategoryTabFragment pokerCategoryTabFragment, View view) {
        x3 x3Var = pokerCategoryTabFragment.Y;
        if (x3Var != null) {
            x3Var.E(true);
        }
        pokerCategoryTabFragment.f1();
    }

    /* access modifiers changed from: private */
    public static final void c1(PokerCategoryTabFragment pokerCategoryTabFragment, View view) {
        sd.c.f28159a.q("filter");
        i.j().g(g3.m(), pokerCategoryTabFragment.S0(pokerCategoryTabFragment.T));
    }

    /* access modifiers changed from: private */
    public final void d1() {
        n1();
        MfLobbyService.n1().t2(false);
    }

    private final void g1() {
        String R0 = R0();
        if (Intrinsics.a(R0, "null")) {
            R0 = i0();
        }
        String str = R0;
        if (s.W(str, "poker-", false, 2, (Object) null)) {
            str = r.L(str, "poker-", "poker-" + "all-games-", false, 4, (Object) null);
        }
        sd.c.f28159a.C(str);
    }

    private final void h1(long j10, long j11, e1 e1Var, boolean z10) {
        JsonObject jsonObject;
        JsonObject jsonObject2;
        RangeSlider rangeSlider;
        JsonObject jsonObject3;
        JsonObject jsonObject4;
        this.P = j10;
        this.Q = j11;
        JsonObject jsonObject5 = this.I;
        if (jsonObject5 == null) {
            jsonObject = null;
        } else {
            jsonObject = jsonObject5;
        }
        CharSequence d10 = xa.a.d(this, "TXTCLI_Min", j10, e1Var, jsonObject, false, 16, (Object) null);
        JsonObject jsonObject6 = this.I;
        if (jsonObject6 == null) {
            jsonObject2 = null;
        } else {
            jsonObject2 = jsonObject6;
        }
        CharSequence d11 = xa.a.d(this, "TXTCLI_Max", j11, e1Var, jsonObject2, false, 16, (Object) null);
        r0 r0Var = this.Z;
        if (r0Var != null && (rangeSlider = r0Var.f20125n) != null) {
            JsonObject jsonObject7 = this.I;
            if (jsonObject7 == null) {
                jsonObject3 = null;
            } else {
                jsonObject3 = jsonObject7;
            }
            CharSequence q10 = q("Min", j10, e1Var, jsonObject3, true);
            JsonObject jsonObject8 = this.I;
            if (jsonObject8 == null) {
                jsonObject4 = null;
            } else {
                jsonObject4 = jsonObject8;
            }
            CharSequence q11 = q("Max", j11, e1Var, jsonObject4, true);
            if (!z10) {
                sd.c.f28159a.x("filterSliderRange", d.a.kBEInputType_range, q10 + " - " + q11);
            }
            rangeSlider.f(d10, d11);
        }
    }

    static /* synthetic */ void i1(PokerCategoryTabFragment pokerCategoryTabFragment, long j10, long j11, e1 e1Var, boolean z10, int i10, Object obj) {
        pokerCategoryTabFragment.h1(j10, j11, e1Var, (i10 & 8) != 0 ? false : z10);
    }

    private final void j1(boolean z10) {
        if (isResumed()) {
            if (this.S && z10) {
                if (q.f40310c.b0(R0())) {
                    h0 h0Var = this.K;
                    if (h0Var != null) {
                        h0Var.z0((ListProvider.Filter) null, 0);
                    }
                } else {
                    h0 h0Var2 = this.K;
                    if (h0Var2 != null) {
                        h0Var2.y0((ListProvider.Filter) null);
                    }
                }
                this.R = false;
                this.S = false;
            }
            h0 h0Var3 = this.K;
            if (h0Var3 != null) {
                h0Var3.C0(z10, false);
            }
        }
    }

    /* access modifiers changed from: private */
    public final void k1(boolean z10) {
        int i10;
        r0 r0Var = this.Z;
        if (r0Var != null) {
            RangeSlider rangeSlider = r0Var.f20125n;
            int i11 = 0;
            if (this.R) {
                i10 = 0;
            } else {
                i10 = 8;
            }
            rangeSlider.setVisibility(i10);
            if (!z10) {
                r0Var.f20115d.setVisibility(8);
            } else if (!Y0() && a1(this.T)) {
                r0Var.f20115d.setVisibility(0);
                String str = this.T;
                if (str == null) {
                    str = "FakeNoCategory";
                }
                boolean J = q.J(str);
                Button button = r0Var.f20113b;
                if (!J) {
                    i11 = 8;
                }
                button.setVisibility(i11);
                l1(J);
            }
        }
    }

    private final void l1(boolean z10) {
        ae.e eVar;
        View view;
        r0 r0Var = this.Z;
        if (r0Var != null && (eVar = r0Var.f20121j) != null && (view = eVar.f19390b) != null) {
            view.setSelected(z10);
            if (view instanceof ImageViewWithNudge) {
                ((ImageViewWithNudge) view).setNudgeVisible(z10);
            }
        }
    }

    private final void m1(String str) {
        q.h0(str);
        q.H(str);
        boolean a12 = a1(str);
        r0 r0Var = this.Z;
        if (r0Var != null) {
            int i10 = 8;
            if (a12) {
                r0Var.f20122k.setVisibility(0);
                View view = r0Var.f20121j.f19390b;
                if (O0()) {
                    i10 = 0;
                }
                view.setVisibility(i10);
                r0Var.f20122k.removeAllViews();
                int i11 = 0;
                for (Object next : w1.H(MfLobbyService.n1().C0().get("pkr-branded-lobby-category-filter"))) {
                    int i12 = i11 + 1;
                    if (i11 < 0) {
                        r.t();
                    }
                    JsonObject L2 = w1.L((JsonElement) next);
                    if (ag.g.c(L2.get("visibility"), false, 2, (Object) null)) {
                        String O2 = w1.O(L2.get(TtmlNode.TAG_STYLE), "");
                        i.a aVar = ze.i.f40865a;
                        o d10 = aVar.d(w1.O(L2.get("uuid"), StyleConstants.SystemFontNames.DEFAULT), O2, r0Var.f20122k, this);
                        aVar.a(d10, L2, i11);
                        d10.itemView.setId(View.generateViewId());
                        this.f23777g0.add(d10);
                        r0Var.f20122k.addView(d10.itemView, i11);
                    }
                    i11 = i12;
                }
                return;
            }
            r0Var.f20121j.f19390b.setVisibility(8);
            r0Var.f20122k.setVisibility(8);
        }
    }

    private final void n1() {
        x3 x3Var = this.Y;
        if (x3Var != null) {
            x3Var.E(false);
        }
        r0 r0Var = this.Z;
        if (r0Var == null) {
            return;
        }
        if (!vf.e.f40132a.g()) {
            r0Var.f20120i.setVisibility(0);
            r0Var.f20119h.setText(Translation.translate("TXTMOB_You_have_no_clubs_associated_w_ELL_1"));
            r0Var.f20118g.setVisibility(8);
            return;
        }
        r0Var.f20120i.setVisibility(8);
    }

    public List<Long> P0(String str, @NotNull e1 e1Var, long j10, long j11) {
        return xa.a.a(this, str, e1Var, j10, j11);
    }

    public /* synthetic */ void Q0() {
        h4.a(this);
    }

    @NotNull
    public JsonObject S0(String str) {
        return xa.a.b(this, str);
    }

    public final void U0(@NotNull String str, boolean z10) {
        int i10;
        JsonObject jsonObject;
        boolean z11;
        BigInteger bigInteger;
        String string;
        String str2 = str;
        d dVar = new d(this, z10);
        q qVar = q.f40310c;
        if (!qVar.b0(str2)) {
            i10 = 30;
        } else {
            i10 = 0;
        }
        JsonObject jsonObject2 = this.I;
        if (jsonObject2 == null) {
            jsonObject = null;
        } else {
            jsonObject = jsonObject2;
        }
        if (getLifecycle().b() == m.b.RESUMED) {
            z11 = true;
        } else {
            z11 = false;
        }
        Bundle arguments = getArguments();
        if (arguments == null || (string = arguments.getString("TOURN_ID")) == null) {
            bigInteger = null;
        } else {
            bigInteger = p.l(string);
        }
        h0 h0Var = r1;
        h0 h0Var2 = new h0(str, i10, jsonObject, (oe.d) null, z11, dVar, bigInteger, (Lobby.WizardRequestData) null, (VectorString) null, (Integer) null, (JsonArray) null, 1920, (DefaultConstructorMarker) null);
        this.K = h0Var;
        qVar.W(str2, this.f23776f0);
    }

    public final void e1(String str, Context context, long j10, long j11) {
        if (str != null) {
            q.g0(str, j10, j11, false);
        }
        h0 h0Var = this.K;
        if (h0Var != null) {
            h0Var.y0(q.f40310c.w().get(str));
        }
    }

    public final void f1() {
        String str = this.T;
        if (str != null) {
            l1(false);
            q.Y(str);
            e1(this.T, getContext(), this.P, this.Q);
        }
    }

    @NotNull
    public String i0() {
        String string;
        String string2;
        Bundle arguments = getArguments();
        if (!(arguments == null || (string2 = arguments.getString("ARG_CATEGORY_ID")) == null)) {
            String str = "sn.all-games-" + string2;
            if (str != null) {
                return str;
            }
        }
        Bundle arguments2 = getArguments();
        if (arguments2 == null || (string = arguments2.getString("ARG_PAGE_ID")) == null) {
            return "sn.gai.dontsend";
        }
        return string;
    }

    public void onConfigurationChanged(@NotNull Configuration configuration) {
        RecyclerView.p pVar;
        RecyclerView recyclerView;
        super.onConfigurationChanged(configuration);
        if (getLifecycle().b() == m.b.RESUMED) {
            int j10 = g0.j(getResources());
            r0 r0Var = this.Z;
            GridLayoutManager gridLayoutManager = null;
            if (r0Var == null || (recyclerView = r0Var.f20123l) == null) {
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
        this.T = str;
        this.I = w1.L(y7.e().h("poker-category-tab-style"));
        getLifecycle().a(this);
    }

    @NotNull
    public View onCreateView(@NotNull LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        r0 c10 = r0.c(layoutInflater, viewGroup, false);
        this.Z = c10;
        ConstraintLayout b10 = c10.b();
        x3 x3Var = new x3("sn.gai.dontsend", (b4) null, 2, (DefaultConstructorMarker) null);
        this.Y = x3Var;
        x3Var.x(b10, getLayoutInflater(), bundle);
        return b10;
    }

    public void onDestroy() {
        String str = this.T;
        if (str != null) {
            q.n(str);
        }
        this.f23775a0 = null;
        x3 x3Var = this.Y;
        if (x3Var != null) {
            x3Var.z();
        }
        super.onDestroy();
    }

    public void onDestroyView() {
        MfPokerDelegate mfPokerDelegate = this.X;
        if (mfPokerDelegate != null) {
            mfPokerDelegate.b();
        }
        this.X = null;
        q.f40310c.q0(this.T, this.f23776f0);
        h0 h0Var = this.K;
        if (h0Var != null) {
            h0Var.i0();
        }
        this.K = null;
        this.Z = null;
        super.onDestroyView();
    }

    @f0(m.a.ON_ANY)
    public final void onLifecycleEvent() {
        j1(getLifecycle().b() == m.b.RESUMED);
    }

    public void onPause() {
        super.onPause();
        x3 x3Var = this.Y;
        if (x3Var != null) {
            x3Var.E(false);
        }
    }

    public void onResume() {
        HomeGamesProvider e10;
        super.onResume();
        if (Y0() && (e10 = vf.e.f40132a.e(this.f23775a0)) != null) {
            e10.requestUserClubs();
        }
        g1();
        Q0();
    }

    public void onSaveInstanceState(@NotNull Bundle bundle) {
        String str = this.T;
        if (str == null) {
            str = "FakeNoCategory";
        }
        bundle.putBoolean("IS_ROTATED_AND_FILTERING", q.J(str));
        super.onSaveInstanceState(bundle);
    }

    public void onViewCreated(@NotNull View view, Bundle bundle) {
        int i10;
        boolean z10;
        super.onViewCreated(view, bundle);
        r0 r0Var = this.Z;
        if (r0Var != null) {
            String R0 = R0();
            if (Y0()) {
                List<HomeGamesProvider.HgClubInfo> d10 = vf.e.f40132a.d();
                f23774k0 = d10;
                this.L = new nd.m(d10);
                n1();
            } else {
                if (bundle != null) {
                    z10 = bundle.getBoolean("IS_ROTATED_AND_FILTERING", false);
                } else {
                    z10 = false;
                }
                U0(R0, z10);
            }
            JsonObject jsonObject = this.I;
            JsonObject jsonObject2 = null;
            if (jsonObject == null) {
                jsonObject = null;
            }
            int[] g02 = com.pokerstars.casinog.views.d.g0(w1.O(w1.L(w1.u(jsonObject, "collection")).get("gap"), SessionDescription.SUPPORTED_SDP_VERSION));
            MfGridLayoutManager mfGridLayoutManager = new MfGridLayoutManager(getActivity(), g0.j(getResources()));
            r0Var.f20123l.setLayoutManager(mfGridLayoutManager);
            RecyclerView.m itemAnimator = r0Var.f20123l.getItemAnimator();
            if (itemAnimator instanceof v) {
                ((v) itemAnimator).Q(false);
            }
            RecyclerView recyclerView = r0Var.f20123l;
            RecyclerView.h hVar = this.L;
            if (hVar == null) {
                hVar = this.K;
            }
            recyclerView.setAdapter(hVar);
            RecyclerView recyclerView2 = r0Var.f20123l;
            if (g0.F()) {
                i10 = 30;
            } else {
                i10 = 10;
            }
            recyclerView2.setItemViewCacheSize(i10);
            r0Var.f20123l.setHasFixedSize(true);
            r0Var.f20123l.addItemDecoration(new qd.d(Arrays.copyOf(g02, g02.length)));
            r0Var.f20113b.setOnClickListener(new va(this));
            f fVar = new f(mfGridLayoutManager, this);
            r0Var.f20123l.addOnScrollListener(fVar);
            this.O = fVar;
            r0Var.f20121j.f19390b.setOnClickListener(new wa(this));
            this.X = new g(this);
            JsonObject jsonObject3 = this.I;
            if (jsonObject3 != null) {
                jsonObject2 = jsonObject3;
            }
            com.pokerstars.casinog.views.d.K(view, jsonObject2);
        }
    }

    @NotNull
    public CharSequence q(@NotNull String str, long j10, @NotNull e1 e1Var, @NotNull JsonObject jsonObject, boolean z10) {
        return xa.a.c(this, str, j10, e1Var, jsonObject, z10);
    }
}
