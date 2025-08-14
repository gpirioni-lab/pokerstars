package com.appsflyer.internal;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.appsflyer.PurchaseHandler;
import java.util.Map;

public final class AFd1rSDK extends AFd1pSDK {
    public AFd1rSDK(@NonNull Map<String, Object> map, @Nullable PurchaseHandler.PurchaseValidationCallback purchaseValidationCallback, @NonNull AFc1ySDK aFc1ySDK) {
        super(AFd1tSDK.ARS_VALIDATE, new AFd1tSDK[]{AFd1tSDK.RC_CDN}, aFc1ySDK, (String) null, map, purchaseValidationCallback);
        this.values.add(AFd1tSDK.CONVERSION);
    }

    /* access modifiers changed from: protected */
    @Nullable
    public final AFc1qSDK<String> AFInAppEventType(@NonNull String str) {
        AFc1qSDK<String> AFInAppEventType = this.afErrorLog.AFInAppEventType(afErrorLogForExcManagerOnly(), str, AFVersionDeclaration());
        if (AFInAppEventType != null) {
            AFInAppEventParameterName(AFInAppEventType.AFInAppEventParameterName.AFKeystoreWrapper);
        }
        return AFInAppEventType;
    }

    public final boolean valueOf() {
        AFc1dSDK<Result> aFc1dSDK = this.afDebugLog;
        if (aFc1dSDK == null || aFc1dSDK.getStatusCode() != 424) {
            return super.valueOf();
        }
        return true;
    }
}
