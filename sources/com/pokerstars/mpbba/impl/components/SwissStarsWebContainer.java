package com.pokerstars.mpbba.impl.components;

import android.webkit.WebSettings;
import androidx.annotation.NonNull;
import com.pokerstars.mpbba.api.PlatformApplication;
import com.pokerstars.mpbba.impl.components.WebViewScreenUtils;
import com.pokerstars.mpbba.mpbbaConstants;
import com.pokerstars.mpsrv.Authorization;
import com.pokerstars.mpsrv.PYRSwissURLType;
import com.pokerstars.mpsrv.UrlResolver;
import com.pokerstars.mpsrv.impl.SrvApplicationImpl;
import java.util.List;

public class SwissStarsWebContainer extends StarsWebViewContainer {
    private final PYRSwissURLType urlType;

    /* renamed from: com.pokerstars.mpbba.impl.components.SwissStarsWebContainer$1  reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$pokerstars$mpsrv$PYRSwissURLType;

        /* JADX WARNING: Can't wrap try/catch for region: R(26:0|1|2|3|4|5|6|7|8|9|10|11|12|13|14|15|16|17|18|19|20|21|22|23|24|26) */
        /* JADX WARNING: Code restructure failed: missing block: B:27:?, code lost:
            return;
         */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:11:0x003e */
        /* JADX WARNING: Missing exception handler attribute for start block: B:13:0x0049 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:15:0x0054 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:17:0x0060 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:19:0x006c */
        /* JADX WARNING: Missing exception handler attribute for start block: B:21:0x0078 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:23:0x0084 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0012 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x001d */
        /* JADX WARNING: Missing exception handler attribute for start block: B:7:0x0028 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:9:0x0033 */
        static {
            /*
                com.pokerstars.mpsrv.PYRSwissURLType[] r0 = com.pokerstars.mpsrv.PYRSwissURLType.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                $SwitchMap$com$pokerstars$mpsrv$PYRSwissURLType = r0
                com.pokerstars.mpsrv.PYRSwissURLType r1 = com.pokerstars.mpsrv.PYRSwissURLType.PYRSUT_Login     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = $SwitchMap$com$pokerstars$mpsrv$PYRSwissURLType     // Catch:{ NoSuchFieldError -> 0x001d }
                com.pokerstars.mpsrv.PYRSwissURLType r1 = com.pokerstars.mpsrv.PYRSwissURLType.PYRSUT_SupportChat     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = $SwitchMap$com$pokerstars$mpsrv$PYRSwissURLType     // Catch:{ NoSuchFieldError -> 0x0028 }
                com.pokerstars.mpsrv.PYRSwissURLType r1 = com.pokerstars.mpsrv.PYRSwissURLType.PYRSUT_SupportForm     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                int[] r0 = $SwitchMap$com$pokerstars$mpsrv$PYRSwissURLType     // Catch:{ NoSuchFieldError -> 0x0033 }
                com.pokerstars.mpsrv.PYRSwissURLType r1 = com.pokerstars.mpsrv.PYRSwissURLType.PYRSUT_SubmitDocuments     // Catch:{ NoSuchFieldError -> 0x0033 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0033 }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0033 }
            L_0x0033:
                int[] r0 = $SwitchMap$com$pokerstars$mpsrv$PYRSwissURLType     // Catch:{ NoSuchFieldError -> 0x003e }
                com.pokerstars.mpsrv.PYRSwissURLType r1 = com.pokerstars.mpsrv.PYRSwissURLType.PYRSUT_Migration     // Catch:{ NoSuchFieldError -> 0x003e }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x003e }
                r2 = 5
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x003e }
            L_0x003e:
                int[] r0 = $SwitchMap$com$pokerstars$mpsrv$PYRSwissURLType     // Catch:{ NoSuchFieldError -> 0x0049 }
                com.pokerstars.mpsrv.PYRSwissURLType r1 = com.pokerstars.mpsrv.PYRSwissURLType.PYRSUT_Signup     // Catch:{ NoSuchFieldError -> 0x0049 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0049 }
                r2 = 6
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0049 }
            L_0x0049:
                int[] r0 = $SwitchMap$com$pokerstars$mpsrv$PYRSwissURLType     // Catch:{ NoSuchFieldError -> 0x0054 }
                com.pokerstars.mpsrv.PYRSwissURLType r1 = com.pokerstars.mpsrv.PYRSwissURLType.PYRSUT_CommPreferences     // Catch:{ NoSuchFieldError -> 0x0054 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0054 }
                r2 = 7
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0054 }
            L_0x0054:
                int[] r0 = $SwitchMap$com$pokerstars$mpsrv$PYRSwissURLType     // Catch:{ NoSuchFieldError -> 0x0060 }
                com.pokerstars.mpsrv.PYRSwissURLType r1 = com.pokerstars.mpsrv.PYRSwissURLType.PYRSUT_DepositLimits     // Catch:{ NoSuchFieldError -> 0x0060 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0060 }
                r2 = 8
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0060 }
            L_0x0060:
                int[] r0 = $SwitchMap$com$pokerstars$mpsrv$PYRSwissURLType     // Catch:{ NoSuchFieldError -> 0x006c }
                com.pokerstars.mpsrv.PYRSwissURLType r1 = com.pokerstars.mpsrv.PYRSwissURLType.PYRSUT_PersonalDetails     // Catch:{ NoSuchFieldError -> 0x006c }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x006c }
                r2 = 9
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x006c }
            L_0x006c:
                int[] r0 = $SwitchMap$com$pokerstars$mpsrv$PYRSwissURLType     // Catch:{ NoSuchFieldError -> 0x0078 }
                com.pokerstars.mpsrv.PYRSwissURLType r1 = com.pokerstars.mpsrv.PYRSwissURLType.PYRSUT_None     // Catch:{ NoSuchFieldError -> 0x0078 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0078 }
                r2 = 10
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0078 }
            L_0x0078:
                int[] r0 = $SwitchMap$com$pokerstars$mpsrv$PYRSwissURLType     // Catch:{ NoSuchFieldError -> 0x0084 }
                com.pokerstars.mpsrv.PYRSwissURLType r1 = com.pokerstars.mpsrv.PYRSwissURLType.PYRSUT_WebCashier     // Catch:{ NoSuchFieldError -> 0x0084 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0084 }
                r2 = 11
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0084 }
            L_0x0084:
                int[] r0 = $SwitchMap$com$pokerstars$mpsrv$PYRSwissURLType     // Catch:{ NoSuchFieldError -> 0x0090 }
                com.pokerstars.mpsrv.PYRSwissURLType r1 = com.pokerstars.mpsrv.PYRSwissURLType.PYRSUT_QuickDeposit     // Catch:{ NoSuchFieldError -> 0x0090 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0090 }
                r2 = 12
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0090 }
            L_0x0090:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.pokerstars.mpbba.impl.components.SwissStarsWebContainer.AnonymousClass1.<clinit>():void");
        }
    }

    public SwissStarsWebContainer(PYRSwissURLType pYRSwissURLType) {
        this.urlType = pYRSwissURLType;
    }

    @NonNull
    public static String getScreenName(@NonNull PYRSwissURLType pYRSwissURLType) {
        switch (AnonymousClass1.$SwitchMap$com$pokerstars$mpsrv$PYRSwissURLType[pYRSwissURLType.ordinal()]) {
            case 1:
                return mpbbaConstants.PYRScreenId_WebLogin;
            case 2:
            case 3:
            case 4:
                return mpbbaConstants.PYRScreenId_ContactSupport;
            case 5:
                return mpbbaConstants.PYRScreenId_WebMigration;
            case 6:
                return mpbbaConstants.PYRScreenId_SignUp;
            case 7:
                return mpbbaConstants.PYRScreenId_CommunicationPrefs;
            case 8:
                return mpbbaConstants.PYRScreenId_RestrictDepositLimit;
            case 9:
                return mpbbaConstants.PYRScreenId_PersonalDetails;
            default:
                return mpbbaConstants.PYRScreenId_Unknown;
        }
    }

    public static SwissStarsWebContainer getSwissStarsWebContainer(@NonNull PYRSwissURLType pYRSwissURLType) {
        return new SwissStarsWebContainer(pYRSwissURLType);
    }

    /* access modifiers changed from: protected */
    public String getWebTag() {
        return this.urlType.name();
    }

    public boolean handleExecuteMessage(@NonNull List<String> list, @NonNull String str) {
        if (list.size() < 3 || !WebComponentsConstants.AUTH.equals(list.get(0))) {
            return super.handleExecuteMessage(list, str);
        }
        WebComponentVisualInterface webComponentVisualInterface = getWebComponentVisualInterface();
        if (webComponentVisualInterface != null) {
            webComponentVisualInterface.onPerformLogin(list.get(1), list.get(2));
        }
        return true;
    }

    /* access modifiers changed from: protected */
    public void initWebSettings(@NonNull WebSettings webSettings) {
        super.initWebSettings(webSettings);
        webSettings.setSupportMultipleWindows(true);
    }

    /* access modifiers changed from: protected */
    public boolean processURL(WebViewScreenUtils.UriDetails uriDetails) {
        String str;
        if (uriDetails.uri == null || (str = uriDetails.path) == null || !str.contains("/downloadforms/") || !PlatformApplication.getInstance().isStarted() || Authorization.isFeatureVisible("ng_ch_downloadforms_patch_off")) {
            return super.processURL(uriDetails);
        }
        PlatformApplication.getInstance().openExternalUrl(uriDetails.uri.toString());
        return true;
    }

    /* access modifiers changed from: protected */
    public long resolveUrl() {
        PYRSwissURLType pYRSwissURLType = this.urlType;
        if (pYRSwissURLType != null) {
            return UrlResolver.resolveUrl(pYRSwissURLType);
        }
        SrvApplicationImpl.getInstance().reportNonFatalError("SwissStarsWebContainer null PYRSwissURLType");
        return 0;
    }
}
