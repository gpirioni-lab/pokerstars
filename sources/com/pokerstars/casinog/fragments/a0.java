package com.pokerstars.casinog.fragments;

import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.x0;
import androidx.lifecycle.a1;
import androidx.lifecycle.b1;
import androidx.lifecycle.e0;
import androidx.lifecycle.l;
import androidx.lifecycle.x0;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.v;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import com.pokerstars.casinog.views.MfGridLayoutManager;
import com.pokerstars.mf.g3;
import com.pokerstars.mf.l1;
import com.pokerstars.mf.s1;
import com.pokerstars.mf.t1;
import com.pokerstars.mpbba.api.FragmentDelegate;
import com.pokerstars.mpbba.api.Navigator;
import com.urbanairship.remotedata.RemoteData;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.n0;
import kotlin.jvm.internal.t;
import ld.m1;
import ld.n1;
import ld.o1;
import nd.q;
import o2.a;
import org.jetbrains.annotations.NotNull;
import sk.m;
import we.g0;

public final class a0 extends r {
    @NotNull

    /* renamed from: h0  reason: collision with root package name */
    public static final a f23828h0 = new a((DefaultConstructorMarker) null);
    @NotNull
    private final m Z;
    /* access modifiers changed from: private */

    /* renamed from: a0  reason: collision with root package name */
    public q f23829a0;

    /* renamed from: f0  reason: collision with root package name */
    private qd.a<?> f23830f0;

    /* renamed from: g0  reason: collision with root package name */
    private long f23831g0;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ a0 c(a aVar, String str, String str2, boolean z10, String str3, le.e eVar, boolean z11, int i10, Object obj) {
            if ((i10 & 2) != 0) {
                str2 = "";
            }
            String str4 = str2;
            boolean z12 = (i10 & 4) != 0 ? false : z10;
            if ((i10 & 8) != 0) {
                str3 = "sn.all-games-" + str;
            }
            String str5 = str3;
            if ((i10 & 16) != 0) {
                eVar = le.e.DEFAULT;
            }
            return aVar.a(str, str4, z12, str5, eVar, (i10 & 32) != 0 ? true : z11);
        }

        public static /* synthetic */ a0 d(a aVar, String str, ArrayList arrayList, boolean z10, String str2, le.e eVar, boolean z11, int i10, Object obj) {
            boolean z12 = (i10 & 4) != 0 ? false : z10;
            if ((i10 & 8) != 0) {
                str2 = "sn.all-games-" + str;
            }
            String str3 = str2;
            if ((i10 & 16) != 0) {
                eVar = le.e.DEFAULT;
            }
            return aVar.b(str, arrayList, z12, str3, eVar, (i10 & 32) != 0 ? true : z11);
        }

        @NotNull
        public final a0 a(@NotNull String str, String str2, boolean z10, @NotNull String str3, @NotNull le.e eVar, boolean z11) {
            a0 a0Var = new a0();
            Bundle bundle = new Bundle();
            bundle.putString("ARG_CATEGORY_ID", str);
            bundle.putString("ARG_TITLE", str2);
            bundle.putBoolean("secondary", true);
            bundle.putBoolean("ARG_SHOW_LEGAL_FOOTER", z10);
            bundle.putString("ARG_GAI_SCREEN_NAME", str3);
            bundle.putString("ARG_TILE_DESIGN", eVar.toString());
            bundle.putBoolean("ARG_ENABLE_PULL_TO_REFRESH", z11);
            a0Var.setArguments(bundle);
            return a0Var;
        }

        @NotNull
        public final a0 b(@NotNull String str, @NotNull ArrayList<String> arrayList, boolean z10, @NotNull String str2, @NotNull le.e eVar, boolean z11) {
            a0 a0Var = new a0();
            Bundle bundle = new Bundle();
            bundle.putString("ARG_CATEGORY_ID", str);
            bundle.putBoolean("secondary", true);
            bundle.putStringArrayList("ARG_FILTER_TAGS", arrayList);
            bundle.putBoolean("ARG_SHOW_LEGAL_FOOTER", z10);
            bundle.putString("ARG_GAI_SCREEN_NAME", str2);
            bundle.putString("ARG_TILE_DESIGN", eVar.toString());
            bundle.putBoolean("ARG_ENABLE_PULL_TO_REFRESH", z11);
            a0Var.setArguments(bundle);
            return a0Var;
        }
    }

    public /* synthetic */ class b {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f23832a;

        static {
            int[] iArr = new int[FragmentDelegate.DrawerType.values().length];
            try {
                iArr[FragmentDelegate.DrawerType.RIGHT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            f23832a = iArr;
        }
    }

    static final class c extends t implements Function1<Boolean, Unit> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ a0 f23833l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        c(a0 a0Var) {
            super(1);
            this.f23833l = a0Var;
        }

        public final void a(Boolean bool) {
            q Z0;
            if (bool.booleanValue() && (Z0 = this.f23833l.f23829a0) != null) {
                Z0.notifyDataSetChanged();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((Boolean) obj);
            return Unit.f39065a;
        }
    }

    static final class d extends t implements Function1<List<le.f>, Unit> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ a0 f23834l;

        /* renamed from: m  reason: collision with root package name */
        final /* synthetic */ View f23835m;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        d(a0 a0Var, View view) {
            super(1);
            this.f23834l = a0Var;
            this.f23835m = view;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((List<le.f>) (List) obj);
            return Unit.f39065a;
        }

        public final void invoke(List<le.f> list) {
            q Z0;
            if (!(list == null || (Z0 = this.f23834l.f23829a0) == null)) {
                Z0.R(list);
            }
            SwipeRefreshLayout swipeRefreshLayout = (SwipeRefreshLayout) this.f23835m.findViewById(m1.swipeToRefreshCasinoCategory);
            if (swipeRefreshLayout != null) {
                swipeRefreshLayout.setRefreshing(false);
            }
        }
    }

    public static final class e extends GridLayoutManager.c {

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ a0 f23836e;

        /* renamed from: f  reason: collision with root package name */
        final /* synthetic */ int f23837f;

        /* renamed from: g  reason: collision with root package name */
        final /* synthetic */ int f23838g;

        e(a0 a0Var, int i10, int i11) {
            this.f23836e = a0Var;
            this.f23837f = i10;
            this.f23838g = i11;
        }

        public int f(int i10) {
            q Z0 = this.f23836e.f23829a0;
            boolean z10 = false;
            if (Z0 != null && Z0.L(i10)) {
                z10 = true;
            }
            if (z10) {
                return this.f23837f;
            }
            int i11 = this.f23837f;
            int i12 = this.f23838g;
            if (i10 > (i11 / i12) - 1) {
                return 1;
            }
            return i12;
        }
    }

    static final class f implements e0, kotlin.jvm.internal.m {

        /* renamed from: a  reason: collision with root package name */
        private final /* synthetic */ Function1 f23839a;

        f(Function1 function1) {
            this.f23839a = function1;
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof e0) || !(obj instanceof kotlin.jvm.internal.m)) {
                return false;
            }
            return Intrinsics.a(getFunctionDelegate(), ((kotlin.jvm.internal.m) obj).getFunctionDelegate());
        }

        @NotNull
        public final sk.g<?> getFunctionDelegate() {
            return this.f23839a;
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }

        public final /* synthetic */ void onChanged(Object obj) {
            this.f23839a.invoke(obj);
        }
    }

    public static final class g extends t implements Function0<Fragment> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ Fragment f23840l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public g(Fragment fragment) {
            super(0);
            this.f23840l = fragment;
        }

        @NotNull
        public final Fragment invoke() {
            return this.f23840l;
        }
    }

    public static final class h extends t implements Function0<b1> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ Function0 f23841l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public h(Function0 function0) {
            super(0);
            this.f23841l = function0;
        }

        @NotNull
        /* renamed from: b */
        public final b1 invoke() {
            return (b1) this.f23841l.invoke();
        }
    }

    public static final class i extends t implements Function0<a1> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ m f23842l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public i(m mVar) {
            super(0);
            this.f23842l = mVar;
        }

        @NotNull
        public final a1 invoke() {
            return x0.d(this.f23842l).getViewModelStore();
        }
    }

    public static final class j extends t implements Function0<o2.a> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ Function0 f23843l;

        /* renamed from: m  reason: collision with root package name */
        final /* synthetic */ m f23844m;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public j(Function0 function0, m mVar) {
            super(0);
            this.f23843l = function0;
            this.f23844m = mVar;
        }

        @NotNull
        /* renamed from: b */
        public final o2.a invoke() {
            l lVar;
            o2.a aVar;
            Function0 function0 = this.f23843l;
            if (function0 != null && (aVar = (o2.a) function0.invoke()) != null) {
                return aVar;
            }
            b1 a10 = x0.d(this.f23844m);
            if (a10 instanceof l) {
                lVar = (l) a10;
            } else {
                lVar = null;
            }
            if (lVar != null) {
                return lVar.getDefaultViewModelCreationExtras();
            }
            return a.C0185a.f13160b;
        }
    }

    public static final class k extends t implements Function0<x0.b> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ Fragment f23845l;

        /* renamed from: m  reason: collision with root package name */
        final /* synthetic */ m f23846m;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public k(Fragment fragment, m mVar) {
            super(0);
            this.f23845l = fragment;
            this.f23846m = mVar;
        }

        @NotNull
        public final x0.b invoke() {
            x0.b defaultViewModelProviderFactory;
            b1 a10 = androidx.fragment.app.x0.d(this.f23846m);
            l lVar = a10 instanceof l ? (l) a10 : null;
            return (lVar == null || (defaultViewModelProviderFactory = lVar.getDefaultViewModelProviderFactory()) == null) ? this.f23845l.getDefaultViewModelProviderFactory() : defaultViewModelProviderFactory;
        }
    }

    public a0() {
        m b10 = o.b(sk.q.NONE, new h(new g(this)));
        this.Z = androidx.fragment.app.x0.c(this, n0.b(ye.a.class), new i(b10), new j((Function0) null, b10), new k(this, b10));
    }

    private final View a1(View view) {
        boolean z10;
        int i10;
        Resources resources;
        c1().M().observe(getViewLifecycleOwner(), new f(new c(this)));
        c1().H().observe(getViewLifecycleOwner(), new f(new d(this, view)));
        if (!g0.F() || !g0.z() || c1().K() != le.e.LIVE_CASINO) {
            z10 = false;
        } else {
            z10 = true;
        }
        if (z10) {
            resources = getResources();
            i10 = n1.live_casino_category_columns;
        } else {
            resources = getResources();
            i10 = n1.category_columns;
        }
        int integer = resources.getInteger(i10);
        int integer2 = getResources().getInteger(n1.category_header_columns_span);
        RecyclerView recyclerView = (RecyclerView) view.findViewById(m1.list);
        MfGridLayoutManager mfGridLayoutManager = new MfGridLayoutManager(getActivity(), integer);
        mfGridLayoutManager.s(new e(this, integer, integer2));
        recyclerView.setLayoutManager(mfGridLayoutManager);
        RecyclerView.m itemAnimator = recyclerView.getItemAnimator();
        if (itemAnimator instanceof v) {
            ((v) itemAnimator).Q(false);
        }
        q qVar = new q(c1().E(), integer, integer2, c1().J(), c1().G(), false, this, c1().I(), c1().K());
        this.f23829a0 = qVar;
        recyclerView.setAdapter(qVar);
        q qVar2 = this.f23829a0;
        if (qVar2 != null) {
            this.f23830f0 = new qd.a<>(qVar2, integer);
        }
        while (recyclerView.getItemDecorationCount() > 0) {
            recyclerView.removeItemDecorationAt(0);
        }
        int[] F = c1().F();
        recyclerView.addItemDecoration(new qd.b(Arrays.copyOf(F, F.length), c1().I()));
        com.pokerstars.casinog.views.d.K(view, c1().J());
        return view;
    }

    private final ye.a c1() {
        return (ye.a) this.Z.getValue();
    }

    @NotNull
    public static final a0 d1(@NotNull String str, String str2, boolean z10, @NotNull String str3, @NotNull le.e eVar, boolean z11) {
        return f23828h0.a(str, str2, z10, str3, eVar, z11);
    }

    /* access modifiers changed from: private */
    public static final void e1(a0 a0Var, SwipeRefreshLayout swipeRefreshLayout) {
        long currentTimeMillis = System.currentTimeMillis();
        if (currentTimeMillis - a0Var.f23831g0 > RemoteData.DEFAULT_FOREGROUND_REFRESH_INTERVAL_MS) {
            a0Var.f23831g0 = currentTimeMillis;
            s1.g();
            t1.l(t1.f31678a, (List) null, true, 1, (Object) null);
            return;
        }
        swipeRefreshLayout.setRefreshing(false);
    }

    /* access modifiers changed from: protected */
    public boolean J0(@NotNull FragmentDelegate.DrawerType drawerType) {
        if (b.f23832a[drawerType.ordinal()] == 1) {
            return l1.g("sports");
        }
        return false;
    }

    @NotNull
    public final String b1() {
        String C = c1().C();
        return C == null ? "" : C;
    }

    public String getTitleText() {
        return c1().D();
    }

    @NotNull
    public String i0() {
        Bundle arguments = getArguments();
        String string = arguments != null ? arguments.getString("ARG_GAI_SCREEN_NAME", "sn.see-more-games") : null;
        return string == null ? "sn.see-more-games" : string;
    }

    public boolean isTabBarVisible() {
        return false;
    }

    public void onConfigurationChanged(@NotNull Configuration configuration) {
        super.onConfigurationChanged(configuration);
        View view = getView();
        if (view != null) {
            a1(view);
        }
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        if (arguments != null) {
            c1().L(arguments.getString("ARG_CATEGORY_ID"), arguments.getBoolean("ARG_SHOW_LEGAL_FOOTER", false), arguments.getStringArrayList("ARG_FILTER_TAGS"), arguments.getString("ARG_TITLE"), le.e.Companion.a(arguments.getString("ARG_TILE_DESIGN", "")), arguments.getBoolean("ARG_ENABLE_PULL_TO_REFRESH", true));
        }
    }

    @NotNull
    public View onCreateView(@NotNull LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return a1(layoutInflater.inflate(o1.fragment_category_casino, viewGroup, false));
    }

    public void onFragmentFocusChanged(boolean z10) {
        super.onFragmentFocusChanged(z10);
        if (z10) {
            sd.a.h(i0());
        }
    }

    /* access modifiers changed from: protected */
    public void onLogout() {
        super.onLogout();
        g3.f(this, Navigator.AnimationType.SYMMETRIC, (Navigator.OnCompletedListener) null);
    }

    public void onViewCreated(@NotNull View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        SwipeRefreshLayout swipeRefreshLayout = (SwipeRefreshLayout) view.findViewById(m1.swipeToRefreshCasinoCategory);
        if (swipeRefreshLayout != null) {
            swipeRefreshLayout.setEnabled(c1().N());
            swipeRefreshLayout.setOnRefreshListener(new z(this, swipeRefreshLayout));
        }
    }
}
