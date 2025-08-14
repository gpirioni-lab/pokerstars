package com.pokerstars.casinog.fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.s;
import com.pokerstars.mf.a3;
import com.pokerstars.mf.b4;
import com.pokerstars.mf.e;
import com.pokerstars.mf.f;
import com.pokerstars.mf.g3;
import com.pokerstars.mf.t6;
import com.pokerstars.mf.x3;
import com.pokerstars.mpbba.api.FragmentDelegate;
import com.pokerstars.mpbba.api.Navigator;
import com.pokerstars.mpbba.impl.utils.Notifications;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.t;
import ld.f0;
import ld.j1;
import ld.o1;
import org.jetbrains.annotations.NotNull;
import we.g0;
import we.j;

public final class kb extends q {
    @NotNull
    public static final a P = new a((DefaultConstructorMarker) null);
    /* access modifiers changed from: private */
    public static boolean Q;
    @NotNull
    private final Notifications.Listener O = new jb(this);

    public static final class a {

        /* renamed from: com.pokerstars.casinog.fragments.kb$a$a  reason: collision with other inner class name */
        static final class C0345a extends t implements Function0<String> {

            /* renamed from: l  reason: collision with root package name */
            public static final C0345a f24222l = new C0345a();

            C0345a() {
                super(0);
            }

            @NotNull
            public final String invoke() {
                return "Mf - showReconnectingScreen()";
            }
        }

        static final class b extends t implements Function0<String> {

            /* renamed from: l  reason: collision with root package name */
            public static final b f24223l = new b();

            b() {
                super(0);
            }

            @NotNull
            public final String invoke() {
                return "Mf - RECONNECT - handle_onEventConnectionPause - recreating...";
            }
        }

        public static final class c implements Navigator.OnCompletedListener {
            c() {
            }

            public void onCompleted(@NotNull Navigator.ActionResult actionResult) {
                if (Navigator.ActionResult.SUCCESS != actionResult) {
                    kb.P.b(false);
                }
            }
        }

        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final boolean a() {
            return kb.Q;
        }

        public final void b(boolean z10) {
            kb.Q = z10;
        }

        public final void c() {
            a3 a3Var = a3.f30956a;
            a3.v(a3Var, this, (f) null, (e) null, (f[]) null, C0345a.f24222l, 7, (Object) null);
            if (!a()) {
                a3.v(a3Var, this, (f) null, (e) null, (f[]) null, b.f24223l, 7, (Object) null);
                b(true);
                g3.F(new kb(), Navigator.AnimationType.NONE, new c());
            }
        }
    }

    private final void H0() {
        if (f0.A0().w0() == 0) {
            g3.h(this, (Navigator.AnimationType) null, (Navigator.OnCompletedListener) null, 6, (Object) null);
        }
    }

    /* access modifiers changed from: private */
    public static final void I0(kb kbVar, Bundle bundle, Fragment fragment) {
        kbVar.H0();
    }

    public static final void J0() {
        P.c();
    }

    @NotNull
    public FragmentDelegate.ScreenOrientation getScreenOrientation() {
        return FragmentDelegate.ScreenOrientation.DEFAULT;
    }

    @NotNull
    public String getStyleName() {
        return "@platform-screen-overlay";
    }

    @NotNull
    public String i0() {
        return "sn.gai.dontsend";
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Q = true;
        Notifications.addListener(Notifications.NotificationType.CONNECTION_STATE_CHANGE, this.O);
    }

    public View onCreateView(@NotNull LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        x3 x3Var = new x3(i0(), b4.RECONNECTING);
        this.I = x3Var;
        return x3Var.w(layoutInflater.inflate(o1.fragment_reconnecting, viewGroup, false), layoutInflater, this);
    }

    public void onDestroy() {
        Notifications.removeListener(Notifications.NotificationType.CONNECTION_STATE_CHANGE, this.O);
        Q = false;
        super.onDestroy();
    }

    public void onPause() {
        x3 x3Var;
        super.onPause();
        if (j.e(this.I) && (x3Var = this.I) != null) {
            x3Var.E(false);
        }
    }

    public void onResume() {
        x3 x3Var;
        super.onResume();
        if (j.e(this.I) && (x3Var = this.I) != null) {
            x3Var.E(true);
        }
        H0();
    }

    public void onViewCreated(@NotNull View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        x3 x3Var = this.I;
        if (x3Var != null) {
            if (getActivity() != null) {
                x3Var.D(getActivity());
            }
            x3Var.E(true);
        }
    }

    public void y0(@NotNull View view) {
        super.y0(view);
        s activity = getActivity();
        if (activity != null) {
            g0.M(activity, view, j1.lobby_tab_background, g0.d());
        }
    }

    /* access modifiers changed from: protected */
    public t6 z0() {
        return null;
    }
}
