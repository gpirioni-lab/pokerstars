package com.pokerstars.casinog.fragments;

import ae.z1;
import android.annotation.SuppressLint;
import android.graphics.Typeface;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.s;
import androidx.fragment.app.x0;
import androidx.lifecycle.a1;
import androidx.lifecycle.b1;
import androidx.lifecycle.e0;
import androidx.lifecycle.l;
import androidx.lifecycle.x0;
import androidx.recyclerview.widget.RecyclerView;
import cf.v0;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.gson.JsonObject;
import com.pokerstars.casinog.views.MfGridLayoutManager;
import com.pokerstars.mf.MfLobbyService;
import com.pokerstars.mf.g3;
import com.pokerstars.mf.k1;
import com.pokerstars.mf.l8;
import com.pokerstars.mf.t6;
import com.pokerstars.mf.w1;
import com.pokerstars.mf.w2;
import com.pokerstars.mf.y7;
import com.pokerstars.mf.z2;
import com.pokerstars.mpbba.api.FragmentDelegate;
import com.pokerstars.mpbba.api.Navigator;
import com.pokerstars.mpbba.impl.components.WebComponentsConstants;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.n0;
import kotlin.jvm.internal.t;
import ld.f0;
import ld.j1;
import nd.o0;
import o2.a;
import org.jetbrains.annotations.NotNull;
import sk.m;
import sk.q;
import we.g0;
import we.i2;

public final class tb extends q {
    @NotNull
    private final m O;
    /* access modifiers changed from: private */
    public z1 P;
    /* access modifiers changed from: private */
    public o0 Q;
    private w2 R;
    /* access modifiers changed from: private */
    public boolean S = true;
    private int T;
    private qd.f<v0> X;
    private final int Y;
    private final int Z;

    public static final class a extends w2 {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ tb f24502a;

        a(tb tbVar) {
            this.f24502a = tbVar;
        }

        public void g(boolean z10) {
            z1 H0 = this.f24502a.P;
            if (H0 != null) {
                this.f24502a.O0().E(H0.f20397j.getText().toString());
            }
        }
    }

    public static final class b extends t6 {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ tb f24503a;

        b(tb tbVar) {
            this.f24503a = tbVar;
        }

        public void J() {
            if (k1.RESET_TO_LOBBY_ON_LOGOUT.off()) {
                g3.f(this.f24503a, Navigator.AnimationType.SYMMETRIC, (Navigator.OnCompletedListener) null);
            }
        }
    }

    static final class c extends t implements Function1<Boolean, Unit> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ tb f24504l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        c(tb tbVar) {
            super(1);
            this.f24504l = tbVar;
        }

        public final void a(Boolean bool) {
            if (bool.booleanValue() && this.f24504l.Q != null) {
                o0 I0 = this.f24504l.Q;
                if (I0 == null) {
                    I0 = null;
                }
                I0.notifyDataSetChanged();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((Boolean) obj);
            return Unit.f39065a;
        }
    }

    public static final class d extends ue.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ tb f24505a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ z1 f24506b;

        d(tb tbVar, z1 z1Var) {
            this.f24505a = tbVar;
            this.f24506b = z1Var;
        }

        public void a(@NotNull String str) {
            int i10;
            int i11;
            this.f24505a.S = TextUtils.isEmpty(str);
            AppCompatImageView appCompatImageView = this.f24506b.f20396i;
            int i12 = 8;
            if (this.f24505a.S) {
                i10 = 8;
            } else {
                i10 = 0;
            }
            appCompatImageView.setVisibility(i10);
            TextView textView = this.f24506b.f20391d;
            if (this.f24505a.S) {
                i11 = 8;
            } else {
                i11 = 0;
            }
            textView.setVisibility(i11);
            TextView textView2 = this.f24506b.f20390c;
            if (!this.f24505a.S) {
                i12 = 0;
            }
            textView2.setVisibility(i12);
            MfLobbyService.n1().o3(str);
            this.f24505a.O0().E(str);
        }
    }

    static final class e extends t implements Function1<LinkedList<le.f>, Unit> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ tb f24507l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        e(tb tbVar) {
            super(1);
            this.f24507l = tbVar;
        }

        public final void a(LinkedList<le.f> linkedList) {
            this.f24507l.R0(((List) z.Q0(linkedList, new ArrayList())).size());
            if (this.f24507l.Q != null) {
                o0 I0 = this.f24507l.Q;
                if (I0 == null) {
                    I0 = null;
                }
                I0.V(linkedList);
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((LinkedList) obj);
            return Unit.f39065a;
        }
    }

    static final class f implements e0, kotlin.jvm.internal.m {

        /* renamed from: a  reason: collision with root package name */
        private final /* synthetic */ Function1 f24508a;

        f(Function1 function1) {
            this.f24508a = function1;
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof e0) || !(obj instanceof kotlin.jvm.internal.m)) {
                return false;
            }
            return Intrinsics.a(getFunctionDelegate(), ((kotlin.jvm.internal.m) obj).getFunctionDelegate());
        }

        @NotNull
        public final sk.g<?> getFunctionDelegate() {
            return this.f24508a;
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }

        public final /* synthetic */ void onChanged(Object obj) {
            this.f24508a.invoke(obj);
        }
    }

    public static final class g extends t implements Function0<Fragment> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ Fragment f24509l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public g(Fragment fragment) {
            super(0);
            this.f24509l = fragment;
        }

        @NotNull
        public final Fragment invoke() {
            return this.f24509l;
        }
    }

    public static final class h extends t implements Function0<b1> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ Function0 f24510l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public h(Function0 function0) {
            super(0);
            this.f24510l = function0;
        }

        @NotNull
        /* renamed from: b */
        public final b1 invoke() {
            return (b1) this.f24510l.invoke();
        }
    }

    public static final class i extends t implements Function0<a1> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ m f24511l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public i(m mVar) {
            super(0);
            this.f24511l = mVar;
        }

        @NotNull
        public final a1 invoke() {
            return x0.d(this.f24511l).getViewModelStore();
        }
    }

    public static final class j extends t implements Function0<o2.a> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ Function0 f24512l;

        /* renamed from: m  reason: collision with root package name */
        final /* synthetic */ m f24513m;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public j(Function0 function0, m mVar) {
            super(0);
            this.f24512l = function0;
            this.f24513m = mVar;
        }

        @NotNull
        /* renamed from: b */
        public final o2.a invoke() {
            l lVar;
            o2.a aVar;
            Function0 function0 = this.f24512l;
            if (function0 != null && (aVar = (o2.a) function0.invoke()) != null) {
                return aVar;
            }
            b1 a10 = x0.d(this.f24513m);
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
        final /* synthetic */ Fragment f24514l;

        /* renamed from: m  reason: collision with root package name */
        final /* synthetic */ m f24515m;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public k(Fragment fragment, m mVar) {
            super(0);
            this.f24514l = fragment;
            this.f24515m = mVar;
        }

        @NotNull
        public final x0.b invoke() {
            x0.b defaultViewModelProviderFactory;
            b1 a10 = androidx.fragment.app.x0.d(this.f24515m);
            l lVar = a10 instanceof l ? (l) a10 : null;
            return (lVar == null || (defaultViewModelProviderFactory = lVar.getDefaultViewModelProviderFactory()) == null) ? this.f24514l.getDefaultViewModelProviderFactory() : defaultViewModelProviderFactory;
        }
    }

    public tb() {
        m b10 = o.b(q.NONE, new h(new g(this)));
        this.O = androidx.fragment.app.x0.c(this, n0.b(ye.b.class), new i(b10), new j((Function0) null, b10), new k(this, b10));
        com.pokerstars.casinog.views.d dVar = com.pokerstars.casinog.views.d.f30691a;
        this.Y = dVar.c0(y7.e().h("overlay-searchgames-search-games-games-count-red"));
        this.Z = dVar.c0(y7.e().h("overlay-searchgames-search-games-games-count-green"));
    }

    private final void N0() {
        this.R = new a(this);
    }

    /* access modifiers changed from: private */
    public final ye.b O0() {
        return (ye.b) this.O.getValue();
    }

    /* access modifiers changed from: private */
    public static final boolean P0(TextView textView, int i10, KeyEvent keyEvent) {
        if (i10 != 3) {
            return false;
        }
        textView.clearFocus();
        i2.l(textView);
        return true;
    }

    /* access modifiers changed from: private */
    public static final void Q0(z1 z1Var, View view) {
        z1Var.f20397j.setText((CharSequence) null);
    }

    /* access modifiers changed from: private */
    public final void R0(int i10) {
        TextView textView;
        TextView textView2;
        qd.f<v0> fVar = this.X;
        if (fVar != null) {
            if (fVar == null) {
                fVar = null;
            }
            fVar.d();
        }
        boolean z10 = this.S;
        if (z10) {
            this.T = i10;
        }
        if (this.T != i10 || z10) {
            z1 z1Var = this.P;
            if (z1Var != null && (textView = z1Var.f20390c) != null) {
                textView.setTextColor(this.Z);
                textView.setTypeface((Typeface) null, 0);
                textView.setText(String.valueOf(i10));
                textView.setTextSize(15.0f);
                return;
            }
            return;
        }
        z1 z1Var2 = this.P;
        if (z1Var2 != null && (textView2 = z1Var2.f20390c) != null) {
            textView2.setTextColor(this.Y);
            textView2.setTypeface((Typeface) null, 1);
            textView2.setText(SessionDescription.SUPPORTED_SDP_VERSION);
            textView2.setTextSize(16.0f);
        }
    }

    /* access modifiers changed from: private */
    public static final void S0(tb tbVar) {
        g3.f(tbVar, Navigator.AnimationType.SYMMETRIC, (Navigator.OnCompletedListener) null);
    }

    @NotNull
    public FragmentDelegate.ScreenOrientation getScreenOrientation() {
        return FragmentDelegate.ScreenOrientation.DEFAULT;
    }

    @NotNull
    public String i0() {
        return "sn.games.search";
    }

    @NotNull
    public View onCreateView(@NotNull LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        z1 c10 = z1.c(layoutInflater, viewGroup, false);
        this.P = c10;
        return c10.b();
    }

    public void onDestroyView() {
        this.P = null;
        this.R = null;
        super.onDestroyView();
    }

    public void onFragmentFocusChanged(boolean z10) {
        super.onFragmentFocusChanged(z10);
        s activity = getActivity();
        View view = getView();
        if (activity != null && view != null) {
            g0.M(activity, view, j1.starsBlack, true);
        }
    }

    @SuppressLint({"NotifyDataSetChanged"})
    public void onViewCreated(@NotNull View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        O0().C().observe(getViewLifecycleOwner(), new f(new c(this)));
        N0();
        JsonObject f10 = y7.f("overlay-searchgames-style");
        int K = w1.K(f10.get("topPadding"), 0);
        int K2 = w1.K(f10.get("groupBottomPadding"), 0);
        z1 z1Var = this.P;
        if (z1Var != null) {
            z1Var.f20397j.setHint(z2.r("TXTCLI_Search", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null));
            z1Var.f20397j.addTextChangedListener(new d(this, z1Var));
            z1Var.f20397j.setOnEditorActionListener(new rb());
            z1Var.f20397j.setTag(FirebaseAnalytics.Event.SEARCH);
            z1Var.f20396i.setTag(WebComponentsConstants.CLEAR);
            z1Var.f20396i.setOnClickListener(new sb(z1Var));
            z1Var.f20395h.setHasFixedSize(true);
            int K3 = w1.K(f10.get("columnCount"), 1);
            z1Var.f20395h.setLayoutManager(new MfGridLayoutManager(getActivity(), K3));
            o0 o0Var = new o0(this, K3);
            this.Q = o0Var;
            z1Var.f20395h.setAdapter(o0Var);
            o0 o0Var2 = this.Q;
            qd.f<v0> fVar = null;
            if (o0Var2 == null) {
                o0Var2 = null;
            }
            this.X = new qd.f<>(o0Var2, K3);
            qd.h hVar = new qd.h(K, K3);
            qd.e eVar = new qd.e(K2, K3);
            RecyclerView recyclerView = z1Var.f20395h;
            qd.f<v0> fVar2 = this.X;
            if (fVar2 != null) {
                fVar = fVar2;
            }
            recyclerView.addItemDecoration(fVar);
            z1Var.f20395h.addItemDecoration(hVar);
            z1Var.f20395h.addItemDecoration(eVar);
            O0().B().observe(getViewLifecycleOwner(), new f(new e(this)));
            z1Var.f20397j.setText(MfLobbyService.n1().R1());
            z1Var.f20397j.selectAll();
            z1Var.f20397j.requestFocus();
            com.pokerstars.casinog.views.d.K(view, f10);
            l8.f31330a.q(z1Var.f20397j, z1Var.f20396i);
        }
    }

    public boolean shouldClose() {
        f0.M.postDelayed(new qb(this), 25);
        return false;
    }

    /* access modifiers changed from: protected */
    @NotNull
    public t6 z0() {
        return new b(this);
    }
}
