package de;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import com.pokerstars.mf.MfCasinoBonusGameDelegate;
import com.pokerstars.mf.MfLobbyService;
import com.pokerstars.mf.MfLobbyServiceExt;
import com.pokerstars.mf.MfRAMService;
import com.pokerstars.mf.b4;
import com.pokerstars.mf.f4;
import com.pokerstars.mf.k1;
import com.pokerstars.mf.l1;
import com.pokerstars.mf.s1;
import com.pokerstars.mf.t1;
import com.pokerstars.mf.t6;
import com.pokerstars.mf.w2;
import com.pokerstars.mf.x3;
import com.pokerstars.mpbba.api.FragmentDelegate;
import com.urbanairship.remotedata.RemoteData;
import java.lang.ref.WeakReference;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.ranges.IntRange;
import ld.f0;
import ld.m1;
import ld.o1;
import org.jetbrains.annotations.NotNull;

public class a0 extends h {
    /* access modifiers changed from: private */
    public static WeakReference<a0> A0;
    @NotNull

    /* renamed from: z0  reason: collision with root package name */
    public static final a f24935z0 = new a((DefaultConstructorMarker) null);

    /* renamed from: r0  reason: collision with root package name */
    private t6 f24936r0;

    /* renamed from: s0  reason: collision with root package name */
    private MfCasinoBonusGameDelegate f24937s0;

    /* renamed from: t0  reason: collision with root package name */
    private w2 f24938t0;
    /* access modifiers changed from: private */

    /* renamed from: u0  reason: collision with root package name */
    public boolean f24939u0;

    /* renamed from: v0  reason: collision with root package name */
    private boolean f24940v0;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: w0  reason: collision with root package name */
    public String f24941w0 = "sn.casino";
    /* access modifiers changed from: private */

    /* renamed from: x0  reason: collision with root package name */
    public boolean f24942x0;

    /* renamed from: y0  reason: collision with root package name */
    private long f24943y0;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ a0 d(a aVar, String str, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = "sn.casino";
            }
            return aVar.c(str);
        }

        @NotNull
        public final a0 a(@NotNull String str) {
            a0 a0Var;
            WeakReference<a0> b10 = b();
            if (b10 == null || (a0Var = b10.get()) == null) {
                a0 a0Var2 = new a0();
                e(new WeakReference(a0Var2));
                a0Var2.f24941w0 = str;
                return a0Var2;
            }
            a0Var.f24941w0 = str;
            return a0Var;
        }

        public final WeakReference<a0> b() {
            return a0.A0;
        }

        @NotNull
        public final a0 c(@NotNull String str) {
            e(new WeakReference(new a0()));
            return a(str);
        }

        public final void e(WeakReference<a0> weakReference) {
            a0.A0 = weakReference;
        }
    }

    public static final class b extends t6 {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ a0 f24944a;

        b(a0 a0Var) {
            this.f24944a = a0Var;
        }

        public void J() {
            this.f24944a.f24939u0 = true;
        }
    }

    public static final class c extends MfCasinoBonusGameDelegate {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ a0 f24945a;

        c(a0 a0Var) {
            this.f24945a = a0Var;
        }

        public void c() {
            MfLobbyService.n1().P();
            this.f24945a.y1(false);
        }
    }

    public static final class d extends w2 {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ a0 f24946a;

        d(a0 a0Var) {
            this.f24946a = a0Var;
        }

        /* access modifiers changed from: private */
        public static final void l(a0 a0Var) {
            View view = a0Var.getView();
            SwipeRefreshLayout swipeRefreshLayout = view != null ? (SwipeRefreshLayout) view.findViewById(m1.swipeToRefreshCasino) : null;
            if (swipeRefreshLayout != null) {
                swipeRefreshLayout.setRefreshing(false);
            }
        }

        public void e() {
            this.f24946a.f24942x0 = true;
        }

        public void g(boolean z10) {
            this.f24946a.N1();
            f0.M.postDelayed(new b0(this.f24946a), 200);
        }
    }

    /* access modifiers changed from: private */
    public final void N1() {
        boolean on2 = k1.CASINO_DISABLED.on();
        f4.b bVar = f4.f31157e;
        if (on2 != f4.k(bVar.a(), "mfprefs_is_casino_banner_updated", false, 2, (Object) null)) {
            bVar.a().z("mfprefs_is_casino_banner_updated", on2);
            Q1(on2);
            MfLobbyService.n1().h3("games");
        }
    }

    private final void O1() {
        this.f24936r0 = new b(this);
        this.f24937s0 = new c(this);
        this.f24938t0 = new d(this);
    }

    @NotNull
    public static final a0 P1(@NotNull String str) {
        return f24935z0.a(str);
    }

    private final void Q1(boolean z10) {
        View view = this.f24994i0;
        if (view != null) {
            s1.N();
            boolean z11 = false;
            if (!z10 || l1.h()) {
                int i10 = 1;
                if (this.f24994i0.getVisibility() == 0) {
                    z11 = true;
                }
                if (z11) {
                    int S0 = MfLobbyService.n1().S0();
                    int Q0 = MfLobbyService.n1().Q0();
                    if (S0 == 0) {
                        S0 = 1;
                    }
                    int i11 = 10;
                    if (Q0 == 0) {
                        Q0 = 10;
                    }
                    if (S0 <= Q0) {
                        i10 = S0;
                        i11 = Q0;
                    }
                    f0.M.postDelayed(new z(view), ((long) m.p(new IntRange(i10, i11), kotlin.random.c.f39167a)) * ((long) 1000));
                    return;
                }
                return;
            }
            view.setVisibility(0);
            view.bringToFront();
            TextView textView = (TextView) this.f24994i0.findViewById(m1.banner_msg);
            if (textView != null) {
                textView.setText(MfLobbyService.n1().R0());
            }
            com.pokerstars.casinog.views.d.M(this.f24994i0, "casino_banner");
        }
    }

    /* access modifiers changed from: private */
    public static final void R1(View view) {
        view.setVisibility(8);
    }

    /* access modifiers changed from: private */
    public static final void S1(a0 a0Var, SwipeRefreshLayout swipeRefreshLayout) {
        long currentTimeMillis = System.currentTimeMillis();
        if (currentTimeMillis - a0Var.f24943y0 > RemoteData.DEFAULT_FOREGROUND_REFRESH_INTERVAL_MS) {
            a0Var.f24943y0 = currentTimeMillis;
            s1.g();
            t1.l(t1.f31678a, (List) null, true, 1, (Object) null);
            return;
        }
        swipeRefreshLayout.setRefreshing(false);
    }

    /* access modifiers changed from: protected */
    public boolean J0(@NotNull FragmentDelegate.DrawerType drawerType) {
        return !l1.g("poker");
    }

    public void P() {
        MfRAMService.R1().R5();
        y1(true);
        super.P();
    }

    @NotNull
    public String i0() {
        return this.f24941w0;
    }

    /* access modifiers changed from: protected */
    @NotNull
    public String o1() {
        return "rows";
    }

    public View onCreateView(@NotNull LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return layoutInflater.inflate(o1.fragment_lobby_casino, viewGroup, false);
    }

    public void onDestroyView() {
        t6 t6Var = this.f24936r0;
        if (t6Var != null) {
            t6Var.b();
        }
        this.f24936r0 = null;
        MfCasinoBonusGameDelegate mfCasinoBonusGameDelegate = this.f24937s0;
        if (mfCasinoBonusGameDelegate != null) {
            mfCasinoBonusGameDelegate.b();
        }
        this.f24937s0 = null;
        w2 w2Var = this.f24938t0;
        if (w2Var != null) {
            w2Var.b();
        }
        this.f24938t0 = null;
        super.onDestroyView();
    }

    public void onFragmentFocusChanged(boolean z10) {
        super.onFragmentFocusChanged(z10);
        this.f24940v0 = z10;
        if (z10) {
            sd.a.h(getScreenName());
        }
    }

    public void onPause() {
        SwipeRefreshLayout swipeRefreshLayout;
        View view = getView();
        if (view != null) {
            swipeRefreshLayout = (SwipeRefreshLayout) view.findViewById(m1.swipeToRefreshCasino);
        } else {
            swipeRefreshLayout = null;
        }
        if (swipeRefreshLayout != null) {
            swipeRefreshLayout.setRefreshing(false);
        }
        super.onPause();
    }

    public void onResume() {
        super.onResume();
        N1();
        if (k1.LOAD_LOBBIES_WHEN_PRESENTED.on()) {
            MfLobbyServiceExt mfLobbyServiceExt = MfLobbyServiceExt.f30774a;
            if (!mfLobbyServiceExt.i("casino")) {
                mfLobbyServiceExt.k("casino");
                y1(true);
            }
        }
        if (this.f24942x0) {
            this.f24942x0 = false;
            s1.h("casino-rapid-2");
            t1.l(t1.f31678a, q.e("casino-rapid-2"), false, 2, (Object) null);
        }
    }

    public void onViewCreated(@NotNull View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        f4.f31157e.a().z("mfprefs_is_casino_banner_updated", false);
        x3 x3Var = new x3(i0(), (b4) null, 2, (DefaultConstructorMarker) null);
        this.I = x3Var;
        x3Var.x(view, getLayoutInflater(), bundle);
        O1();
        View view2 = this.f24992g0;
        if (view2 != null) {
            view2.setTag("casino_tab_scroll_view");
        }
        SwipeRefreshLayout swipeRefreshLayout = (SwipeRefreshLayout) view.findViewById(m1.swipeToRefreshCasino);
        if (swipeRefreshLayout != null) {
            swipeRefreshLayout.setOnRefreshListener(new y(this, swipeRefreshLayout));
        }
    }

    /* access modifiers changed from: protected */
    public boolean r1() {
        return MfLobbyServiceExt.f30774a.i("casino");
    }
}
