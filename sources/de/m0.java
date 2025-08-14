package de;

import android.os.Bundle;
import android.view.View;
import com.pokerstars.mf.MfLobbyService;
import com.pokerstars.mf.MfLobbyServiceExt;
import com.pokerstars.mf.MfRAMService;
import com.pokerstars.mf.b4;
import com.pokerstars.mf.k1;
import com.pokerstars.mf.t1;
import com.pokerstars.mf.t6;
import com.pokerstars.mf.w2;
import com.pokerstars.mf.x3;
import com.pokerstars.mpbba.api.FragmentDelegate;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

public final class m0 extends m {
    @NotNull

    /* renamed from: u0  reason: collision with root package name */
    public static final a f25033u0 = new a((DefaultConstructorMarker) null);

    /* renamed from: r0  reason: collision with root package name */
    private t6 f25034r0;

    /* renamed from: s0  reason: collision with root package name */
    private w2 f25035s0;
    /* access modifiers changed from: private */

    /* renamed from: t0  reason: collision with root package name */
    public boolean f25036t0;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final m0 a() {
            return new m0();
        }
    }

    public static final class b extends t6 {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ m0 f25037a;

        b(m0 m0Var) {
            this.f25037a = m0Var;
        }

        public void E() {
            if (k1.POKER_LOBBY_RAPID_GAMES.on()) {
                this.f25037a.y1(true);
            }
        }

        public void o() {
            this.f25037a.y1(false);
        }
    }

    public static final class c extends w2 {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ m0 f25038a;

        c(m0 m0Var) {
            this.f25038a = m0Var;
        }

        public void e() {
            this.f25038a.f25036t0 = k1.POKER_LOBBY_RAPID_GAMES.on();
        }
    }

    private final void H1() {
        this.f25034r0 = new b(this);
        this.f25035s0 = new c(this);
    }

    /* access modifiers changed from: protected */
    public boolean J0(@NotNull FragmentDelegate.DrawerType drawerType) {
        return MfRAMService.R1().g3();
    }

    @NotNull
    public String i0() {
        return "sn.poker";
    }

    /* access modifiers changed from: protected */
    @NotNull
    public String o1() {
        return MfLobbyService.n1().a3();
    }

    public void onDestroyView() {
        t6 t6Var = this.f25034r0;
        if (t6Var != null) {
            t6Var.b();
        }
        this.f25034r0 = null;
        w2 w2Var = this.f25035s0;
        if (w2Var != null) {
            w2Var.b();
        }
        this.f25035s0 = null;
        super.onDestroyView();
    }

    public void onResume() {
        super.onResume();
        if (k1.LOAD_LOBBIES_WHEN_PRESENTED.on()) {
            MfLobbyServiceExt mfLobbyServiceExt = MfLobbyServiceExt.f30774a;
            if (!mfLobbyServiceExt.i(n1())) {
                mfLobbyServiceExt.k(n1());
                y1(true);
            }
        }
        if (this.f25036t0) {
            this.f25036t0 = false;
            t1.f31678a.k(q.e("casino-rapid-2"), true);
        }
    }

    public void onViewCreated(@NotNull View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        H1();
        x3 x3Var = new x3(i0(), (b4) null, 2, (DefaultConstructorMarker) null);
        this.I = x3Var;
        x3Var.x(view, getLayoutInflater(), bundle);
    }

    /* access modifiers changed from: protected */
    public boolean r1() {
        return MfLobbyServiceExt.f30774a.i(n1());
    }
}
