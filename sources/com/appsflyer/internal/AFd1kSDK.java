package com.appsflyer.internal;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.appsflyer.PurchaseHandler;
import java.util.Map;

public final class AFd1kSDK extends AFd1pSDK {
    public AFd1kSDK(@NonNull Map<String, Object> map, @Nullable PurchaseHandler.PurchaseValidationCallback purchaseValidationCallback, @NonNull AFc1ySDK aFc1ySDK) {
        super(AFd1tSDK.PURCHASE_VALIDATE, new AFd1tSDK[]{AFd1tSDK.RC_CDN}, aFc1ySDK, (String) null, map, purchaseValidationCallback);
        this.values.add(AFd1tSDK.CONVERSION);
    }

    /* access modifiers changed from: protected */
    @Nullable
    public final AFc1qSDK<String> AFInAppEventType(@NonNull String str) {
        AFc1qSDK<String> AFInAppEventParameterName = this.afErrorLog.AFInAppEventParameterName(afErrorLogForExcManagerOnly(), str, AFVersionDeclaration());
        if (AFInAppEventParameterName != null) {
            AFInAppEventParameterName(AFInAppEventParameterName.AFInAppEventParameterName.AFKeystoreWrapper);
        }
        return AFInAppEventParameterName;
    }
}
