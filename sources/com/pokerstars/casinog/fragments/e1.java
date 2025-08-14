package com.pokerstars.casinog.fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.v;
import com.google.gson.JsonObject;
import com.pokerstars.casinog.views.MfGridLayoutManager;
import com.pokerstars.mf.MfCasinoRacesServiceDelegate;
import com.pokerstars.mf.b4;
import com.pokerstars.mf.casinoraces.MfCasinoRacesProvider;
import com.pokerstars.mf.g3;
import com.pokerstars.mf.m3;
import com.pokerstars.mf.o3;
import com.pokerstars.mf.s1;
import com.pokerstars.mf.w1;
import com.pokerstars.mf.x3;
import com.pokerstars.mf.y6;
import com.pokerstars.mf.y7;
import com.pokerstars.mpbba.api.Navigator;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.f;
import kotlin.coroutines.jvm.internal.l;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.t0;
import ld.m1;
import ld.n1;
import ld.o1;
import ln.c1;
import ln.i;
import ln.k2;
import ln.m0;
import ln.n0;
import ln.o0;
import ln.y1;
import nd.r;
import org.jetbrains.annotations.NotNull;
import sk.u;

public final class e1 extends r {
    @NotNull

    /* renamed from: f0  reason: collision with root package name */
    public static final a f23961f0 = new a((DefaultConstructorMarker) null);
    private MfCasinoRacesServiceDelegate Z;
    /* access modifiers changed from: private */

    /* renamed from: a0  reason: collision with root package name */
    public r f23962a0;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final e1 a(@NotNull String str) {
            e1 e1Var = new e1();
            Bundle bundle = new Bundle();
            bundle.putString("ARG_RACE_ID", str);
            e1Var.setArguments(bundle);
            return e1Var;
        }
    }

    public static final class b extends GridLayoutManager.c {

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ int f23963e;

        /* renamed from: f  reason: collision with root package name */
        final /* synthetic */ int f23964f;

        b(int i10, int i11) {
            this.f23963e = i10;
            this.f23964f = i11;
        }

        public int f(int i10) {
            int i11 = this.f23963e;
            int i12 = this.f23964f;
            if (i10 > (i11 / i12) - 1) {
                return 1;
            }
            return i12;
        }
    }

    public static final class c extends MfCasinoRacesServiceDelegate {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ e1 f23965a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ String f23966b;

        c(e1 e1Var, String str) {
            this.f23965a = e1Var;
            this.f23966b = str;
        }

        public void c() {
            x3 x3Var = this.f23965a.I;
            if (x3Var != null) {
                x3Var.E(true);
            }
            this.f23965a.b1(this.f23966b);
        }
    }

    @f(c = "com.pokerstars.casinog.fragments.GamesSelectFragment$sortRacesGames$1", f = "GamesSelectFragment.kt", l = {154}, m = "invokeSuspend")
    static final class d extends l implements Function2<m0, kotlin.coroutines.d<? super Unit>, Object> {

        /* renamed from: q  reason: collision with root package name */
        int f23967q;

        /* renamed from: r  reason: collision with root package name */
        final /* synthetic */ String f23968r;

        /* renamed from: s  reason: collision with root package name */
        final /* synthetic */ e1 f23969s;

        @f(c = "com.pokerstars.casinog.fragments.GamesSelectFragment$sortRacesGames$1$1$5", f = "GamesSelectFragment.kt", l = {}, m = "invokeSuspend")
        static final class a extends l implements Function2<m0, kotlin.coroutines.d<? super Unit>, Object> {

            /* renamed from: q  reason: collision with root package name */
            int f23970q;

            /* renamed from: r  reason: collision with root package name */
            final /* synthetic */ e1 f23971r;

            /* renamed from: s  reason: collision with root package name */
            final /* synthetic */ kotlin.jvm.internal.m0<List<o3>> f23972s;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            a(e1 e1Var, kotlin.jvm.internal.m0<List<o3>> m0Var, kotlin.coroutines.d<? super a> dVar) {
                super(2, dVar);
                this.f23971r = e1Var;
                this.f23972s = m0Var;
            }

            @NotNull
            public final kotlin.coroutines.d<Unit> create(Object obj, @NotNull kotlin.coroutines.d<?> dVar) {
                return new a(this.f23971r, this.f23972s, dVar);
            }

            public final Object invoke(@NotNull m0 m0Var, kotlin.coroutines.d<? super Unit> dVar) {
                return ((a) create(m0Var, dVar)).invokeSuspend(Unit.f39065a);
            }

            public final Object invokeSuspend(@NotNull Object obj) {
                Object unused = d.f();
                if (this.f23970q == 0) {
                    u.b(obj);
                    x3 x3Var = this.f23971r.I;
                    if (x3Var != null) {
                        x3Var.E(false);
                    }
                    r Y0 = this.f23971r.f23962a0;
                    if (Y0 != null) {
                        Y0.I((List) this.f23972s.f39149a);
                    }
                    return Unit.f39065a;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }

        public static final class b<T> implements Comparator {
            public final int compare(T t10, T t11) {
                return b.a(Integer.valueOf(((o3) t11).z()), Integer.valueOf(((o3) t10).z()));
            }
        }

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        d(String str, e1 e1Var, kotlin.coroutines.d<? super d> dVar) {
            super(2, dVar);
            this.f23968r = str;
            this.f23969s = e1Var;
        }

        @NotNull
        public final kotlin.coroutines.d<Unit> create(Object obj, @NotNull kotlin.coroutines.d<?> dVar) {
            return new d(this.f23968r, this.f23969s, dVar);
        }

        public final Object invoke(@NotNull m0 m0Var, kotlin.coroutines.d<? super Unit> dVar) {
            return ((d) create(m0Var, dVar)).invokeSuspend(Unit.f39065a);
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            mf.a aVar;
            int i10;
            T t10;
            Object f10 = d.f();
            int i11 = this.f23967q;
            if (i11 == 0) {
                u.b(obj);
                kotlin.jvm.internal.m0 m0Var = new kotlin.jvm.internal.m0();
                m0Var.f39149a = new ArrayList();
                String str = this.f23968r;
                if (str != null) {
                    Iterator<T> it = MfCasinoRacesProvider.f31049a.T().iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            t10 = null;
                            break;
                        }
                        t10 = it.next();
                        if (Intrinsics.a(((mf.a) t10).c(), str)) {
                            break;
                        }
                    }
                    aVar = (mf.a) t10;
                } else {
                    aVar = null;
                }
                if (aVar != null) {
                    e1 e1Var = this.f23969s;
                    T<o3> V0 = z.V0(aVar.b());
                    if (V0.size() <= 2) {
                        m0Var.f39149a = V0;
                    } else {
                        o3 o3Var = (o3) V0.get(0);
                        ((List) m0Var.f39149a).add(o3Var);
                        V0.remove(0);
                        ArrayList<String> arrayList = new ArrayList<>();
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        for (o3 E : s1.x("my_games")) {
                            String E2 = E.E();
                            if (E2 != null) {
                                arrayList.add(E2);
                            }
                        }
                        t0.a(arrayList).remove(o3Var.E());
                        ArrayList arrayList2 = new ArrayList();
                        for (o3 o3Var2 : V0) {
                            String E3 = o3Var2.E();
                            if (E3 != null) {
                                if (arrayList.contains(E3)) {
                                    linkedHashMap.put(E3, o3Var2);
                                } else {
                                    m3 o10 = o3Var2.o();
                                    o3 p10 = s1.p(E3);
                                    if (p10 != null) {
                                        i10 = p10.z();
                                    } else {
                                        i10 = 0;
                                    }
                                    o10.s(i10);
                                    kotlin.coroutines.jvm.internal.b.a(arrayList2.add(o3Var2));
                                }
                            }
                        }
                        for (String str2 : arrayList) {
                            o3 o3Var3 = (o3) linkedHashMap.get(str2);
                            if (o3Var3 != null) {
                                kotlin.coroutines.jvm.internal.b.a(((List) m0Var.f39149a).add(o3Var3));
                            }
                        }
                        if (arrayList2.size() > 1 && arrayList2.size() > 1) {
                            v.y(arrayList2, new b());
                        }
                        ((List) m0Var.f39149a).addAll(arrayList2);
                    }
                    k2 c10 = c1.c();
                    a aVar2 = new a(e1Var, m0Var, (kotlin.coroutines.d<? super a>) null);
                    this.f23967q = 1;
                    if (i.g(c10, aVar2, this) == f10) {
                        return f10;
                    }
                }
            } else if (i11 == 1) {
                u.b(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            return Unit.f39065a;
        }
    }

    @NotNull
    public static final e1 a1(@NotNull String str) {
        return f23961f0.a(str);
    }

    /* access modifiers changed from: private */
    public final void b1(String str) {
        y1 unused = k.d(n0.a(c1.a()), (CoroutineContext) null, (o0) null, new d(str, this, (kotlin.coroutines.d<? super d>) null), 3, (Object) null);
    }

    public List<View> getLeftButtons() {
        return null;
    }

    public List<View> getRightButtons() {
        return null;
    }

    @NotNull
    public String getTitleText() {
        return y6.f(i0());
    }

    @NotNull
    public String i0() {
        return "sn.races-select-game";
    }

    public boolean isTabBarVisible() {
        return false;
    }

    @NotNull
    public View onCreateView(@NotNull LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        RecyclerView.m mVar;
        String str;
        LayoutInflater layoutInflater2 = layoutInflater;
        View inflate = layoutInflater2.inflate(o1.fragment_category_casino, viewGroup, false);
        int integer = getResources().getInteger(n1.category_columns);
        int integer2 = getResources().getInteger(n1.category_header_columns_span);
        RecyclerView recyclerView = (RecyclerView) inflate.findViewById(m1.list);
        MfGridLayoutManager mfGridLayoutManager = new MfGridLayoutManager(getActivity(), integer);
        mfGridLayoutManager.s(new b(integer, integer2));
        if (recyclerView != null) {
            recyclerView.setLayoutManager(mfGridLayoutManager);
        }
        if (recyclerView != null) {
            mVar = recyclerView.getItemAnimator();
        } else {
            mVar = null;
        }
        if (mVar instanceof v) {
            ((v) mVar).Q(false);
        }
        JsonObject L = w1.L(y7.e().h("lobby-vertical-category-style"));
        int[] g02 = com.pokerstars.casinog.views.d.g0(w1.O(w1.L(w1.u(L, "collection")).get("gap"), SessionDescription.SUPPORTED_SDP_VERSION));
        int i10 = g02[0] + g02[2];
        Bundle arguments = getArguments();
        if (arguments != null) {
            str = arguments.getString("ARG_RACE_ID");
        } else {
            str = null;
        }
        r rVar = r6;
        r rVar2 = new r(r.j(), integer, integer2, i10, L, str);
        this.f23962a0 = rVar;
        if (recyclerView != null) {
            recyclerView.setAdapter(rVar);
        }
        x3 x3Var = new x3(i0(), (b4) null, 2, (DefaultConstructorMarker) null);
        this.I = x3Var;
        x3Var.E(true);
        x3Var.x(inflate, layoutInflater2, bundle);
        b1(str);
        this.Z = new c(this, str);
        if (recyclerView != null) {
            recyclerView.addItemDecoration(new qd.d(Arrays.copyOf(g02, g02.length)));
            com.pokerstars.casinog.views.d.K(recyclerView, L);
        }
        return inflate;
    }

    public void onDestroyView() {
        super.onDestroyView();
        MfCasinoRacesServiceDelegate mfCasinoRacesServiceDelegate = this.Z;
        if (mfCasinoRacesServiceDelegate != null) {
            mfCasinoRacesServiceDelegate.b();
        }
        this.Z = null;
    }

    /* access modifiers changed from: protected */
    public void onLogout() {
        super.onLogout();
        g3.f(this, Navigator.AnimationType.SYMMETRIC, (Navigator.OnCompletedListener) null);
    }

    public void onPause() {
        super.onPause();
        x3 x3Var = this.I;
        if (x3Var != null) {
            x3Var.E(false);
        }
    }
}
