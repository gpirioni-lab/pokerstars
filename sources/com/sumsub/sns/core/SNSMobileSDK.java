package com.sumsub.sns.core;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.view.View;
import cl.q;
import com.google.android.gms.security.ProviderInstaller;
import com.sumsub.ff.a;
import com.sumsub.log.LoggerType;
import com.sumsub.log.cacher.c;
import com.sumsub.log.cacher.e;
import com.sumsub.log.logger.Logger;
import com.sumsub.log.logger.d;
import com.sumsub.sentry.c0;
import com.sumsub.sentry.t;
import com.sumsub.sns.core.analytics.b;
import com.sumsub.sns.core.common.SNSSession;
import com.sumsub.sns.core.common.b0;
import com.sumsub.sns.core.common.d0;
import com.sumsub.sns.core.common.h;
import com.sumsub.sns.core.common.n0;
import com.sumsub.sns.core.common.q0;
import com.sumsub.sns.core.data.listener.SNSActionResultHandler;
import com.sumsub.sns.core.data.listener.SNSCompleteHandler;
import com.sumsub.sns.core.data.listener.SNSCountryPicker;
import com.sumsub.sns.core.data.listener.SNSDefaultIconHandler;
import com.sumsub.sns.core.data.listener.SNSErrorHandler;
import com.sumsub.sns.core.data.listener.SNSEvent;
import com.sumsub.sns.core.data.listener.SNSEventHandler;
import com.sumsub.sns.core.data.listener.SNSIconHandler;
import com.sumsub.sns.core.data.listener.SNSInstructionsViewHandler;
import com.sumsub.sns.core.data.listener.SNSStateChangedHandler;
import com.sumsub.sns.core.data.listener.SNSUrlHandler;
import com.sumsub.sns.core.data.listener.TokenExpirationHandler;
import com.sumsub.sns.core.data.model.LogParams;
import com.sumsub.sns.core.data.model.SNSCompletionResult;
import com.sumsub.sns.core.data.model.SNSDocumentDefinition;
import com.sumsub.sns.core.data.model.SNSException;
import com.sumsub.sns.core.data.model.SNSInitConfig;
import com.sumsub.sns.core.data.model.SNSInvalidParametersException;
import com.sumsub.sns.core.data.model.SNSSDKState;
import com.sumsub.sns.core.data.model.SNSSupportItem;
import com.sumsub.sns.core.presentation.SNSAnalyticsScreenMapper;
import com.sumsub.sns.core.theme.SNSJsonCustomization;
import com.sumsub.sns.prooface.SNSProoface;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.lang.Thread;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import ln.o0;
import ln.r1;
import ln.y1;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\n\bÆ\u0002\u0018\u00002\u00020\u0001:\u0004=>?@B\t\b\u0002¢\u0006\u0004\b;\u0010<J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\u0010\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\u0010\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\b\u0010\t\u001a\u00020\bH\u0016J\u0006\u0010\n\u001a\u00020\u0004R\u0018\u0010\u000b\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010\fR$\u0010\u000f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\r8\u0006@BX\u000e¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R$\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u000e\u001a\u00020\u00138\u0006@BX\u000e¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u001a\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00190\u00188BX\u0004¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u001bR\u0016\u0010 \u001a\u0004\u0018\u00010\u001d8\u0016X\u0005¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u001fR\u0014\u0010\"\u001a\u00020!8\u0016X\u0005¢\u0006\u0006\u001a\u0004\b\"\u0010#R\u0014\u0010'\u001a\u00020$8\u0016X\u0005¢\u0006\u0006\u001a\u0004\b%\u0010&R\u0014\u0010*\u001a\u00020\b8\u0016X\u0005¢\u0006\u0006\u001a\u0004\b(\u0010)R\u0014\u0010.\u001a\u00020+8\u0016X\u0005¢\u0006\u0006\u001a\u0004\b,\u0010-R\u0016\u00102\u001a\u0004\u0018\u00010/8\u0016X\u0005¢\u0006\u0006\u001a\u0004\b0\u00101R\u0014\u00104\u001a\u00020\u00138\u0016X\u0005¢\u0006\u0006\u001a\u0004\b3\u0010\u0017R\u0014\u00106\u001a\u00020\b8\u0016X\u0005¢\u0006\u0006\u001a\u0004\b5\u0010)R\u0013\u0010:\u001a\u0004\u0018\u0001078F¢\u0006\u0006\u001a\u0004\b8\u00109¨\u0006A"}, d2 = {"Lcom/sumsub/sns/core/SNSMobileSDK;", "", "Lcom/sumsub/sns/core/SNSMobileSDK$SDK;", "sdk", "", "start", "initLogger", "initFeatures", "", "toString", "shutdown", "_sdk", "Lcom/sumsub/sns/core/SNSMobileSDK$SDK;", "Lcom/sumsub/log/logger/Logger;", "<set-?>", "logTree", "Lcom/sumsub/log/logger/Logger;", "getLogTree", "()Lcom/sumsub/log/logger/Logger;", "", "theme", "I", "getTheme", "()I", "", "Lcom/sumsub/sns/core/SNSModule;", "getModules", "()Ljava/util/List;", "modules", "Lcom/sumsub/sns/core/data/listener/SNSEventHandler;", "getEventHandler", "()Lcom/sumsub/sns/core/data/listener/SNSEventHandler;", "eventHandler", "", "isDebug", "()Z", "Ljava/util/Locale;", "getLocale", "()Ljava/util/Locale;", "locale", "getPackageName", "()Ljava/lang/String;", "packageName", "Lcom/sumsub/sns/core/data/model/SNSSDKState;", "getState", "()Lcom/sumsub/sns/core/data/model/SNSSDKState;", "state", "Lcom/sumsub/sns/core/data/listener/SNSUrlHandler;", "getUrlHandler", "()Lcom/sumsub/sns/core/data/listener/SNSUrlHandler;", "urlHandler", "getVersionCode", "versionCode", "getVersionName", "versionName", "Lcom/sumsub/sns/core/data/listener/SNSCompleteHandler;", "getCompleteHandler", "()Lcom/sumsub/sns/core/data/listener/SNSCompleteHandler;", "completeHandler", "<init>", "()V", "Builder", "SDK", "SNSExceptionHandler", "SNSSDK", "idensic-mobile-sdk_release"}, k = 1, mv = {1, 7, 1})
public final class SNSMobileSDK {
    @NotNull
    public static final SNSMobileSDK INSTANCE = new SNSMobileSDK();
    /* access modifiers changed from: private */
    public static SDK _sdk;
    @NotNull
    private static Logger logTree = d.f32496a;
    private static int theme = R$style.Theme_SNSCore;
    private final /* synthetic */ b0 $$delegate_0 = b0.f33428a;

    @Metadata(bv = {}, d1 = {"\u0000Ø\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\b&\u0018\u00002\u00020\u0001B\u0013\u0012\b\u0010\u0001\u001a\u00030\u0001¢\u0006\u0006\b\u0001\u0010\u0001J\u000e\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0002J\u0018\u0010\n\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0002J\b\u0010\f\u001a\u00020\u000bH\u0017J\u0006\u0010\r\u001a\u00020\u000bJ\u0017\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u0003H\u0000¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0014\u001a\u00020\u000bH\u0000¢\u0006\u0004\b\u0012\u0010\u0013R \u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u00158\u0000X\u0004¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u001a\u0010\u001b\u001a\u00020\u00038\u0000X\u0004¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR$\u0010\u001f\u001a\u0004\u0018\u00010\u00038\u0000@\u0000X\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010\u001c\u001a\u0004\b \u0010\u001e\"\u0004\b!\u0010\u0010R \u0010#\u001a\b\u0012\u0004\u0012\u00020\"0\u00028\u0000X\u0004¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&R*\u0010(\u001a\n\u0012\u0004\u0012\u00020'\u0018\u00010\u00028\u0000@\u0000X\u000e¢\u0006\u0012\n\u0004\b(\u0010$\u001a\u0004\b)\u0010&\"\u0004\b*\u0010+R\u001c\u0010-\u001a\u0004\u0018\u00010,8\u0000X\u0004¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b/\u00100R\u001c\u00102\u001a\u0004\u0018\u0001018\u0000X\u0004¢\u0006\f\n\u0004\b2\u00103\u001a\u0004\b4\u00105R\u001c\u00107\u001a\u0004\u0018\u0001068\u0000X\u0004¢\u0006\f\n\u0004\b7\u00108\u001a\u0004\b9\u0010:R\u001c\u0010<\u001a\u0004\u0018\u00010;8\u0000X\u0004¢\u0006\f\n\u0004\b<\u0010=\u001a\u0004\b>\u0010?R\u001c\u0010A\u001a\u0004\u0018\u00010@8\u0000X\u0004¢\u0006\f\n\u0004\bA\u0010B\u001a\u0004\bC\u0010DR\u001c\u0010F\u001a\u0004\u0018\u00010E8\u0000X\u0004¢\u0006\f\n\u0004\bF\u0010G\u001a\u0004\bH\u0010IR\u001c\u0010K\u001a\u0004\u0018\u00010J8\u0000X\u0004¢\u0006\f\n\u0004\bK\u0010L\u001a\u0004\bM\u0010NR\u001c\u0010P\u001a\u0004\u0018\u00010O8\u0000X\u0004¢\u0006\f\n\u0004\bP\u0010Q\u001a\u0004\bR\u0010SR\u001a\u0010U\u001a\u00020T8\u0000X\u0004¢\u0006\f\n\u0004\bU\u0010V\u001a\u0004\bW\u0010XR\u001a\u0010Y\u001a\u00020T8\u0000X\u0004¢\u0006\f\n\u0004\bY\u0010V\u001a\u0004\bZ\u0010XR\u001a\u0010\\\u001a\u00020[8\u0000X\u0004¢\u0006\f\n\u0004\b\\\u0010]\u001a\u0004\b^\u0010_R\u001a\u0010a\u001a\u00020`8\u0000X\u0004¢\u0006\f\n\u0004\ba\u0010b\u001a\u0004\bc\u0010dR\u001c\u0010f\u001a\u0004\u0018\u00010e8\u0000X\u0004¢\u0006\f\n\u0004\bf\u0010g\u001a\u0004\bh\u0010iR\u001c\u0010k\u001a\u0004\u0018\u00010j8\u0000X\u0004¢\u0006\f\n\u0004\bk\u0010l\u001a\u0004\bm\u0010nR\u001c\u0010p\u001a\u0004\u0018\u00010o8\u0000X\u0004¢\u0006\f\n\u0004\bp\u0010q\u001a\u0004\br\u0010sR(\u0010u\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010t8\u0000X\u0004¢\u0006\f\n\u0004\bu\u0010v\u001a\u0004\bw\u0010xR(\u0010z\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020y\u0018\u00010t8\u0000X\u0004¢\u0006\f\n\u0004\bz\u0010v\u001a\u0004\b{\u0010xR\u001c\u0010|\u001a\u0004\u0018\u00010j8\u0000X\u0004¢\u0006\f\n\u0004\b|\u0010l\u001a\u0004\b}\u0010nR\u001f\u0010\u001a\u0004\u0018\u00010~8\u0000X\u0004¢\u0006\u000f\n\u0005\b\u0010\u0001\u001a\u0006\b\u0001\u0010\u0001R\u001b\u0010\u0001\u001a\u0004\u0018\u00010\u00078\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0001\u0010\u0001¨\u0006\u0001"}, d2 = {"Lcom/sumsub/sns/core/SNSMobileSDK$SDK;", "", "", "", "isParametersValid", "Landroid/content/Context;", "context", "Ljava/lang/Thread$UncaughtExceptionHandler;", "prevExceptionHandler", "Lcom/sumsub/sentry/c0;", "createSentryErrorHandler", "", "launch", "dismiss", "apiUrl", "installUncaughtExceptionHandler$idensic_mobile_sdk_release", "(Ljava/lang/String;)V", "installUncaughtExceptionHandler", "removeUncaughtExceptionHandler$idensic_mobile_sdk_release", "()V", "removeUncaughtExceptionHandler", "Ljava/lang/ref/WeakReference;", "Landroid/app/Activity;", "weakActivity", "Ljava/lang/ref/WeakReference;", "getWeakActivity$idensic_mobile_sdk_release", "()Ljava/lang/ref/WeakReference;", "url", "Ljava/lang/String;", "getUrl$idensic_mobile_sdk_release", "()Ljava/lang/String;", "accessToken", "getAccessToken$idensic_mobile_sdk_release", "setAccessToken$idensic_mobile_sdk_release", "Lcom/sumsub/sns/core/SNSModule;", "modules", "Ljava/util/List;", "getModules$idensic_mobile_sdk_release", "()Ljava/util/List;", "Lcom/sumsub/sns/core/data/model/SNSSupportItem;", "supportItems", "getSupportItems$idensic_mobile_sdk_release", "setSupportItems$idensic_mobile_sdk_release", "(Ljava/util/List;)V", "Lcom/sumsub/sns/core/data/listener/TokenExpirationHandler;", "onTokenExpiration", "Lcom/sumsub/sns/core/data/listener/TokenExpirationHandler;", "getOnTokenExpiration$idensic_mobile_sdk_release", "()Lcom/sumsub/sns/core/data/listener/TokenExpirationHandler;", "Lcom/sumsub/sns/core/data/listener/SNSCompleteHandler;", "completeHandler", "Lcom/sumsub/sns/core/data/listener/SNSCompleteHandler;", "getCompleteHandler$idensic_mobile_sdk_release", "()Lcom/sumsub/sns/core/data/listener/SNSCompleteHandler;", "Lcom/sumsub/sns/core/data/listener/SNSErrorHandler;", "errorHandler", "Lcom/sumsub/sns/core/data/listener/SNSErrorHandler;", "getErrorHandler$idensic_mobile_sdk_release", "()Lcom/sumsub/sns/core/data/listener/SNSErrorHandler;", "Lcom/sumsub/sns/core/data/listener/SNSActionResultHandler;", "actionResultHandler", "Lcom/sumsub/sns/core/data/listener/SNSActionResultHandler;", "getActionResultHandler$idensic_mobile_sdk_release", "()Lcom/sumsub/sns/core/data/listener/SNSActionResultHandler;", "Lcom/sumsub/sns/core/data/listener/SNSEventHandler;", "eventHandler", "Lcom/sumsub/sns/core/data/listener/SNSEventHandler;", "getEventHandler$idensic_mobile_sdk_release", "()Lcom/sumsub/sns/core/data/listener/SNSEventHandler;", "Lcom/sumsub/sns/core/data/listener/SNSIconHandler;", "iconHandler", "Lcom/sumsub/sns/core/data/listener/SNSIconHandler;", "getIconHandler$idensic_mobile_sdk_release", "()Lcom/sumsub/sns/core/data/listener/SNSIconHandler;", "Lcom/sumsub/sns/core/data/listener/SNSInstructionsViewHandler;", "instructionsViewHandler", "Lcom/sumsub/sns/core/data/listener/SNSInstructionsViewHandler;", "getInstructionsViewHandler$idensic_mobile_sdk_release", "()Lcom/sumsub/sns/core/data/listener/SNSInstructionsViewHandler;", "Lcom/sumsub/sns/core/data/listener/SNSCountryPicker;", "countryPicker", "Lcom/sumsub/sns/core/data/listener/SNSCountryPicker;", "getCountryPicker$idensic_mobile_sdk_release", "()Lcom/sumsub/sns/core/data/listener/SNSCountryPicker;", "", "isDebug", "Z", "isDebug$idensic_mobile_sdk_release", "()Z", "isAnalyticsEnabled", "isAnalyticsEnabled$idensic_mobile_sdk_release", "Lcom/sumsub/log/logger/Logger;", "logTree", "Lcom/sumsub/log/logger/Logger;", "getLogTree$idensic_mobile_sdk_release", "()Lcom/sumsub/log/logger/Logger;", "Ljava/util/Locale;", "locale", "Ljava/util/Locale;", "getLocale$idensic_mobile_sdk_release", "()Ljava/util/Locale;", "Lcom/sumsub/sns/core/data/model/SNSInitConfig;", "conf", "Lcom/sumsub/sns/core/data/model/SNSInitConfig;", "getConf$idensic_mobile_sdk_release", "()Lcom/sumsub/sns/core/data/model/SNSInitConfig;", "", "theme", "Ljava/lang/Integer;", "getTheme$idensic_mobile_sdk_release", "()Ljava/lang/Integer;", "Lcom/sumsub/sns/core/theme/SNSJsonCustomization;", "customization", "Lcom/sumsub/sns/core/theme/SNSJsonCustomization;", "getCustomization$idensic_mobile_sdk_release", "()Lcom/sumsub/sns/core/theme/SNSJsonCustomization;", "", "settings", "Ljava/util/Map;", "getSettings$idensic_mobile_sdk_release", "()Ljava/util/Map;", "Lcom/sumsub/sns/core/data/model/SNSDocumentDefinition;", "preferredDocumentsDefinitions", "getPreferredDocumentsDefinitions$idensic_mobile_sdk_release", "autoCloseOnApproveTimeout", "getAutoCloseOnApproveTimeout$idensic_mobile_sdk_release", "Lcom/sumsub/sns/core/data/listener/SNSUrlHandler;", "snsUrlHandler", "Lcom/sumsub/sns/core/data/listener/SNSUrlHandler;", "getSnsUrlHandler$idensic_mobile_sdk_release", "()Lcom/sumsub/sns/core/data/listener/SNSUrlHandler;", "exceptionHandler", "Ljava/lang/Thread$UncaughtExceptionHandler;", "Lcom/sumsub/sns/core/SNSMobileSDK$Builder;", "builder", "<init>", "(Lcom/sumsub/sns/core/SNSMobileSDK$Builder;)V", "idensic-mobile-sdk_release"}, k = 1, mv = {1, 7, 1})
    public static abstract class SDK {
        private String accessToken;
        private final SNSActionResultHandler actionResultHandler;
        private final Integer autoCloseOnApproveTimeout;
        private final SNSCompleteHandler completeHandler;
        private final SNSInitConfig conf;
        private final SNSCountryPicker countryPicker;
        private final SNSJsonCustomization customization;
        private final SNSErrorHandler errorHandler;
        private final SNSEventHandler eventHandler;
        private Thread.UncaughtExceptionHandler exceptionHandler;
        private final SNSIconHandler iconHandler;
        private final SNSInstructionsViewHandler instructionsViewHandler;
        private final boolean isAnalyticsEnabled;
        private final boolean isDebug;
        @NotNull
        private final Locale locale;
        @NotNull
        private final Logger logTree;
        @NotNull
        private final List<SNSModule> modules;
        private final TokenExpirationHandler onTokenExpiration;
        private final Map<String, SNSDocumentDefinition> preferredDocumentsDefinitions;
        private final Map<String, String> settings;
        private final SNSUrlHandler snsUrlHandler;
        private List<SNSSupportItem> supportItems;
        private final Integer theme;
        @NotNull
        private final String url;
        @NotNull
        private final WeakReference<Activity> weakActivity;

        public SDK(@NotNull Builder builder) {
            String str;
            Context context;
            int i10;
            Context applicationContext;
            String c10;
            this.weakActivity = builder.getWeakActivity$idensic_mobile_sdk_release();
            String str2 = null;
            if (s.b0(builder.getUrl$idensic_mobile_sdk_release(), '/', false, 2, (Object) null)) {
                str = builder.getUrl$idensic_mobile_sdk_release();
            } else {
                str = builder.getUrl$idensic_mobile_sdk_release() + '/';
            }
            this.url = str;
            this.accessToken = builder.getAccessToken$idensic_mobile_sdk_release();
            this.modules = builder.getModules$idensic_mobile_sdk_release();
            this.supportItems = builder.getSupportItems$idensic_mobile_sdk_release();
            this.onTokenExpiration = builder.getOnTokenExpiration$idensic_mobile_sdk_release();
            this.completeHandler = builder.getCompleteHandler$idensic_mobile_sdk_release();
            this.errorHandler = builder.getErrorHandler$idensic_mobile_sdk_release();
            this.actionResultHandler = builder.getActionResultHandler$idensic_mobile_sdk_release();
            this.eventHandler = builder.getEventHandler$idensic_mobile_sdk_release();
            this.iconHandler = builder.getIconHandler$idensic_mobile_sdk_release();
            this.instructionsViewHandler = builder.getInstructionsHandler$idensic_mobile_sdk_release();
            this.countryPicker = builder.getCountryPicker$idensic_mobile_sdk_release();
            this.isDebug = builder.isDebug$idensic_mobile_sdk_release();
            this.isAnalyticsEnabled = builder.isAnalyticsEnabled$idensic_mobile_sdk_release();
            this.logTree = builder.getLogTree$idensic_mobile_sdk_release();
            this.locale = builder.getLocale$idensic_mobile_sdk_release();
            this.conf = builder.getConf$idensic_mobile_sdk_release();
            this.theme = builder.getTheme$idensic_mobile_sdk_release();
            this.customization = builder.getCustomization$idensic_mobile_sdk_release();
            this.settings = builder.getSettings$idensic_mobile_sdk_release();
            this.preferredDocumentsDefinitions = builder.getPreferredDocumentsDefinitions$idensic_mobile_sdk_release();
            this.autoCloseOnApproveTimeout = builder.getAutoCloseOnApproveTimeout$idensic_mobile_sdk_release();
            this.snsUrlHandler = builder.getUrlHandler$idensic_mobile_sdk_release();
            List<String> isParametersValid = isParametersValid();
            if (!(!isParametersValid.isEmpty())) {
                Activity activity = builder.getWeakActivity$idensic_mobile_sdk_release().get();
                if (activity != null) {
                    context = activity.getApplicationContext();
                } else {
                    context = null;
                }
                b0 b0Var = b0.f33428a;
                str2 = context != null ? context.getPackageName() : str2;
                String str3 = "<unknown>";
                str2 = str2 == null ? str3 : str2;
                if (!(context == null || (c10 = h.c(context)) == null)) {
                    str3 = c10;
                }
                if (context != null) {
                    i10 = h.b(context);
                } else {
                    i10 = -1;
                }
                b0Var.a(str2, str3, i10);
                if (context != null && (applicationContext = context.getApplicationContext()) != null) {
                    ProviderInstaller.installIfNeededAsync(applicationContext, new SNSMobileSDK$SDK$1$1());
                    return;
                }
                return;
            }
            throw new SNSInvalidParametersException(isParametersValid);
        }

        private final c0 createSentryErrorHandler(Context context, Thread.UncaughtExceptionHandler uncaughtExceptionHandler) {
            return new c0(context, new SNSMobileSDK$SDK$createSentryErrorHandler$1(context), uncaughtExceptionHandler);
        }

        private final List<String> isParametersValid() {
            boolean z10;
            ArrayList arrayList;
            ArrayList arrayList2 = new ArrayList();
            boolean z11 = false;
            if (this.url.length() == 0) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10) {
                arrayList2.add("Api url must be non-empty. url=" + this.url);
            }
            if (!d0.c(this.url)) {
                arrayList2.add("Api url must be valid. url=" + this.url);
            }
            if (!d0.b(this.accessToken)) {
                arrayList2.add("Access token must be specified");
            }
            List<SNSSupportItem> list = this.supportItems;
            if (list != null) {
                arrayList = new ArrayList();
                for (SNSSupportItem isValid : list) {
                    String isValid2 = isValid.isValid();
                    if (isValid2 != null) {
                        arrayList.add(isValid2);
                    }
                }
            } else {
                arrayList = null;
            }
            ArrayList arrayList3 = arrayList;
            if (arrayList3 != null && (!arrayList3.isEmpty())) {
                z11 = true;
            }
            if (z11) {
                arrayList2.add("Support items have invalid support items. Why are support items invalid? (" + z.r0(arrayList3, (CharSequence) null, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, SNSMobileSDK$SDK$isParametersValid$1.INSTANCE, 31, (Object) null) + ')');
            }
            return arrayList2;
        }

        public final void dismiss() {
            Activity activity = this.weakActivity.get();
            if (activity != null) {
                activity.sendBroadcast(new Intent("com.sumsub.sns.intent.ACTION_CLOSE"));
            }
        }

        public final String getAccessToken$idensic_mobile_sdk_release() {
            return this.accessToken;
        }

        public final SNSActionResultHandler getActionResultHandler$idensic_mobile_sdk_release() {
            return this.actionResultHandler;
        }

        public final Integer getAutoCloseOnApproveTimeout$idensic_mobile_sdk_release() {
            return this.autoCloseOnApproveTimeout;
        }

        public final SNSCompleteHandler getCompleteHandler$idensic_mobile_sdk_release() {
            return this.completeHandler;
        }

        public final SNSInitConfig getConf$idensic_mobile_sdk_release() {
            return this.conf;
        }

        public final SNSCountryPicker getCountryPicker$idensic_mobile_sdk_release() {
            return this.countryPicker;
        }

        public final SNSJsonCustomization getCustomization$idensic_mobile_sdk_release() {
            return this.customization;
        }

        public final SNSErrorHandler getErrorHandler$idensic_mobile_sdk_release() {
            return this.errorHandler;
        }

        public final SNSEventHandler getEventHandler$idensic_mobile_sdk_release() {
            return this.eventHandler;
        }

        public final SNSIconHandler getIconHandler$idensic_mobile_sdk_release() {
            return this.iconHandler;
        }

        public final SNSInstructionsViewHandler getInstructionsViewHandler$idensic_mobile_sdk_release() {
            return this.instructionsViewHandler;
        }

        @NotNull
        public final Locale getLocale$idensic_mobile_sdk_release() {
            return this.locale;
        }

        @NotNull
        public final Logger getLogTree$idensic_mobile_sdk_release() {
            return this.logTree;
        }

        @NotNull
        public final List<SNSModule> getModules$idensic_mobile_sdk_release() {
            return this.modules;
        }

        public final TokenExpirationHandler getOnTokenExpiration$idensic_mobile_sdk_release() {
            return this.onTokenExpiration;
        }

        public final Map<String, SNSDocumentDefinition> getPreferredDocumentsDefinitions$idensic_mobile_sdk_release() {
            return this.preferredDocumentsDefinitions;
        }

        public final Map<String, String> getSettings$idensic_mobile_sdk_release() {
            return this.settings;
        }

        public final SNSUrlHandler getSnsUrlHandler$idensic_mobile_sdk_release() {
            return this.snsUrlHandler;
        }

        public final List<SNSSupportItem> getSupportItems$idensic_mobile_sdk_release() {
            return this.supportItems;
        }

        public final Integer getTheme$idensic_mobile_sdk_release() {
            return this.theme;
        }

        @NotNull
        public final String getUrl$idensic_mobile_sdk_release() {
            return this.url;
        }

        @NotNull
        public final WeakReference<Activity> getWeakActivity$idensic_mobile_sdk_release() {
            return this.weakActivity;
        }

        public final void installUncaughtExceptionHandler$idensic_mobile_sdk_release(@NotNull String str) {
            Context applicationContext;
            this.exceptionHandler = Thread.getDefaultUncaughtExceptionHandler();
            Activity activity = this.weakActivity.get();
            if (activity != null && (applicationContext = activity.getApplicationContext()) != null) {
                e eVar = new e(new n0(applicationContext, str), applicationContext.getCacheDir());
                eVar.a("_SNSExceptionSink");
                com.sumsub.log.cacher.d.f32462a.a(eVar);
                Thread.setDefaultUncaughtExceptionHandler(createSentryErrorHandler(applicationContext, new SNSExceptionHandler(applicationContext, eVar, this.exceptionHandler)));
            }
        }

        public final boolean isAnalyticsEnabled$idensic_mobile_sdk_release() {
            return this.isAnalyticsEnabled;
        }

        public final boolean isDebug$idensic_mobile_sdk_release() {
            return this.isDebug;
        }

        public void launch() {
        }

        public final void removeUncaughtExceptionHandler$idensic_mobile_sdk_release() {
            Thread.setDefaultUncaughtExceptionHandler(this.exceptionHandler);
        }

        public final void setSupportItems$idensic_mobile_sdk_release(List<SNSSupportItem> list) {
            this.supportItems = list;
        }
    }

    @Metadata(bv = {}, d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0002\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00040\u0010\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0012\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\u0012\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002H\u0002J\u0018\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u0002H\u0016R\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00040\u00108\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0016\u0010\u0013\u001a\u0004\u0018\u00010\u00018\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014¨\u0006\u0017"}, d2 = {"Lcom/sumsub/sns/core/SNSMobileSDK$SNSExceptionHandler;", "Ljava/lang/Thread$UncaughtExceptionHandler;", "", "e", "Lcom/sumsub/sns/core/data/model/LogParams;", "prepareLogParams", "ex", "", "isSumSubException", "Ljava/lang/Thread;", "t", "", "uncaughtException", "Landroid/content/Context;", "context", "Landroid/content/Context;", "Lcom/sumsub/log/cacher/c;", "sink", "Lcom/sumsub/log/cacher/c;", "previousHandler", "Ljava/lang/Thread$UncaughtExceptionHandler;", "<init>", "(Landroid/content/Context;Lcom/sumsub/log/cacher/c;Ljava/lang/Thread$UncaughtExceptionHandler;)V", "idensic-mobile-sdk_release"}, k = 1, mv = {1, 7, 1})
    private static final class SNSExceptionHandler implements Thread.UncaughtExceptionHandler {
        @NotNull
        private final Context context;
        private final Thread.UncaughtExceptionHandler previousHandler;
        /* access modifiers changed from: private */
        @NotNull
        public final c<LogParams> sink;

        public SNSExceptionHandler(@NotNull Context context2, @NotNull c<LogParams> cVar, Thread.UncaughtExceptionHandler uncaughtExceptionHandler) {
            this.context = context2;
            this.sink = cVar;
            this.previousHandler = uncaughtExceptionHandler;
        }

        private final boolean isSumSubException(Throwable th2) {
            boolean z10 = false;
            if (th2 == null) {
                return false;
            }
            StackTraceElement[] stackTrace = th2.getStackTrace();
            int length = stackTrace.length;
            int i10 = 0;
            while (true) {
                if (i10 >= length) {
                    break;
                } else if (r.R(stackTrace[i10].getClassName(), "com.sumsub", false, 2, (Object) null)) {
                    z10 = true;
                    break;
                } else {
                    i10++;
                }
            }
            if (!z10) {
                return isSumSubException(th2.getCause());
            }
            return z10;
        }

        /* access modifiers changed from: private */
        public final LogParams prepareLogParams(Throwable th2) {
            String str;
            String str2;
            if (!isSumSubException(th2)) {
                return null;
            }
            StackTraceElement[] stackTrace = th2.getStackTrace();
            String string = this.context.getSharedPreferences("idensic_mobile_sdk", 0).getString("applicant_id", "");
            if (string == null) {
                str = "";
            } else {
                str = string;
            }
            StringWriter stringWriter = new StringWriter();
            th2.printStackTrace(new PrintWriter(stringWriter));
            String valueOf = String.valueOf(stackTrace[0].getLineNumber());
            String fileName = stackTrace[0].getFileName();
            String str3 = fileName + ':' + valueOf;
            String message = th2.getMessage();
            if (message == null) {
                str2 = "";
            } else {
                str2 = message;
            }
            return new LogParams("uncaughtException", str3, (String) null, fileName, str, str2, (String) null, stringWriter.toString(), 64, (DefaultConstructorMarker) null);
        }

        public void uncaughtException(@NotNull Thread thread, @NotNull Throwable th2) {
            try {
                y1 unused = k.d(r1.f43825a, (CoroutineContext) null, (o0) null, new SNSMobileSDK$SNSExceptionHandler$uncaughtException$1(this, th2, (kotlin.coroutines.d<? super SNSMobileSDK$SNSExceptionHandler$uncaughtException$1>) null), 3, (Object) null);
            } catch (Exception unused2) {
            }
            Thread.UncaughtExceptionHandler uncaughtExceptionHandler = this.previousHandler;
            if (uncaughtExceptionHandler != null) {
                uncaughtExceptionHandler.uncaughtException(thread, th2);
            }
        }
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\t\u001a\u00020\nH\u0016R\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u000b"}, d2 = {"Lcom/sumsub/sns/core/SNSMobileSDK$SNSSDK;", "Lcom/sumsub/sns/core/SNSMobileSDK$SDK;", "builder", "Lcom/sumsub/sns/core/SNSMobileSDK$Builder;", "(Lcom/sumsub/sns/core/SNSMobileSDK$Builder;)V", "stateChangedHandler", "Lcom/sumsub/sns/core/data/listener/SNSStateChangedHandler;", "getStateChangedHandler$idensic_mobile_sdk_release", "()Lcom/sumsub/sns/core/data/listener/SNSStateChangedHandler;", "launch", "", "idensic-mobile-sdk_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class SNSSDK extends SDK {
        private final SNSStateChangedHandler stateChangedHandler;

        public SNSSDK(@NotNull Builder builder) {
            super(builder);
            this.stateChangedHandler = builder.getStateChangedHandler$idensic_mobile_sdk_release();
        }

        public final SNSStateChangedHandler getStateChangedHandler$idensic_mobile_sdk_release() {
            return this.stateChangedHandler;
        }

        public void launch() {
            installUncaughtExceptionHandler$idensic_mobile_sdk_release(getUrl$idensic_mobile_sdk_release());
            super.launch();
            SNSMobileSDK.INSTANCE.start(this);
        }
    }

    static {
        SNSJsonCustomization.Companion.setDefaultJsonCustomizationProvider(AnonymousClass1.INSTANCE);
        b0 b0Var = b0.f33428a;
        b0Var.a(AnonymousClass2.INSTANCE, AnonymousClass3.INSTANCE, AnonymousClass4.INSTANCE, AnonymousClass5.INSTANCE, AnonymousClass6.INSTANCE, AnonymousClass7.INSTANCE, AnonymousClass8.INSTANCE, AnonymousClass9.INSTANCE, AnonymousClass10.INSTANCE, AnonymousClass11.INSTANCE, AnonymousClass12.INSTANCE, AnonymousClass13.INSTANCE, AnonymousClass14.INSTANCE, AnonymousClass15.INSTANCE, AnonymousClass16.INSTANCE);
        b0Var.a((Function0<? extends List<SNSSupportItem>>) AnonymousClass17.INSTANCE, (Function1<? super List<SNSSupportItem>, Unit>) AnonymousClass18.INSTANCE);
        SNSAnalyticsScreenMapper sNSAnalyticsScreenMapper = SNSAnalyticsScreenMapper.INSTANCE;
        sNSAnalyticsScreenMapper.addMapping(AnonymousClass19.INSTANCE);
        if (b.f33346a.h() && q0.a()) {
            sNSAnalyticsScreenMapper.addMapping(AnonymousClass20.INSTANCE);
        }
    }

    private SNSMobileSDK() {
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Code restructure failed: missing block: B:2:0x0004, code lost:
        r0 = r0.getModules$idensic_mobile_sdk_release();
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.util.List<com.sumsub.sns.core.SNSModule> getModules() {
        /*
            r1 = this;
            com.sumsub.sns.core.SNSMobileSDK$SDK r0 = _sdk
            if (r0 == 0) goto L_0x000a
            java.util.List r0 = r0.getModules$idensic_mobile_sdk_release()
            if (r0 != 0) goto L_0x000e
        L_0x000a:
            java.util.List r0 = kotlin.collections.r.j()
        L_0x000e:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sns.core.SNSMobileSDK.getModules():java.util.List");
    }

    private final void initFeatures(SDK sdk) {
        a.f32415a.r();
        for (SNSModule sNSModule : sdk.getModules$idensic_mobile_sdk_release()) {
            if (sNSModule instanceof SNSProoface) {
                a aVar = a.f32415a;
                SNSProoface sNSProoface = (SNSProoface) sNSModule;
                com.sumsub.ff.core.a.a(aVar.g(), sNSProoface.isDebug(), (String) null, 2, (Object) null);
                com.sumsub.ff.core.a.a(aVar.h(), sNSProoface.isShowSettingsDialog(), (String) null, 2, (Object) null);
            }
            if (sNSModule instanceof SNSCoreModule) {
                a aVar2 = a.f32415a;
                SNSCoreModule sNSCoreModule = (SNSCoreModule) sNSModule;
                com.sumsub.ff.core.a.a(aVar2.f(), sNSCoreModule.isFullScreenCamera(), (String) null, 2, (Object) null);
                com.sumsub.ff.core.a.a(aVar2.l(), sNSCoreModule.isSkipGeolocationForm(), (String) null, 2, (Object) null);
            }
        }
    }

    private final void initLogger(SDK sdk) {
        com.sumsub.log.a aVar = com.sumsub.log.a.f32454a;
        aVar.a(sdk.isDebug$idensic_mobile_sdk_release());
        aVar.g();
        if (!sdk.isDebug$idensic_mobile_sdk_release()) {
            return;
        }
        if (sdk.getLogTree$idensic_mobile_sdk_release() instanceof d) {
            aVar.a(LoggerType.LOG_CAT, sdk.getLogTree$idensic_mobile_sdk_release(), true);
            return;
        }
        aVar.a(LoggerType.LOG_CAT, d.f32496a, true);
        aVar.a(LoggerType.SDK_CLIENT, sdk.getLogTree$idensic_mobile_sdk_release(), true);
    }

    /* access modifiers changed from: private */
    public final void start(SDK sdk) {
        int i10;
        SNSErrorHandler errorHandler$idensic_mobile_sdk_release;
        SNSJsonCustomization customization$idensic_mobile_sdk_release;
        Activity activity = sdk.getWeakActivity$idensic_mobile_sdk_release().get();
        if (activity != null) {
            initFeatures(sdk);
            initLogger(sdk);
            t.f32981a.a(activity.getApplicationContext());
            _sdk = sdk;
            b0.f33428a.a(sdk.isDebug$idensic_mobile_sdk_release(), sdk.getLocale$idensic_mobile_sdk_release());
            logTree = sdk.getLogTree$idensic_mobile_sdk_release();
            Integer theme$idensic_mobile_sdk_release = sdk.getTheme$idensic_mobile_sdk_release();
            if (theme$idensic_mobile_sdk_release != null) {
                i10 = theme$idensic_mobile_sdk_release.intValue();
            } else {
                i10 = theme;
            }
            theme = i10;
            try {
                SDK sdk2 = _sdk;
                if (!(sdk2 == null || (customization$idensic_mobile_sdk_release = sdk2.getCustomization$idensic_mobile_sdk_release()) == null)) {
                    customization$idensic_mobile_sdk_release.loadResources(activity.getApplicationContext());
                }
                b.f33346a.a(sdk.isAnalyticsEnabled$idensic_mobile_sdk_release());
                Intent intent = new Intent();
                intent.setClassName(getPackageName(), "com.sumsub.sns.presentation.screen.SNSAppActivity");
                String url$idensic_mobile_sdk_release = sdk.getUrl$idensic_mobile_sdk_release();
                String accessToken$idensic_mobile_sdk_release = sdk.getAccessToken$idensic_mobile_sdk_release();
                if (accessToken$idensic_mobile_sdk_release == null) {
                    accessToken$idensic_mobile_sdk_release = "";
                }
                intent.putExtra("sns_extra_session", new SNSSession((UUID) null, url$idensic_mobile_sdk_release, accessToken$idensic_mobile_sdk_release, getLocale(), isDebug(), getPackageName(), getVersionName(), getVersionCode(), sdk.getTheme$idensic_mobile_sdk_release(), 1, (DefaultConstructorMarker) null));
                activity.startActivity(intent);
            } catch (Exception e10) {
                SDK sdk3 = _sdk;
                if (!(sdk3 == null || (errorHandler$idensic_mobile_sdk_release = sdk3.getErrorHandler$idensic_mobile_sdk_release()) == null)) {
                    errorHandler$idensic_mobile_sdk_release.onError(new SNSException.Unknown(e10));
                }
            }
            com.sumsub.log.cacher.d.f32462a.b();
        }
    }

    public final SNSCompleteHandler getCompleteHandler() {
        SDK sdk = _sdk;
        if (sdk != null) {
            return sdk.getCompleteHandler$idensic_mobile_sdk_release();
        }
        return null;
    }

    public SNSEventHandler getEventHandler() {
        return this.$$delegate_0.getEventHandler();
    }

    @NotNull
    public Locale getLocale() {
        return this.$$delegate_0.getLocale();
    }

    @NotNull
    public String getPackageName() {
        return this.$$delegate_0.getPackageName();
    }

    @NotNull
    public SNSSDKState getState() {
        return this.$$delegate_0.getState();
    }

    public SNSUrlHandler getUrlHandler() {
        return this.$$delegate_0.getUrlHandler();
    }

    public int getVersionCode() {
        return this.$$delegate_0.getVersionCode();
    }

    @NotNull
    public String getVersionName() {
        return this.$$delegate_0.getVersionName();
    }

    public boolean isDebug() {
        return this.$$delegate_0.isDebug();
    }

    public final void shutdown() {
        com.sumsub.log.a aVar = com.sumsub.log.a.f32454a;
        aVar.c();
        aVar.e();
        b.f33346a.j();
        com.sumsub.log.cacher.d.f32462a.c();
        SDK sdk = _sdk;
        if (sdk != null) {
            sdk.removeUncaughtExceptionHandler$idensic_mobile_sdk_release();
        }
        _sdk = null;
    }

    @NotNull
    public String toString() {
        String str;
        StringBuilder sb2 = new StringBuilder();
        sb2.append("SNSMobileSDK: Api Url: ");
        SDK sdk = _sdk;
        String str2 = null;
        sb2.append(sdk != null ? sdk.getUrl$idensic_mobile_sdk_release() : null);
        sb2.append(", Access Token: ");
        SDK sdk2 = _sdk;
        if (sdk2 != null) {
            str2 = sdk2.getAccessToken$idensic_mobile_sdk_release();
        }
        sb2.append(str2);
        sb2.append(", Modules: ");
        if (getModules().isEmpty()) {
            str = "Empty";
        } else {
            str = '[' + z.r0(getModules(), (CharSequence) null, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, SNSMobileSDK$toString$1.INSTANCE, 31, (Object) null) + ']';
        }
        sb2.append(str);
        sb2.append(", isDebug: ");
        sb2.append(isDebug());
        return sb2.toString();
    }

    @Metadata(bv = {}, d1 = {"\u0000ü\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010$\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u00002\u00020\u0001B\u001c\u0012\u0007\u0010\u0001\u001a\u00020&\u0012\b\u0010,\u001a\u0004\u0018\u00010\u0002¢\u0006\u0006\b\u0001\u0010 \u0001B\u0014\b\u0016\u0012\u0007\u0010\u0001\u001a\u00020&¢\u0006\u0006\b\u0001\u0010¡\u0001J\u001a\u0010\u0006\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u0004Jî\u0001\u0010\u001a\u001a\u00020\u00002\u0016\b\u0002\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t\u0018\u00010\u00072\u001c\b\u0002\u0010\r\u001a\u0016\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\t\u0018\u00010\u000b2\u001c\b\u0002\u0010\u000f\u001a\u0016\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\t\u0018\u00010\u000b2\u001e\b\u0002\u0010\u0011\u001a\u0018\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000b2\u0016\b\u0002\u0010\u0013\u001a\u0010\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\t\u0018\u00010\u00072<\b\u0002\u0010\u0017\u001a6\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u0016\u0018\u00010\u00142\u001c\b\u0002\u0010\u0019\u001a\u0016\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u000bJ\u0010\u0010\u001d\u001a\u00020\u00002\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bJ\u000e\u0010\u001f\u001a\u00020\u00002\u0006\u0010\u001e\u001a\u00020\u0018J\u000e\u0010\"\u001a\u00020\u00002\u0006\u0010!\u001a\u00020 J\u0006\u0010$\u001a\u00020#R \u0010'\u001a\b\u0012\u0004\u0012\u00020&0%8\u0000X\u0004¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*R$\u0010,\u001a\u00020\u00022\u0006\u0010+\u001a\u00020\u00028\u0000@BX\u000e¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/R(\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010+\u001a\u0004\u0018\u00010\u00028\u0000@BX\u000e¢\u0006\f\n\u0004\b\u0003\u0010-\u001a\u0004\b0\u0010/R(\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010+\u001a\u0004\u0018\u00010\u00048\u0000@BX\u000e¢\u0006\f\n\u0004\b\u0005\u00101\u001a\u0004\b2\u00103R(\u00105\u001a\u0004\u0018\u0001042\b\u0010+\u001a\u0004\u0018\u0001048\u0000@BX\u000e¢\u0006\f\n\u0004\b5\u00106\u001a\u0004\b7\u00108R(\u0010:\u001a\u0004\u0018\u0001092\b\u0010+\u001a\u0004\u0018\u0001098\u0000@BX\u000e¢\u0006\f\n\u0004\b:\u0010;\u001a\u0004\b<\u0010=R(\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\b\u0010+\u001a\u0004\u0018\u00010\u001b8\u0000@BX\u000e¢\u0006\f\n\u0004\b\u001c\u0010>\u001a\u0004\b?\u0010@R(\u0010B\u001a\u0004\u0018\u00010A2\b\u0010+\u001a\u0004\u0018\u00010A8\u0000@BX\u000e¢\u0006\f\n\u0004\bB\u0010C\u001a\u0004\bD\u0010ER(\u0010G\u001a\u0004\u0018\u00010F2\b\u0010+\u001a\u0004\u0018\u00010F8\u0000@BX\u000e¢\u0006\f\n\u0004\bG\u0010H\u001a\u0004\bI\u0010JR$\u0010L\u001a\u0004\u0018\u00010K8\u0000@\u0000X\u000e¢\u0006\u0012\n\u0004\bL\u0010M\u001a\u0004\bN\u0010O\"\u0004\bP\u0010QR$\u0010S\u001a\u0004\u0018\u00010R8\u0000@\u0000X\u000e¢\u0006\u0012\n\u0004\bS\u0010T\u001a\u0004\bU\u0010V\"\u0004\bW\u0010XR(\u0010Z\u001a\u0004\u0018\u00010Y2\b\u0010+\u001a\u0004\u0018\u00010Y8\u0000@BX\u000e¢\u0006\f\n\u0004\bZ\u0010[\u001a\u0004\b\\\u0010]R$\u0010^\u001a\u00020\u00182\u0006\u0010+\u001a\u00020\u00188\u0000@BX\u000e¢\u0006\f\n\u0004\b^\u0010_\u001a\u0004\b`\u0010aR$\u0010c\u001a\u0004\u0018\u00010b8\u0000@\u0000X\u000e¢\u0006\u0012\n\u0004\bc\u0010d\u001a\u0004\be\u0010f\"\u0004\bg\u0010hR0\u0010k\u001a\b\u0012\u0004\u0012\u00020j0i2\f\u0010+\u001a\b\u0012\u0004\u0012\u00020j0i8\u0000@BX\u000e¢\u0006\f\n\u0004\bk\u0010l\u001a\u0004\bm\u0010nR4\u0010p\u001a\n\u0012\u0004\u0012\u00020o\u0018\u00010i2\u000e\u0010+\u001a\n\u0012\u0004\u0012\u00020o\u0018\u00010i8\u0000@BX\u000e¢\u0006\f\n\u0004\bp\u0010l\u001a\u0004\bq\u0010nR$\u0010r\u001a\u00020\u00182\u0006\u0010+\u001a\u00020\u00188\u0000@BX\u000e¢\u0006\f\n\u0004\br\u0010_\u001a\u0004\bs\u0010aR$\u0010u\u001a\u00020t2\u0006\u0010+\u001a\u00020t8\u0000@BX\u000e¢\u0006\f\n\u0004\bu\u0010v\u001a\u0004\bw\u0010xR$\u0010z\u001a\u00020y2\u0006\u0010+\u001a\u00020y8\u0000@BX\u000e¢\u0006\f\n\u0004\bz\u0010{\u001a\u0004\b|\u0010}R)\u0010!\u001a\u0004\u0018\u00010 2\b\u0010+\u001a\u0004\u0018\u00010 8\u0000@BX\u000e¢\u0006\r\n\u0004\b!\u0010~\u001a\u0005\b\u0010\u0001R,\u0010\u0001\u001a\u0005\u0018\u00010\u00018\u0000@\u0000X\u000e¢\u0006\u0018\n\u0006\b\u0001\u0010\u0001\u001a\u0006\b\u0001\u0010\u0001\"\u0006\b\u0001\u0010\u0001R8\u0010\u0001\u001a\u0011\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00018\u0000@\u0000X\u000e¢\u0006\u0018\n\u0006\b\u0001\u0010\u0001\u001a\u0006\b\u0001\u0010\u0001\"\u0006\b\u0001\u0010\u0001R9\u0010\u0001\u001a\u0012\u0012\u0004\u0012\u00020\u0002\u0012\u0005\u0012\u00030\u0001\u0018\u00010\u00018\u0000@\u0000X\u000e¢\u0006\u0018\n\u0006\b\u0001\u0010\u0001\u001a\u0006\b\u0001\u0010\u0001\"\u0006\b\u0001\u0010\u0001R*\u0010\u0001\u001a\u0004\u0018\u00010 8\u0000@\u0000X\u000e¢\u0006\u0017\n\u0005\b\u0001\u0010~\u001a\u0006\b\u0001\u0010\u0001\"\u0006\b\u0001\u0010\u0001R,\u0010\u0001\u001a\u0005\u0018\u00010\u00018\u0000@\u0000X\u000e¢\u0006\u0018\n\u0006\b\u0001\u0010\u0001\u001a\u0006\b\u0001\u0010\u0001\"\u0006\b\u0001\u0010\u0001¨\u0006¢\u0001"}, d2 = {"Lcom/sumsub/sns/core/SNSMobileSDK$Builder;", "", "", "accessToken", "Lcom/sumsub/sns/core/data/listener/TokenExpirationHandler;", "onTokenExpiration", "withAccessToken", "Lkotlin/Function1;", "Lcom/sumsub/sns/core/data/model/SNSException;", "", "onError", "Lkotlin/Function2;", "Lcom/sumsub/sns/core/data/model/SNSSDKState;", "onStateChanged", "Lcom/sumsub/sns/core/data/model/SNSCompletionResult;", "onCompleted", "Lcom/sumsub/sns/core/SNSActionResult;", "onActionResult", "Lcom/sumsub/sns/core/data/listener/SNSEvent;", "onEvent", "Lkotlin/Function6;", "Landroid/content/Context;", "Landroid/view/View;", "onSNSInstructionsView", "", "onUrl", "withHandlers", "Lcom/sumsub/sns/core/data/listener/SNSErrorHandler;", "errorHandler", "withErrorHandler", "debug", "withDebug", "", "theme", "withTheme", "Lcom/sumsub/sns/core/SNSMobileSDK$SDK;", "build", "Ljava/lang/ref/WeakReference;", "Landroid/app/Activity;", "weakActivity", "Ljava/lang/ref/WeakReference;", "getWeakActivity$idensic_mobile_sdk_release", "()Ljava/lang/ref/WeakReference;", "<set-?>", "url", "Ljava/lang/String;", "getUrl$idensic_mobile_sdk_release", "()Ljava/lang/String;", "getAccessToken$idensic_mobile_sdk_release", "Lcom/sumsub/sns/core/data/listener/TokenExpirationHandler;", "getOnTokenExpiration$idensic_mobile_sdk_release", "()Lcom/sumsub/sns/core/data/listener/TokenExpirationHandler;", "Lcom/sumsub/sns/core/data/listener/SNSStateChangedHandler;", "stateChangedHandler", "Lcom/sumsub/sns/core/data/listener/SNSStateChangedHandler;", "getStateChangedHandler$idensic_mobile_sdk_release", "()Lcom/sumsub/sns/core/data/listener/SNSStateChangedHandler;", "Lcom/sumsub/sns/core/data/listener/SNSCompleteHandler;", "completeHandler", "Lcom/sumsub/sns/core/data/listener/SNSCompleteHandler;", "getCompleteHandler$idensic_mobile_sdk_release", "()Lcom/sumsub/sns/core/data/listener/SNSCompleteHandler;", "Lcom/sumsub/sns/core/data/listener/SNSErrorHandler;", "getErrorHandler$idensic_mobile_sdk_release", "()Lcom/sumsub/sns/core/data/listener/SNSErrorHandler;", "Lcom/sumsub/sns/core/data/listener/SNSActionResultHandler;", "actionResultHandler", "Lcom/sumsub/sns/core/data/listener/SNSActionResultHandler;", "getActionResultHandler$idensic_mobile_sdk_release", "()Lcom/sumsub/sns/core/data/listener/SNSActionResultHandler;", "Lcom/sumsub/sns/core/data/listener/SNSEventHandler;", "eventHandler", "Lcom/sumsub/sns/core/data/listener/SNSEventHandler;", "getEventHandler$idensic_mobile_sdk_release", "()Lcom/sumsub/sns/core/data/listener/SNSEventHandler;", "Lcom/sumsub/sns/core/data/listener/SNSInstructionsViewHandler;", "instructionsHandler", "Lcom/sumsub/sns/core/data/listener/SNSInstructionsViewHandler;", "getInstructionsHandler$idensic_mobile_sdk_release", "()Lcom/sumsub/sns/core/data/listener/SNSInstructionsViewHandler;", "setInstructionsHandler$idensic_mobile_sdk_release", "(Lcom/sumsub/sns/core/data/listener/SNSInstructionsViewHandler;)V", "Lcom/sumsub/sns/core/data/listener/SNSCountryPicker;", "countryPicker", "Lcom/sumsub/sns/core/data/listener/SNSCountryPicker;", "getCountryPicker$idensic_mobile_sdk_release", "()Lcom/sumsub/sns/core/data/listener/SNSCountryPicker;", "setCountryPicker$idensic_mobile_sdk_release", "(Lcom/sumsub/sns/core/data/listener/SNSCountryPicker;)V", "Lcom/sumsub/sns/core/data/model/SNSInitConfig;", "conf", "Lcom/sumsub/sns/core/data/model/SNSInitConfig;", "getConf$idensic_mobile_sdk_release", "()Lcom/sumsub/sns/core/data/model/SNSInitConfig;", "isAnalyticsEnabled", "Z", "isAnalyticsEnabled$idensic_mobile_sdk_release", "()Z", "Lcom/sumsub/sns/core/data/listener/SNSIconHandler;", "iconHandler", "Lcom/sumsub/sns/core/data/listener/SNSIconHandler;", "getIconHandler$idensic_mobile_sdk_release", "()Lcom/sumsub/sns/core/data/listener/SNSIconHandler;", "setIconHandler$idensic_mobile_sdk_release", "(Lcom/sumsub/sns/core/data/listener/SNSIconHandler;)V", "", "Lcom/sumsub/sns/core/SNSModule;", "modules", "Ljava/util/List;", "getModules$idensic_mobile_sdk_release", "()Ljava/util/List;", "Lcom/sumsub/sns/core/data/model/SNSSupportItem;", "supportItems", "getSupportItems$idensic_mobile_sdk_release", "isDebug", "isDebug$idensic_mobile_sdk_release", "Lcom/sumsub/log/logger/Logger;", "logTree", "Lcom/sumsub/log/logger/Logger;", "getLogTree$idensic_mobile_sdk_release", "()Lcom/sumsub/log/logger/Logger;", "Ljava/util/Locale;", "locale", "Ljava/util/Locale;", "getLocale$idensic_mobile_sdk_release", "()Ljava/util/Locale;", "Ljava/lang/Integer;", "getTheme$idensic_mobile_sdk_release", "()Ljava/lang/Integer;", "Lcom/sumsub/sns/core/theme/SNSJsonCustomization;", "customization", "Lcom/sumsub/sns/core/theme/SNSJsonCustomization;", "getCustomization$idensic_mobile_sdk_release", "()Lcom/sumsub/sns/core/theme/SNSJsonCustomization;", "setCustomization$idensic_mobile_sdk_release", "(Lcom/sumsub/sns/core/theme/SNSJsonCustomization;)V", "", "settings", "Ljava/util/Map;", "getSettings$idensic_mobile_sdk_release", "()Ljava/util/Map;", "setSettings$idensic_mobile_sdk_release", "(Ljava/util/Map;)V", "Lcom/sumsub/sns/core/data/model/SNSDocumentDefinition;", "preferredDocumentsDefinitions", "getPreferredDocumentsDefinitions$idensic_mobile_sdk_release", "setPreferredDocumentsDefinitions$idensic_mobile_sdk_release", "autoCloseOnApproveTimeout", "getAutoCloseOnApproveTimeout$idensic_mobile_sdk_release", "setAutoCloseOnApproveTimeout$idensic_mobile_sdk_release", "(Ljava/lang/Integer;)V", "Lcom/sumsub/sns/core/data/listener/SNSUrlHandler;", "urlHandler", "Lcom/sumsub/sns/core/data/listener/SNSUrlHandler;", "getUrlHandler$idensic_mobile_sdk_release", "()Lcom/sumsub/sns/core/data/listener/SNSUrlHandler;", "setUrlHandler$idensic_mobile_sdk_release", "(Lcom/sumsub/sns/core/data/listener/SNSUrlHandler;)V", "activity", "<init>", "(Landroid/app/Activity;Ljava/lang/String;)V", "(Landroid/app/Activity;)V", "idensic-mobile-sdk_release"}, k = 1, mv = {1, 7, 1})
    public static final class Builder {
        private String accessToken;
        private SNSActionResultHandler actionResultHandler;
        private Integer autoCloseOnApproveTimeout;
        private SNSCompleteHandler completeHandler;
        private SNSInitConfig conf;
        private SNSCountryPicker countryPicker;
        private SNSJsonCustomization customization;
        private SNSErrorHandler errorHandler;
        private SNSEventHandler eventHandler;
        private SNSIconHandler iconHandler;
        private SNSInstructionsViewHandler instructionsHandler;
        private boolean isAnalyticsEnabled;
        private boolean isDebug;
        @NotNull
        private Locale locale;
        @NotNull
        private Logger logTree;
        @NotNull
        private List<? extends SNSModule> modules;
        private TokenExpirationHandler onTokenExpiration;
        private Map<String, SNSDocumentDefinition> preferredDocumentsDefinitions;
        private Map<String, String> settings;
        private SNSStateChangedHandler stateChangedHandler;
        private List<SNSSupportItem> supportItems;
        private Integer theme;
        @NotNull
        private String url;
        private SNSUrlHandler urlHandler;
        @NotNull
        private final WeakReference<Activity> weakActivity;

        public Builder(@NotNull Activity activity, String str) {
            SNSMobileSDK.INSTANCE.isDebug();
            this.weakActivity = new WeakReference<>(activity);
            this.url = str == null ? "https://api.sumsub.com/" : str;
            this.isAnalyticsEnabled = true;
            this.iconHandler = new SNSDefaultIconHandler();
            this.modules = r.j();
            this.logTree = d.f32496a;
            this.locale = h.a();
        }

        public static /* synthetic */ Builder withHandlers$default(Builder builder, Function1 function1, Function2 function2, Function2 function22, Function2 function23, Function1 function12, q qVar, Function2 function24, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                function1 = null;
            }
            if ((i10 & 2) != 0) {
                function2 = null;
            }
            if ((i10 & 4) != 0) {
                function22 = null;
            }
            if ((i10 & 8) != 0) {
                function23 = null;
            }
            if ((i10 & 16) != 0) {
                function12 = null;
            }
            if ((i10 & 32) != 0) {
                qVar = null;
            }
            if ((i10 & 64) != 0) {
                function24 = null;
            }
            return builder.withHandlers(function1, function2, function22, function23, function12, qVar, function24);
        }

        @NotNull
        public final SDK build() throws SNSInvalidParametersException {
            return new SNSSDK(this);
        }

        public final String getAccessToken$idensic_mobile_sdk_release() {
            return this.accessToken;
        }

        public final SNSActionResultHandler getActionResultHandler$idensic_mobile_sdk_release() {
            return this.actionResultHandler;
        }

        public final Integer getAutoCloseOnApproveTimeout$idensic_mobile_sdk_release() {
            return this.autoCloseOnApproveTimeout;
        }

        public final SNSCompleteHandler getCompleteHandler$idensic_mobile_sdk_release() {
            return this.completeHandler;
        }

        public final SNSInitConfig getConf$idensic_mobile_sdk_release() {
            return this.conf;
        }

        public final SNSCountryPicker getCountryPicker$idensic_mobile_sdk_release() {
            return this.countryPicker;
        }

        public final SNSJsonCustomization getCustomization$idensic_mobile_sdk_release() {
            return this.customization;
        }

        public final SNSErrorHandler getErrorHandler$idensic_mobile_sdk_release() {
            return this.errorHandler;
        }

        public final SNSEventHandler getEventHandler$idensic_mobile_sdk_release() {
            return this.eventHandler;
        }

        public final SNSIconHandler getIconHandler$idensic_mobile_sdk_release() {
            return this.iconHandler;
        }

        public final SNSInstructionsViewHandler getInstructionsHandler$idensic_mobile_sdk_release() {
            return this.instructionsHandler;
        }

        @NotNull
        public final Locale getLocale$idensic_mobile_sdk_release() {
            return this.locale;
        }

        @NotNull
        public final Logger getLogTree$idensic_mobile_sdk_release() {
            return this.logTree;
        }

        @NotNull
        public final List<SNSModule> getModules$idensic_mobile_sdk_release() {
            return this.modules;
        }

        public final TokenExpirationHandler getOnTokenExpiration$idensic_mobile_sdk_release() {
            return this.onTokenExpiration;
        }

        public final Map<String, SNSDocumentDefinition> getPreferredDocumentsDefinitions$idensic_mobile_sdk_release() {
            return this.preferredDocumentsDefinitions;
        }

        public final Map<String, String> getSettings$idensic_mobile_sdk_release() {
            return this.settings;
        }

        public final SNSStateChangedHandler getStateChangedHandler$idensic_mobile_sdk_release() {
            return this.stateChangedHandler;
        }

        public final List<SNSSupportItem> getSupportItems$idensic_mobile_sdk_release() {
            return this.supportItems;
        }

        public final Integer getTheme$idensic_mobile_sdk_release() {
            return this.theme;
        }

        @NotNull
        public final String getUrl$idensic_mobile_sdk_release() {
            return this.url;
        }

        public final SNSUrlHandler getUrlHandler$idensic_mobile_sdk_release() {
            return this.urlHandler;
        }

        @NotNull
        public final WeakReference<Activity> getWeakActivity$idensic_mobile_sdk_release() {
            return this.weakActivity;
        }

        public final boolean isAnalyticsEnabled$idensic_mobile_sdk_release() {
            return this.isAnalyticsEnabled;
        }

        public final boolean isDebug$idensic_mobile_sdk_release() {
            return this.isDebug;
        }

        @NotNull
        public final Builder withAccessToken(String str, @NotNull TokenExpirationHandler tokenExpirationHandler) {
            this.accessToken = str;
            this.onTokenExpiration = tokenExpirationHandler;
            return this;
        }

        @NotNull
        public final Builder withDebug(boolean z10) {
            this.isDebug = z10;
            return this;
        }

        @NotNull
        public final Builder withErrorHandler(SNSErrorHandler sNSErrorHandler) {
            this.errorHandler = sNSErrorHandler;
            return this;
        }

        @NotNull
        public final Builder withHandlers(Function1<? super SNSException, Unit> function1, Function2<? super SNSSDKState, ? super SNSSDKState, Unit> function2, Function2<? super SNSCompletionResult, ? super SNSSDKState, Unit> function22, Function2<? super String, ? super String, ? extends SNSActionResult> function23, Function1<? super SNSEvent, Unit> function12, q<? super Context, ? super String, ? super String, ? super String, ? super String, ? super String, ? extends View> qVar, Function2<? super Context, ? super String, Boolean> function24) {
            SNSMobileSDK$Builder$withHandlers$1$1$1 sNSMobileSDK$Builder$withHandlers$1$1$1;
            SNSMobileSDK$Builder$withHandlers$1$2$1 sNSMobileSDK$Builder$withHandlers$1$2$1;
            SNSMobileSDK$Builder$withHandlers$1$3$1 sNSMobileSDK$Builder$withHandlers$1$3$1;
            SNSMobileSDK$Builder$withHandlers$1$4$1 sNSMobileSDK$Builder$withHandlers$1$4$1;
            SNSMobileSDK$Builder$withHandlers$1$5$1 sNSMobileSDK$Builder$withHandlers$1$5$1;
            SNSMobileSDK$Builder$withHandlers$1$6$1 sNSMobileSDK$Builder$withHandlers$1$6$1;
            SNSMobileSDK$Builder$withHandlers$1$7$1 sNSMobileSDK$Builder$withHandlers$1$7$1 = null;
            if (function1 != null) {
                sNSMobileSDK$Builder$withHandlers$1$1$1 = new SNSMobileSDK$Builder$withHandlers$1$1$1(function1);
            } else {
                sNSMobileSDK$Builder$withHandlers$1$1$1 = null;
            }
            this.errorHandler = sNSMobileSDK$Builder$withHandlers$1$1$1;
            if (function2 != null) {
                sNSMobileSDK$Builder$withHandlers$1$2$1 = new SNSMobileSDK$Builder$withHandlers$1$2$1(function2);
            } else {
                sNSMobileSDK$Builder$withHandlers$1$2$1 = null;
            }
            this.stateChangedHandler = sNSMobileSDK$Builder$withHandlers$1$2$1;
            if (function22 != null) {
                sNSMobileSDK$Builder$withHandlers$1$3$1 = new SNSMobileSDK$Builder$withHandlers$1$3$1(function22);
            } else {
                sNSMobileSDK$Builder$withHandlers$1$3$1 = null;
            }
            this.completeHandler = sNSMobileSDK$Builder$withHandlers$1$3$1;
            if (function23 != null) {
                sNSMobileSDK$Builder$withHandlers$1$4$1 = new SNSMobileSDK$Builder$withHandlers$1$4$1(function23);
            } else {
                sNSMobileSDK$Builder$withHandlers$1$4$1 = null;
            }
            this.actionResultHandler = sNSMobileSDK$Builder$withHandlers$1$4$1;
            if (function12 != null) {
                sNSMobileSDK$Builder$withHandlers$1$5$1 = new SNSMobileSDK$Builder$withHandlers$1$5$1(function12);
            } else {
                sNSMobileSDK$Builder$withHandlers$1$5$1 = null;
            }
            this.eventHandler = sNSMobileSDK$Builder$withHandlers$1$5$1;
            if (qVar != null) {
                sNSMobileSDK$Builder$withHandlers$1$6$1 = new SNSMobileSDK$Builder$withHandlers$1$6$1(qVar);
            } else {
                sNSMobileSDK$Builder$withHandlers$1$6$1 = null;
            }
            this.instructionsHandler = sNSMobileSDK$Builder$withHandlers$1$6$1;
            if (function24 != null) {
                sNSMobileSDK$Builder$withHandlers$1$7$1 = new SNSMobileSDK$Builder$withHandlers$1$7$1(function24);
            }
            this.urlHandler = sNSMobileSDK$Builder$withHandlers$1$7$1;
            return this;
        }

        @NotNull
        public final Builder withTheme(int i10) {
            this.theme = Integer.valueOf(i10);
            return this;
        }

        public Builder(@NotNull Activity activity) {
            this(activity, (String) null);
        }
    }
}
