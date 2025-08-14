package com.pokerstars.mpbba.api.components.starsweb;

import android.app.Activity;
import android.content.Context;
import com.pokerstars.mpbba.api.components.starsweb.StarsWebProperties;
import com.pokerstars.mpbba.impl.components.WebComponentVisualInterface;
import com.pokerstars.mpbba.impl.components.WebComponentsConstants;
import com.pokerstars.mpbba.impl.utils.GooglePayApi;
import com.pokerstars.mpsrv.Logger;
import org.jetbrains.annotations.NotNull;

public final class GooglePayModule$googlePayApi$1 implements GooglePayApi.Delegate {
    final /* synthetic */ GooglePayModule this$0;

    GooglePayModule$googlePayApi$1(GooglePayModule googlePayModule) {
        this.this$0 = googlePayModule;
    }

    public Activity getActivity() {
        WebComponentVisualInterface webComponentVisualInterface = this.this$0.webComponentVisualInterface();
        if (webComponentVisualInterface == null) {
            return null;
        }
        Context visualInterfaceContext = webComponentVisualInterface.getVisualInterfaceContext();
        if (visualInterfaceContext instanceof Activity) {
            return (Activity) visualInterfaceContext;
        }
        return null;
    }

    public void onAvailability(@NotNull GooglePayApi.Result result) {
        boolean z10 = false;
        Logger.log(false, "GooglePay.onAvailability() " + result.name());
        GooglePayModule googlePayModule = this.this$0;
        String availableForPaymentProperty = GooglePayModule.Companion.getAvailableForPaymentProperty();
        if (result == GooglePayApi.Result.SUCCESS) {
            z10 = true;
        }
        googlePayModule.updateProperty(availableForPaymentProperty, new StarsWebProperties.BooleanProperty(z10), WebComponentsConstants.StarsWebConstants.GOOGLE_PAY_UPDATED);
    }

    public void onPayResult(@NotNull GooglePayApi.Result result, String str) {
        String name = result.name();
        Logger.log(false, "GooglePay.onAvailability() " + name);
        this.this$0.dispatchEventToStars(WebComponentsConstants.StarsWebConstants.GOOGLE_PAY_PAYMENT_RESPONSE, str);
    }
}
