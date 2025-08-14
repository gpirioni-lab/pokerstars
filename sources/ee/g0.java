package ee;

import ae.o1;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebResourceRequest;
import android.webkit.WebView;
import com.pokerstars.casinog.fragments.fe;
import com.pokerstars.casinog.fragments.r;
import com.pokerstars.casinog.views.MfWebView;
import com.pokerstars.mf.g3;
import com.pokerstars.mf.t6;
import com.pokerstars.mf.z2;
import com.pokerstars.mpbba.api.Navigator;
import com.pokerstars.mpsrv.impl.WebViewUtils;
import java.lang.ref.WeakReference;
import jf.a;
import jf.l;
import jf.y;
import kotlin.jvm.internal.DefaultConstructorMarker;
import ld.f0;
import org.jetbrains.annotations.NotNull;

public final class g0 extends r {
    @NotNull

    /* renamed from: a0  reason: collision with root package name */
    public static final a f25256a0 = new a((DefaultConstructorMarker) null);
    private o1 Z;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final g0 a(@NotNull String str) {
            g0 g0Var = new g0();
            Bundle bundle = new Bundle();
            bundle.putBoolean("secondary", true);
            bundle.putString("arg_url", str);
            g0Var.setArguments(bundle);
            return g0Var;
        }
    }

    public static final class b extends t6 {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ WeakReference<g0> f25257a;

        b(WeakReference<g0> weakReference) {
            this.f25257a = weakReference;
        }

        public void H(@NotNull String str) {
            g0 g0Var = this.f25257a.get();
            if (g0Var != null) {
                g3.f(g0Var, Navigator.AnimationType.SYMMETRIC, (Navigator.OnCompletedListener) null);
            }
        }
    }

    public static final class c extends com.pokerstars.casinog.views.c {
        c(String str) {
            super(str);
        }

        public boolean shouldOverrideUrlLoading(WebView webView, WebResourceRequest webResourceRequest) {
            if (webResourceRequest != null) {
                try {
                    Uri url = webResourceRequest.getUrl();
                    if (url != null) {
                        String encodedPath = url.getEncodedPath();
                        if (encodedPath != null && s.W(encodedPath, "/nemid/", false, 2, (Object) null)) {
                            return false;
                        }
                        Context y02 = f0.y0();
                        Intent intent = new Intent("android.intent.action.VIEW", url);
                        intent.addFlags(268435456);
                        y02.startActivity(intent);
                        return true;
                    }
                } catch (Throwable th2) {
                    WebViewUtils.reportWebViewException(th2, "NemIdFragment.shouldOverrideUrlLoading(WebView?, WebResourceRequest?)");
                }
            }
            return false;
        }
    }

    public static final class d implements MfWebView.b {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ g0 f25258a;

        d(g0 g0Var) {
            this.f25258a = g0Var;
        }

        public void a() {
            g3.f(this.f25258a, Navigator.AnimationType.SYMMETRIC, (Navigator.OnCompletedListener) null);
        }
    }

    @NotNull
    public String getTitleText() {
        return z2.r("TXTCLI_NemID_login", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null);
    }

    @NotNull
    public String i0() {
        return "sn.login-via-nemid";
    }

    @NotNull
    public View onCreateView(@NotNull LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        o1 c10 = o1.c(layoutInflater, viewGroup, false);
        this.Z = c10;
        return c10.b();
    }

    public void onDestroy() {
        super.onDestroy();
        l.f38944o.a().g0(y.class);
    }

    public void onDestroyView() {
        this.Z = null;
        super.onDestroyView();
    }

    public void onViewCreated(@NotNull View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        o1 o1Var = this.Z;
        if (o1Var != null) {
            o1Var.f19960b.setWebViewClient(new c(getScreenName()));
            o1Var.f19960b.setWebViewCrashListener(new d(this));
            String str = null;
            fe.c1(o1Var.f19960b, (String) null);
            Bundle arguments = getArguments();
            if (arguments != null) {
                str = arguments.getString("arg_url");
            }
            if (str != null) {
                o1Var.f19960b.loadUrl(str);
            }
        }
    }

    public boolean shouldClose() {
        l.K(l.f38944o.a(), (a.C0674a) null, 1, (Object) null);
        return super.shouldClose();
    }

    /* access modifiers changed from: protected */
    @NotNull
    public t6 z0() {
        return new b(new WeakReference(this));
    }
}
