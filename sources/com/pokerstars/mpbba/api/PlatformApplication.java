package com.pokerstars.mpbba.api;

import android.content.Context;
import android.net.Uri;
import android.webkit.WebView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import com.pokerstars.mpbba.api.components.starsweb.BalanceModule;
import com.pokerstars.mpbba.api.utils.CashierServiceAdapter;
import com.pokerstars.mpbba.api.utils.FontsCache;
import com.pokerstars.mpbba.impl.PlatformApplicationImpl;
import com.pokerstars.mpsrv.Settings;
import com.pokerstars.mpsrv.SrvDelegate;
import com.pokerstars.mpsrv.impl.SrvApplicationImpl;
import java.util.Map;

public abstract class PlatformApplication extends PlatformApplicationImpl {
    private final FontsCache fontsCache = new FontsCache();
    protected LoadingScreenInterface loadingScreenInterface;

    public static PlatformApplication getInstance() {
        return (PlatformApplication) SrvApplicationImpl.getInstance();
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ long lambda$createCashierServiceAdapter$0() {
        return 0;
    }

    @NonNull
    public CashierServiceAdapter createCashierServiceAdapter(@NonNull BalanceModule.CashierServiceObservableForMf cashierServiceObservableForMf) {
        return new f();
    }

    @NonNull
    public FontsCache getFontsCache() {
        return this.fontsCache;
    }

    @NonNull
    public LoadingScreenInterface getLoadingScreenInterface(@NonNull Fragment fragment) {
        if (this.loadingScreenInterface == null) {
            this.loadingScreenInterface = new LoadingScreenDefault();
        }
        return this.loadingScreenInterface;
    }

    @Nullable
    public SrvDelegate getSrvDelegate() {
        return null;
    }

    @NonNull
    public String getStyleSuffix(@Nullable Context context) {
        return super.getStyleSuffix(context);
    }

    public boolean handleApplicationURL(@Nullable Uri uri, Fragment fragment) {
        return super.handleApplicationURL(uri, fragment);
    }

    public void onApplicationRestart() {
    }

    public void onButtonClicked(@NonNull String str, @NonNull String str2) {
    }

    public void onNavigatorRestart() {
    }

    public void onReportError(@NonNull String str, @Nullable Throwable th2) {
        super.onReportError(str, th2);
    }

    public void onWebViewCreated(@NonNull WebView webView) {
    }

    public void openIdScanVerification() {
        super.openIdScanVerification(false);
    }

    public void reportAppsFlyerConversionData(@NonNull Map<String, String> map, @NonNull String str) {
        super.reportAppsFlyerConversionData(map, str);
    }

    public void reportRamWebViewContainerCreated(@NonNull String str) {
    }

    public void showDeveloperWarning(@NonNull String str, @Nullable String str2, @Nullable String str3) {
    }

    public void startPlatform(@NonNull Settings settings) {
        super.startPlatform(settings);
    }

    public void stopPlatform() {
        super.stopPlatform();
    }

    public void openIdScanVerification(Boolean bool) {
        super.openIdScanVerification(bool.booleanValue());
    }
}
