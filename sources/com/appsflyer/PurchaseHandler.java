package com.appsflyer;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.appsflyer.internal.AFb1gSDK;
import com.appsflyer.internal.AFc1rSDK;
import com.appsflyer.internal.AFc1ySDK;
import com.appsflyer.internal.AFd1xSDK;
import com.appsflyer.internal.components.network.http.ResponseNetwork;
import java.util.Map;

public final class PurchaseHandler {
    @NonNull
    public final AFc1ySDK AFInAppEventParameterName;
    @NonNull
    public final AFd1xSDK valueOf;
    @NonNull
    private final AFb1gSDK values;

    public interface PurchaseValidationCallback {
        void onFailure(@NonNull Throwable th2);

        void onResponse(@NonNull ResponseNetwork<String> responseNetwork);
    }

    public PurchaseHandler(@NonNull AFc1ySDK aFc1ySDK) {
        this.AFInAppEventParameterName = aFc1ySDK;
        this.values = aFc1ySDK.AFInAppEventParameterName();
        this.valueOf = aFc1ySDK.AFLogger$LogLevel();
    }

    public final boolean AFInAppEventType(Map<String, Object> map, @Nullable PurchaseValidationCallback purchaseValidationCallback, String... strArr) {
        boolean AFInAppEventType = AFc1rSDK.AFInAppEventType(map, strArr, this.values);
        if (!AFInAppEventType && purchaseValidationCallback != null) {
            purchaseValidationCallback.onFailure(new IllegalArgumentException("Invalid Request Data"));
        }
        return AFInAppEventType;
    }
}
