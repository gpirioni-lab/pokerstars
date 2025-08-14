package com.pokerstars.casinog.fragments;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.MutableContextWrapper;
import android.graphics.Bitmap;
import android.graphics.Paint;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import android.webkit.CookieManager;
import android.webkit.WebResourceRequest;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.fragment.app.Fragment;
import com.google.android.exoplayer2.ExoPlayer;
import com.google.android.exoplayer2.metadata.icy.IcyHeaders;
import com.pokerstars.casinog.views.MfWebView;
import com.pokerstars.casinog.views.c;
import com.pokerstars.mf.MfLobbyService;
import com.pokerstars.mf.MfRAMService;
import com.pokerstars.mf.g3;
import com.pokerstars.mf.h1;
import com.pokerstars.mf.k1;
import com.pokerstars.mf.l1;
import com.pokerstars.mf.t6;
import com.pokerstars.mpbba.api.FragmentDelegate;
import com.pokerstars.mpbba.api.NavigationBarDelegate;
import com.pokerstars.mpbba.api.Navigator;
import com.pokerstars.mpbba.api.utils.UrlUtils;
import com.pokerstars.mpbba.impl.components.WebComponentsConstants;
import com.pokerstars.mpbba.impl.utils.WebViewHelper;
import com.pokerstars.mpsrv.PYRBrand;
import com.pokerstars.mpsrv.PYRPanicSelfExcludeStatus;
import com.pokerstars.mpsrv.impl.WebViewUtils;
import hf.i;
import hf.u0;
import java.util.Locale;
import ld.f0;
import ld.m1;
import ld.o1;
import le.g0;
import nf.d;
import tf.q;
import uf.e;
import we.b2;
import we.f1;
import we.i2;
import we.j;
import we.p1;
import we.x0;

public class fe extends r {

    /* renamed from: s0  reason: collision with root package name */
    protected static final String f24025s0 = b2.a();

    /* renamed from: t0  reason: collision with root package name */
    private static final String f24026t0 = b2.a();

    /* renamed from: u0  reason: collision with root package name */
    private static final String f24027u0 = b2.a();

    /* renamed from: v0  reason: collision with root package name */
    private static final String f24028v0 = b2.a();

    /* renamed from: w0  reason: collision with root package name */
    private static final String f24029w0 = b2.a();

    /* renamed from: x0  reason: collision with root package name */
    private static final String f24030x0 = b2.a();

    /* renamed from: y0  reason: collision with root package name */
    private static final String f24031y0 = b2.a();
    @Nullable
    protected MfWebView Z;
    @Nullable

    /* renamed from: a0  reason: collision with root package name */
    FrameLayout f24032a0;

    /* renamed from: f0  reason: collision with root package name */
    boolean f24033f0 = false;

    /* renamed from: g0  reason: collision with root package name */
    protected String f24034g0;
    @Nullable

    /* renamed from: h0  reason: collision with root package name */
    private String f24035h0;

    /* renamed from: i0  reason: collision with root package name */
    private String f24036i0;

    /* renamed from: j0  reason: collision with root package name */
    protected int f24037j0 = -1;

    /* renamed from: k0  reason: collision with root package name */
    protected boolean f24038k0 = true;

    /* renamed from: l0  reason: collision with root package name */
    protected boolean f24039l0 = true;

    /* renamed from: m0  reason: collision with root package name */
    protected PYRPanicSelfExcludeStatus f24040m0 = PYRPanicSelfExcludeStatus.PYRPSE_StatusNone;
    @Nullable

    /* renamed from: n0  reason: collision with root package name */
    protected String f24041n0;
    @Nullable

    /* renamed from: o0  reason: collision with root package name */
    protected String f24042o0;
    @Nullable

    /* renamed from: p0  reason: collision with root package name */
    protected String f24043p0;
    @Nullable

    /* renamed from: q0  reason: collision with root package name */
    protected g0 f24044q0;

    /* renamed from: r0  reason: collision with root package name */
    protected t6 f24045r0 = new a();

    class a extends t6 {
        a() {
        }

        public void J() {
            if (fe.this.z1()) {
                fe.this.dismiss();
            }
        }
    }

    public static void a1(@NonNull Uri.Builder builder, int i10, int i11) {
        String str;
        PYRBrand pYRBrand;
        boolean z10;
        builder.appendQueryParameter("ng_loggedIn", f1.a(MfRAMService.R1().B3()));
        String I0 = f0.A0().I0();
        Locale locale = Locale.ROOT;
        builder.appendQueryParameter("ng_currency", I0.toUpperCase(locale));
        if (we.g0.F()) {
            str = "tablet";
        } else {
            str = "phone";
        }
        builder.appendQueryParameter("ng_device", str);
        builder.appendQueryParameter("ng_source", p1.E((String) null, com.sumsub.sentry.a.f32726h));
        if (i10 > 0 && i11 > 0) {
            boolean z11 = we.g0.z();
            if (i10 < i11) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z11 ^ z10) {
                int i12 = i11;
                i11 = i10;
                i10 = i12;
            }
            builder.appendQueryParameter("ng_size", i10 + "x" + i11);
        }
        builder.appendQueryParameter("ng_video", f1.a(false));
        PYRBrand brand = MfRAMService.R1().w2().getBrand();
        PYRBrand P0 = MfRAMService.R1().P0();
        if (!builder.toString().contains("ng_brand")) {
            if (!MfRAMService.R1().W6() || !l1.h()) {
                pYRBrand = brand;
            } else {
                pYRBrand = P0;
            }
            builder.appendQueryParameter("ng_brand", String.valueOf(pYRBrand.swigValue()));
        }
        if (P0 != brand) {
            builder.appendQueryParameter("ng_alt_brand", String.valueOf(P0.swigValue()));
        }
        builder.appendQueryParameter("ng_language", f0.E0());
        if (!builder.toString().contains("ng_license")) {
            builder.appendQueryParameter("ng_license", q.l().o().toLowerCase(locale));
        }
        if (!builder.toString().contains("ng_country")) {
            builder.appendQueryParameter("ng_country", MfRAMService.R1().M1().toLowerCase(locale));
        }
        if (!builder.toString().contains("ng_region")) {
            builder.appendQueryParameter("ng_region", MfRAMService.R1().N1().toLowerCase(locale));
        }
        builder.appendQueryParameter("ng_cbn", MfLobbyService.n1().W0());
        builder.appendQueryParameter("ng_platform", "android-" + Build.VERSION.SDK_INT);
        builder.appendQueryParameter("ng_host", "playStore");
        builder.appendQueryParameter("ng_mem", String.valueOf(x0.a()));
        boolean contains = builder.toString().contains("ng_regulatory_banned");
        String str2 = IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE;
        if (!contains) {
            builder.appendQueryParameter("ng_regulatory_banned", e.f40058a.f() ? str2 : SessionDescription.SUPPORTED_SDP_VERSION);
        }
        if (!builder.toString().contains("ng_self_excluded")) {
            if (!e.f40058a.g()) {
                str2 = SessionDescription.SUPPORTED_SDP_VERSION;
            }
            builder.appendQueryParameter("ng_self_excluded", str2);
        }
        builder.appendQueryParameter("ng_darkmode", f1.a(we.g0.d()));
    }

    private void b1(View view) {
        boolean z10;
        this.f24032a0 = (FrameLayout) view.findViewById(m1.webscreen_fragment_layout);
        int i10 = 0;
        view.setBackgroundColor(0);
        MfWebView mfWebView = this.Z;
        if (mfWebView == null) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            MfWebView mfWebView2 = new MfWebView(new MutableContextWrapper(view.getContext()));
            this.Z = mfWebView2;
            mfWebView2.setBackgroundColor(0);
            this.Z.setWebViewClient(new b(this.f24036i0));
            this.Z.setWebViewCrashListener(new de(this));
            c1(this.Z, (String) null);
            this.Z.setScrollbarFadingEnabled(false);
            this.Z.setVerticalScrollBarEnabled(false);
            this.Z.setHorizontalScrollBarEnabled(false);
            this.Z.getSettings().setSaveFormData(false);
        } else if (mfWebView.getContext() instanceof MutableContextWrapper) {
            ((MutableContextWrapper) this.Z.getContext()).setBaseContext(view.getContext());
        }
        FrameLayout frameLayout = this.f24032a0;
        u1();
        frameLayout.addView(this.Z, 0);
        View findViewById = view.findViewById(m1.btn_close);
        if (x1()) {
            findViewById.setAlpha(0.0f);
            findViewById.setOnClickListener(new ee(this));
        } else {
            findViewById.setVisibility(8);
        }
        View findViewById2 = view.findViewById(m1.newGamesBadges);
        if (!k1.TRUST_ICON.on()) {
            i10 = 8;
        }
        findViewById2.setVisibility(i10);
        if (!TextUtils.isEmpty(this.f24034g0)) {
            String builder = f1(this.f24034g0).toString();
            if (p1.u(builder)) {
                this.Z.loadUrl(builder);
            }
        }
    }

    @SuppressLint({"SetJavaScriptEnabled"})
    public static void c1(@NonNull WebView webView, @Nullable String str) {
        if (j.e(webView)) {
            WebSettings settings = webView.getSettings();
            settings.setJavaScriptEnabled(true);
            settings.setDomStorageEnabled(true);
            settings.setDatabaseEnabled(true);
            settings.setCacheMode(-1);
            String userAgentString = settings.getUserAgentString();
            if (!userAgentString.contains("(PSMobile3) (PSWebCashierEmbedded)")) {
                settings.setUserAgentString(userAgentString + " (PSMobile3) (PSWebCashierEmbedded)");
            }
            settings.setAllowContentAccess(true);
            settings.setMediaPlaybackRequiresUserGesture(false);
            if ("samsung".equals(Build.MANUFACTURER) && Build.VERSION.SDK_INT > 29) {
                settings.setLoadWithOverviewMode(true);
                settings.setUseWideViewPort(true);
            }
            if (Build.VERSION.SDK_INT >= 23 && (!p1.u(str) || !com.pokerstars.mf.b2.f(str))) {
                webView.setLayerType(2, (Paint) null);
            }
            WebViewUtils.setSoftwareLayerForOldChrome(webView);
            CookieManager.getInstance().setAcceptThirdPartyCookies(webView, true);
        }
    }

    /* access modifiers changed from: private */
    public boolean g1(@NonNull Uri uri) {
        if (!com.pokerstars.mf.b2.i("specialHandlingHelpCenterOnMigration", false) || !uri.toString().contains("sn.help-center") || !"sn.prompt-migrate-source-app".equals(getScreenName())) {
            return false;
        }
        i.j().g(this, u0.I("sn.help-center"));
        return true;
    }

    /* access modifiers changed from: protected */
    public static <T extends Fragment> T k1(@NonNull T t10, @NonNull String str, @Nullable String str2, @NonNull String str3) {
        return l1(t10, str, str2, str3, -1);
    }

    protected static <T extends Fragment> T l1(@NonNull T t10, @NonNull String str, @Nullable String str2, @NonNull String str3, int i10) {
        return m1(t10, str, str2, str3, i10, true);
    }

    protected static <T extends Fragment> T m1(@NonNull T t10, @NonNull String str, @Nullable String str2, @NonNull String str3, int i10, boolean z10) {
        Bundle bundle = new Bundle();
        bundle.putString(f24025s0, str);
        bundle.putString(f24026t0, p1.C(str2));
        bundle.putString(f24027u0, p1.C(str3));
        bundle.putInt(f24028v0, i10);
        bundle.putBoolean(f24029w0, z10);
        t10.setArguments(bundle);
        return t10;
    }

    /* access modifiers changed from: protected */
    public static <T extends Fragment> T n1(@NonNull T t10, @NonNull String str, @Nullable String str2, @NonNull String str3, int i10, boolean z10, boolean z11) {
        Bundle bundle = new Bundle();
        bundle.putString(f24025s0, str);
        bundle.putString(f24026t0, p1.C(str2));
        bundle.putString(f24027u0, p1.C(str3));
        bundle.putInt(f24028v0, i10);
        bundle.putBoolean(f24029w0, z10);
        bundle.putBoolean(f24031y0, z11);
        t10.setArguments(bundle);
        return t10;
    }

    protected static <T extends Fragment> T o1(@NonNull T t10, @NonNull String str, @Nullable String str2, @NonNull String str3, int i10, boolean z10, boolean z11, PYRPanicSelfExcludeStatus pYRPanicSelfExcludeStatus, @Nullable String str4, @Nullable String str5, @Nullable String str6, @Nullable g0 g0Var) {
        T t11 = t10;
        p1(t10, str, str2, str3, i10, z10, z11, str4, str5, str6, g0Var);
        Bundle arguments = t10.getArguments();
        if (arguments != null) {
            arguments.putSerializable(f24030x0, pYRPanicSelfExcludeStatus);
        }
        t10.setArguments(arguments);
        return t11;
    }

    protected static <T extends Fragment> T p1(@NonNull T t10, @NonNull String str, @Nullable String str2, @NonNull String str3, int i10, boolean z10, boolean z11, @Nullable String str4, @Nullable String str5, @Nullable String str6, @Nullable g0 g0Var) {
        n1(t10, str, str2, str3, i10, z10, z11);
        Bundle arguments = t10.getArguments();
        if (arguments == null) {
            arguments = new Bundle();
        }
        arguments.putString("ng_license", str4);
        arguments.putString("ng_brand", str5);
        arguments.putString("ng_data_string", str6);
        arguments.putParcelable("ng_size_scale", g0Var);
        t10.setArguments(arguments);
        return t10;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void q1(View view) {
        dismiss();
    }

    private void r1() {
        int i10 = this.f24037j0;
        if (i10 != -1) {
            h1.d(i10, "EVENT_DIALOG_CLOSED");
        }
    }

    private void s1(Context context) {
        MfWebView mfWebView = this.Z;
        if (mfWebView != null && mfWebView.getHasCrashed()) {
            this.Z = i2.m(this.Z, context, this);
        }
    }

    private void u1() {
        MfWebView mfWebView = this.Z;
        if (mfWebView != null) {
            ViewParent parent = mfWebView.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(this.Z);
            }
        }
    }

    /* access modifiers changed from: protected */
    public boolean A1() {
        return false;
    }

    /* access modifiers changed from: protected */
    @NonNull
    public String d1() {
        return "pokerstarscasinouk";
    }

    public final void dismiss() {
        g3.f(this, Navigator.AnimationType.SYMMETRIC, (Navigator.OnCompletedListener) null);
        r1();
    }

    public Drawable e1() {
        return new ColorDrawable(androidx.core.content.a.getColor(requireActivity(), 17170445));
    }

    /* access modifiers changed from: protected */
    @NonNull
    public Uri.Builder f1(@NonNull String str) {
        Uri.Builder buildUpon = UrlUtils.safeParseUri("WebScreenFragment.getUrlBuilder()", str).buildUpon();
        a1(buildUpon, 0, 0);
        return buildUpon;
    }

    @Nullable
    public NavigationBarDelegate getNavigationBarDelegate() {
        return this;
    }

    @NonNull
    public String getScreenName() {
        String string;
        Bundle arguments = getArguments();
        if (arguments == null || (string = arguments.getString(f24027u0)) == null) {
            return "sn.gai.dontsend";
        }
        return string;
    }

    @NonNull
    public FragmentDelegate.ScreenOrientation getScreenOrientation() {
        return FragmentDelegate.ScreenOrientation.DEFAULT;
    }

    @Nullable
    public String getTitleText() {
        if (p1.u(this.f24035h0)) {
            return this.f24035h0;
        }
        return null;
    }

    /* access modifiers changed from: protected */
    public void h1() {
    }

    @NonNull
    public String i0() {
        if (getArguments() != null) {
            return getArguments().getString(f24027u0, "sn.gai.dontsend");
        }
        return "sn.gai.dontsend";
    }

    /* access modifiers changed from: protected */
    public void i1(@NonNull WebView webView, int i10, @NonNull String str, @NonNull String str2) {
    }

    /* access modifiers changed from: protected */
    public boolean j1(@NonNull WebView webView, Uri uri) {
        return false;
    }

    public void onCreate(@Nullable Bundle bundle) {
        boolean z10;
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        if (arguments != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (j.f(z10) && arguments != null) {
            this.f24034g0 = arguments.getString(f24025s0);
            this.f24035h0 = arguments.getString(f24026t0);
            this.f24036i0 = arguments.getString(f24027u0, "sn.gai.dontsend");
            this.f24037j0 = arguments.getInt(f24028v0, -1);
            this.f24038k0 = arguments.getBoolean(f24029w0, true);
            this.f24039l0 = arguments.getBoolean(f24031y0, true);
            this.f24040m0 = (PYRPanicSelfExcludeStatus) arguments.getSerializable(f24030x0);
            this.f24043p0 = arguments.getString("ng_data_string");
            this.f24044q0 = (g0) arguments.getParcelable("ng_size_scale");
            this.f24041n0 = arguments.getString("ng_license");
            this.f24042o0 = arguments.getString("ng_brand");
        }
    }

    @Nullable
    public View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return layoutInflater.inflate(o1.fragment_web_screen, viewGroup, false);
    }

    public void onDestroy() {
        super.onDestroy();
        MfWebView mfWebView = this.Z;
        if (mfWebView != null) {
            WebViewHelper.destroyWebView(mfWebView);
            this.Z = null;
        }
    }

    public void onDestroyView() {
        if (!A1() || this.Z == null) {
            WebViewHelper.destroyWebView(this.Z);
            this.Z = null;
        } else {
            u1();
            if (this.Z.getContext() instanceof MutableContextWrapper) {
                ((MutableContextWrapper) this.Z.getContext()).setBaseContext(this.Z.getContext().getApplicationContext());
            }
        }
        this.f24032a0 = null;
        super.onDestroyView();
    }

    public void onResume() {
        super.onResume();
        s1(getContext());
    }

    public void onViewCreated(@NonNull View view, @Nullable Bundle bundle) {
        View view2;
        super.onViewCreated(view, bundle);
        if (getActivity() != null) {
            Window window = getActivity().getWindow();
            window.setBackgroundDrawable(e1());
            if (Build.VERSION.SDK_INT == 26) {
                window.getDecorView().setImportantForAutofill(8);
            }
        }
        b1(view);
        if (x1()) {
            view2 = view.findViewById(m1.btn_close);
        } else {
            view2 = null;
        }
        if (view2 != null) {
            view2.animate().alpha(1.0f).setDuration(250).setStartDelay(ExoPlayer.DEFAULT_DETACH_SURFACE_TIMEOUT_MS);
        }
    }

    public boolean shouldClose() {
        r1();
        return super.shouldClose();
    }

    /* access modifiers changed from: package-private */
    public final void t1(@NonNull String str) {
        MfWebView mfWebView;
        if (p1.u(str) && (mfWebView = this.Z) != null) {
            this.f24033f0 = true;
            mfWebView.setVisibility(0);
            this.Z.loadUrl(str);
        }
    }

    /* access modifiers changed from: protected */
    public boolean v1(@NonNull Uri uri) {
        return true;
    }

    /* access modifiers changed from: protected */
    public boolean w1(@NonNull Uri uri) {
        return false;
    }

    /* access modifiers changed from: protected */
    public boolean x1() {
        return false;
    }

    /* access modifiers changed from: package-private */
    public final void y1(int i10) {
        MfWebView mfWebView = this.Z;
        if (mfWebView != null) {
            mfWebView.setVisibility(i10);
        }
    }

    /* access modifiers changed from: protected */
    public boolean z1() {
        return true;
    }

    class b extends c {
        b(String str) {
            super(str);
        }

        private boolean b(WebView webView, @NonNull Uri uri) {
            String str = null;
            boolean z10 = true;
            if (fe.this.w1(uri)) {
                if (MfRAMService.R1().P6() && !d.f39372a.t(uri, (Fragment) null)) {
                    d.o(uri.toString());
                }
                return true;
            }
            d dVar = d.f39372a;
            if (j.e(uri)) {
                str = uri.getScheme();
            }
            String C = p1.C(str);
            if (fe.this.g1(uri)) {
                return true;
            }
            if (C.startsWith(WebComponentsConstants.MAILTO)) {
                d.i(uri.toString(), fe.this.Z);
                return true;
            }
            fe feVar = fe.this;
            if (!feVar.j1(feVar.Z, uri)) {
                if (!p1.u(C) || (!dVar.n(C) && !C.startsWith(fe.this.d1()))) {
                    z10 = false;
                }
                if (!z10 || !dVar.t(uri, fe.this)) {
                    return z10;
                }
                fe.this.dismiss();
                return z10;
            }
            if (p1.u(C)) {
                uri = uri.buildUpon().scheme(C.replace(WebComponentsConstants.EXTERNAL_PREFIX, "")).build();
            }
            if (dVar.t(uri, fe.this)) {
                fe.this.dismiss();
                return true;
            } else if (!fe.this.v1(uri)) {
                return false;
            } else {
                d.o(uri.toString());
                return true;
            }
        }

        public void onPageFinished(WebView webView, String str) {
            try {
                super.onPageFinished(webView, str);
                fe feVar = fe.this;
                feVar.f24033f0 = false;
                feVar.h1();
            } catch (Throwable th2) {
                WebViewUtils.reportWebViewException(th2, "WebScreenFragment.onPageFinished()");
            }
        }

        public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
            try {
                super.onPageStarted(webView, str, bitmap);
                fe.this.f24033f0 = true;
            } catch (Throwable th2) {
                WebViewUtils.reportWebViewException(th2, "WebScreenFragment.onPageStarted()");
            }
        }

        public void onReceivedError(WebView webView, int i10, String str, String str2) {
            try {
                super.onReceivedError(webView, i10, str, str2);
                fe.this.i1(webView, i10, str, str2);
            } catch (Throwable th2) {
                WebViewUtils.reportWebViewException(th2, "WebScreenFragment.onReceivedError()");
            }
        }

        @RequiresApi
        public boolean shouldOverrideUrlLoading(WebView webView, WebResourceRequest webResourceRequest) {
            try {
                return b(webView, webResourceRequest.getUrl()) || super.shouldOverrideUrlLoading(webView, webResourceRequest);
            } catch (Throwable th2) {
                WebViewUtils.reportWebViewException(th2, "WebScreenFragment.shouldOverrideUrlLoading(WebView, WebResourceRequest)");
                return false;
            }
        }

        public boolean shouldOverrideUrlLoading(WebView webView, String str) {
            try {
                return b(webView, UrlUtils.safeParseUri("WebScreenFragment.shouldOverrideUrlLoading()", str)) || super.shouldOverrideUrlLoading(webView, str);
            } catch (Throwable th2) {
                WebViewUtils.reportWebViewException(th2, "WebScreenFragment.shouldOverrideUrlLoading(WebView, String)");
                return false;
            }
        }
    }
}
