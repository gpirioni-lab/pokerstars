package com.pokerstars.casinog.fragments;

import ae.n2;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.pokerstars.casinog.views.MfLinearLayoutManager;
import com.pokerstars.mf.MfLobbyService;
import com.pokerstars.mf.g3;
import com.pokerstars.mf.k1;
import com.pokerstars.mf.t6;
import com.pokerstars.mf.w1;
import com.pokerstars.mf.y6;
import com.pokerstars.mf.y7;
import com.pokerstars.mpbba.api.Navigator;
import com.pokerstars.mppoker.Lobby;
import hf.i;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.p;
import nd.u0;
import org.jetbrains.annotations.NotNull;
import vf.q;

public final class wd extends r {
    @NotNull

    /* renamed from: f0  reason: collision with root package name */
    public static final a f24698f0 = new a((DefaultConstructorMarker) null);
    private boolean Z;
    /* access modifiers changed from: private */

    /* renamed from: a0  reason: collision with root package name */
    public n2 f24699a0;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final wd a() {
            return new wd();
        }
    }

    public static final class b extends t6 {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ wd f24700a;

        b(wd wdVar) {
            this.f24700a = wdVar;
        }

        public void J() {
            this.f24700a.onLogout();
        }

        public void Y() {
            RecyclerView.h hVar;
            RecyclerView recyclerView;
            n2 Y0 = this.f24700a.f24699a0;
            if (Y0 == null || (recyclerView = Y0.f19910b) == null) {
                hVar = null;
            } else {
                hVar = recyclerView.getAdapter();
            }
            if (hVar instanceof u0) {
                ((u0) hVar).J(z.V0(q.E()));
            }
        }
    }

    /* synthetic */ class c extends p implements Function1<le.u0, Unit> {
        c(Object obj) {
            super(1, obj, wd.class, "onViewTournamentsButtonClicked", "onViewTournamentsButtonClicked(Lcom/pokerstars/casinog/models/TournamentTicket;)V", 0);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            j((le.u0) obj);
            return Unit.f39065a;
        }

        public final void j(@NotNull le.u0 u0Var) {
            ((wd) this.receiver).d1(u0Var);
        }
    }

    /* synthetic */ class d extends p implements Function1<Boolean, Unit> {
        d(Object obj) {
            super(1, obj, wd.class, "onTicketsUpdated", "onTicketsUpdated(Z)V", 0);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            j(((Boolean) obj).booleanValue());
            return Unit.f39065a;
        }

        public final void j(boolean z10) {
            ((wd) this.receiver).c1(z10);
        }
    }

    @NotNull
    public static final wd b1() {
        return f24698f0.a();
    }

    /* access modifiers changed from: private */
    public final void c1(boolean z10) {
        this.Z = z10;
    }

    /* access modifiers changed from: private */
    public final void d1(le.u0 u0Var) {
        i.j().g(this, hf.u0.K("sn.tournament.ticket.detail", u0Var.e(), y6.b.PUSHED));
    }

    public List<View> getLeftButtons() {
        return null;
    }

    @NotNull
    public String getTitleText() {
        return y6.f(i0());
    }

    @NotNull
    public String i0() {
        return "sn.tournament.tickets";
    }

    @NotNull
    public View onCreateView(@NotNull LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        n2 c10 = n2.c(layoutInflater, viewGroup, false);
        this.f24699a0 = c10;
        return c10.b();
    }

    public void onDestroyView() {
        this.f24699a0 = null;
        super.onDestroyView();
    }

    /* access modifiers changed from: protected */
    public void onLogout() {
        if (k1.RESET_TO_LOBBY_ON_LOGOUT.off()) {
            g3.h(this, Navigator.AnimationType.SYMMETRIC, (Navigator.OnCompletedListener) null, 4, (Object) null);
        }
    }

    public void onPause() {
        super.onPause();
        if (this.Z) {
            MfLobbyService.n1().t2(false);
            this.Z = false;
        }
    }

    public void onResume() {
        super.onResume();
        Lobby.requestTournamentTickets();
    }

    public void onViewCreated(@NotNull View view, Bundle bundle) {
        RecyclerView recyclerView;
        super.onViewCreated(view, bundle);
        n2 n2Var = this.f24699a0;
        if (n2Var != null && (recyclerView = n2Var.f19910b) != null) {
            recyclerView.setLayoutManager(new MfLinearLayoutManager(view.getContext(), 1, false));
            recyclerView.setAdapter(new u0(z.V0(q.E()), new c(this), new d(this)));
        }
    }

    public void y0(@NotNull View view) {
        super.y0(view);
        com.pokerstars.casinog.views.d.K(view, w1.L(y7.e().h("pkr-tournament-tickets-style")));
    }

    /* access modifiers changed from: protected */
    @NotNull
    public t6 z0() {
        return new b(this);
    }
}
