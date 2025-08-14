package com.appsflyer.internal;

import com.appsflyer.AFInAppEventType;

public final class AFf1zSDK extends AFf1xSDK {
    public AFf1zSDK() {
        super(AFInAppEventType.PURCHASE, Boolean.TRUE);
    }

    public final AFd1tSDK valueOf() {
        return AFd1tSDK.PURCHASE_VALIDATE;
    }

    public final AFa1tSDK values(String str) {
        return super.values(AFa1tSDK.AFKeystoreWrapper(str));
    }
}
