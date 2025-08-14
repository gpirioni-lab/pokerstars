package com.appsflyer.internal;

import android.net.Uri;
import com.appsflyer.AFLogger;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\u0018\u0000 \u00012\u00020\u0017:\u0001\u0001B\u001b\b\u0007\u0012\u0006\u0010\n\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0006¢\u0006\u0004\b\u0015\u0010\u0016J#\u0010\u0003\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\t2\b\u0010\u000b\u001a\u0004\u0018\u00010\tH\u0007¢\u0006\u0004\b\u0003\u0010\fJ\u0017\u0010\u0007\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\rH\u0007¢\u0006\u0004\b\u0007\u0010\u000eJ\u001b\u0010\u0003\u001a\u00020\t*\u00020\t2\u0006\u0010\n\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0003\u0010\u0010J\u0013\u0010\u0011\u001a\u00020\t*\u00020\tH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J'\u0010\u0007\u001a\u00020\u0013*\u00020\u00132\b\u0010\n\u001a\u0004\u0018\u00010\t2\b\u0010\u000b\u001a\u0004\u0018\u00010\tH\u0002¢\u0006\u0004\b\u0007\u0010\u0014R\u0014\u0010\u0005\u001a\u00020\u00028\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\b"}, d2 = {"Lcom/appsflyer/internal/AFg1wSDK;", "AFa1vSDK", "Lcom/appsflyer/internal/AFb1gSDK;", "AFInAppEventType", "Lcom/appsflyer/internal/AFb1gSDK;", "values", "Lcom/appsflyer/internal/AFg1xSDK;", "valueOf", "Lcom/appsflyer/internal/AFg1xSDK;", "", "p0", "p1", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "Lcom/appsflyer/internal/AFf1xSDK;", "(Lcom/appsflyer/internal/AFf1xSDK;)Ljava/lang/String;", "", "(Ljava/lang/String;Z)Ljava/lang/String;", "AFInAppEventParameterName", "(Ljava/lang/String;)Ljava/lang/String;", "Landroid/net/Uri$Builder;", "(Landroid/net/Uri$Builder;Ljava/lang/String;Ljava/lang/String;)Landroid/net/Uri$Builder;", "<init>", "(Lcom/appsflyer/internal/AFb1gSDK;Lcom/appsflyer/internal/AFg1xSDK;)V", ""}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class AFg1wSDK {
    @NotNull
    public static final String AFInAppEventParameterName;
    @NotNull
    public static final String AFKeystoreWrapper = "https://%sadrevenue.%s/api/v2/log/AdImpression/v6.12.3/android?app_id=";
    @NotNull
    public static final String AFLogger;
    @NotNull
    public static final String AFLogger$LogLevel = "https://%sars.%s/api/v2/android/validate_subscription_v2?app_id=";
    @NotNull
    public static String AFVersionDeclaration;
    @NotNull
    public static final AFa1vSDK AFa1vSDK = new AFa1vSDK((DefaultConstructorMarker) null);
    public static String AppsFlyer2dXConversionCallback;
    @NotNull
    public static final String afDebugLog;
    @NotNull
    public static final String afErrorLog;
    @NotNull
    public static String afErrorLogForExcManagerOnly = "https://%ssdk-services.%s/validate-android-signature";
    @NotNull
    public static final String afInfoLog = "https://%sviap.%s/api/v1/android/validate_purchase?app_id=";
    @NotNull
    public static final String afRDLog = "https://%sars.%s/api/v2/android/validate_subscription?app_id=";
    @NotNull
    public static final String afWarnLog = "https://%sviap.%s/api/v1/android/validate_purchase_v2?app_id=";
    @NotNull
    public static String getLevel = "https://%sdlsdk.%s/v1.0/android/";
    public static String init;
    public static String onAppOpenAttribution;
    public static String onAppOpenAttributionNative;
    public static String onAttributionFailure;
    public static String onAttributionFailureNative;
    public static String onConversionDataFail;
    public static String onConversionDataSuccess;
    @NotNull
    private static final String onDeepLinking;
    public static String onDeepLinkingNative;
    public static String onInstallConversionDataLoadedNative;
    public static String onInstallConversionFailureNative;
    public static String onResponseErrorNative;
    public static String onResponseNative;
    @NotNull
    public static final String values = "https://%sadrevenue.%s/api/v2/generic/v6.12.3/android?app_id=";
    @NotNull
    public final AFb1gSDK AFInAppEventType;
    @NotNull
    public final AFg1xSDK valueOf;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b \n\u0002\u0010\u0000\b\u0003\u0018\u00002\u00020\"B\t\b\u0002¢\u0006\u0004\b \u0010!R\u0014\u0010\u0004\u001a\u00020\u00018\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00018\u0006XD¢\u0006\u0006\n\u0004\b\u0004\u0010\u0003R\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00018\u0006@\u0006X\u000e¢\u0006\u0006\n\u0004\b\u0006\u0010\u0003R\u0014\u0010\b\u001a\u00020\u00018\u0006XD¢\u0006\u0006\n\u0004\b\u0005\u0010\u0003R\u0018\u0010\n\u001a\u0004\u0018\u00010\u00018\u0006@\u0006X\u000e¢\u0006\u0006\n\u0004\b\t\u0010\u0003R\u0014\u0010\f\u001a\u00020\u00018\u0006XD¢\u0006\u0006\n\u0004\b\u000b\u0010\u0003R\u0018\u0010\u000e\u001a\u0004\u0018\u00010\u00018\u0006@\u0006X\u000e¢\u0006\u0006\n\u0004\b\r\u0010\u0003R\u0014\u0010\u000b\u001a\u00020\u00018\u0006XD¢\u0006\u0006\n\u0004\b\u000f\u0010\u0003R\u0018\u0010\u0011\u001a\u0004\u0018\u00010\u00018\u0006@\u0006X\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\u0003R\u0014\u0010\u0012\u001a\u00020\u00018\u0006X\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u0003R\u0018\u0010\u0014\u001a\u0004\u0018\u00010\u00018\u0006@\u0006X\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u0003R\u0016\u0010\u0016\u001a\u00020\u00018\u0006@\u0006X\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0003R\u0018\u0010\u000f\u001a\u0004\u0018\u00010\u00018\u0006@\u0006X\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0003R\u0014\u0010\u0018\u001a\u00020\u00018\u0006X\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0003R\u0018\u0010\u0015\u001a\u0004\u0018\u00010\u00018\u0006@\u0006X\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u0003R\u0014\u0010\u001a\u001a\u00020\u00018\u0006X\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u0003R\u0018\u0010\t\u001a\u0004\u0018\u00010\u00018\u0006@\u0006X\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u0003R\u0014\u0010\u001b\u001a\u00020\u00018\u0006X\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u0003R\u0018\u0010\u0013\u001a\u0004\u0018\u00010\u00018\u0006@\u0006X\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u0003R\u0016\u0010\u0006\u001a\u00020\u00018\u0006@\u0006X\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u0003R\u0018\u0010\r\u001a\u0004\u0018\u00010\u00018\u0006@\u0006X\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u0003R\u0016\u0010\u0010\u001a\u00020\u00018\u0006@\u0006X\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0003R\u0018\u0010\u001e\u001a\u0004\u0018\u00010\u00018\u0006@\u0006X\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u0003R\u0014\u0010\u0019\u001a\u00020\u00018\u0006XD¢\u0006\u0006\n\u0004\b\u0012\u0010\u0003R\u0018\u0010\u001f\u001a\u0004\u0018\u00010\u00018\u0006@\u0006X\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u0003R\u0014\u0010\u0017\u001a\u00020\u00018\u0006XD¢\u0006\u0006\n\u0004\b\u0016\u0010\u0003R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00018\u0006@\u0006X\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010\u0003"}, d2 = {"Lcom/appsflyer/internal/AFg1wSDK$AFa1vSDK;", "", "onDeepLinking", "Ljava/lang/String;", "AFKeystoreWrapper", "values", "onInstallConversionDataLoadedNative", "AFInAppEventType", "valueOf", "onAppOpenAttributionNative", "AFInAppEventParameterName", "afRDLog", "afDebugLog", "onConversionDataSuccess", "AFLogger", "AFLogger$LogLevel", "onDeepLinkingNative", "afErrorLog", "afInfoLog", "init", "afErrorLogForExcManagerOnly", "getLevel", "afWarnLog", "onAppOpenAttribution", "AFVersionDeclaration", "onAttributionFailureNative", "onInstallConversionFailureNative", "AppsFlyer2dXConversionCallback", "onAttributionFailure", "onConversionDataFail", "onResponseErrorNative", "onResponseNative", "<init>", "()V", ""}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class AFa1vSDK {
        private AFa1vSDK() {
        }

        public /* synthetic */ AFa1vSDK(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        StringBuilder sb2 = new StringBuilder();
        String str = AFa1bSDK.AFInAppEventType;
        sb2.append(str);
        sb2.append("/androidevent?app_id=");
        String obj = sb2.toString();
        onDeepLinking = obj;
        StringBuilder sb3 = new StringBuilder("https://%sattr.%s/api/v");
        sb3.append(obj);
        AFInAppEventParameterName = sb3.toString();
        StringBuilder sb4 = new StringBuilder("https://%sconversions.%s/api/v");
        sb4.append(obj);
        afDebugLog = sb4.toString();
        StringBuilder sb5 = new StringBuilder("https://%slaunches.%s/api/v");
        sb5.append(obj);
        AFLogger = sb5.toString();
        StringBuilder sb6 = new StringBuilder("https://%sinapps.%s/api/v");
        sb6.append(obj);
        afErrorLog = sb6.toString();
        StringBuilder sb7 = new StringBuilder("https://%svalidate.%s/api/v");
        sb7.append(str);
        sb7.append("/androidevent?buildnumber=6.12.3&app_id=");
        AFVersionDeclaration = sb7.toString();
    }

    public AFg1wSDK(@NotNull AFb1gSDK aFb1gSDK) {
        this(aFb1gSDK, (AFg1xSDK) null, 2, (DefaultConstructorMarker) null);
    }

    private AFg1wSDK(@NotNull AFb1gSDK aFb1gSDK, @NotNull AFg1xSDK aFg1xSDK) {
        this.AFInAppEventType = aFb1gSDK;
        this.valueOf = aFg1xSDK;
    }

    private static Uri.Builder valueOf(Uri.Builder builder, String str, String str2) {
        if (str == null || str2 == null) {
            String str3 = str == null ? "devKey" : "timestamp";
            StringBuilder sb2 = new StringBuilder();
            sb2.append(str3);
            sb2.append(" is null at attempt to generate ddl event url");
            AFLogger.afErrorLog(sb2.toString(), new IllegalStateException());
            return builder;
        }
        StringBuilder sb3 = new StringBuilder();
        sb3.append(str2);
        sb3.append(str);
        builder.appendQueryParameter("af_sig", AFc1rSDK.AFInAppEventParameterName(sb3.toString(), str));
        return builder;
    }

    public final String AFInAppEventParameterName(String str) {
        String str2;
        StringBuilder sb2 = new StringBuilder();
        sb2.append(str);
        String AFKeystoreWrapper2 = this.AFInAppEventType.AFKeystoreWrapper();
        if (AFKeystoreWrapper2 != null) {
            str2 = "&channel=".concat(AFKeystoreWrapper2);
        } else {
            str2 = null;
        }
        if (str2 == null) {
            str2 = "";
        }
        sb2.append(str2);
        return sb2.toString();
    }

    @NotNull
    public final String AFInAppEventType(String str, String str2) {
        String packageName = this.AFInAppEventType.values.values.getPackageName();
        String AFKeystoreWrapper2 = this.AFInAppEventType.AFKeystoreWrapper();
        if (!(AFKeystoreWrapper2 == null || r.E(AFKeystoreWrapper2))) {
            AFKeystoreWrapper2 = "-".concat(String.valueOf(s.n1(AFKeystoreWrapper2).toString()));
        }
        if (AFKeystoreWrapper2 == null) {
            AFKeystoreWrapper2 = "";
        }
        String obj = s.n1(AFKeystoreWrapper2).toString();
        String str3 = onAppOpenAttribution;
        if (str3 == null) {
            str3 = this.valueOf.AFInAppEventParameterName(getLevel);
        }
        Uri.Builder buildUpon = Uri.parse(str3).buildUpon();
        StringBuilder sb2 = new StringBuilder();
        sb2.append(packageName);
        sb2.append(obj);
        return valueOf(buildUpon.appendPath(sb2.toString()), str, str2).appendQueryParameter("sdk_version", AFa1bSDK.AFInAppEventType).build().toString();
    }

    @NotNull
    public final String valueOf(@NotNull AFf1xSDK aFf1xSDK) {
        if (aFf1xSDK instanceof AFf1wSDK) {
            String str = onAttributionFailure;
            return str == null ? this.valueOf.AFInAppEventParameterName(afErrorLogForExcManagerOnly) : str;
        } else if (aFf1xSDK instanceof AFf1zSDK) {
            String str2 = onConversionDataFail;
            if (str2 == null) {
                str2 = this.valueOf.AFInAppEventParameterName(AFVersionDeclaration);
            }
            StringBuilder sb2 = new StringBuilder();
            sb2.append(str2);
            sb2.append(this.AFInAppEventType.values.values.getPackageName());
            return sb2.toString();
        } else {
            throw new UnsupportedOperationException();
        }
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ AFg1wSDK(AFb1gSDK aFb1gSDK, AFg1xSDK aFg1xSDK, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(aFb1gSDK, (i10 & 2) != 0 ? new AFf1aSDK() : aFg1xSDK);
    }

    public static String AFInAppEventType(String str, boolean z10) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(str);
        sb2.append(!z10 ? "&buildnumber=6.12.3" : "");
        return sb2.toString();
    }
}
