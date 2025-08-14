package com.pokerstars.mpbba.impl.components;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.android.billingclient.api.Purchase;
import com.android.billingclient.api.e;
import com.android.billingclient.api.f;
import com.android.billingclient.api.g;
import com.pokerstars.mpbba.impl.components.BaseWebViewContainer;
import com.pokerstars.mpbba.impl.components.PlayStoreFreemiumWebViewContainer;
import com.pokerstars.mpbba.impl.styler.StyleConstants;
import com.pokerstars.mpbba.impl.utils.BillingManager;
import com.pokerstars.mpbba.impl.utils.m;
import com.pokerstars.mpsrv.Configuration;
import com.pokerstars.mpsrv.Logger;
import com.pokerstars.mpsrv.PYRWebTokenType;
import com.pokerstars.mpsrv.impl.Log;
import com.urbanairship.remotedata.RemoteData;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import org.json.JSONException;
import org.json.JSONObject;
import z4.a;

public class LegacyPlayStoreFreemiumWebViewContainer extends BaseWebViewContainer {
    /* access modifiers changed from: private */
    @Nullable
    public BillingManager billingManager = null;
    private final BillingManager.BillingUpdatesListener billingUpdatesListener = new BillingManager.BillingUpdatesListener() {
        /* access modifiers changed from: private */
        public /* synthetic */ void lambda$onConsumeFinished$0(e eVar, e eVar2) {
            LegacyPlayStoreFreemiumWebViewContainer legacyPlayStoreFreemiumWebViewContainer = LegacyPlayStoreFreemiumWebViewContainer.this;
            legacyPlayStoreFreemiumWebViewContainer.webLog(true, "onAcknowledgePurchaseResponse()", eVar.b() + StyleConstants.SpecialSymbols.STRING_ARRAY_DELIM_REGEX + eVar.a());
        }

        public /* synthetic */ void onBillingClientSetupFinished() {
            m.a(this);
        }

        public void onConsumeFinished(@NonNull String str, @NonNull e eVar) {
            LegacyPlayStoreFreemiumWebViewContainer legacyPlayStoreFreemiumWebViewContainer = LegacyPlayStoreFreemiumWebViewContainer.this;
            legacyPlayStoreFreemiumWebViewContainer.webLog(false, "onConsumeFinished()", eVar.b() + StyleConstants.SpecialSymbols.STRING_ARRAY_DELIM_REGEX + eVar.a());
            if (LegacyPlayStoreFreemiumWebViewContainer.this.billingManager != null) {
                LegacyPlayStoreFreemiumWebViewContainer.this.billingManager.acknowledgePurchase(a.b().b(str).a(), new s(this, eVar));
            }
        }

        public void onGeneralError(@NonNull String str) {
            LegacyPlayStoreFreemiumWebViewContainer.this.onError(str);
        }

        public void onPurchaseFailed() {
            LegacyPlayStoreFreemiumWebViewContainer.this.hideLoadingView();
        }

        public void onPurchasesUpdated(@NonNull List<Purchase> list) {
            LegacyPlayStoreFreemiumWebViewContainer.this.purchases = list;
            for (Purchase next : list) {
                for (String next2 : next.b()) {
                    int c10 = next.c();
                    boolean f10 = next.f();
                    LegacyPlayStoreFreemiumWebViewContainer legacyPlayStoreFreemiumWebViewContainer = LegacyPlayStoreFreemiumWebViewContainer.this;
                    boolean z10 = false;
                    legacyPlayStoreFreemiumWebViewContainer.webLog(false, "onPurchasesUpdated()", "product " + next2 + " purchaseState: " + c10 + " acknowledged " + f10);
                    if (!f10) {
                        LegacyPlayStoreFreemiumWebViewContainer.this.hasPendingPurchases = false;
                        if (c10 == 1) {
                            String format = String.format(WebComponentsConstants.INIT_PURCHASE_REQUEST, new Object[]{next2});
                            if (LegacyPlayStoreFreemiumWebViewContainer.this.firstJsCommandReceived) {
                                LegacyPlayStoreFreemiumWebViewContainer.this.executeCommand(format);
                            } else {
                                LegacyPlayStoreFreemiumWebViewContainer.this.purchaseCommands.add(format);
                            }
                            LegacyPlayStoreFreemiumWebViewContainer.this.deliverChipsPayloads.put(next2, LegacyPlayStoreFreemiumWebViewContainer.this.getDeliverChipsString(next).toString());
                            z10 = true;
                        } else if (c10 == 2) {
                            LegacyPlayStoreFreemiumWebViewContainer.this.hasPendingPurchases = true;
                        }
                        if (LegacyPlayStoreFreemiumWebViewContainer.this.hasPendingPurchases && (!z10)) {
                            LegacyPlayStoreFreemiumWebViewContainer.this.showLoadingView();
                        } else {
                            LegacyPlayStoreFreemiumWebViewContainer.this.hideLoadingView();
                        }
                    }
                }
            }
        }
    };
    /* access modifiers changed from: private */
    @NonNull
    public final HashMap<String, String> deliverChipsPayloads = new HashMap<>();
    /* access modifiers changed from: private */
    public boolean firstJsCommandReceived = false;
    /* access modifiers changed from: private */
    public boolean hasPendingPurchases = false;
    @NonNull
    private List<f> productDetailsList = new ArrayList();
    /* access modifiers changed from: private */
    @NonNull
    public final ArrayList<String> purchaseCommands = new ArrayList<>();
    /* access modifiers changed from: private */
    @NonNull
    public List<Purchase> purchases = new ArrayList();

    private void cleanupData() {
        this.purchaseCommands.clear();
        this.productDetailsList.clear();
        this.purchases.clear();
        this.deliverChipsPayloads.clear();
        this.firstJsCommandReceived = false;
        this.hasPendingPurchases = false;
    }

    /* access modifiers changed from: private */
    @NonNull
    public JSONObject getDeliverChipsString(Purchase purchase) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(WebComponentsConstants.TRANSACTION, purchase.d());
            jSONObject.put("data", new JSONObject(purchase.a()));
            jSONObject.put("signature", purchase.e());
        } catch (JSONException unused) {
        }
        if (Configuration.isInternalBuild()) {
            webLog(false, "getDeliverChipsString()", "Original Json" + purchase.a());
        }
        return jSONObject;
    }

    @NonNull
    private JSONObject getProductDetailsJsonObject(f fVar) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(WebComponentsConstants.SKU, fVar.b());
            f.a a10 = fVar.a();
            if (a10 != null) {
                jSONObject.put("price", String.valueOf(a10.a() / RemoteData.DEFAULT_FOREGROUND_REFRESH_INTERVAL_MS));
                jSONObject.put("currency", a10.b());
            }
        } catch (JSONException unused) {
        }
        return jSONObject;
    }

    @Nullable
    private f getSkuDetails(@NonNull String str) {
        for (f next : this.productDetailsList) {
            if (str.equals(next.b())) {
                return next;
            }
        }
        return null;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void lambda$processJavaScriptMessage$0(String str) {
        executeCommand(String.format(WebComponentsConstants.SET_PAYWALL_BUNDLES, new Object[]{str}));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void lambda$processJavaScriptMessage$1(e eVar, List list) {
        this.productDetailsList = list;
        if (list.isEmpty()) {
            onError("BM Error: Empty SKU list from library");
            return;
        }
        StringBuilder sb2 = new StringBuilder();
        boolean z10 = true;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            f fVar = (f) it.next();
            if (!z10) {
                sb2.append(",");
            } else {
                z10 = false;
            }
            sb2.append(getProductDetailsJsonObject(fVar));
        }
        BaseWebViewContainer.post(new l(this, sb2.toString()));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void lambda$processJavaScriptMessage$2(String str) {
        if (this.billingManager != null) {
            List<g.b> productsList = getProductsList(str);
            if (productsList.isEmpty()) {
                onError("BM Error: Empty SKU list");
            } else {
                this.billingManager.queryProductDetailsAsync(productsList, new r(this));
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void lambda$processJavaScriptMessage$3(String str) {
        WebComponentVisualInterface webComponentVisualInterface;
        f skuDetails = getSkuDetails(str);
        if (skuDetails != null && (webComponentVisualInterface = this.webComponentVisualInterface) != null) {
            Context visualInterfaceContext = webComponentVisualInterface.getVisualInterfaceContext();
            if ((visualInterfaceContext instanceof Activity) && this.billingManager != null) {
                Logger.logEvent(Log.Tags.BILL, "Initiate purchase flow " + skuDetails.b());
                this.billingManager.initiatePurchaseFlow(skuDetails, (Activity) visualInterfaceContext);
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void lambda$processJavaScriptMessage$4(String str) {
        String str2 = this.deliverChipsPayloads.get(str);
        if (!TextUtils.isEmpty(str2)) {
            this.deliverChipsPayloads.remove(str);
            executeCommand(String.format(WebComponentsConstants.DELIVER_CHIPS, new Object[]{str2}));
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void lambda$processJavaScriptMessage$5(String str) {
        if (str != null && this.billingManager != null) {
            for (Purchase next : this.purchases) {
                if (next.c() == 1 && str.equals(next.d())) {
                    this.billingManager.consumeAsync(z4.e.b().b(next.d()).a());
                    Logger.logEvent(Log.Tags.BILL, "Purchase completed " + next.b());
                    executeCommand(String.format(WebComponentsConstants.SHOW_ALERT_FROM_TAG, new Object[]{"TXTMOB_Thank_youX_Your_play_chip_purc_ELL"}));
                }
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void lambda$processJavaScriptMessage$6(String str, String str2) {
        webLog(false, "processJavaScriptMessage()", "Error " + str);
    }

    /* access modifiers changed from: protected */
    public String composeAuthTokenCommand(String str) {
        if (str != null && str.endsWith(StyleConstants.SpecialSymbols.PLACEHOLDER_END)) {
            str = str.substring(0, str.length() - 1) + ",\"platform\":\"Android\"}";
        }
        return String.format("ps.adapt.getAppRef().login(%s)", new Object[]{str});
    }

    public void connectScreen(@NonNull WebComponentVisualInterface webComponentVisualInterface) {
        super.connectScreen(webComponentVisualInterface);
        Context visualInterfaceContext = webComponentVisualInterface.getVisualInterfaceContext();
        Objects.requireNonNull(visualInterfaceContext);
        Context context = visualInterfaceContext;
        this.billingManager = new BillingManager(visualInterfaceContext, this.billingUpdatesListener);
    }

    /* access modifiers changed from: protected */
    public void didFinishNavigation() {
        super.didFinishNavigation();
        hideLoadingView();
        requestAuthToken(false);
        this.firstJsCommandReceived = false;
    }

    public void disconnectWebView(WebComponentVisualInterface webComponentVisualInterface) {
        super.disconnectWebView(webComponentVisualInterface);
        BillingManager billingManager2 = this.billingManager;
        if (billingManager2 != null) {
            billingManager2.destroy();
            this.billingManager = null;
            cleanupData();
        }
    }

    /* access modifiers changed from: package-private */
    @NonNull
    public List<g.b> getProductsList(String str) {
        ArrayList arrayList = new ArrayList();
        for (String str2 : WebViewScreenUtils.splitPath(str, ",")) {
            if (!TextUtils.isEmpty(str2)) {
                arrayList.add(g.b.a().b(str2).c("inapp").a());
            }
        }
        return arrayList;
    }

    public PYRWebTokenType getTokenType() {
        return PYRWebTokenType.PYRT_RationalWebServices;
    }

    /* access modifiers changed from: protected */
    public String getWebTag() {
        return "pmc_paywall";
    }

    /* access modifiers changed from: protected */
    public boolean handleCommandWithPrefix(@NonNull String str, @NonNull String str2, @NonNull PlayStoreFreemiumWebViewContainer.CommandWithPrefixHandler commandWithPrefixHandler) {
        if (!str.startsWith(str2)) {
            return false;
        }
        commandWithPrefixHandler.handleMessage(str.substring(str2.length()));
        return true;
    }

    public void loadUrl() {
        if (getState() == BaseWebViewContainer.State.LOADED) {
            setState(BaseWebViewContainer.State.READY);
        }
        super.loadUrl();
    }

    /* access modifiers changed from: protected */
    public void processJavaScriptMessage(@NonNull String str, @NonNull String str2) {
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13 = false;
        if (handleCommandWithPrefix(str, WebComponentsConstants.CHECK_PREFIX, new m(this)) || !handleCommandWithPrefix(str, WebComponentsConstants.BUY_PREFIX, new n(this))) {
            z10 = false;
        } else {
            z10 = true;
        }
        if (z10 || !handleCommandWithPrefix(str, WebComponentsConstants.INIT_PURCHASE, new o(this))) {
            z11 = false;
        } else {
            z11 = true;
        }
        if (z11 || !handleCommandWithPrefix(str, WebComponentsConstants.CONSUME_PREFIX, new p(this))) {
            z12 = false;
        } else {
            z12 = true;
        }
        if (!z12 && handleCommandWithPrefix(str, WebComponentsConstants.ERROR_PREFIX, new q(this, str))) {
            z13 = true;
        }
        if (!z13) {
            super.processJavaScriptMessage(str, str2);
        }
        if (!this.firstJsCommandReceived) {
            this.firstJsCommandReceived = true;
            if (this.hasPendingPurchases && this.purchaseCommands.isEmpty()) {
                showLoadingView();
            }
            Iterator<String> it = this.purchaseCommands.iterator();
            while (it.hasNext()) {
                executeCommand(it.next());
            }
            this.purchaseCommands.clear();
        }
    }
}
