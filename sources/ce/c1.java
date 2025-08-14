package ce;

import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.webkit.JavascriptInterface;
import android.webkit.WebView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.res.h;
import com.google.android.exoplayer2.metadata.icy.IcyHeaders;
import com.google.gson.JsonObject;
import com.pokerstars.casinog.fragments.fe;
import com.pokerstars.casinog.fragments.pb;
import com.pokerstars.casinog.views.MfWebView;
import com.pokerstars.mf.x3;
import com.pokerstars.mpbba.api.utils.Finishable;
import com.pokerstars.mpbba.api.utils.UrlUtils;
import com.pokerstars.mpbba.impl.components.WebComponentsConstants;
import com.pokerstars.mpsrv.PYRPanicSelfExcludeStatus;
import com.pokerstars.mpsrv.impl.WebViewUtils;
import java.util.HashMap;
import jf.i;
import jf.x0;
import jf.z0;
import ld.f0;
import le.g0;
import nf.d;
import we.p1;

public class c1 extends pb {
    static HashMap<String, Class<? extends Finishable>> B0;

    protected class a {
        protected a() {
        }

        /* access modifiers changed from: private */
        public /* synthetic */ void b(String str) {
            c1.this.W1(str);
        }

        @JavascriptInterface
        public void postMessage(String str) {
            try {
                if (p1.u(str)) {
                    f0.M.post(new b1(this, str));
                }
            } catch (Throwable th2) {
                WebViewUtils.reportWebViewException(th2, "MfStarsJavaScriptHandler.postMessage()");
            }
        }
    }

    static {
        HashMap<String, Class<? extends Finishable>> hashMap = new HashMap<>();
        B0 = hashMap;
        hashMap.put("sn.prompt-migrate-source-app", x0.class);
        B0.put("sn.fingerprint.activation", i.class);
    }

    @NonNull
    public static c1 R1(@NonNull String str, @Nullable String str2, @NonNull String str3) {
        return (c1) fe.k1(new c1(), str, str2, str3);
    }

    @NonNull
    public static c1 S1(@NonNull String str, @Nullable String str2, @NonNull String str3, int i10) {
        return (c1) fe.l1(new c1(), str, str2, str3, i10);
    }

    @NonNull
    public static c1 T1(@NonNull String str, @Nullable String str2, @NonNull String str3, int i10, @Nullable JsonObject jsonObject, @Nullable String str4, @Nullable String str5, @Nullable g0 g0Var, @Nullable PYRPanicSelfExcludeStatus pYRPanicSelfExcludeStatus, boolean z10, boolean z11) {
        String str6;
        if (jsonObject != null) {
            str6 = jsonObject.toString();
        } else {
            str6 = null;
        }
        return (c1) fe.o1(new c1(), str, str2, str3, i10, z10, z11, pYRPanicSelfExcludeStatus, str4, str5, str6, g0Var);
    }

    @NonNull
    public static c1 U1(@NonNull String str, @Nullable String str2, @NonNull String str3, int i10, @Nullable JsonObject jsonObject, @Nullable String str4, @Nullable String str5, @Nullable g0 g0Var, boolean z10, boolean z11) {
        String str6;
        if (jsonObject != null) {
            str6 = jsonObject.toString();
        } else {
            str6 = null;
        }
        return (c1) fe.p1(new c1(), str, str2, str3, i10, z10, z11, str4, str5, str6, g0Var);
    }

    @NonNull
    public static c1 V1(@NonNull String str, @Nullable String str2, @NonNull String str3, int i10, boolean z10) {
        return (c1) fe.m1(new c1(), str, str2, str3, i10, z10);
    }

    /* access modifiers changed from: private */
    public void W1(@NonNull String str) {
        x3 x3Var;
        if (!"content://ready".equalsIgnoreCase(str)) {
            if (str.startsWith("c2l://")) {
                d.f39372a.t(UrlUtils.safeParseUri("WebScreenPopupFragment.onPostMethod()", str), this);
            } else if (str.startsWith("cliwebview://close")) {
                dismiss();
            } else if (WebComponentsConstants.BBA_LOADING_OFF.equalsIgnoreCase(str) && (x3Var = this.I) != null) {
                x3Var.E(false);
            }
        }
    }

    @Nullable
    public Drawable e1() {
        return h.f(getResources(), 17301673, (Resources.Theme) null);
    }

    /* access modifiers changed from: protected */
    @NonNull
    public Uri.Builder f1(@NonNull String str) {
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        boolean z14;
        float f10;
        float f11;
        String str2 = this.f24043p0;
        boolean z15 = true;
        if (str2 == null || str2.isEmpty()) {
            z10 = false;
        } else {
            z10 = true;
        }
        if (this.f24041n0 != null) {
            z11 = true;
        } else {
            z11 = false;
        }
        if (this.f24042o0 != null) {
            z12 = true;
        } else {
            z12 = false;
        }
        if (this.f24044q0 != null) {
            z13 = true;
        } else {
            z13 = false;
        }
        PYRPanicSelfExcludeStatus pYRPanicSelfExcludeStatus = this.f24040m0;
        if (pYRPanicSelfExcludeStatus == PYRPanicSelfExcludeStatus.PYRPSE_StatusBanned) {
            z14 = true;
        } else {
            z14 = false;
        }
        if (pYRPanicSelfExcludeStatus != PYRPanicSelfExcludeStatus.PYRPSE_StatusSelfExcluded) {
            z15 = false;
        }
        if (!z10 && !z11 && !z12 && !z13 && !z14 && !z15) {
            return super.f1(str);
        }
        Uri.Builder buildUpon = UrlUtils.safeParseUri("WebScreenPopupFragment.getUrlBuilder()", str).buildUpon();
        int H1 = H1();
        int G1 = G1();
        if (z10) {
            buildUpon.appendQueryParameter("ng_data", this.f24043p0);
        }
        if (z11) {
            buildUpon.appendQueryParameter("ng_license", this.f24041n0);
        }
        if (z12) {
            buildUpon.appendQueryParameter("ng_brand", this.f24042o0);
        }
        if (z14) {
            buildUpon.appendQueryParameter("ng_regulatory_banned", IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE);
        }
        if (z15) {
            buildUpon.appendQueryParameter("ng_self_excluded", IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE);
        }
        if (z13) {
            if (we.g0.z()) {
                f10 = this.f24044q0.d();
            } else {
                f10 = this.f24044q0.b();
            }
            if (we.g0.z()) {
                f11 = this.f24044q0.c();
            } else {
                f11 = this.f24044q0.a();
            }
            int H12 = (int) (((float) H1()) * f10);
            int G12 = (int) (((float) G1()) * f11);
            buildUpon.appendQueryParameter("ng_size", H12 + "x" + G12);
            fe.a1(buildUpon, 0, 0);
            return buildUpon;
        }
        fe.a1(buildUpon, H1, G1);
        return buildUpon;
    }

    @Nullable
    public Class<? extends Finishable> getStateToFinishOnDismiss() {
        Class<? extends Finishable> cls = B0.get(getScreenName());
        if (cls == null) {
            return z0.class;
        }
        return cls;
    }

    /* access modifiers changed from: protected */
    public boolean j1(@NonNull WebView webView, Uri uri) {
        String i02 = i0();
        i02.hashCode();
        return i02.equals("sn.prompt-races-terms");
    }

    public boolean onBackPressed() {
        return !x1();
    }

    public void onDestroyView() {
        MfWebView mfWebView = this.Z;
        if (mfWebView != null) {
            mfWebView.removeJavascriptInterface(WebComponentsConstants.STARS);
        }
        super.onDestroyView();
    }

    public void onViewCreated(@NonNull View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        MfWebView mfWebView = this.Z;
        if (mfWebView != null) {
            mfWebView.addJavascriptInterface(new a(), WebComponentsConstants.STARS);
        }
    }

    /* access modifiers changed from: protected */
    public boolean x1() {
        return this.f24039l0;
    }
}
