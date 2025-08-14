package com.appsflyer.internal;

import com.appsflyer.AFLogger;
import com.appsflyer.internal.components.network.http.exceptions.ParsingException;
import java.io.IOException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;

public final class AFc1qSDK<ResponseBody> {
    public final AFb1zSDK AFInAppEventParameterName;
    private final AtomicBoolean AFInAppEventType = new AtomicBoolean(false);
    private final ExecutorService AFKeystoreWrapper;
    private final AFc1gSDK<ResponseBody> valueOf;
    private final AFc1lSDK values;

    public AFc1qSDK(AFb1zSDK aFb1zSDK, ExecutorService executorService, AFc1lSDK aFc1lSDK, AFc1gSDK<ResponseBody> aFc1gSDK) {
        this.AFInAppEventParameterName = aFb1zSDK;
        this.AFKeystoreWrapper = executorService;
        this.values = aFc1lSDK;
        this.valueOf = aFc1gSDK;
    }

    public final AFc1dSDK<ResponseBody> AFKeystoreWrapper() throws IOException {
        if (!this.AFInAppEventType.getAndSet(true)) {
            AFc1dSDK<String> AFKeystoreWrapper2 = this.values.AFKeystoreWrapper(this.AFInAppEventParameterName);
            try {
                return new AFc1dSDK(this.valueOf.values(AFKeystoreWrapper2.getBody()), AFKeystoreWrapper2.valueOf, AFKeystoreWrapper2.values, AFKeystoreWrapper2.AFKeystoreWrapper, AFKeystoreWrapper2.AFInAppEventType);
            } catch (JSONException e10) {
                AFLogger.afErrorLogForExcManagerOnly("could not parse raw response - execute", e10);
                throw new ParsingException(e10.getMessage(), e10, AFKeystoreWrapper2);
            }
        } else {
            throw new IllegalStateException("Http call is already executed");
        }
    }
}
