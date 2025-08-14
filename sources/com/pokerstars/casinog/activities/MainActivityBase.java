package com.pokerstars.casinog.activities;

import ag.q;
import android.content.DialogInterface;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.c;
import androidx.appcompat.app.d;
import androidx.core.app.e1;
import androidx.lifecycle.e0;
import androidx.lifecycle.m;
import com.google.android.exoplayer2.C;
import com.pokerstars.casinog.analytics.reporting.MfAppHealthClient;
import com.pokerstars.casinog.fragments.sd;
import com.pokerstars.casinog.fragments.x7;
import com.pokerstars.mf.MfLobbyService;
import com.pokerstars.mf.MfRAMService;
import com.pokerstars.mf.a3;
import com.pokerstars.mf.d1;
import com.pokerstars.mf.f;
import com.pokerstars.mf.f4;
import com.pokerstars.mf.g3;
import com.pokerstars.mf.k1;
import com.pokerstars.mf.s8;
import com.pokerstars.mf.t1;
import com.pokerstars.mf.t6;
import com.pokerstars.mf.z2;
import com.pokerstars.mpbba.api.Navigator;
import com.pokerstars.mpbba.api.StyleManager;
import com.pokerstars.mpbba.impl.PlatformApplicationImpl;
import com.pokerstars.mpsrv.Analytics;
import com.pokerstars.mpsrv.Authentication;
import com.pokerstars.mpsrv.Configuration;
import com.pokerstars.mpsrv.impl.WebViewUtils;
import gf.r;
import java.util.Map;
import ld.f0;
import ld.f1;
import ld.m1;
import ld.o1;
import le.p;
import md.h;
import md.i;
import md.j;
import md.k;
import md.l;
import md.n;
import md.o;
import md.t;
import md.u;
import md.v;
import rd.e;
import we.e2;
import we.g0;
import we.o0;
import we.p1;
import we.s;
import we.z;

public class MainActivityBase extends d implements t1.a {
    /* access modifiers changed from: private */

    /* renamed from: m  reason: collision with root package name */
    public static int f23723m;
    /* access modifiers changed from: private */

    /* renamed from: f  reason: collision with root package name */
    public TextView f23724f;
    /* access modifiers changed from: private */

    /* renamed from: g  reason: collision with root package name */
    public t6 f23725g;
    /* access modifiers changed from: private */

    /* renamed from: h  reason: collision with root package name */
    public int f23726h = 0;

    /* renamed from: i  reason: collision with root package name */
    private s f23727i = null;

    /* renamed from: j  reason: collision with root package name */
    private final e0<Boolean> f23728j = new n(this);

    /* renamed from: k  reason: collision with root package name */
    private long f23729k = -1;

    /* renamed from: l  reason: collision with root package name */
    private c f23730l = null;

    class a extends t6 {
        a() {
        }

        /* access modifiers changed from: private */
        public static /* synthetic */ String e0() {
            return "Mf - startUp - onEventBootstrapCompleted received...";
        }

        public void W(@NonNull String str) {
            if (MainActivityBase.this.f23724f != null) {
                MainActivityBase.this.f23724f.setText(str);
            }
        }

        public void p() {
            a3.f30956a.t(this, f.STARTUP, new b());
            b();
            MainActivityBase.this.f23725g = null;
            MainActivityBase mainActivityBase = MainActivityBase.this;
            mainActivityBase.f23726h = mainActivityBase.f23726h + 1;
            MainActivityBase.this.q0();
        }
    }

    class b implements sd.b {
        b() {
        }

        /* access modifiers changed from: private */
        public /* synthetic */ void d() {
            if (MainActivityBase.this.f23726h == 10) {
                MainActivityBase.this.q0();
            }
        }

        public void a() {
            if (MainActivityBase.this.f23726h == 10) {
                MainActivityBase.f23723m = 2;
                MainActivityBase.this.q0();
            }
        }

        public void b(boolean z10) {
            if (z10) {
                f0.M.postDelayed(new c(this), C.DEFAULT_MAX_SEEK_TO_PREVIOUS_POSITION_MS);
            }
        }
    }

    private String N(@Nullable String str) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("pyr_stylesheets");
        if (g0.F()) {
            sb2.append("_tablet");
        }
        if (str != null) {
            sb2.append("_");
            sb2.append(str);
        }
        sb2.append(".json");
        return sb2.toString();
    }

    private void O() {
        if (k1.WEB_VIEW_VERIFICATION.off() || l3.c.b(f0.y0()) != null) {
            this.f23726h++;
            q0();
        } else {
            q.y(this, (String) null, "The app requires Android System WebView installed and enabled.").setPositiveButton((CharSequence) z2.n("TXTCLI_Exit"), (DialogInterface.OnClickListener) new j(this)).setCancelable(false).create().show();
        }
        WebViewUtils.setNewChromeVersion(MfLobbyService.n1().z1(76));
    }

    private void Q() {
        if (k1.SILENT_LOGIN.on() && Configuration.isConnected() && !MfRAMService.R1().B3() && !s8.d(f0.y0())) {
            Authentication.loginSilent();
        }
    }

    private void R() {
        NetworkInfo activeNetworkInfo = ((ConnectivityManager) getSystemService("connectivity")).getActiveNetworkInfo();
        if (activeNetworkInfo == null || !activeNetworkInfo.isConnectedOrConnecting()) {
            s sVar = new s(this);
            this.f23727i = sVar;
            sVar.observeForever(this.f23728j);
            c create = q.y(this, (String) null, z2.n("TXTMOB_Network_is_no_longer_available_ELL")).setPositiveButton((CharSequence) z2.f31909a.k(), (DialogInterface.OnClickListener) null).setCancelable(false).create();
            this.f23730l = create;
            create.show();
            return;
        }
        this.f23726h++;
        q0();
    }

    private void S() {
        int i10 = f23723m;
        if (i10 != 0) {
            if (i10 == 2) {
                this.f23726h++;
                q0();
            }
        } else if (getLifecycle().b().isAtLeast(m.b.STARTED)) {
            f23723m = 1;
            g3.L(sd.E0(new b()), true, Navigator.AnimationType.NONE, new i(this));
        }
    }

    private void T(long j10) {
        MfAppHealthClient.r(new u(this, j10, f4.l()));
    }

    private void U() {
        gf.a z02;
        if (sd.a.f28145b && (z02 = f0.A0().z0()) != null) {
            String str = z02.get("&cid");
            if (p1.u(str)) {
                Analytics.setGACID(str);
            }
        }
    }

    private void V() {
        a3.f30956a.t(this, f.STARTUP, new l());
        f4.l().z("mfprefs_brand_migration_active_state", k1.BRAND_MIGRATION_ENABLED.on());
    }

    public static boolean W() {
        return f23723m == 2;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void X(DialogInterface dialogInterface, int i10) {
        finishAffinity();
        System.exit(0);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Y() {
        if (this.f23726h == 10) {
            f23723m = 2;
            q0();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Z(Navigator.ActionResult actionResult) {
        f0.M.postDelayed(new md.m(this), 6000);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ Object a0(long j10, f4 f4Var, MfAppHealthClient mfAppHealthClient) {
        mfAppHealthClient.w(com.pokerstars.casinog.analytics.reporting.b.AppLaunchTime, j10, (Map<String, ? extends Object>) null, (td.d) null);
        boolean a10 = e.a(e1.d(this));
        if (f4Var.j("NOTIFICATIONS_ENABLED", false) == a10) {
            return null;
        }
        f4Var.z("NOTIFICATIONS_ENABLED", a10);
        mfAppHealthClient.A(com.pokerstars.casinog.analytics.reporting.b.PushNotifications, a10);
        return null;
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ String b0() {
        return "Mf - startUp - set migration active state";
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ String c0(String str) {
        return "Mf - startUp - Initialized PYR Styles with " + str;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void e0(Boolean bool) {
        int i10;
        if (bool.booleanValue() && (i10 = this.f23726h) == 2) {
            this.f23726h = i10 + 1;
            q0();
        }
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ String f0(boolean z10) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Mf - Landscape/Portrait (ColdStart) Bootstrap Activity");
        sb2.append(z10 ? " - Restarting App..." : "...");
        return sb2.toString();
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ String g0() {
        return "Mf - Restarting the Application";
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ String i0() {
        return "Mf - startUp - Games Ready";
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void j0() {
        if (getLifecycle().b().isAtLeast(m.b.RESUMED)) {
            findViewById(m1.reconnecting_progress).setVisibility(0);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String k0() {
        return "Mf - startUp - statedStarter executing step: " + this.f23726h + " topLevelStatus: " + f23723m + " Lifecycle: " + getLifecycle().b().name();
    }

    private void m0(@Nullable String str, boolean z10) {
        n0(N(str), false, z10);
    }

    private void n0(@NonNull String str, boolean z10, boolean z11) {
        try {
            StyleManager.load(str, z10, z11);
            a3.f30956a.t(this, f.STARTUP, new v(str));
        } catch (Exception unused) {
            a3.f30956a.D(this, f.STARTUP, new h(str));
            if (a3.f30957b) {
                we.j.f(false);
            }
        }
    }

    private boolean o0() {
        Class<BaseSensorActivity> cls;
        boolean W = g3.W("MfLobbyMainFragment");
        if (!W || x7.K1()) {
            if (!W) {
                if (!g0.F() || !k1.RESPONSIVE_TABLET_ORIENTATION.on()) {
                    cls = null;
                } else {
                    cls = BaseSensorActivity.class;
                }
                g3.I(x7.p1(), cls, true, Navigator.AnimationType.NONE, (Navigator.OnCompletedListener) null);
            }
            return true;
        }
        PlatformApplicationImpl.navigator().reportExceptionAndRestart("Navigator inconsistency - Lobby is not opened", (Throwable) null);
        return false;
    }

    private void p0() {
        if (this.f23729k != -1) {
            T(System.currentTimeMillis() - this.f23729k);
            this.f23729k = -1;
        }
    }

    /* access modifiers changed from: private */
    public void q0() {
        a3.f30956a.t(this, f.STARTUP, new md.s(this));
        switch (this.f23726h) {
            case 0:
                z.b(new t());
                StyleManager.createInstance();
                StyleManager.addTransformer(new zf.i());
                StyleManager.addTransformer(new zf.a());
                this.f23726h++;
                q0();
                return;
            case 1:
                n0("pyr_base_stylesheets.json", true, false);
                m0("common", false);
                m0((String) null, true);
                this.f23726h++;
                q0();
                return;
            case 2:
                R();
                return;
            case 3:
                s sVar = this.f23727i;
                if (sVar != null) {
                    sVar.removeObserver(this.f23728j);
                    this.f23727i = null;
                }
                c cVar = this.f23730l;
                if (cVar != null && cVar.isShowing()) {
                    sf.e.j(this.f23730l);
                    this.f23730l = null;
                }
                if (MfRAMService.R1().X2()) {
                    this.f23726h++;
                    q0();
                    return;
                } else if (this.f23725g == null) {
                    this.f23725g = new a();
                    return;
                } else {
                    return;
                }
            case 4:
                U();
                this.f23726h++;
                q0();
                return;
            case 5:
                MfLobbyService.n1();
                this.f23726h++;
                q0();
                return;
            case 6:
                gf.j k10 = ff.a.c().k();
                if (k10 != null) {
                    k10.a();
                }
                this.f23726h++;
                q0();
                return;
            case 7:
                O();
                return;
            case 8:
                if (getLifecycle().b().isAtLeast(m.b.STARTED)) {
                    f0.A0().t0();
                    this.f23726h++;
                    q0();
                    return;
                }
                return;
            case 9:
                t1.f31678a.h(this);
                this.f23726h++;
                q0();
                return;
            case 10:
                e.c();
                S();
                return;
            case 11:
                if (t1.n() || !MfRAMService.R1().O4()) {
                    this.f23726h++;
                    q0();
                    return;
                }
                return;
            case 12:
                if (o0()) {
                    this.f23726h++;
                    q0();
                    return;
                }
                return;
            case 13:
                jf.l.j0();
                this.f23726h++;
                q0();
                return;
            case 14:
                MfLobbyService.n1().r3();
                MfLobbyService.n1().z3();
                this.f23726h++;
                q0();
                return;
            case 15:
                Q();
                this.f23726h++;
                q0();
                if (this.f23729k != -1) {
                    T(System.currentTimeMillis() - this.f23729k);
                    this.f23729k = -1;
                    return;
                }
                return;
            case 16:
                r q10 = ff.a.c().q();
                if (q10 != null) {
                    q10.b();
                }
                this.f23726h++;
                q0();
                return;
            case 17:
                p.h();
                this.f23726h++;
                q0();
                return;
            case 18:
                f0.A0().q0();
                V();
                d1.h();
                p0();
                this.f23726h++;
                q0();
                return;
            case 19:
                finish();
                return;
            default:
                return;
        }
    }

    public void P() {
        a3.f30956a.t(this, f.STARTUP, new k());
        t1.f31678a.q(this);
        q0();
    }

    /* access modifiers changed from: protected */
    public void onCreate(@Nullable Bundle bundle) {
        boolean z10;
        TextView textView;
        super.onCreate(bundle);
        f0.A0().D1(true);
        setRequestedOrientation(g0.f());
        setContentView(o1.activity_main);
        if (bundle == null || this.f23726h <= 0) {
            z10 = false;
        } else {
            z10 = true;
        }
        a3 a3Var = a3.f30956a;
        a3Var.u(this, new o(z10));
        f0 A0 = f0.A0();
        if (z10) {
            f23723m = 0;
            finish();
            a3Var.Q(this, new md.p());
            A0.onApplicationRestart();
            f4 l10 = f4.l();
            long n10 = l10.n("mfprefs_app_restart_counter");
            l10.B("mfprefs_app_restart_counter", 1 + n10);
            MfAppHealthClient.r(new md.q(n10));
            return;
        }
        this.f23729k = System.currentTimeMillis();
        A0.O1();
        ((ImageView) findViewById(m1.app_image)).setImageResource(o0.o("&logo_psc_compacted"));
        this.f23724f = (TextView) findViewById(m1.main_reconnecting_msg);
        TextView textView2 = (TextView) findViewById(m1.main_version);
        if (we.j.e(textView2)) {
            textView2.setText(e2.b());
        }
        if (3 == A0.w0() && (textView = this.f23724f) != null) {
            textView.setText(A0.x0());
        }
    }

    /* access modifiers changed from: protected */
    public void onDestroy() {
        f0.A0().D1(false);
        super.onDestroy();
    }

    public void onPause() {
        overridePendingTransition(f1.f26654b, f1.f26655c);
        super.onPause();
    }

    /* access modifiers changed from: protected */
    public void onResume() {
        super.onResume();
        f0.M.postDelayed(new md.r(this), 4000);
        q0();
    }
}
