package com.pokerstars.mpbba.impl.utils;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import com.google.android.gms.common.GoogleApiAvailability;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.wallet.AutoResolveHelper;
import com.google.android.gms.wallet.IsReadyToPayRequest;
import com.google.android.gms.wallet.PaymentData;
import com.google.android.gms.wallet.PaymentDataRequest;
import com.google.android.gms.wallet.PaymentsClient;
import com.google.android.gms.wallet.Wallet;
import com.pokerstars.mpbba.api.PlatformApplication;
import com.pokerstars.mpsrv.Configuration;
import com.pokerstars.mpsrv.Logger;
import com.pokerstars.mpsrv.PYREnvironment;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;

public final class GooglePayApi {
    @NotNull
    public static final Companion Companion = new Companion((DefaultConstructorMarker) null);
    public static final int generalFailureCode = -1;
    @NotNull
    private final Delegate delegate;
    private PaymentsClient paymentsClient;

    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public interface Delegate {
        Activity getActivity();

        void onAvailability(@NotNull Result result);

        void onPayResult(@NotNull Result result, String str);
    }

    public enum Result {
        SUCCESS,
        GOOGLE_PAY_UNAVAILABLE,
        NOT_CONNECTED_TO_ACTIVITY,
        PAYMENT_SUCCESS,
        PAYMENT_FAILURE,
        PAYMENT_CANCELED
    }

    public GooglePayApi(@NotNull Delegate delegate2) {
        this.delegate = delegate2;
    }

    private final Function1<Task<Boolean>, Unit> availabilityOnCompletedListener() {
        return new GooglePayApi$availabilityOnCompletedListener$1(this);
    }

    /* access modifiers changed from: private */
    public static final void checkAvailability$lambda$1(Function1 function1, Task task) {
        function1.invoke(task);
    }

    private final PaymentsClient getPaymentsClient() {
        PaymentsClient paymentsClient2 = this.paymentsClient;
        if (paymentsClient2 != null) {
            return paymentsClient2;
        }
        Wallet.WalletOptions build = new Wallet.WalletOptions.Builder().setEnvironment(paymentEnvironment()).build();
        Activity activity = this.delegate.getActivity();
        if (activity != null) {
            return Wallet.getPaymentsClient(activity, build);
        }
        if (this.paymentsClient == null) {
            Logger.log(false, "GooglePay could not createPaymentsClient()");
        }
        return this.paymentsClient;
    }

    private final int paymentEnvironment() {
        return Configuration.getEnvironment() == PYREnvironment.PYRE_PR ? 1 : 3;
    }

    private final String paymentsFailureJson(Result result, int i10) {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("result", result.name());
        jSONObject.put("statusCode", i10);
        return jSONObject.toString();
    }

    public final void checkAvailability(@NotNull String str) {
        PaymentsClient paymentsClient2 = getPaymentsClient();
        IsReadyToPayRequest fromJson = IsReadyToPayRequest.fromJson(str);
        if (paymentsClient2 == null || fromJson == null) {
            this.delegate.onAvailability(Result.GOOGLE_PAY_UNAVAILABLE);
        } else {
            paymentsClient2.isReadyToPay(fromJson).addOnCompleteListener(new n(availabilityOnCompletedListener()));
        }
    }

    public final void detachFromActivity() {
        this.paymentsClient = null;
    }

    @NotNull
    public final Delegate getDelegate() {
        return this.delegate;
    }

    public final boolean googlePaySupported() {
        Context applicationContext = PlatformApplication.getInstance().getApplicationContext();
        if (applicationContext == null || GoogleApiAvailability.getInstance().isGooglePlayServicesAvailable(applicationContext) != 0) {
            return false;
        }
        return true;
    }

    public final void payResult(Integer num, Intent intent) {
        Status statusFromIntent;
        PaymentData fromIntent;
        Result result = Result.PAYMENT_FAILURE;
        int i10 = -1;
        String str = null;
        if (num != null && num.intValue() == -1) {
            if (!(intent == null || (fromIntent = PaymentData.getFromIntent(intent)) == null)) {
                result = Result.PAYMENT_SUCCESS;
                str = fromIntent.toJson();
            }
        } else if (num != null && num.intValue() == 0) {
            result = Result.PAYMENT_CANCELED;
        } else if (!(num == null || num.intValue() != 1 || (statusFromIntent = AutoResolveHelper.getStatusFromIntent(intent)) == null)) {
            i10 = statusFromIntent.getStatusCode();
        }
        if (str == null) {
            str = paymentsFailureJson(result, i10);
        }
        this.delegate.onPayResult(result, str);
    }

    public final void requestPay(@NotNull String str) {
        PaymentsClient paymentsClient2 = getPaymentsClient();
        if (paymentsClient2 != null) {
            Activity activity = this.delegate.getActivity();
            if (activity != null) {
                PaymentDataRequest fromJson = PaymentDataRequest.fromJson(str);
                if (fromJson != null) {
                    AutoResolveHelper.resolveTask(paymentsClient2.loadPaymentData(fromJson), activity, 1002);
                    return;
                }
                return;
            }
            Delegate delegate2 = this.delegate;
            Result result = Result.NOT_CONNECTED_TO_ACTIVITY;
            delegate2.onPayResult(result, paymentsFailureJson(result, -1));
            return;
        }
        Delegate delegate3 = this.delegate;
        Result result2 = Result.GOOGLE_PAY_UNAVAILABLE;
        delegate3.onPayResult(result2, paymentsFailureJson(result2, -1));
    }
}
