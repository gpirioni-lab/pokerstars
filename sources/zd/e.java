package zd;

import android.graphics.Paint;
import android.os.Build;
import android.text.TextUtils;
import android.webkit.WebView;
import androidx.annotation.NonNull;
import com.pokerstars.mpbba.impl.components.BaseWebViewContainer;
import com.pokerstars.mpbba.impl.components.WebComponentsConstants;
import com.pokerstars.mpsrv.Authentication;
import com.pokerstars.mpsrv.PYRWebTokenType;
import com.pokerstars.mpsrv.impl.WebViewUtils;

public class e extends BaseWebViewContainer {

    /* renamed from: a  reason: collision with root package name */
    private String f29142a;

    protected e() {
    }

    public static e h(String str) {
        e eVar = (e) l.f29153a.b(e.class);
        eVar.f29142a = str;
        return eVar;
    }

    /* access modifiers changed from: protected */
    public boolean allowRecycling() {
        return false;
    }

    /* access modifiers changed from: protected */
    public String composeAuthTokenCommand(String str) {
        return String.format(WebComponentsConstants.TOKENS_COMMAND, new Object[]{str});
    }

    /* access modifiers changed from: protected */
    public void didFinishNavigation() {
        super.didFinishNavigation();
        hideLoadingView();
        Authentication.clearIceNumChanges();
    }

    public PYRWebTokenType getTokenType() {
        return PYRWebTokenType.PYRT_RationalWebServices;
    }

    /* access modifiers changed from: protected */
    public String getWebTag() {
        if (TextUtils.isEmpty(this.f29142a)) {
            return "ice-home";
        }
        return String.format("%s?%s", new Object[]{"ice-home", this.f29142a});
    }

    /* access modifiers changed from: protected */
    public void initWebView() {
        int i10;
        super.initWebView();
        WebView webView = this.webView;
        if (Build.VERSION.SDK_INT <= 23) {
            i10 = 1;
        } else {
            i10 = 2;
        }
        webView.setLayerType(i10, (Paint) null);
        WebViewUtils.setSoftwareLayerForOldChrome(this.webView);
    }

    public boolean loadInitialURLWithToken() {
        return true;
    }

    /* access modifiers changed from: protected */
    public void processJavaScriptMessage(@NonNull String str, @NonNull String str2) {
        if (!isValidJScriptMsgHandler(str2) || !WebComponentsConstants.ICE_TOKEN.equalsIgnoreCase(str)) {
            super.processJavaScriptMessage(str, str2);
        } else {
            requestAuthToken(true);
        }
    }
}
