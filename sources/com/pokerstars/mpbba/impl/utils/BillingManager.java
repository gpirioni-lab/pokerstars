package com.pokerstars.mpbba.impl.utils;

import android.app.Activity;
import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.android.billingclient.api.Purchase;
import com.android.billingclient.api.b;
import com.android.billingclient.api.e;
import com.android.billingclient.api.f;
import com.android.billingclient.api.g;
import com.pokerstars.mpbba.impl.styler.StyleConstants;
import com.pokerstars.mpsrv.Logger;
import com.pokerstars.mpsrv.impl.Log;
import com.pokerstars.mpsrv.impl.SrvApplicationImpl;
import java.util.HashSet;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import z4.a;
import z4.d;
import z4.h;
import z4.i;
import z4.j;
import z4.k;

public class BillingManager implements j {
    /* access modifiers changed from: private */
    @Nullable
    public b mBillingClient;
    /* access modifiers changed from: private */
    @Nullable
    public e mBillingResultCode = null;
    @NonNull
    private final BillingUpdatesListener mBillingUpdatesListener;
    /* access modifiers changed from: private */
    public boolean mIsServiceConnected;
    @Nullable
    private Set<String> mTokensToBeConsumed;
    private final i purchasesResponseListener = new i() {
        public void onQueryPurchasesResponse(@NonNull e eVar, @NonNull List<Purchase> list) {
            if (BillingManager.this.mBillingClient == null || eVar.b() != 0) {
                BillingManager billingManager = BillingManager.this;
                billingManager.log(false, "Billing client was null or result code (" + eVar.b() + ") was bad - quitting");
                return;
            }
            BillingManager.this.log(true, "Query inventory was successful.");
            BillingManager.this.onPurchasesUpdated(e.c().c(0).a(), list);
        }
    };

    public interface BillingLibraryOperation {
        void perform(@NonNull b bVar);
    }

    public interface BillingUpdatesListener {
        void onBillingClientSetupFinished();

        void onConsumeFinished(@NonNull String str, @NonNull e eVar);

        void onGeneralError(@NonNull String str);

        void onPurchaseFailed();

        void onPurchasesUpdated(@NonNull List<Purchase> list);
    }

    public interface ServiceConnectedListener {
        void onServiceConnected(e eVar);
    }

    public BillingManager(@NonNull Context context, @NonNull BillingUpdatesListener billingUpdatesListener) {
        log(true, "Creating Billing client.");
        this.mBillingUpdatesListener = billingUpdatesListener;
        this.mBillingClient = b.f(context).c(this).b().a();
        log(true, "Starting setup.");
        startServiceConnection(new k(this));
    }

    private void executeServiceRequest(Runnable runnable) {
        if (this.mIsServiceConnected) {
            runnable.run();
        } else {
            startServiceConnection(runnable);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void lambda$consumeAsync$5(e eVar, String str) {
        this.mBillingUpdatesListener.onConsumeFinished(str, eVar);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void lambda$new$0() {
        this.mBillingUpdatesListener.onBillingClientSetupFinished();
        log(true, "Setup successful. Querying inventory.");
        queryPurchases();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void lambda$onPurchasesUpdated$1(List list) {
        this.mBillingUpdatesListener.onPurchasesUpdated(list);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void lambda$queryProductDetailsAsync$4(List list, h hVar) {
        g.a a10 = g.a();
        a10.b(list);
        lambda$executeServiceRequest$10(new f(a10, hVar));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void lambda$queryPurchases$7(b bVar) {
        bVar.h(k.a().b("inapp").a(), this.purchasesResponseListener);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void lambda$startServiceConnection$8(final Runnable runnable, b bVar) {
        bVar.i(new d() {
            public void onBillingServiceDisconnected() {
                BillingManager.this.mIsServiceConnected = false;
            }

            public void onBillingSetupFinished(@NonNull e eVar) {
                BillingManager billingManager = BillingManager.this;
                billingManager.log(true, "Setup finished. Response code: " + eVar.a());
                if (eVar.b() == 0) {
                    BillingManager.this.mIsServiceConnected = true;
                    Runnable runnable = runnable;
                    if (runnable != null) {
                        runnable.run();
                    }
                }
                BillingManager.this.mBillingResultCode = eVar;
            }
        });
    }

    public void acknowledgePurchase(@NonNull a aVar, @NonNull z4.b bVar) {
        lambda$executeServiceRequest$10(new g(aVar, bVar));
    }

    public void consumeAsync(z4.e eVar) {
        Set<String> set = this.mTokensToBeConsumed;
        if (set == null) {
            this.mTokensToBeConsumed = new HashSet();
        } else if (set.contains(eVar.a())) {
            log(true, "Token was already scheduled to be consumed - skipping...");
            return;
        }
        this.mTokensToBeConsumed.add(eVar.a());
        executeServiceRequest((BillingLibraryOperation) new e(eVar, new d(this)));
    }

    public void destroy() {
        log(true, "Destroying the manager.");
        b bVar = this.mBillingClient;
        if (bVar != null && bVar.d()) {
            this.mBillingClient.c();
            this.mBillingClient = null;
        }
    }

    /* renamed from: executeBillingClientOperation */
    public void lambda$executeServiceRequest$10(@NonNull BillingLibraryOperation billingLibraryOperation) {
        b bVar = this.mBillingClient;
        if (bVar != null) {
            try {
                billingLibraryOperation.perform(bVar);
            } catch (Throwable th2) {
                String str = "BM Error: " + th2.getMessage();
                log(false, str);
                this.mBillingUpdatesListener.onGeneralError(str);
            }
        }
    }

    @Nullable
    public e getBillingClientResponseCode() {
        return this.mBillingResultCode;
    }

    public void initiatePurchaseFlow(@NonNull f fVar, @NonNull Activity activity) {
        executeServiceRequest((BillingLibraryOperation) new a(activity, fVar));
    }

    public void log(boolean z10, String str) {
        Logger.log(z10, getClass().getName() + StyleConstants.SpecialSymbols.STRING_ARRAY_DELIM_REGEX + str);
    }

    public void onPurchasesUpdated(@NonNull e eVar, @Nullable List<Purchase> list) {
        String str;
        int b10 = eVar.b();
        if (b10 != 0 || list == null) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("onPurchasesUpdated() failed - ");
            if (b10 == 1) {
                str = "User cancelled the purchase flow ";
            } else {
                str = eVar.b() + StyleConstants.SpecialSymbols.STRING_ARRAY_DELIM_REGEX;
            }
            sb2.append(str);
            sb2.append(eVar.a());
            Logger.logEvent(Log.Tags.BILL, sb2.toString());
            SrvApplicationImpl instance = SrvApplicationImpl.getInstance();
            BillingUpdatesListener billingUpdatesListener = this.mBillingUpdatesListener;
            Objects.requireNonNull(billingUpdatesListener);
            instance.post(new b(billingUpdatesListener));
            return;
        }
        SrvApplicationImpl.getInstance().post(new l(this, list));
    }

    public void queryProductDetailsAsync(@NonNull List<g.b> list, @NonNull h hVar) {
        executeServiceRequest((Runnable) new i(this, list, hVar));
    }

    public void queryPurchases() {
        executeServiceRequest((BillingLibraryOperation) new j(this));
    }

    public void startServiceConnection(Runnable runnable) {
        lambda$executeServiceRequest$10(new c(this, runnable));
    }

    private void executeServiceRequest(@NonNull BillingLibraryOperation billingLibraryOperation) {
        executeServiceRequest((Runnable) new h(this, billingLibraryOperation));
    }
}
