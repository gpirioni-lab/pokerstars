package com.pokerstars.casinog.views.viewholders;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Point;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.webkit.WebChromeClient;
import android.webkit.WebSettings;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.f0;
import androidx.lifecycle.m;
import androidx.lifecycle.u;
import cf.n;
import cf.p;
import cf.r;
import com.pokerstars.casinog.views.MfWebView;
import com.pokerstars.mf.MfStarsCRM;
import com.pokerstars.mf.a1;
import com.pokerstars.mf.a3;
import com.pokerstars.mf.e;
import com.pokerstars.mf.f;
import com.pokerstars.mf.q;
import com.pokerstars.mpbba.impl.utils.WebViewHelper;
import com.pokerstars.mpsrv.Error;
import java.lang.ref.WeakReference;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.m0;
import kotlin.jvm.internal.t;
import ld.m1;
import org.jetbrains.annotations.NotNull;
import we.g0;
import we.i2;
import we.k2;

@SuppressLint({"SetJavaScriptEnabled"})
public abstract class BaseJsonWebViewHolder extends n {
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    public final q f30709e;
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    private final u f30710f;
    @NotNull

    /* renamed from: g  reason: collision with root package name */
    private final d f30711g;

    public static final class BaseJsonWebViewLifecycleObserver implements u {
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        private final WeakReference<BaseJsonWebViewHolder> f30712a;
        @NotNull

        /* renamed from: b  reason: collision with root package name */
        private final WeakReference<Fragment> f30713b;

        public BaseJsonWebViewLifecycleObserver(@NotNull WeakReference<BaseJsonWebViewHolder> weakReference, @NotNull WeakReference<Fragment> weakReference2) {
            this.f30712a = weakReference;
            this.f30713b = weakReference2;
        }

        @f0(m.a.ON_RESUME)
        public final void resume() {
            Context context;
            BaseJsonWebViewHolder baseJsonWebViewHolder;
            Fragment fragment = this.f30713b.get();
            if (fragment != null && (context = fragment.getContext()) != null && (baseJsonWebViewHolder = this.f30712a.get()) != null) {
                baseJsonWebViewHolder.I(context);
            }
        }
    }

    public static final class a implements k2.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ View f30714a;

        a(View view) {
            this.f30714a = view;
        }

        public void a() {
            this.f30714a.setVisibility(8);
        }
    }

    public static final class b implements MfWebView.b {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ View f30715a;

        b(View view) {
            this.f30715a = view;
        }

        public void a() {
            this.f30715a.setVisibility(8);
        }
    }

    public static final class c implements a1 {
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        private final WeakReference<BaseJsonWebViewHolder> f30716a;
        /* access modifiers changed from: private */
        @NotNull

        /* renamed from: b  reason: collision with root package name */
        public final String f30717b;

        /* renamed from: c  reason: collision with root package name */
        private final boolean f30718c;

        static final class a extends t implements Function0<String> {

            /* renamed from: l  reason: collision with root package name */
            final /* synthetic */ c f30719l;

            /* renamed from: m  reason: collision with root package name */
            final /* synthetic */ Object f30720m;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            a(c cVar, Object obj) {
                super(0);
                this.f30719l = cVar;
                this.f30720m = obj;
            }

            @NotNull
            public final String invoke() {
                String b10 = this.f30719l.f30717b;
                Object obj = this.f30720m;
                return "Mf - Zone resolved: " + b10 + " - " + obj;
            }
        }

        static final class b extends t implements Function0<String> {

            /* renamed from: l  reason: collision with root package name */
            final /* synthetic */ c f30721l;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            b(c cVar) {
                super(0);
                this.f30721l = cVar;
            }

            @NotNull
            public final String invoke() {
                String b10 = this.f30721l.f30717b;
                return "Mf - Zone not resolved: " + b10;
            }
        }

        public c(@NotNull WeakReference<BaseJsonWebViewHolder> weakReference, @NotNull String str, boolean z10) {
            this.f30716a = weakReference;
            this.f30717b = str;
            this.f30718c = z10;
        }

        public void a(Object obj, Object obj2, Error error) {
            String str;
            BaseJsonWebViewHolder baseJsonWebViewHolder = this.f30716a.get();
            if (baseJsonWebViewHolder != null && error == null) {
                if (obj2 instanceof String) {
                    a3.f(a3.f30956a, baseJsonWebViewHolder, (f) null, (e) null, (f[]) null, new a(this, obj2), 7, (Object) null);
                    MfWebView g10 = baseJsonWebViewHolder.f30709e.g();
                    if (g10 != null) {
                        str = g10.getUrl();
                    } else {
                        str = null;
                    }
                    if (!Intrinsics.a(obj2, str)) {
                        baseJsonWebViewHolder.f30709e.e(baseJsonWebViewHolder.f30709e.g());
                        if (this.f30718c) {
                            baseJsonWebViewHolder.D((String) obj2);
                        } else {
                            baseJsonWebViewHolder.C((String) obj2);
                        }
                    }
                } else {
                    a3.R(a3.f30956a, baseJsonWebViewHolder, (f) null, (e) null, (f[]) null, new b(this), 7, (Object) null);
                }
            }
        }
    }

    public static final class d implements ViewTreeObserver.OnPreDrawListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ BaseJsonWebViewHolder f30722a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ View f30723b;

        d(BaseJsonWebViewHolder baseJsonWebViewHolder, View view) {
            this.f30722a = baseJsonWebViewHolder;
            this.f30723b = view;
        }

        /* access modifiers changed from: private */
        public static final void b(BaseJsonWebViewHolder baseJsonWebViewHolder, m0 m0Var) {
            int i10;
            MfWebView g10 = baseJsonWebViewHolder.f30709e.g();
            if (g10 != null) {
                ViewGroup.LayoutParams layoutParams = g10.getLayoutParams();
                Integer num = (Integer) m0Var.f39149a;
                if (num != null) {
                    i10 = num.intValue();
                } else {
                    i10 = -2;
                }
                layoutParams.height = i10;
                g10.requestLayout();
            }
        }

        public boolean onPreDraw() {
            T t10;
            int i10;
            ViewTreeObserver viewTreeObserver;
            m0 m0Var = new m0();
            MfWebView g10 = this.f30722a.f30709e.g();
            if (g10 != null) {
                t10 = Integer.valueOf(g10.getMeasuredHeight());
            } else {
                t10 = null;
            }
            m0Var.f39149a = t10;
            MfWebView g11 = this.f30722a.f30709e.g();
            if (!(g11 == null || (viewTreeObserver = g11.getViewTreeObserver()) == null)) {
                viewTreeObserver.removeOnPreDrawListener(this);
            }
            Integer num = (Integer) m0Var.f39149a;
            if (num != null) {
                i10 = num.intValue();
            } else {
                i10 = 0;
            }
            if (i10 != 0) {
                this.f30723b.post(new r(this.f30722a, m0Var));
            }
            return false;
        }
    }

    public BaseJsonWebViewHolder(@NotNull View view, @NotNull String str, @NotNull Fragment fragment) {
        super(view, str, fragment);
        q qVar = new q();
        this.f30709e = qVar;
        BaseJsonWebViewLifecycleObserver H = H(fragment);
        this.f30710f = H;
        this.f30711g = new d(this, view);
        qVar.e((MfWebView) view.findViewById(m1.webView));
        MfWebView g10 = qVar.g();
        if (g10 != null) {
            g10.setWebViewClient(k2.c(fragment, true, new a(view)));
            g10.setWebViewCrashListener(new b(view));
            g10.setWebChromeClient(new WebChromeClient());
            WebSettings settings = g10.getSettings();
            settings.setJavaScriptEnabled(true);
            String userAgentString = g10.getSettings().getUserAgentString();
            userAgentString = userAgentString == null ? "" : userAgentString;
            settings.setUserAgentString(userAgentString + " (PSMobile3) (PSWebCashierEmbedded)");
        }
        fragment.getLifecycle().a(H);
        view.setBackgroundColor(0);
    }

    /* access modifiers changed from: private */
    public final void C(String str) {
        ViewTreeObserver viewTreeObserver;
        MfWebView g10 = this.f30709e.g();
        if (g10 != null) {
            viewTreeObserver = g10.getViewTreeObserver();
        } else {
            viewTreeObserver = null;
        }
        J();
        if (viewTreeObserver != null) {
            viewTreeObserver.addOnPreDrawListener(this.f30711g);
        }
        MfWebView g11 = this.f30709e.g();
        if (g11 != null) {
            g11.loadUrl(str);
        }
    }

    /* access modifiers changed from: private */
    public final void D(String str) {
        MfWebView g10 = this.f30709e.g();
        if (g10 != null) {
            g10.loadUrl(str);
        }
        this.itemView.post(new cf.q(this));
    }

    /* access modifiers changed from: private */
    public static final void E(BaseJsonWebViewHolder baseJsonWebViewHolder) {
        MfWebView g10 = baseJsonWebViewHolder.f30709e.g();
        if (g10 != null) {
            g10.getLayoutParams().height = -2;
            g10.requestLayout();
        }
    }

    private final BaseJsonWebViewLifecycleObserver H(Fragment fragment) {
        return new BaseJsonWebViewLifecycleObserver(new WeakReference(this), new WeakReference(fragment));
    }

    /* access modifiers changed from: private */
    public final void I(Context context) {
        MfWebView g10 = this.f30709e.g();
        if (g10 != null) {
            if (!g10.getHasCrashed()) {
                g10 = null;
            }
            if (g10 != null) {
                this.f30709e.e(i2.m(g10, context, u()));
            }
        }
    }

    private final void J() {
        ViewTreeObserver viewTreeObserver;
        MfWebView g10 = this.f30709e.g();
        if (g10 != null && (viewTreeObserver = g10.getViewTreeObserver()) != null) {
            viewTreeObserver.removeOnPreDrawListener(this.f30711g);
        }
    }

    public static /* synthetic */ void L(BaseJsonWebViewHolder baseJsonWebViewHolder, String str, boolean z10, int i10, Object obj) {
        if (obj == null) {
            if ((i10 & 2) != 0) {
                z10 = false;
            }
            baseJsonWebViewHolder.K(str, z10);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: resolveZone");
    }

    /* access modifiers changed from: private */
    public static final void M(BaseJsonWebViewHolder baseJsonWebViewHolder, String str, boolean z10) {
        MfWebView g10 = baseJsonWebViewHolder.f30709e.g();
        if (g10 != null) {
            MfStarsCRM.o().C(str, new Point(g0.G(g10.getWidth()), g0.G(g10.getHeight())), new c(new WeakReference(baseJsonWebViewHolder), str, z10));
        }
    }

    public final void G() {
        J();
        this.f30709e.e((MfWebView) null);
        WebViewHelper.destroyWebView(this.f30709e.g());
        this.f30709e.r((MfWebView) null);
    }

    public final void K(@NotNull String str, boolean z10) {
        MfWebView g10 = this.f30709e.g();
        if (g10 != null) {
            g10.post(new p(this, str, z10));
        }
    }

    public final void N() {
        MfWebView g10 = this.f30709e.g();
        if (g10 != null) {
            g10.stopLoading();
        }
    }

    public void p() {
        super.p();
        G();
    }
}
