package com.pokerstars.casinog.fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.pokerstars.casinog.views.d;
import com.pokerstars.mf.MfRAMService;
import com.pokerstars.mf.poker.MfPokerSettingsDelegate;
import com.pokerstars.mf.t6;
import com.pokerstars.mf.w1;
import com.pokerstars.mf.y7;
import kotlin.jvm.internal.DefaultConstructorMarker;
import ld.m1;
import ld.o1;
import org.jetbrains.annotations.NotNull;

public final class hb extends q {
    @NotNull
    public static final a P = new a((DefaultConstructorMarker) null);
    private MfPokerSettingsDelegate O;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final hb a() {
            return new hb();
        }
    }

    public static final class b extends MfPokerSettingsDelegate {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ hb f24108a;

        b(hb hbVar) {
            this.f24108a = hbVar;
        }

        public void d(boolean z10) {
            this.f24108a.F0();
        }
    }

    /* access modifiers changed from: private */
    public final void F0() {
        String str;
        if (MfRAMService.R1().P3()) {
            str = "poker-pff-mttupcoming";
        } else {
            str = "poker-mttupcoming";
        }
        getChildFragmentManager().q().q(m1.mainLayout, PokerCategoryUpcomingTournamentsFragment.D0.a(str, (String) null, (String) null)).j();
    }

    @NotNull
    public String i0() {
        return "sn.poker-mtt";
    }

    @NotNull
    public View onCreateView(@NotNull LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return layoutInflater.inflate(o1.fragment_tournaments_poker, viewGroup, false);
    }

    public void onDestroyView() {
        MfPokerSettingsDelegate mfPokerSettingsDelegate = this.O;
        if (mfPokerSettingsDelegate != null) {
            mfPokerSettingsDelegate.b();
        }
        this.O = null;
        super.onDestroyView();
    }

    public void onViewCreated(@NotNull View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        d.K(view, w1.L(y7.e().h("poker-tournaments-style")));
        this.O = new b(this);
        F0();
    }

    /* access modifiers changed from: protected */
    public t6 z0() {
        return null;
    }
}
