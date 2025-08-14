package xf;

import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import cf.o;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.pokerstars.casinog.activities.ActivityExternalHolder;
import com.pokerstars.mf.MfRAMService;
import com.pokerstars.mf.k1;
import com.pokerstars.mf.w1;
import com.pokerstars.mf.y7;
import com.pokerstars.mf.z2;
import com.pokerstars.mpbba.api.PlatformApplication;
import com.pokerstars.mpbba.api.components.MessageBoxFragment;
import com.pokerstars.mpbba.impl.styler.StyleConstants;
import com.pokerstars.mpsrv.Configuration;
import com.pokerstars.mpsrv.PYRLicense;
import hf.u0;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.t;
import ld.f0;
import ld.m1;
import le.a0;
import org.jetbrains.annotations.NotNull;
import sk.m;
import tf.q;
import we.g0;
import we.h;
import we.p1;
import ze.i;

public final class d {

    /* renamed from: a  reason: collision with root package name */
    private static boolean f40795a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private static final m f40796b = o.a(a.f40797l);

    static final class a extends t implements Function0<Handler> {

        /* renamed from: l  reason: collision with root package name */
        public static final a f40797l = new a();

        a() {
            super(0);
        }

        @NotNull
        /* renamed from: b */
        public final Handler invoke() {
            return new Handler(Looper.getMainLooper());
        }
    }

    public static final void d(Fragment fragment, View view, JsonArray jsonArray) {
        LinearLayout linearLayout;
        LinearLayout linearLayout2;
        int i10;
        JsonElement jsonElement;
        if (fragment != null) {
            if (view != null) {
                linearLayout = (LinearLayout) view.findViewById(m1.icons_container_left);
            } else {
                linearLayout = null;
            }
            if (view != null) {
                linearLayout2 = (LinearLayout) view.findViewById(m1.icons_container_right);
            } else {
                linearLayout2 = null;
            }
            if (linearLayout != null && linearLayout2 != null) {
                linearLayout.removeAllViews();
                linearLayout2.removeAllViews();
                if (jsonArray != null) {
                    i10 = jsonArray.size();
                } else {
                    i10 = 0;
                }
                if (i10 > 0) {
                    com.pokerstars.casinog.views.d.h((LinearLayout) view.findViewById(m1.icons_container_top), h("icons-container"));
                    ArrayList arrayList = new ArrayList();
                    ArrayList arrayList2 = new ArrayList();
                    for (int i11 = 0; i11 < i10; i11++) {
                        if (jsonArray != null) {
                            jsonElement = jsonArray.get(i11);
                        } else {
                            jsonElement = null;
                        }
                        JsonObject L = w1.L(jsonElement);
                        if (w1.I(L.get(TtmlNode.RIGHT), false)) {
                            arrayList2.add(L);
                        } else {
                            arrayList.add(L);
                        }
                    }
                    e(fragment, linearLayout, arrayList);
                    e(fragment, linearLayout2, arrayList2);
                }
            }
        }
    }

    private static final void e(Fragment fragment, LinearLayout linearLayout, List<JsonObject> list) {
        String N;
        for (JsonObject next : list) {
            boolean z10 = true;
            boolean I = w1.I(next.get("visibility"), true);
            if (w1.I(next.get("loginRequired"), false)) {
                if (!I || !MfRAMService.R1().B3()) {
                    z10 = false;
                }
                I = z10;
            }
            if (I && (N = w1.N(next.get(TtmlNode.TAG_STYLE))) != null) {
                i.a aVar = i.f40865a;
                o d10 = aVar.d("widget-badge", N, linearLayout, fragment);
                a0 a0Var = new a0();
                a0Var.z("responsible_gaming");
                a0Var.x(next);
                a0Var.k(w1.N(next.get("label")));
                aVar.b(d10, a0Var);
                linearLayout.addView(d10.itemView);
            }
        }
    }

    public static final void f(Fragment fragment, View view, boolean z10) {
        LinearLayout linearLayout;
        int i10;
        if (fragment != null) {
            if (view != null) {
                if (z10) {
                    i10 = m1.icons_container_bottom;
                } else {
                    i10 = m1.icons_container_top;
                }
                linearLayout = (LinearLayout) view.findViewById(i10);
            } else {
                linearLayout = null;
            }
            int i11 = 0;
            if (z10 && linearLayout != null) {
                linearLayout.setVisibility(0);
            }
            if (linearLayout != null) {
                linearLayout.removeView(linearLayout.findViewWithTag("timers"));
                com.pokerstars.casinog.views.d.h(linearLayout, h("icons-container"));
                q.a aVar = q.f39874p0;
                if (!aVar.c().S()) {
                    return;
                }
                if (t() || u() || s()) {
                    TextView textView = new TextView(fragment.getContext());
                    textView.setTag("timers");
                    if (aVar.c().y0()) {
                        i11 = linearLayout.getChildCount();
                    }
                    linearLayout.addView(textView, i11);
                    com.pokerstars.casinog.views.d.h(textView, h("main-timer-style"));
                    g().post(new e(textView));
                }
            }
        }
    }

    @NotNull
    public static final Handler g() {
        return (Handler) f40796b.getValue();
    }

    private static final JsonElement h(String str) {
        y7 e10 = y7.e();
        String o10 = q.f39874p0.c().o();
        JsonElement h10 = e10.h(StyleConstants.SpecialSymbols.STYLE_REFERENCE_PREFIX + o10 + "-" + str);
        if (!h10.isJsonObject() || h10.getAsJsonObject().size() != 0) {
            return h10;
        }
        y7 e11 = y7.e();
        return e11.h(StyleConstants.SpecialSymbols.STYLE_REFERENCE_PREFIX + str);
    }

    @NotNull
    public static final CharSequence i(boolean z10) {
        Long V1;
        String str;
        StringBuilder sb2 = new StringBuilder();
        if (r() && (V1 = MfRAMService.R1().V1()) != null) {
            sb2.append(z2.r("TXTCLI_Last_LoginX_N0", q.f39874p0.c().B().format(we.w1.G(V1.longValue(), false, 2, (Object) null).o()), (String) null, (String) null, (String) null, (String) null, 60, (Object) null));
            if (t()) {
                if (!z10 || !g0.D()) {
                    str = " | ";
                } else {
                    str = "\n";
                }
                sb2.append(str);
            }
        }
        if (t()) {
            Date s10 = we.w1.f28803a.s();
            String f10 = p1.f(z2.r("TXTCLI_TIME", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null));
            String format = q.f39874p0.c().Z().format(s10);
            sb2.append(f10 + ": " + format);
            if (u()) {
                sb2.append(" | ");
            }
        }
        if (u()) {
            sb2.append(q.f39874p0.c().a0());
            if (s()) {
                sb2.append(" | ");
            }
        }
        if (s()) {
            String R = we.w1.R(q.f39874p0.c().D());
            String f11 = p1.f(z2.r("TXTCLI_Limit", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null));
            sb2.append(f11 + ": " + R);
        }
        return sb2;
    }

    /* access modifiers changed from: private */
    public static final void j() {
        if (Configuration.getSiteId() == PYRLicense.PYRL_IT) {
            PlatformApplication.getInstance().openIdScanVerification(false);
        } else {
            hf.i.j().g((Fragment) null, u0.I("sn.verify-account"));
        }
    }

    public static final void k(boolean z10) {
        f40795a = z10;
    }

    public static final void l(@NotNull TextView textView, View view, q qVar) {
        boolean z10;
        String str;
        if (qVar == null) {
            qVar = q.f39874p0.c();
        }
        String V = qVar.V();
        String F = qVar.F();
        boolean z11 = false;
        if (V == null || V.length() == 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            int i10 = 4;
            if (view != null) {
                view.setVisibility(4);
            }
            if (qVar.N()) {
                i10 = 8;
            }
            textView.setVisibility(i10);
            return;
        }
        if (F == null || F.length() == 0) {
            z11 = true;
        }
        if (z11) {
            str = z2.r(V, (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null);
        } else {
            str = z2.r(V, F, (String) null, (String) null, (String) null, (String) null, 60, (Object) null);
        }
        textView.setText(str);
    }

    public static /* synthetic */ void m(TextView textView, View view, q qVar, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            view = null;
        }
        if ((i10 & 4) != 0) {
            qVar = null;
        }
        l(textView, view, qVar);
    }

    public static final boolean n() {
        boolean F4 = MfRAMService.R1().F4();
        if (F4) {
            h.j(z2.r("TXTCLI_We_need_to_verify_your_account_ELL", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null), (Fragment) null, true, (Runnable) null, r.m(new MessageBoxFragment.AlertScreenButton(z2.r("TXTCLI_Verify_My_Account", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null), "verifyMyAccount", new a()), new MessageBoxFragment.AlertScreenButton(z2.r("TXTCLI_Close", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null), "close", new b())), 0, (String) null, 96, (Object) null);
        }
        return F4;
    }

    /* access modifiers changed from: private */
    public static final void o() {
    }

    public static final synchronized boolean p(long j10) {
        boolean z10;
        String str;
        synchronized (d.class) {
            z10 = true;
            boolean z11 = false;
            if (f40795a) {
                f40795a = false;
                String r10 = z2.r("TXTCLI_As_a_security_feature_you_have_ELL", String.valueOf(j10), (String) null, (String) null, (String) null, (String) null, 60, (Object) null);
                q.a aVar = q.f39874p0;
                String F = aVar.c().F();
                String c10 = aVar.c().c();
                if (c10 == null) {
                    String V = aVar.c().V();
                    if (V != null) {
                        if (F == null || F.length() == 0) {
                            z11 = true;
                        }
                        if (z11) {
                            str = z2.r(V, (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null);
                        } else {
                            str = z2.r(V, F, (String) null, (String) null, (String) null, (String) null, 60, (Object) null);
                        }
                        c10 = str;
                    } else {
                        c10 = null;
                    }
                }
                if (!TextUtils.isEmpty(c10)) {
                    r10 = c10 + "\n\n" + r10;
                }
                String str2 = r10;
                if (f0.A0().w()) {
                    ActivityExternalHolder.a.b(ActivityExternalHolder.f23710k, (String) null, str2, false, (ArrayList) null, 13, (Object) null);
                    f0.A0().x(ActivityExternalHolder.d.DIALOG_PROPERTY);
                } else {
                    f0.M.postDelayed(new c(str2), 2500);
                }
            } else {
                z10 = false;
            }
        }
        return z10;
    }

    /* access modifiers changed from: private */
    public static final void q(String str) {
        h.j(str, (Fragment) null, true, (Runnable) null, (List) null, 0, (String) null, 120, (Object) null);
    }

    public static final boolean r() {
        if (!q.f39874p0.c().G0() || !MfRAMService.R1().B3()) {
            return false;
        }
        return true;
    }

    public static final boolean s() {
        return q.f39874p0.c().H0() && MfRAMService.R1().B3();
    }

    public static final boolean t() {
        return q.f39874p0.c().I0();
    }

    public static final boolean u() {
        if (!q.f39874p0.c().J0() || !k1.SESSION_TIMER.on() || !MfRAMService.R1().B3()) {
            return false;
        }
        return true;
    }
}
