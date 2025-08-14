package z8;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u0016\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017¨\u0006\u0018"}, d2 = {"Lz8/a;", "", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "METHOD", "URL_FULL", "SERVICE_NAME", "TELEMETRY_SDK_VERSION", "TELEMETRY_SDK_NAME", "TELEMETRY_SDK_LANGUAGE", "OS_VERSION", "OS_TYPE", "DEVICE_MODEL_IDENTIFIER", "LP_CAMPAIGN_ID", "LP_ENGAGEMENT_ID", "LP_CONTEXT_ID", "LP_SESSION_ID", "LP_VISITOR_ID", "LP_ACCOUNT_ID", "infra_release"}, k = 1, mv = {1, 6, 0})
public enum a {
    METHOD("http.request.method"),
    URL_FULL("url.full"),
    SERVICE_NAME("service.name"),
    TELEMETRY_SDK_VERSION("telemetry.sdk.version"),
    TELEMETRY_SDK_NAME("telemetry.sdk.name"),
    TELEMETRY_SDK_LANGUAGE("telemetry.sdk.language"),
    OS_VERSION("os.version"),
    OS_TYPE("os.type"),
    DEVICE_MODEL_IDENTIFIER("device.model.identifier"),
    LP_CAMPAIGN_ID("lp.engagement.campaignId"),
    LP_ENGAGEMENT_ID("lp.engagement.engagementId"),
    LP_CONTEXT_ID("lp.engagement.contextId"),
    LP_SESSION_ID("lp.engagement.sessionId"),
    LP_VISITOR_ID("lp.engagement.visitorId"),
    LP_ACCOUNT_ID("lp.account.id");
    
    @NotNull
    private final String value;

    private a(String str) {
        this.value = str;
    }

    @NotNull
    public final String getValue() {
        return this.value;
    }
}
