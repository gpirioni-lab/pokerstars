package com.pokerstars.mpbba.api.components.starsweb;

import com.pokerstars.mpbba.api.components.starsweb.StarsWebProperties;
import com.pokerstars.mpbba.impl.utils.GooglePayApi;
import com.pokerstars.mpbba.impl.utils.Notifications;
import java.util.Map;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import sk.y;

public final class GooglePayModule extends BaseStarsWebModule {
    @NotNull
    public static final Companion Companion = new Companion((DefaultConstructorMarker) null);
    /* access modifiers changed from: private */
    @NotNull
    public static final String availableForPaymentProperty = "availableForPayment";
    @NotNull
    private final GooglePayApi googlePayApi = new GooglePayApi(new GooglePayModule$googlePayApi$1(this));
    @NotNull
    private final Notifications.Listener googlePayNotificationListener;

    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final String getAvailableForPaymentProperty() {
            return GooglePayModule.availableForPaymentProperty;
        }
    }

    public GooglePayModule() {
        a aVar = new a(this);
        this.googlePayNotificationListener = aVar;
        Notifications.addListener(Notifications.NotificationType.GOOGLE_PAY_RESPONSE, aVar);
    }

    /* JADX WARNING: type inference failed for: r2v1, types: [android.os.Parcelable] */
    /* access modifiers changed from: private */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final void googlePayNotificationListener$lambda$0(com.pokerstars.mpbba.api.components.starsweb.GooglePayModule r1, android.os.Bundle r2, androidx.fragment.app.Fragment r3) {
        /*
            com.pokerstars.mpbba.impl.utils.GooglePayApi r1 = r1.googlePayApi
            r3 = 0
            if (r2 == 0) goto L_0x0010
            java.lang.String r0 = "RESULT_CODE_KEY"
            int r0 = r2.getInt(r0)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            goto L_0x0011
        L_0x0010:
            r0 = r3
        L_0x0011:
            if (r2 == 0) goto L_0x001c
            java.lang.String r3 = "INTENT_DATA_KEY"
            android.os.Parcelable r2 = r2.getParcelable(r3)
            r3 = r2
            android.content.Intent r3 = (android.content.Intent) r3
        L_0x001c:
            r1.payResult(r0, r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.pokerstars.mpbba.api.components.starsweb.GooglePayModule.googlePayNotificationListener$lambda$0(com.pokerstars.mpbba.api.components.starsweb.GooglePayModule, android.os.Bundle, androidx.fragment.app.Fragment):void");
    }

    public void buildFunctions(@NotNull Map<String, Function2<String, String[], Boolean>> map) {
        super.buildFunctions(map);
        map.putAll(n0.k(y.a("checkAvailability", new GooglePayModule$buildFunctions$1(this)), y.a("requestPayment", new GooglePayModule$buildFunctions$2(this))));
    }

    public void buildProperties(@NotNull Map<String, StarsWebProperties.Property> map) {
        super.buildProperties(map);
        map.putAll(n0.k(y.a("supported", new StarsWebProperties.BooleanProperty(this.googlePayApi.googlePaySupported())), y.a(availableForPaymentProperty, new StarsWebProperties.BooleanProperty(false))));
    }

    public final boolean checkAvailability(@NotNull String str, @NotNull String[] strArr) {
        if (strArr.length <= 1) {
            return false;
        }
        this.googlePayApi.checkAvailability(strArr[1]);
        return true;
    }

    public void destroy() {
        super.destroy();
        Notifications.removeListener(Notifications.NotificationType.GOOGLE_PAY_RESPONSE, this.googlePayNotificationListener);
    }

    public void detachFromActivity() {
        this.googlePayApi.detachFromActivity();
    }

    @NotNull
    public String objectName() {
        return ModelNames.googlePay;
    }

    public final boolean requestPayment(@NotNull String str, @NotNull String[] strArr) {
        if (strArr.length <= 1) {
            return false;
        }
        this.googlePayApi.requestPay(strArr[1]);
        return true;
    }

    @NotNull
    public String version() {
        return "1.1";
    }
}
