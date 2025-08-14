package com.pokerstars.casinog.fragments;

import ae.a2;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.SearchView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.lifecycle.m;
import androidx.recyclerview.widget.RecyclerView;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.pokerstars.mf.b4;
import com.pokerstars.mf.g3;
import com.pokerstars.mf.k1;
import com.pokerstars.mf.q3;
import com.pokerstars.mf.t6;
import com.pokerstars.mf.x3;
import com.pokerstars.mf.y6;
import com.pokerstars.mf.z2;
import com.pokerstars.mpbba.api.FragmentDelegate;
import com.pokerstars.mpbba.api.Navigator;
import com.pokerstars.mppoker.GameItem;
import com.pokerstars.mppoker.ListProvider;
import com.pokerstars.mppoker.Lobby;
import com.pokerstars.mppoker.VectorString;
import java.math.BigInteger;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import nd.h0;
import org.jetbrains.annotations.NotNull;

public final class vb extends bb {
    @NotNull

    /* renamed from: l0  reason: collision with root package name */
    public static final a f24649l0 = new a((DefaultConstructorMarker) null);
    /* access modifiers changed from: private */

    /* renamed from: h0  reason: collision with root package name */
    public a2 f24650h0;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: i0  reason: collision with root package name */
    public String f24651i0 = "";
    /* access modifiers changed from: private */

    /* renamed from: j0  reason: collision with root package name */
    public Parcelable f24652j0;
    /* access modifiers changed from: private */

    /* renamed from: k0  reason: collision with root package name */
    public boolean f24653k0;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final vb a(String str) {
            vb vbVar = new vb();
            Bundle bundle = new Bundle();
            bundle.putBoolean("secondary", true);
            bundle.putString("ARG_CATEGORY_ID", str);
            vbVar.setArguments(bundle);
            return vbVar;
        }
    }

    public static final class b implements h0.d {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ vb f24654a;

        b(vb vbVar) {
            this.f24654a = vbVar;
        }

        public void a(String str, @NotNull q3 q3Var, @NotNull ListProvider.ItemListInfo itemListInfo, @NotNull String str2) {
            boolean z10;
            RecyclerView recyclerView;
            a2 g12;
            RecyclerView recyclerView2;
            RecyclerView.p layoutManager;
            Group group = null;
            if (!(this.f24654a.f24652j0 == null || (g12 = this.f24654a.f24650h0) == null || (recyclerView2 = g12.f19206c) == null || (layoutManager = recyclerView2.getLayoutManager()) == null)) {
                vb vbVar = this.f24654a;
                layoutManager.onRestoreInstanceState(vbVar.f24652j0);
                vbVar.f24652j0 = null;
            }
            a2 g13 = this.f24654a.f24650h0;
            int i10 = 0;
            if (!(g13 == null || (recyclerView = g13.f19206c) == null)) {
                recyclerView.scrollToPosition(0);
            }
            x3 x3Var = this.f24654a.I;
            if (x3Var != null) {
                x3Var.E(false);
            }
            if (!this.f24654a.f24653k0 && itemListInfo.getTotalCount() == 0) {
                if (this.f24654a.f24651i0.length() > 0) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (z10) {
                    this.f24654a.f24653k0 = true;
                    h0 c12 = this.f24654a.c1();
                    if (c12 != null) {
                        c12.A0("");
                    }
                    x3 x3Var2 = this.f24654a.I;
                    if (x3Var2 != null) {
                        x3Var2.E(true);
                    }
                }
            }
            a2 g14 = this.f24654a.f24650h0;
            if (g14 != null) {
                group = g14.f19210g;
            }
            if (group != null) {
                if (!this.f24654a.f24653k0) {
                    i10 = 8;
                }
                group.setVisibility(i10);
            }
        }

        public void b(@NotNull List<GameItem> list) {
            sd.c.f28159a.m(list);
        }
    }

    public static final class c extends t6 {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ vb f24655a;

        c(vb vbVar) {
            this.f24655a = vbVar;
        }

        public void J() {
            if (k1.RESET_TO_LOBBY_ON_LOGOUT.off()) {
                g3.f(this.f24655a, Navigator.AnimationType.SYMMETRIC, (Navigator.OnCompletedListener) null);
            }
        }
    }

    public static final class d implements SearchView.m {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ vb f24656a;

        d(vb vbVar) {
            this.f24656a = vbVar;
        }

        public boolean a(String str) {
            this.f24656a.p1(str);
            return true;
        }

        public boolean b(String str) {
            this.f24656a.p1(str);
            return true;
        }
    }

    @NotNull
    public static final vb n1(String str) {
        return f24649l0.a(str);
    }

    /* access modifiers changed from: private */
    public static final void o1(a2 a2Var, View view) {
        a2Var.f19211h.onActionViewExpanded();
    }

    /* access modifiers changed from: private */
    public final void p1(String str) {
        boolean z10;
        Group group;
        boolean z11 = false;
        if (str == null || str.length() == 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            str = "";
        }
        if (!Intrinsics.a(str, this.f24651i0)) {
            this.f24653k0 = false;
            this.f24651i0 = str;
            if (str.length() == 0) {
                z11 = true;
            }
            if (z11) {
                a2 a2Var = this.f24650h0;
                if (a2Var != null) {
                    group = a2Var.f19210g;
                } else {
                    group = null;
                }
                if (group != null) {
                    group.setVisibility(8);
                }
            }
            h0 c12 = c1();
            if (c12 != null) {
                c12.A0(this.f24651i0);
            }
            x3 x3Var = this.I;
            if (x3Var != null) {
                x3Var.E(true);
            }
        }
    }

    public h0 Y0(@NotNull String str) {
        boolean z10;
        b bVar = new b(this);
        JsonObject a12 = a1();
        if (getLifecycle().b() == m.b.RESUMED) {
            z10 = true;
        } else {
            z10 = false;
        }
        return new h0(str, 30, a12, (oe.d) null, z10, bVar, (BigInteger) null, (Lobby.WizardRequestData) null, (VectorString) null, (Integer) null, (JsonArray) null, 1984, (DefaultConstructorMarker) null);
    }

    @NotNull
    public FragmentDelegate.ScreenOrientation getScreenOrientation() {
        return FragmentDelegate.ScreenOrientation.DEFAULT;
    }

    @NotNull
    public String getTitleText() {
        return y6.f(i0());
    }

    @NotNull
    public String i0() {
        return "sn.branded.lobby/search-mtt";
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        e1("pkr-search-mtt");
    }

    @NotNull
    public View onCreateView(@NotNull LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        a2 c10 = a2.c(layoutInflater, viewGroup, false);
        this.f24650h0 = c10;
        ConstraintLayout b10 = c10.b();
        x3 x3Var = new x3(i0(), b4.GAME_LOADER);
        this.I = x3Var;
        x3Var.x(b10, layoutInflater, bundle);
        return b10;
    }

    public void onDestroyView() {
        this.f24650h0 = null;
        super.onDestroyView();
    }

    public void onSaveInstanceState(@NotNull Bundle bundle) {
        RecyclerView recyclerView;
        RecyclerView.p layoutManager;
        super.onSaveInstanceState(bundle);
        a2 a2Var = this.f24650h0;
        if (a2Var != null && (recyclerView = a2Var.f19206c) != null && (layoutManager = recyclerView.getLayoutManager()) != null) {
            bundle.putParcelable("KEY_RECYCLER_VIEW_STATE", layoutManager.onSaveInstanceState());
        }
    }

    public void onViewCreated(@NotNull View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        a2 a2Var = this.f24650h0;
        if (a2Var != null) {
            a2Var.f19211h.setQueryHint(z2.r("TXTCLI_Search", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null));
            a2Var.f19211h.setOnQueryTextListener(new d(this));
            a2Var.f19211h.setOnClickListener(new ub(a2Var));
        }
    }

    public void onViewStateRestored(Bundle bundle) {
        super.onViewStateRestored(bundle);
        if (bundle != null) {
            this.f24652j0 = bundle.getParcelable("KEY_RECYCLER_VIEW_STATE");
        }
    }

    /* access modifiers changed from: protected */
    public t6 z0() {
        return new c(this);
    }
}
