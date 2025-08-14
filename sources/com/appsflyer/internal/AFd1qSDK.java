package com.appsflyer.internal;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.appsflyer.AppsFlyerProperties;
import com.appsflyer.attribution.AppsFlyerRequestListener;
import com.appsflyer.internal.components.network.http.exceptions.ParsingException;
import com.appsflyer.share.LinkGenerator;
import com.google.android.exoplayer2.C;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public final class AFd1qSDK extends AFd1lSDK<String> {
    private final AFb1gSDK AFLogger;
    @Nullable
    private final String AFLogger$LogLevel;
    private final Map<String, String> AFVersionDeclaration;
    @Nullable
    private final LinkGenerator.ResponseListener afErrorLogForExcManagerOnly;
    private final String afWarnLog;
    private final UUID getLevel;

    public AFd1qSDK(@NonNull AFc1ySDK aFc1ySDK, @NonNull UUID uuid, @NonNull String str, @NonNull Map<String, String> map, @Nullable String str2, @Nullable LinkGenerator.ResponseListener responseListener) {
        super(AFd1tSDK.ONELINK, new AFd1tSDK[]{AFd1tSDK.RC_CDN}, aFc1ySDK, uuid.toString());
        this.AFLogger = aFc1ySDK.AFInAppEventParameterName();
        this.getLevel = uuid;
        this.afWarnLog = str;
        this.AFVersionDeclaration = new HashMap(map);
        this.afErrorLogForExcManagerOnly = responseListener;
        this.AFLogger$LogLevel = str2;
    }

    private String AFVersionDeclaration() {
        String string = AppsFlyerProperties.getInstance().getString(AppsFlyerProperties.ONELINK_DOMAIN);
        String packageName = this.AFLogger.values.values.getPackageName();
        LinkGenerator addParameters = new LinkGenerator("af_app_invites").setBaseURL(this.afWarnLog, string, packageName).addParameter("af_siteid", packageName).addParameters(this.AFVersionDeclaration);
        AFa1bSDK.values();
        String AFInAppEventType = AFa1bSDK.AFInAppEventType();
        if (AFInAppEventType != null) {
            addParameters.setReferrerCustomerId(AFInAppEventType);
        }
        return addParameters.generateLink();
    }

    public final long AFInAppEventType() {
        return C.DEFAULT_MAX_SEEK_TO_PREVIOUS_POSITION_MS;
    }

    /* access modifiers changed from: protected */
    public final AFc1qSDK<String> AFInAppEventType(@NonNull String str) {
        return this.afErrorLog.AFInAppEventType(this.afWarnLog, this.AFVersionDeclaration, this.AFLogger$LogLevel, this.getLevel, str);
    }

    /* access modifiers changed from: protected */
    @Nullable
    public final AppsFlyerRequestListener AFLogger() {
        return null;
    }

    /* access modifiers changed from: protected */
    public final boolean afRDLog() {
        return false;
    }

    /* access modifiers changed from: protected */
    public final boolean afWarnLog() {
        return false;
    }

    public final void values() {
        AFc1dSDK<Result> aFc1dSDK;
        super.values();
        LinkGenerator.ResponseListener responseListener = this.afErrorLogForExcManagerOnly;
        if (responseListener == null) {
            return;
        }
        if (this.AFKeystoreWrapper != AFc1bSDK.SUCCESS || (aFc1dSDK = this.afDebugLog) == null) {
            Throwable afInfoLog = afInfoLog();
            if (!(afInfoLog instanceof ParsingException)) {
                responseListener.onResponse(AFVersionDeclaration());
            } else if (((ParsingException) afInfoLog).getRawResponse().isSuccessful()) {
                responseListener.onResponseError("Can't parse one link data");
            } else {
                responseListener.onResponse(AFVersionDeclaration());
            }
        } else {
            responseListener.onResponse((String) aFc1dSDK.getBody());
        }
    }
}
