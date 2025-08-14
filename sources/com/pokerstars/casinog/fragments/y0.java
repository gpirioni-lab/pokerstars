package com.pokerstars.casinog.fragments;

import ae.c1;
import android.annotation.SuppressLint;
import android.app.Dialog;
import android.graphics.Point;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.s;
import androidx.recyclerview.widget.RecyclerView;
import com.pokerstars.casinog.fragments.c7;
import com.pokerstars.casinog.views.MfLinearLayoutManager;
import com.pokerstars.mf.MfPokerDelegate;
import com.pokerstars.mf.d8;
import com.pokerstars.mf.g3;
import com.pokerstars.mf.q3;
import com.pokerstars.mf.t6;
import com.pokerstars.mf.w1;
import com.pokerstars.mf.y7;
import com.pokerstars.mf.z2;
import com.pokerstars.mpbba.api.FragmentDelegate;
import com.pokerstars.mpbba.api.FragmentTagDelegate;
import com.pokerstars.mpbba.api.NavigationBarDelegate;
import com.pokerstars.mpbba.api.Navigator;
import com.pokerstars.mpbba.api.components.MessageBoxFragment;
import com.pokerstars.mppoker.BuyInProvider;
import com.pokerstars.mppoker.Error;
import com.pokerstars.mppoker.GameItem;
import com.pokerstars.mppoker.GameManager;
import com.pokerstars.mppoker.ListProvider;
import com.pokerstars.mppoker.Lobby;
import com.pokerstars.mppoker.PKRGameItemType;
import com.pokerstars.mppoker.PKRTableBuyInType;
import com.pokerstars.mppoker.PKRTileListType;
import com.pokerstars.mpsrv.Configuration;
import com.pokerstars.mpsrv.mpsrvConstants;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ld.f0;
import nd.h0;
import nd.o;
import org.jetbrains.annotations.NotNull;
import pd.a;
import vf.k0;
import vf.q;
import vf.r0;
import we.g0;

public final class y0 extends p implements NavigationBarDelegate, k0.a, FragmentDelegate, FragmentTagDelegate {
    @NotNull
    public static final a Z = new a((DefaultConstructorMarker) null);
    private c1 K;
    private pd.a L;
    private o O;
    private o P;
    private MfPokerDelegate Q;
    /* access modifiers changed from: private */
    public d8 R;
    /* access modifiers changed from: private */
    public BuyInProvider S;
    /* access modifiers changed from: private */
    @NotNull
    public final List<le.h> T = new ArrayList();
    /* access modifiers changed from: private */
    @NotNull
    public final List<le.h> X = new ArrayList();
    private ListProvider Y = new c(this, PKRTileListType.PKRL_CurrentlyPlaying_All);

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final y0 a() {
            return new y0();
        }
    }

    public static final class b extends t6 {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ y0 f24754a;

        b(y0 y0Var) {
            this.f24754a = y0Var;
        }

        public void J() {
            this.f24754a.dismissAllowingStateLoss();
        }
    }

    public static final class c extends ListProvider {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ y0 f24755a;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        c(y0 y0Var, PKRTileListType pKRTileListType) {
            super(pKRTileListType);
            this.f24755a = y0Var;
        }

        public void onItemsReloaded(long j10, @NotNull ListProvider.ItemListInfo itemListInfo) {
            boolean z10;
            long j11;
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            long itemsCount = getItemsCount();
            long j12 = 0;
            long j13 = 0;
            while (j13 < itemsCount) {
                GameItem gameItem = getGameItem(j13);
                String tableDesc = getTableDesc(j13);
                boolean z11 = false;
                if (GameManager.findGame(tableDesc, false) > j12) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (!z10) {
                    if (gameItem.getBuyInType() == PKRTableBuyInType.PKRTBT_SeatFinder && gameItem.getEntrants() < ((long) gameItem.getMinPerTable())) {
                        z11 = true;
                    }
                    if (!this.f24755a.b1(gameItem) || z11) {
                        j11 = itemsCount;
                        arrayList.add(new le.h(tableDesc, new vf.f(j13, gameItem, (BuyInProvider) null, 4, (DefaultConstructorMarker) null)));
                    } else {
                        j11 = itemsCount;
                        arrayList2.add(new le.h(tableDesc, new vf.f(j13, gameItem, (BuyInProvider) null, 4, (DefaultConstructorMarker) null)));
                    }
                } else {
                    j11 = itemsCount;
                }
                j13++;
                itemsCount = j11;
                j12 = 0;
            }
            this.f24755a.X.clear();
            this.f24755a.X.addAll(this.f24755a.j1(arrayList));
            this.f24755a.T.clear();
            this.f24755a.T.addAll(arrayList2);
            y0 y0Var = this.f24755a;
            y0Var.l1(y0Var.X, this.f24755a.T);
        }
    }

    public static final class d implements o.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ y0 f24756a;

        d(y0 y0Var) {
            this.f24756a = y0Var;
        }

        public void a(@NotNull String str, @NotNull vf.f fVar, boolean z10, boolean z11) {
            if (z10 || z11) {
                sd.c.f28159a.q("unregister");
                this.f24756a.W0(str, z11);
                return;
            }
            sd.c.f28159a.q("takeASeat");
            this.f24756a.i1(fVar, str);
            if ((fVar.m() == PKRGameItemType.PKRIT_SpinAndGo && fVar.j() >= fVar.B()) || fVar.m() != PKRGameItemType.PKRIT_SitAndGo) {
                this.f24756a.dismissAllowingStateLoss();
            }
        }
    }

    public static final class e implements a.e {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ y0 f24757a;

        e(y0 y0Var) {
            this.f24757a = y0Var;
        }

        public void a(int i10) {
            k0.e0(i10, false, 2, (Object) null);
            this.f24757a.dismissAllowingStateLoss();
            c7.a aVar = c7.f23898j0;
            if (!aVar.b()) {
                g3.D(aVar.d(Integer.valueOf(i10)), Navigator.AnimationType.DEFAULT, (Navigator.OnCompletedListener) null);
            }
        }
    }

    public static final class f implements o.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ y0 f24758a;

        f(y0 y0Var) {
            this.f24758a = y0Var;
        }

        public void a(@NotNull String str, @NotNull vf.f fVar, boolean z10, boolean z11) {
            sd.c.f28159a.q("unregister");
            this.f24758a.W0(str, z11);
        }
    }

    public static final class g extends MfPokerDelegate {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ y0 f24759a;

        public static final class a extends BuyInProvider {
            a(String str) {
                super(str);
            }

            public void onInfoUpdated() {
                leave();
            }
        }

        public static final class b extends d8 {

            /* renamed from: b  reason: collision with root package name */
            final /* synthetic */ String f24760b;

            /* renamed from: c  reason: collision with root package name */
            final /* synthetic */ y0 f24761c;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            b(String str, y0 y0Var) {
                super(str);
                this.f24760b = str;
                this.f24761c = y0Var;
            }

            public void d() {
                r0.f40477a.y3(this.f24760b);
                this.f24761c.Z0();
            }

            public void m(@NotNull Error error) {
                a();
            }

            public void n(long j10) {
                this.f24761c.Z0();
                a();
            }
        }

        g(y0 y0Var) {
            this.f24759a = y0Var;
        }

        public void E(long j10, @NotNull String str) {
            this.f24759a.S = new a(str);
        }

        public void F(long j10, @NotNull String str) {
            y0 y0Var = this.f24759a;
            y0Var.R = new b(str, y0Var);
        }

        public void f(@NotNull q3 q3Var, long j10) {
            if (Intrinsics.a(q3Var.a(), "currentlyplaying_all")) {
                this.f24759a.Z0();
            }
        }
    }

    public static final class h<T> implements Comparator {
        public final int compare(T t10, T t11) {
            return b.a(Long.valueOf(((le.h) t10).a().O()), Long.valueOf(((le.h) t11).a().O()));
        }
    }

    public y0() {
        Z0();
    }

    private final void T0() {
        c1 c1Var = this.K;
        TextView textView = c1Var != null ? c1Var.f19304k : null;
        if (textView != null) {
            textView.setText(k0.A().size() == 1 ? z2.r("TXTMOB_Active_Game", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null) : z2.r("TXTMOB_N0_Active_Games", String.valueOf(k0.A().size()), (String) null, (String) null, (String) null, (String) null, 60, (Object) null));
        }
    }

    private final void U0() {
        MfPokerDelegate mfPokerDelegate = this.Q;
        if (mfPokerDelegate != null) {
            mfPokerDelegate.b();
        }
        this.Q = null;
        d8 d8Var = this.R;
        if (d8Var != null) {
            d8Var.a();
        }
        this.R = null;
        BuyInProvider buyInProvider = this.S;
        if (buyInProvider != null) {
            buyInProvider.delete();
        }
        this.S = null;
        k0.T(this);
        ListProvider listProvider = this.Y;
        if (listProvider != null) {
            listProvider.delete();
        }
        this.Y = null;
    }

    /* access modifiers changed from: private */
    public static final void V0(y0 y0Var) {
        g3.h(y0Var, Navigator.AnimationType.SYMMETRIC, (Navigator.OnCompletedListener) null, 4, (Object) null);
    }

    /* access modifiers changed from: private */
    public final void W0(String str, boolean z10) {
        String str2;
        MessageBoxFragment.AlertScreenButton alertScreenButton = new MessageBoxFragment.AlertScreenButton(z2.r("TXTCLI_Unregister", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null), "unregister", new w0(str));
        MessageBoxFragment.AlertScreenButton alertScreenButton2 = new MessageBoxFragment.AlertScreenButton(z2.r("TXTCLI_Cancel", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null), mpsrvConstants.PYRBEButtonNameCancel, new x0());
        ArrayList arrayList = new ArrayList();
        arrayList.add(alertScreenButton);
        arrayList.add(alertScreenButton2);
        if (z10) {
            str2 = "TXTCLI_Unjoin_Waiting_List";
        } else {
            str2 = "TXTCLI_Unregister_for_the_currently_s_ELL";
        }
        g3.A(new MessageBoxFragment().init(z2.r("TXTCLI_Unregister", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null), z2.r(str2, (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null), (List<MessageBoxFragment.AlertScreenButton>) arrayList, ""), this, Navigator.DialogPriority.TOP, Navigator.AnimationType.FADE_IN_OUT, (Navigator.OnCompletedListener) null);
    }

    /* access modifiers changed from: private */
    public static final void X0(String str) {
        Lobby.openGame(str);
    }

    /* access modifiers changed from: private */
    public static final void Y0() {
    }

    /* access modifiers changed from: private */
    public final void Z0() {
        ListProvider listProvider = this.Y;
        if (listProvider != null) {
            listProvider.requestItems(Long.MAX_VALUE);
        }
    }

    private final boolean a1() {
        return (this.T.isEmpty() ^ true) || (this.X.isEmpty() ^ true) || (k0.A().isEmpty() ^ true);
    }

    /* access modifiers changed from: private */
    public final boolean b1(GameItem gameItem) {
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        boolean z14;
        long startTime = gameItem.getStartTime();
        if (gameItem.getType() == PKRGameItemType.PKRIT_SitAndGo) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (gameItem.getType() == PKRGameItemType.PKRIT_SpinAndGo) {
            z11 = true;
        } else {
            z11 = false;
        }
        if (startTime > 0) {
            z12 = true;
        } else {
            z12 = false;
        }
        if (!z10 || z12 || gameItem.getEntrants() < gameItem.getMinPlayers()) {
            z13 = false;
        } else {
            z13 = true;
        }
        if (!z12 || startTime >= Configuration.getServerTime()) {
            z14 = false;
        } else {
            z14 = true;
        }
        if (z11 || z14 || z13) {
            return true;
        }
        return false;
    }

    @NotNull
    public static final y0 c1() {
        return Z.a();
    }

    /* access modifiers changed from: private */
    public static final void d1(RecyclerView recyclerView, int i10) {
        RecyclerView.h adapter = recyclerView.getAdapter();
        if (adapter != null) {
            adapter.notifyItemChanged(i10);
        }
    }

    /* access modifiers changed from: private */
    public static final void e1(RecyclerView recyclerView, int i10) {
        RecyclerView.h adapter = recyclerView.getAdapter();
        if (adapter != null) {
            adapter.notifyItemChanged(i10);
        }
    }

    /* access modifiers changed from: private */
    public static final void f1(RecyclerView recyclerView, y0 y0Var, c1 c1Var, int i10) {
        RecyclerView.h adapter = recyclerView.getAdapter();
        if (adapter != null) {
            adapter.notifyItemRemoved(i10);
            adapter.notifyItemRangeChanged(i10, adapter.getItemCount());
        }
        y0Var.T0();
        y0Var.k1(c1Var.f19297d, k0.A().size());
    }

    /* access modifiers changed from: private */
    public static final void g1(y0 y0Var, RecyclerView recyclerView, c1 c1Var, int i10) {
        y0Var.T0();
        RecyclerView.h adapter = recyclerView.getAdapter();
        if (adapter != null) {
            adapter.notifyItemInserted(i10);
            adapter.notifyItemRangeChanged(i10, adapter.getItemCount());
        }
        y0Var.k1(c1Var.f19297d, k0.A().size());
    }

    /* access modifiers changed from: private */
    public static final void h1(y0 y0Var, View view) {
        sd.c.f28159a.q("close");
        y0Var.dismissAllowingStateLoss();
    }

    /* access modifiers changed from: private */
    public final void i1(vf.f fVar, String str) {
        long j10;
        if (h0.K.d(fVar.X(), q3.f31551j.a("currentlyplaying_all"))) {
            String D = fVar.D();
            if (D != null) {
                sd.c cVar = sd.c.f28159a;
                cVar.s(D, cVar.e(fVar.G().intValue()));
            }
            ListProvider listProvider = this.Y;
            if (listProvider != null) {
                j10 = listProvider.openItem(fVar.r());
            } else {
                j10 = 0;
            }
            q.f40310c.l0(fVar, j10);
        }
    }

    /* access modifiers changed from: private */
    public final List<le.h> j1(List<le.h> list) {
        if (list.size() > 1) {
            v.y(list, new h());
        }
        return list;
    }

    private final void k1(View view, int i10) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (i10 > 0) {
            layoutParams.height = -2;
            layoutParams.width = -1;
            view.setLayoutParams(layoutParams);
            return;
        }
        layoutParams.height = 0;
        layoutParams.width = 0;
        view.setLayoutParams(layoutParams);
    }

    /* access modifiers changed from: private */
    public final void l1(List<le.h> list, List<le.h> list2) {
        c1 c1Var = this.K;
        if (c1Var != null) {
            RecyclerView recyclerView = c1Var.f19301h;
            recyclerView.post(new t0(this, c1Var, list, list2, c1Var.f19302i, recyclerView));
        }
    }

    /* access modifiers changed from: private */
    public static final void m1(y0 y0Var, c1 c1Var, List list, List list2, RecyclerView recyclerView, RecyclerView recyclerView2) {
        y0Var.k1(c1Var.f19299f, list.size());
        y0Var.k1(c1Var.f19298e, list2.size());
        o oVar = y0Var.O;
        if (oVar != null) {
            oVar.M(list2);
        }
        o oVar2 = y0Var.P;
        if (oVar2 != null) {
            oVar2.M(list);
        }
        recyclerView.invalidate();
        recyclerView2.invalidate();
        if (!y0Var.a1()) {
            y0Var.dismissAllowingStateLoss();
        }
    }

    public void C(int i10, @NotNull vf.b bVar, boolean z10) {
        c1 c1Var = this.K;
        if (c1Var != null) {
            RecyclerView recyclerView = c1Var.f19300g;
            recyclerView.post(new p0(recyclerView, this, c1Var, i10));
        }
        Z0();
    }

    public void D(int i10, int i11, boolean z10) {
        k0.a.C0702a.o(this, i10, i11, z10);
    }

    public void G() {
        k0.a.C0702a.b(this);
    }

    public void J(long j10) {
        k0.a.C0702a.g(this, j10);
    }

    public void K(long j10) {
        k0.a.C0702a.j(this, j10);
    }

    public void L() {
        k0.a.C0702a.p(this);
    }

    public void S() {
        k0.a.C0702a.n(this);
    }

    public void T(long j10, @NotNull GameManager.Message message) {
        k0.a.C0702a.y(this, j10, message);
    }

    public void V(int i10) {
        k0.a.C0702a.v(this, i10);
    }

    public void W() {
        k0.a.C0702a.t(this);
    }

    public void X() {
        k0.a.C0702a.c(this);
    }

    public void Z(int i10, boolean z10) {
        c1 c1Var = this.K;
        if (c1Var != null) {
            RecyclerView recyclerView = c1Var.f19300g;
            recyclerView.post(new q0(recyclerView, i10));
        }
    }

    public /* synthetic */ void computeMinimumSizes(Point point) {
        com.pokerstars.mpbba.api.b.a(this, point);
    }

    public void d0(@NotNull vf.b bVar, int i10) {
        c1 c1Var = this.K;
        if (c1Var != null) {
            RecyclerView recyclerView = c1Var.f19300g;
            recyclerView.post(new u0(this, recyclerView, c1Var, i10));
        }
        Z0();
        k0.e0(i10, false, 2, (Object) null);
        dismissAllowingStateLoss();
    }

    public void dismissAllowingStateLoss() {
        f0.M.postDelayed(new v0(this), 100);
    }

    public /* synthetic */ boolean forceDialogPresentationOfChildren() {
        return com.pokerstars.mpbba.api.b.b(this);
    }

    public /* synthetic */ Fragment getDrawerFragment(FragmentDelegate.DrawerType drawerType) {
        return com.pokerstars.mpbba.api.b.c(this, drawerType);
    }

    public /* synthetic */ List getLeftButtons() {
        return com.pokerstars.mpbba.api.e.a(this);
    }

    public /* synthetic */ NavigationBarDelegate getNavigationBarDelegate() {
        return com.pokerstars.mpbba.api.b.d(this);
    }

    public /* synthetic */ float getRequestedMinimumHeightPercent() {
        return com.pokerstars.mpbba.api.b.e(this);
    }

    public /* synthetic */ float getRequestedMinimumWidthPercent() {
        return com.pokerstars.mpbba.api.b.f(this);
    }

    public /* synthetic */ List getRightButtons() {
        return com.pokerstars.mpbba.api.e.b(this);
    }

    @NotNull
    public String getScreenName() {
        return "sn.games.control.center";
    }

    public /* synthetic */ FragmentDelegate.ScreenOrientation getScreenOrientation() {
        return com.pokerstars.mpbba.api.b.g(this);
    }

    public /* synthetic */ Class getStateToFinishOnDismiss() {
        return com.pokerstars.mpbba.api.g.a(this);
    }

    public /* synthetic */ String getStyleName() {
        return com.pokerstars.mpbba.api.b.h(this);
    }

    @NotNull
    public String getTitleText() {
        return z2.r("TXTMOB_Games_Control_Center", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null);
    }

    public /* synthetic */ View getTitleView() {
        return com.pokerstars.mpbba.api.e.d(this);
    }

    @NotNull
    public String getUniqueCustomFragmentTag() {
        return "GamesControlCenter";
    }

    public void h0(long j10) {
        k0.a.C0702a.r(this, j10);
    }

    public /* synthetic */ boolean isTabBarVisible() {
        return com.pokerstars.mpbba.api.b.i(this);
    }

    public void j0(@NotNull vf.b bVar) {
        k0.a.C0702a.m(this, bVar);
    }

    public void k0() {
        k0.a.C0702a.w(this);
    }

    public void n0(@NotNull String str) {
        k0.a.C0702a.k(this, str);
    }

    public void o0() {
        k0.a.C0702a.a(this);
    }

    public /* synthetic */ boolean onBackPressed() {
        return com.pokerstars.mpbba.api.b.j(this);
    }

    public void onCreate(Bundle bundle) {
        Window window;
        super.onCreate(bundle);
        s activity = getActivity();
        if (activity != null && (window = activity.getWindow()) != null) {
            window.setSoftInputMode(4);
        }
    }

    @NotNull
    public Dialog onCreateDialog(Bundle bundle) {
        Dialog onCreateDialog = super.onCreateDialog(bundle);
        setCancelable(false);
        return onCreateDialog;
    }

    @NotNull
    @SuppressLint({"ClickableViewAccessibility"})
    public View onCreateView(@NotNull LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        c1 c10 = c1.c(layoutInflater, viewGroup, false);
        this.K = c10;
        return c10.b();
    }

    public void onDestroyView() {
        U0();
        this.K = null;
        super.onDestroyView();
    }

    public void onFocusChanged(@NotNull Fragment fragment, boolean z10) {
        k0.a.C0702a.d(this, fragment, z10);
    }

    public void onFragmentFocusChanged(boolean z10) {
        if (z10) {
            sd.a.h(getScreenName());
        }
    }

    public /* synthetic */ void onNavigationElementsUpdated() {
        com.pokerstars.mpbba.api.b.l(this);
    }

    public void onResume() {
        Dialog dialog;
        Window window;
        super.onResume();
        if (!g0.F() && (dialog = getDialog()) != null && (window = dialog.getWindow()) != null) {
            window.setLayout(-1, -1);
        }
    }

    public void onViewCreated(@NotNull View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        com.pokerstars.casinog.views.d.K(view, w1.L(y7.e().h("@control-center-style")));
        c1 c1Var = this.K;
        if (c1Var != null) {
            c1Var.f19295b.setOnClickListener(new r0(this));
            c1Var.f19306m.setText(getTitleText());
            c1Var.f19305l.setText(z2.r("TXTMOB_Open_Games", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null));
            c1Var.f19307n.setText(z2.r("TXTMOB_Upcoming_Games", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null));
            this.O = new o(new d(this), false, 2, (DefaultConstructorMarker) null);
            k1(c1Var.f19298e, this.T.size());
            RecyclerView recyclerView = c1Var.f19301h;
            recyclerView.setLayoutManager(new MfLinearLayoutManager(recyclerView.getContext()));
            o oVar = this.O;
            if (oVar != null) {
                oVar.M(this.T);
            }
            recyclerView.setAdapter(this.O);
            this.L = new pd.a(k0.A(), a.C0415a.GameButtonControlCenter, new e(this));
            k1(c1Var.f19297d, k0.A().size());
            T0();
            RecyclerView recyclerView2 = c1Var.f19300g;
            recyclerView2.setLayoutManager(new MfLinearLayoutManager(recyclerView2.getContext()));
            recyclerView2.setAdapter(this.L);
            this.P = new o(new f(this), true);
            k1(c1Var.f19299f, this.X.size());
            RecyclerView recyclerView3 = c1Var.f19302i;
            recyclerView3.setLayoutManager(new MfLinearLayoutManager(recyclerView3.getContext()));
            o oVar2 = this.P;
            if (oVar2 != null) {
                oVar2.M(this.X);
            }
            recyclerView3.setAdapter(this.P);
        }
        this.Q = new g(this);
        k0.h(this);
        Z0();
    }

    public void p0(long j10, @NotNull GameManager.Message message) {
        k0.a.C0702a.q(this, j10, message);
    }

    public void s0() {
        k0.a.C0702a.x(this);
    }

    public /* synthetic */ boolean shouldClose() {
        return com.pokerstars.mpbba.api.b.m(this);
    }

    public /* synthetic */ boolean showBackButtonInsteadOfLeftDrawerIcon() {
        return com.pokerstars.mpbba.api.b.n(this);
    }

    public /* synthetic */ boolean showLeftBackButton() {
        return com.pokerstars.mpbba.api.b.o(this);
    }

    public void t0(boolean z10) {
        k0.a.C0702a.u(this, z10);
    }

    public /* synthetic */ boolean useParentForDeepLink() {
        return com.pokerstars.mpbba.api.b.p(this);
    }

    public void w0() {
        k0.a.C0702a.s(this);
    }

    public void x() {
        k0.a.C0702a.l(this);
    }

    /* access modifiers changed from: protected */
    @NotNull
    public t6 y0() {
        return new b(this);
    }

    public void z(int i10) {
        c1 c1Var = this.K;
        if (c1Var != null) {
            RecyclerView recyclerView = c1Var.f19300g;
            recyclerView.post(new s0(recyclerView, i10));
        }
    }
}
