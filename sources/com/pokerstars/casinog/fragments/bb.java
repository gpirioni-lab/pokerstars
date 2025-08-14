package com.pokerstars.casinog.fragments;

import android.content.res.Configuration;
import android.os.Bundle;
import android.view.View;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.v;
import com.google.gson.JsonObject;
import com.pokerstars.casinog.views.MfGridLayoutManager;
import com.pokerstars.casinog.views.d;
import com.pokerstars.mf.g3;
import com.pokerstars.mf.w1;
import com.pokerstars.mf.x3;
import com.pokerstars.mf.y7;
import com.pokerstars.mpbba.api.Navigator;
import java.util.Arrays;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ld.m1;
import nd.h0;
import org.jetbrains.annotations.NotNull;
import we.g0;
import we.i2;
import ze.c0;

public abstract class bb extends r {
    @NotNull

    /* renamed from: g0  reason: collision with root package name */
    public static final a f23882g0 = new a((DefaultConstructorMarker) null);
    public String Z;

    /* renamed from: a0  reason: collision with root package name */
    private h0 f23883a0;

    /* renamed from: f0  reason: collision with root package name */
    private c0 f23884f0;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public static final class b extends c0 {

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ bb f23885e;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        b(MfGridLayoutManager mfGridLayoutManager, bb bbVar) {
            super(30, mfGridLayoutManager);
            this.f23885e = bbVar;
        }

        public void b() {
            h0 c12 = this.f23885e.c1();
            if (c12 != null) {
                c0 b12 = this.f23885e.b1();
                c12.x0(b12 != null ? b12.a() : 30);
            }
        }
    }

    public h0 Y0(@NotNull String str) {
        return null;
    }

    public int Z0() {
        return g0.j(getResources());
    }

    /* access modifiers changed from: protected */
    @NotNull
    public final JsonObject a1() {
        return w1.L(w1.L(y7.e().h(d1())).get("item"));
    }

    /* access modifiers changed from: protected */
    public final c0 b1() {
        return this.f23884f0;
    }

    public final h0 c1() {
        return this.f23883a0;
    }

    @NotNull
    public final String d1() {
        String str = this.Z;
        if (str != null) {
            return str;
        }
        return null;
    }

    public final void e1(@NotNull String str) {
        this.Z = str;
    }

    public void onConfigurationChanged(@NotNull Configuration configuration) {
        RecyclerView recyclerView;
        RecyclerView.p pVar;
        super.onConfigurationChanged(configuration);
        View view = getView();
        GridLayoutManager gridLayoutManager = null;
        if (view != null) {
            recyclerView = (RecyclerView) view.findViewById(m1.recyclerView);
        } else {
            recyclerView = null;
        }
        if (recyclerView != null) {
            pVar = recyclerView.getLayoutManager();
        } else {
            pVar = null;
        }
        if (pVar instanceof GridLayoutManager) {
            gridLayoutManager = (GridLayoutManager) pVar;
        }
        if (gridLayoutManager != null) {
            gridLayoutManager.r(Z0());
        }
    }

    public void onDestroyView() {
        h0 h0Var = this.f23883a0;
        if (h0Var != null) {
            h0Var.i0();
        }
        this.f23883a0 = null;
        super.onDestroyView();
    }

    /* access modifiers changed from: protected */
    public void onLogout() {
        g3.h(this, Navigator.AnimationType.SYMMETRIC, (Navigator.OnCompletedListener) null, 4, (Object) null);
    }

    public void onPause() {
        super.onPause();
        h0 h0Var = this.f23883a0;
        if (h0Var != null) {
            h0.D0(h0Var, false, false, 2, (Object) null);
        }
        x3 x3Var = this.I;
        if (x3Var != null) {
            x3Var.E(false);
        }
        i2.l(getView());
    }

    public void onResume() {
        super.onResume();
        h0 h0Var = this.f23883a0;
        if (h0Var != null) {
            h0.D0(h0Var, true, false, 2, (Object) null);
        }
    }

    public void onViewCreated(@NotNull View view, Bundle bundle) {
        String str;
        super.onViewCreated(view, bundle);
        Bundle arguments = getArguments();
        if (arguments != null) {
            str = arguments.getString("ARG_CATEGORY_ID");
        } else {
            str = null;
        }
        if (str == null) {
            str = "";
        }
        this.f23883a0 = Y0(str);
        MfGridLayoutManager mfGridLayoutManager = new MfGridLayoutManager(getActivity(), Z0());
        RecyclerView recyclerView = (RecyclerView) view.findViewById(m1.recyclerView);
        if (recyclerView != null) {
            recyclerView.setLayoutManager(mfGridLayoutManager);
            if (Intrinsics.a(i0(), "sn.branded.lobby/search-mtt")) {
                recyclerView.setItemAnimator((RecyclerView.m) null);
            } else {
                RecyclerView.m itemAnimator = recyclerView.getItemAnimator();
                if (itemAnimator instanceof v) {
                    ((v) itemAnimator).Q(false);
                }
            }
            recyclerView.setAdapter(this.f23883a0);
            b bVar = new b(mfGridLayoutManager, this);
            recyclerView.addOnScrollListener(bVar);
            this.f23884f0 = bVar;
        }
    }

    public void y0(@NotNull View view) {
        super.y0(view);
        JsonObject L = w1.L(y7.e().h(d1()));
        RecyclerView recyclerView = (RecyclerView) view.findViewById(m1.recyclerView);
        boolean z10 = false;
        if (recyclerView != null && recyclerView.getItemDecorationCount() == 0) {
            z10 = true;
        }
        if (z10) {
            int[] g02 = d.g0(w1.O(w1.L(w1.u(L, "collection")).get("gap"), SessionDescription.SUPPORTED_SDP_VERSION));
            recyclerView.addItemDecoration(new qd.d(Arrays.copyOf(g02, g02.length)));
        }
        d.K(view, L);
    }
}
