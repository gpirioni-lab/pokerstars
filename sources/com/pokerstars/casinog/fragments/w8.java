package com.pokerstars.casinog.fragments;

import ae.p1;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import com.pokerstars.casinog.views.MfLinearLayoutManager;
import com.pokerstars.mf.MfLobbyService;
import com.pokerstars.mf.d8;
import com.pokerstars.mf.w1;
import com.pokerstars.mf.y7;
import com.pokerstars.mpbba.impl.styler.StyleConstants;
import com.pokerstars.mppoker.TournamentProvider;
import kotlin.jvm.internal.DefaultConstructorMarker;
import ld.o1;
import nd.b0;
import org.jetbrains.annotations.NotNull;
import vf.r0;

public class w8 extends Fragment {
    @NotNull
    public static final a Z = new a((DefaultConstructorMarker) null);
    private d8 I;
    /* access modifiers changed from: private */
    @NotNull
    public b K = b.ON_SCREEN;
    private boolean L;
    private final boolean O;
    /* access modifiers changed from: private */
    public int P;
    /* access modifiers changed from: private */
    public int Q;
    /* access modifiers changed from: private */
    public boolean R;
    private final long S;
    private b0 T;
    private p1 X;
    /* access modifiers changed from: private */
    public boolean Y;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final w8 a() {
            w8 w8Var = new w8();
            Bundle bundle = new Bundle();
            bundle.putString("ARG_TOURNAMENT_DESC", r0.l2());
            w8Var.setArguments(bundle);
            return w8Var;
        }
    }

    public enum b {
        TOP_SCREEN,
        BOTTOM_SCREEN,
        ON_SCREEN
    }

    public static final class c extends d8 {

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ w8 f24692b;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        c(String str, w8 w8Var) {
            super(str);
            this.f24692b = w8Var;
        }

        public void f() {
            if (this.f24692b.R) {
                this.f24692b.Y = true;
            } else {
                this.f24692b.R0();
            }
        }
    }

    public static final class d extends RecyclerView.u {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ w8 f24693a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ MfLinearLayoutManager f24694b;

        d(w8 w8Var, MfLinearLayoutManager mfLinearLayoutManager) {
            this.f24693a = w8Var;
            this.f24694b = mfLinearLayoutManager;
        }

        public void onScrollStateChanged(@NotNull RecyclerView recyclerView, int i10) {
            boolean z10;
            w8 w8Var = this.f24693a;
            if (i10 != 0) {
                z10 = true;
            } else {
                z10 = false;
            }
            w8Var.R = z10;
            if (!this.f24693a.R && this.f24693a.Y) {
                this.f24693a.R0();
            }
        }

        public void onScrolled(@NotNull RecyclerView recyclerView, int i10, int i11) {
            b bVar;
            r0 r0Var = r0.f40477a;
            if (r0Var.f0() >= 0) {
                this.f24693a.P = this.f24694b.findFirstVisibleItemPosition();
                this.f24693a.Q = this.f24694b.findLastVisibleItemPosition();
                if (this.f24693a.P > r0Var.f0()) {
                    bVar = b.TOP_SCREEN;
                } else if (this.f24693a.Q < r0Var.f0()) {
                    bVar = b.BOTTOM_SCREEN;
                } else {
                    bVar = b.ON_SCREEN;
                }
                if (this.f24693a.K != bVar) {
                    this.f24693a.K = bVar;
                    this.f24693a.P0();
                    this.f24693a.O0();
                }
            }
        }
    }

    public w8() {
        boolean z10;
        if (r0.f40477a.F() > 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        this.O = z10;
        this.S = MfLobbyService.n1().l1();
    }

    private final void L0() {
        String M0 = M0();
        if (M0 != null) {
            this.I = new c(M0, this);
        }
    }

    private final String M0() {
        Bundle arguments = getArguments();
        if (arguments != null) {
            return arguments.getString("ARG_TOURNAMENT_DESC");
        }
        return null;
    }

    private final void N0() {
        int f02 = r0.f40477a.f0();
        if (f02 >= 0) {
            int i10 = this.P;
            int i11 = i10 + 1;
            int i12 = this.Q;
            boolean z10 = false;
            if (f02 < i12 && i11 <= f02) {
                z10 = true;
            }
            if (z10) {
                this.K = b.ON_SCREEN;
            } else if (i10 > f02) {
                this.K = b.TOP_SCREEN;
            } else if (i12 < f02) {
                this.K = b.BOTTOM_SCREEN;
            }
            O0();
        }
    }

    /* access modifiers changed from: private */
    public final void O0() {
        int i10;
        int i11;
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
        if (this.K == b.TOP_SCREEN) {
            i10 = 48;
        } else {
            i10 = 80;
        }
        layoutParams.gravity = i10;
        p1 p1Var = this.X;
        if (p1Var != null) {
            p1Var.f20009e.setLayoutParams(layoutParams);
            LinearLayout linearLayout = p1Var.f20009e;
            if (this.K == b.ON_SCREEN) {
                i11 = 4;
            } else {
                i11 = 0;
            }
            linearLayout.setVisibility(i11);
        }
    }

    /* access modifiers changed from: private */
    public final void P0() {
        TournamentProvider.Player h12;
        String str;
        p1 p1Var = this.X;
        if (p1Var != null) {
            r0 r0Var = r0.f40477a;
            int f02 = r0Var.f0();
            if (f02 >= 0 && (h12 = r0Var.h1((long) f02)) != null) {
                String k10 = we.p1.k(h12.getCountryCode());
                p1Var.f20018n.setText(h12.getRank());
                TextView textView = p1Var.f20012h;
                if (!this.O) {
                    str = "";
                } else if (r.E(h12.getBounty())) {
                    str = "---";
                } else {
                    str = h12.getBounty();
                }
                textView.setText(str);
                p1Var.f20014j.setText(h12.getChipsOrPrize());
                TextView textView2 = p1Var.f20016l;
                String name = h12.getName();
                textView2.setText(k10 + StyleConstants.SpecialSymbols.STRING_ARRAY_DELIM_REGEX + name);
            }
            p1Var.f20018n.invalidate();
            p1Var.f20012h.invalidate();
            p1Var.f20014j.invalidate();
            p1Var.f20016l.invalidate();
        }
    }

    private final void Q0() {
        p1 p1Var = this.X;
        if (p1Var != null) {
            RecyclerView recyclerView = p1Var.f20011g;
            b0 b0Var = new b0();
            this.T = b0Var;
            b0Var.G(r0.f40477a.N1());
            recyclerView.setAdapter(this.T);
            MfLinearLayoutManager mfLinearLayoutManager = new MfLinearLayoutManager(getActivity(), 1, false);
            recyclerView.setLayoutManager(mfLinearLayoutManager);
            this.L = true;
            recyclerView.setItemAnimator((RecyclerView.m) null);
            recyclerView.addOnScrollListener(new d(this, mfLinearLayoutManager));
        }
    }

    /* access modifiers changed from: private */
    public final void R0() {
        b0 b0Var;
        r0 r0Var = r0.f40477a;
        if (r0Var.Q2()) {
            if (!this.L) {
                Q0();
            } else {
                p1 p1Var = this.X;
                if (!(p1Var == null || p1Var.f20011g == null || (b0Var = this.T) == null)) {
                    b0Var.G(r0Var.N1());
                }
            }
            P0();
            N0();
            this.Y = false;
        }
    }

    public View onCreateView(@NotNull LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return layoutInflater.inflate(o1.fragment_players_screen, viewGroup, false);
    }

    public void onDestroyView() {
        d8 d8Var = this.I;
        if (d8Var != null) {
            d8Var.a();
        }
        this.I = null;
        this.L = false;
        this.X = null;
        super.onDestroyView();
    }

    public void onPause() {
        r0.f40477a.z3();
        super.onPause();
    }

    public void onResume() {
        super.onResume();
        r0.f40477a.w3(this.S);
    }

    public void onViewCreated(@NotNull View view, Bundle bundle) {
        TextView textView;
        int i10;
        super.onViewCreated(view, bundle);
        p1 a10 = p1.a(view);
        this.X = a10;
        if (a10 != null) {
            textView = a10.f20013i;
        } else {
            textView = null;
        }
        if (textView != null) {
            if (this.O) {
                i10 = 0;
            } else {
                i10 = 4;
            }
            textView.setVisibility(i10);
        }
        L0();
        com.pokerstars.casinog.views.d.K(view, w1.L(y7.e().h("poker-tournament-inplay-players-style")));
    }
}
