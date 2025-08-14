package b8;

import android.content.Context;
import android.content.DialogInterface;
import android.os.Build;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.JavascriptInterface;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.c;
import androidx.fragment.app.Fragment;
import b8.p0;
import com.google.android.gms.common.internal.ImagesContract;
import com.google.firebase.messaging.Constants;
import com.google.firebase.remoteconfig.RemoteConfigConstants;
import f7.e;
import gb.v3;
import org.json.JSONException;
import org.json.JSONObject;
import sa.n0;
import u7.c;
import y7.p;
import y7.t;
import y7.v;
import y7.y;
import y7.z;

public class w0 extends Fragment {
    private String I;
    /* access modifiers changed from: private */
    public String K;
    private String L;
    /* access modifiers changed from: private */
    public WebView O;
    private p0 P;
    /* access modifiers changed from: private */
    public String Q = null;
    private int R = -1;

    class a extends WebViewClient {
        a() {
        }

        /* access modifiers changed from: private */
        public static /* synthetic */ void b(String str) {
            c cVar = c.f17176a;
            cVar.a("SecuredFormFragment", "HTML=" + str);
        }

        public void onPageFinished(WebView webView, String str) {
            super.onPageFinished(webView, str);
            c cVar = c.f17176a;
            cVar.a("SecuredFormFragment", "onPageFinished sdk - " + Build.VERSION.SDK_INT);
            w0.this.O.evaluateJavascript("(function() { return ('<html>'+document.getElementsByTagName('html')[0].innerHTML+'</html>'); })();", new v0());
        }

        public void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
            super.onReceivedError(webView, webResourceRequest, webResourceError);
            c cVar = c.f17176a;
            cVar.i("SecuredFormFragment", "PCI receive  error: " + webResourceError);
        }

        public void onReceivedHttpError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
            super.onReceivedHttpError(webView, webResourceRequest, webResourceResponse);
            c cVar = c.f17176a;
            cVar.i("SecuredFormFragment", "PCI receive http error: " + webResourceResponse);
        }

        public boolean shouldOverrideUrlLoading(WebView webView, String str) {
            c cVar = c.f17176a;
            cVar.i("SecuredFormFragment", "PCI receive  redirect: " + str);
            return false;
        }
    }

    private class b {
        private b() {
        }

        @JavascriptInterface
        public void onPCIMessage(String str) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                String unused = w0.this.Q = jSONObject.getString(RemoteConfigConstants.ResponseFieldKey.STATE);
                c cVar = c.f17176a;
                cVar.a("WebAppInterface", "the state is: " + w0.this.Q);
                if (w0.this.Q.equalsIgnoreCase("viewed")) {
                    w0.this.H0();
                } else if (w0.this.Q.equalsIgnoreCase("submit")) {
                    n0.b().a().f28012c.f25830e.b(w0.this.K).n(jSONObject.getString("token"));
                    n0.b().a().M0(w0.this.K);
                    w0.this.a0();
                } else if (w0.this.Q.equalsIgnoreCase(Constants.IPC_BUNDLE_KEY_SEND_ERROR)) {
                    n0.b().a().f28012c.f25830e.b(w0.this.K).l(v3.a.ERROR);
                    n0.b().a().f28012c.T2(n0.b().a().f28012c.f25830e.b(w0.this.K), e.ERROR);
                    w0.this.P0();
                } else if (w0.this.Q.equalsIgnoreCase("aborted")) {
                    n0.b().a().f28012c.f25830e.b(w0.this.K).l(v3.a.ABORTED);
                    n0.b().a().f28012c.T2(n0.b().a().f28012c.f25830e.b(w0.this.K), e.ABORTED);
                    w0.this.P0();
                } else {
                    cVar.p("WebAppInterface", "Couldn't parse the response");
                    w0.this.P0();
                }
            } catch (JSONException e10) {
                c.f17176a.e("WebAppInterface", r7.a.ERR_000000E6, "Exception while parsing json.", e10);
            }
        }

        /* synthetic */ b(w0 w0Var, a aVar) {
            this();
        }
    }

    /* access modifiers changed from: private */
    public void H0() {
        n0.b().a().f28012c.f25830e.b(this.K).l(v3.a.VIEWED);
        n0.b().a().f28012c.T2(n0.b().a().f28012c.f25830e.b(this.K), e.VIEWED);
    }

    private boolean I0(int i10) {
        return m7.b.b(i10);
    }

    private void J0() {
        String str;
        int i10 = getResources().getConfiguration().orientation;
        c cVar = c.f17176a;
        StringBuilder sb2 = new StringBuilder();
        sb2.append("holdCurrentOrientation: config = ");
        if (i10 == 1) {
            str = "Configuration.ORIENTATION_PORTRAIT";
        } else {
            str = "Configuration.ORIENTATION_LANDSCAPE";
        }
        sb2.append(str);
        cVar.a("SecuredFormFragment", sb2.toString());
        cVar.a("SecuredFormFragment", "holdCurrentOrientation: old orientation = " + requireActivity().getRequestedOrientation());
        if (this.R == -1) {
            this.R = requireActivity().getRequestedOrientation();
        }
        cVar.a("SecuredFormFragment", "holdCurrentOrientation: Getting old orientation: " + this.R);
        if (i10 == 1) {
            requireActivity().setRequestedOrientation(1);
        } else if (i10 == 2) {
            requireActivity().setRequestedOrientation(0);
        }
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void K0(View view) {
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void L0(DialogInterface dialogInterface, int i10) {
        dialogInterface.dismiss();
        if (this.Q == null) {
            H0();
        }
        a0();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void N0() {
        O0();
        this.P.a0();
    }

    private void O0() {
        c cVar = c.f17176a;
        cVar.a("SecuredFormFragment", "restoreOriginalOrientation: oldOrientation = " + this.R);
        requireActivity().setRequestedOrientation(this.R);
    }

    public boolean P0() {
        androidx.appcompat.app.c create = new c.a(requireContext(), z.LpAlertDialogCustom).create();
        create.f(d8.z.n(getActivity(), y.lpmessaging_ui_pci_leave_dialog_title));
        create.g(getString(y.lpmessaging_ui_pci_leave_dialog_description));
        create.e(-3, getString(y.lpmessaging_ui_pci_leave_dialog_btn_positive), new s0(this));
        create.e(-2, getString(y.lpmessaging_ui_pci_leave_dialog_btn_negative), new t0());
        create.show();
        return true;
    }

    public void a0() {
        requireActivity().runOnUiThread(new u0(this));
    }

    public void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        u7.c.f17176a.a("SecuredFormFragment", "onActivityCreated");
        this.P.j(true, this.L);
    }

    public void onAttach(Context context) {
        super.onAttach(context);
        if (getParentFragment() instanceof p0) {
            this.P = (p0) getParentFragment();
        } else {
            this.P = new p0.a();
        }
    }

    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        u7.c.f17176a.a("SecuredFormFragment", "On Create");
        if (getArguments() != null) {
            this.I = getArguments().getString(ImagesContract.URL);
            this.K = getArguments().getString("invitation_id");
            this.L = getArguments().getString("form_title");
        }
    }

    public View onCreateView(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        super.onCreateView(layoutInflater, viewGroup, bundle);
        u7.c cVar = u7.c.f17176a;
        cVar.a("SecuredFormFragment", "onActivityCreated");
        View inflate = layoutInflater.inflate(v.lpmessaging_ui_form_layout, viewGroup, false);
        this.O = (WebView) inflate.findViewById(t.lpmessaging_ui_webview);
        this.I = getArguments().getString(ImagesContract.URL);
        cVar.a("SecuredFormFragment", "Url = " + this.I);
        this.O.getSettings().setJavaScriptEnabled(true);
        if (Build.VERSION.SDK_INT > 28) {
            if (!I0(p.f18956k) || !I0(p.darkMode_force_enable_for_webView)) {
                this.O.getSettings().setForceDark(0);
            } else {
                this.O.getSettings().setForceDark(2);
            }
        }
        this.O.addJavascriptInterface(new b(this, (a) null), "android");
        this.O.setWebViewClient(new a());
        this.O.loadUrl(this.I);
        inflate.setOnClickListener(new r0());
        return inflate;
    }

    public void onStart() {
        super.onStart();
        J0();
    }
}
