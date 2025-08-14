package b8;

import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.CookieManager;
import android.webkit.PermissionRequest;
import android.webkit.WebChromeClient;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import androidx.activity.result.c;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.m;
import b8.p0;
import com.google.android.gms.common.internal.ImagesContract;
import com.liveperson.infra.o;
import com.pokerstars.mpbba.impl.styler.StyleConstants;
import gb.d3;
import java.util.ArrayList;
import java.util.Map;
import y7.t;
import y7.v;

public class f extends Fragment {
    private String I;
    private String K;
    private String L;
    /* access modifiers changed from: private */
    public WebView O;
    private o P;
    private p0 Q;
    private int R = -1;
    private c<String[]> S;
    private PermissionRequest T;

    class a extends WebChromeClient {
        a() {
        }

        public void onPermissionRequest(PermissionRequest permissionRequest) {
            if (f.this.getContext() != null) {
                f.this.M0(permissionRequest);
            }
        }

        public void onPermissionRequestCanceled(PermissionRequest permissionRequest) {
            m mVar;
            if (f.this.getContext() != null && (mVar = (m) f.this.getChildFragmentManager().n0(StyleConstants.StyleNames.DIALOG)) != null) {
                mVar.dismiss();
            }
        }
    }

    class b extends WebViewClient {
        b() {
        }

        public void onPageFinished(WebView webView, String str) {
            super.onPageFinished(webView, str);
            u7.c cVar = u7.c.f17176a;
            cVar.a("CobrowseFragment", "onPageFinished sdk - " + Build.VERSION.SDK_INT);
            f.this.O.evaluateJavascript("(function() { return ('<html>'+document.getElementsByTagName('html')[0].innerHTML+'</html>'); })();", new g());
        }

        public void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
            super.onReceivedError(webView, webResourceRequest, webResourceError);
            u7.c cVar = u7.c.f17176a;
            cVar.i("CobrowseFragment", "PCI receive  error: " + webResourceError);
        }

        public void onReceivedHttpError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
            super.onReceivedHttpError(webView, webResourceRequest, webResourceResponse);
            u7.c cVar = u7.c.f17176a;
            cVar.i("CobrowseFragment", "PCI receive http error: " + webResourceResponse);
        }

        public boolean shouldOverrideUrlLoading(WebView webView, String str) {
            u7.c cVar = u7.c.f17176a;
            cVar.i("CobrowseFragment", "PCI receive  redirect: " + str);
            return false;
        }
    }

    private void C0() {
        boolean d10 = w7.b.e().d("pref_camera_permission_dialog_status", this.L, false);
        if (getActivity() != null) {
            h8.f.b(this.L, 2, "android.permission.CAMERA", g7.b.PHOTO_SHARING, d10, getActivity());
        }
    }

    private void D0() {
        boolean d10 = w7.b.e().d("pref_record_permission_dialog_status", this.L, false);
        if (getActivity() != null) {
            h8.f.b(this.L, 3, "android.permission.RECORD_AUDIO", g7.b.VOICE_RECORDING, d10, getActivity());
        }
    }

    /* access modifiers changed from: private */
    /* renamed from: E0 */
    public void I0(Map<String, Boolean> map) {
        ArrayList arrayList = new ArrayList();
        for (Map.Entry next : map.entrySet()) {
            String str = (String) next.getKey();
            boolean booleanValue = ((Boolean) next.getValue()).booleanValue();
            str.hashCode();
            if (!str.equals("android.permission.CAMERA")) {
                if (!str.equals("android.permission.RECORD_AUDIO")) {
                    u7.c cVar = u7.c.f17176a;
                    cVar.a("CobrowseFragment", "Unsupported permission: " + str);
                } else if (booleanValue) {
                    arrayList.add("android.webkit.resource.AUDIO_CAPTURE");
                } else {
                    D0();
                }
            } else if (booleanValue) {
                arrayList.add("android.webkit.resource.VIDEO_CAPTURE");
            } else {
                C0();
            }
        }
        if (this.T == null) {
            return;
        }
        if (arrayList.size() < this.T.getResources().length) {
            this.T.deny();
        } else {
            this.T.grant((String[]) arrayList.toArray(new String[0]));
        }
    }

    private void F0() {
        String str;
        int i10 = getResources().getConfiguration().orientation;
        u7.c cVar = u7.c.f17176a;
        StringBuilder sb2 = new StringBuilder();
        sb2.append("holdCurrentOrientation: config = ");
        if (i10 == 1) {
            str = "Configuration.ORIENTATION_PORTRAIT";
        } else {
            str = "Configuration.ORIENTATION_LANDSCAPE";
        }
        sb2.append(str);
        cVar.a("CobrowseFragment", sb2.toString());
        cVar.a("CobrowseFragment", "holdCurrentOrientation: old orientation = " + requireActivity().getRequestedOrientation());
        if (this.R == -1) {
            this.R = requireActivity().getRequestedOrientation();
        }
        cVar.a("CobrowseFragment", "holdCurrentOrientation: Getting old orientation: " + this.R);
        if (i10 == 1) {
            requireActivity().setRequestedOrientation(1);
        } else if (i10 == 2) {
            requireActivity().setRequestedOrientation(0);
        }
    }

    private void G0() {
        this.S = registerForActivityResult(new b0.f(), new e(this));
    }

    private void H0(View view) {
        WebView webView = (WebView) view.findViewById(t.lpmessaging_ui_webview);
        this.O = webView;
        webView.getSettings().setJavaScriptEnabled(true);
        this.O.getSettings().setMediaPlaybackRequiresUserGesture(false);
        this.O.setWebChromeClient(new a());
        this.O.setWebViewClient(new b());
        CookieManager.getInstance().setAcceptThirdPartyCookies(this.O, true);
        this.O.loadUrl(this.I);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void J0(Context context, Intent intent) {
        boolean z10;
        String stringExtra = intent.getStringExtra("dialogId");
        String stringExtra2 = intent.getStringExtra("brandId");
        if (this.K.equals(stringExtra)) {
            d3 h10 = ta.c.f28356i.h(stringExtra2, stringExtra);
            u7.c cVar = u7.c.f17176a;
            StringBuilder sb2 = new StringBuilder();
            sb2.append("CoBrowseLogic cobrowsefragment registerCobrowseReceivedReceiver brandId: ");
            sb2.append(stringExtra2);
            sb2.append(" callback ");
            sb2.append(stringExtra);
            sb2.append("   mDialogId:");
            sb2.append(this.K);
            sb2.append("   metdata: ");
            if (h10 != null) {
                z10 = true;
            } else {
                z10 = false;
            }
            sb2.append(z10);
            cVar.a("CobrowseFragment", sb2.toString());
            if (h10 != null && !h10.e()) {
                N0();
            }
        }
    }

    public static f K0(String str, String str2, String str3) {
        Bundle bundle = new Bundle();
        bundle.putString("dialogId", str2);
        bundle.putString(ImagesContract.URL, str);
        bundle.putString("brandId", str3);
        f fVar = new f();
        fVar.setArguments(bundle);
        return fVar;
    }

    private void L0() {
        o oVar = this.P;
        if (oVar == null) {
            u7.c.f17176a.a("CobrowseFragment", "CoBrowseLogic cobrowsefragment registerCobrowseReceivedReceiver");
            this.P = new o.b().b("BROADCAST_COBROWSE_RECEIVED").c(new d(this));
            return;
        }
        oVar.e();
    }

    /* access modifiers changed from: private */
    public void M0(PermissionRequest permissionRequest) {
        this.T = permissionRequest;
        String[] resources = permissionRequest.getResources();
        String[] strArr = new String[resources.length];
        for (int i10 = 0; i10 < resources.length; i10++) {
            String str = resources[i10];
            str.hashCode();
            if (str.equals("android.webkit.resource.VIDEO_CAPTURE")) {
                strArr[i10] = "android.permission.CAMERA";
            } else if (str.equals("android.webkit.resource.AUDIO_CAPTURE")) {
                strArr[i10] = "android.permission.RECORD_AUDIO";
            }
        }
        this.S.a(strArr);
    }

    public boolean N0() {
        if (getParentFragment() == null) {
            return true;
        }
        this.Q.B();
        return true;
    }

    public void onAttach(Context context) {
        super.onAttach(context);
        G0();
        if (getParentFragment() instanceof p0) {
            this.Q = (p0) getParentFragment();
        } else {
            this.Q = new p0.a();
        }
    }

    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        if (getArguments() != null) {
            this.I = getArguments().getString(ImagesContract.URL);
            this.K = getArguments().getString("dialogId");
            this.L = getArguments().getString("brandId");
        }
    }

    public View onCreateView(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return layoutInflater.inflate(v.lpmessaging_ui_cobrowse_layout, viewGroup, false);
    }

    public void onDestroyView() {
        View view = getView();
        if (view != null) {
            view.setOnClickListener((View.OnClickListener) null);
        }
        WebView webView = this.O;
        if (webView != null) {
            webView.setWebChromeClient((WebChromeClient) null);
            webView.setWebViewClient((WebViewClient) null);
        }
        this.O = null;
        super.onDestroyView();
    }

    public void onDetach() {
        this.S.c();
        this.Q = new p0.a();
        super.onDetach();
    }

    public void onPause() {
        super.onPause();
        o oVar = this.P;
        if (oVar != null) {
            oVar.f();
        }
    }

    public void onResume() {
        super.onResume();
        L0();
    }

    public void onStart() {
        super.onStart();
        F0();
    }

    public void onViewCreated(@NonNull View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        this.Q.g(true);
        H0(view);
        view.setClickable(true);
    }
}
