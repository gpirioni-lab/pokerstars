package com.sumsub.sns.core.common;

import android.content.Context;
import android.graphics.drawable.Drawable;
import com.sumsub.sns.core.SNSModule;
import com.sumsub.sns.core.data.listener.SNSActionResultHandler;
import com.sumsub.sns.core.data.listener.SNSCountryPicker;
import com.sumsub.sns.core.data.listener.SNSErrorHandler;
import com.sumsub.sns.core.data.listener.SNSEventHandler;
import com.sumsub.sns.core.data.listener.SNSIconHandler;
import com.sumsub.sns.core.data.listener.SNSInstructionsViewHandler;
import com.sumsub.sns.core.data.listener.SNSStateChangedHandler;
import com.sumsub.sns.core.data.listener.SNSUrlHandler;
import com.sumsub.sns.core.data.listener.TokenExpirationHandler;
import com.sumsub.sns.core.data.model.SNSDocumentDefinition;
import com.sumsub.sns.core.data.model.SNSInitConfig;
import com.sumsub.sns.core.data.model.SNSSDKState;
import com.sumsub.sns.core.data.model.SNSSupportItem;
import com.sumsub.sns.core.theme.SNSJsonCustomization;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000ª\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\b\u0004\n\u0002\b6*\u0002`d\bÆ\u0002\u0018\u00002\u00020\u0001B\u000b\b\u0002¢\u0006\u0006\b\u0001\u0010\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\u0012\u0010\b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0006\u001a\u00020\u0002H\u0016J\u0010\u0010\t\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0002H\u0016J\u001e\u0010\u0005\u001a\u00020\u000e2\u0006\u0010\n\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\fJ\u0016\u0010\u0005\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u0010J\u0002\u0010\u0005\u001a\u00020\u000e2\u000e\u0010\u0014\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00130\u00122\u001a\u0010\u0016\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00150\u00122\u000e\u0010\u0018\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00170\u00122\u000e\u0010\u001a\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00190\u00122\u000e\u0010\u001c\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001b0\u00122\u000e\u0010\u001e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001d0\u00122\u000e\u0010 \u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001f0\u00122\u000e\u0010\"\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010!0\u00122\u000e\u0010$\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010#0\u00122\u0014\u0010&\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00070%2\f\u0010(\u001a\b\u0012\u0004\u0012\u00020'0\u00122\f\u0010*\u001a\b\u0012\u0004\u0012\u00020)0\u00122\u001a\u0010,\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020+\u0018\u00010\u00150\u00122\u000e\u0010-\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u00122\u000e\u0010/\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010.0\u0012J<\u0010\u0005\u001a\u00020\u000e2\u0016\u00102\u001a\u0012\u0012\f\u0012\n\u0012\u0004\u0012\u000201\u0018\u000100\u0018\u00010\u00122\u001c\u00103\u001a\u0018\u0012\f\u0012\n\u0012\u0004\u0012\u000201\u0018\u000100\u0012\u0004\u0012\u00020\u000e\u0018\u00010%R$\u0010\u000b\u001a\u00020\u00022\u0006\u00104\u001a\u00020\u00028\u0016@RX\u000e¢\u0006\f\n\u0004\b5\u00106\u001a\u0004\b7\u00108R$\u0010\r\u001a\u00020\f2\u0006\u00104\u001a\u00020\f8\u0016@RX\u000e¢\u0006\f\n\u0004\b9\u0010:\u001a\u0004\b;\u0010<R$\u0010\n\u001a\u00020\u00022\u0006\u00104\u001a\u00020\u00028\u0016@RX\u000e¢\u0006\f\n\u0004\b=\u00106\u001a\u0004\b>\u00108R$\u0010\u0011\u001a\u00020\u00102\u0006\u00104\u001a\u00020\u00108\u0016@RX\u000e¢\u0006\f\n\u0004\b?\u0010@\u001a\u0004\bA\u0010BR$\u0010\u000f\u001a\u00020\u00042\u0006\u00104\u001a\u00020\u00048\u0016@RX\u000e¢\u0006\f\n\u0004\bC\u0010D\u001a\u0004\b\u000f\u0010ER*\u0010L\u001a\u00020F2\u0006\u00104\u001a\u00020F8\u0016@PX\u000e¢\u0006\u0012\n\u0004\bG\u0010H\u001a\u0004\bI\u0010J\"\u0004\b\u0005\u0010KR \u0010\u0014\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0013\u0018\u00010\u00128\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bM\u0010NR,\u0010\u0016\u001a\u0018\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0015\u0018\u00010\u00128\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bO\u0010NR \u0010\u0018\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0017\u0018\u00010\u00128\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bP\u0010NR \u0010\u001a\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0019\u0018\u00010\u00128\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bQ\u0010NR \u0010\u001c\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u001b\u0018\u00010\u00128\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bR\u0010NR \u0010\u001e\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u001d\u0018\u00010\u00128\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bS\u0010NR \u0010 \u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u001f\u0018\u00010\u00128\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bT\u0010NR \u0010\"\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010!\u0018\u00010\u00128\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bU\u0010NR \u0010$\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010#\u0018\u00010\u00128\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bV\u0010NR&\u0010&\u001a\u0012\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010%8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bW\u0010XR\u001e\u0010(\u001a\n\u0012\u0004\u0012\u00020'\u0018\u00010\u00128\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bY\u0010NR\u001e\u0010*\u001a\n\u0012\u0004\u0012\u00020)\u0018\u00010\u00128\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bZ\u0010NR&\u00102\u001a\u0012\u0012\f\u0012\n\u0012\u0004\u0012\u000201\u0018\u000100\u0018\u00010\u00128\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b[\u0010NR,\u00103\u001a\u0018\u0012\f\u0012\n\u0012\u0004\u0012\u000201\u0018\u000100\u0012\u0004\u0012\u00020\u000e\u0018\u00010%8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\\\u0010XR,\u0010,\u001a\u0018\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020+\u0018\u00010\u0015\u0018\u00010\u00128\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b]\u0010NR \u0010-\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\f\u0018\u00010\u00128\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b^\u0010NR \u0010/\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010.\u0018\u00010\u00128\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b_\u0010NR\u0014\u0010c\u001a\u00020`8\u0002X\u0004¢\u0006\u0006\n\u0004\ba\u0010bR\u0014\u0010g\u001a\u00020d8\u0002X\u0004¢\u0006\u0006\n\u0004\be\u0010fR\u0016\u0010j\u001a\u0004\u0018\u00010\u00138VX\u0004¢\u0006\u0006\u001a\u0004\bh\u0010iR\"\u0010m\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00158VX\u0004¢\u0006\u0006\u001a\u0004\bk\u0010lR\u0016\u0010p\u001a\u0004\u0018\u00010\u00178VX\u0004¢\u0006\u0006\u001a\u0004\bn\u0010oR\u0016\u0010s\u001a\u0004\u0018\u00010\u001b8VX\u0004¢\u0006\u0006\u001a\u0004\bq\u0010rR\u0016\u0010v\u001a\u0004\u0018\u00010\u00198VX\u0004¢\u0006\u0006\u001a\u0004\bt\u0010uR\u0014\u0010y\u001a\u00020'8VX\u0004¢\u0006\u0006\u001a\u0004\bw\u0010xR\u0016\u0010|\u001a\u0004\u0018\u00010\u001d8VX\u0004¢\u0006\u0006\u001a\u0004\bz\u0010{R\u0016\u0010\u001a\u0004\u0018\u00010\u001f8VX\u0004¢\u0006\u0006\u001a\u0004\b}\u0010~R\u0019\u0010\u0001\u001a\u0004\u0018\u00010!8VX\u0004¢\u0006\b\u001a\u0006\b\u0001\u0010\u0001R\u0019\u0010\u0001\u001a\u0004\u0018\u00010#8VX\u0004¢\u0006\b\u001a\u0006\b\u0001\u0010\u0001R\u0017\u0010\u0001\u001a\u00020)8VX\u0004¢\u0006\b\u001a\u0006\b\u0001\u0010\u0001R:\u0010\u0001\u001a\n\u0012\u0004\u0012\u000201\u0018\u0001002\u000f\u0010\u0001\u001a\n\u0012\u0004\u0012\u000201\u0018\u0001008V@VX\u000e¢\u0006\u0010\u001a\u0006\b\u0001\u0010\u0001\"\u0006\b\u0001\u0010\u0001R$\u0010\u0001\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020+\u0018\u00010\u00158VX\u0004¢\u0006\u0007\u001a\u0005\b\u0001\u0010lR\u0019\u0010\u0001\u001a\u0004\u0018\u00010.8VX\u0004¢\u0006\b\u001a\u0006\b\u0001\u0010\u0001R\u0019\u0010\u0001\u001a\u0004\u0018\u00010\f8VX\u0004¢\u0006\b\u001a\u0006\b\u0001\u0010\u0001¨\u0006\u0001"}, d2 = {"Lcom/sumsub/sns/core/common/b0;", "", "", "name", "", "a", "className", "Lcom/sumsub/sns/core/SNSModule;", "getPluggedModule", "isModuleAvailable", "packageName", "versionName", "", "versionCode", "", "isDebug", "Ljava/util/Locale;", "locale", "Lkotlin/Function0;", "Lcom/sumsub/sns/core/data/model/SNSInitConfig;", "confProvider", "", "settingsProvider", "Lcom/sumsub/sns/core/data/listener/TokenExpirationHandler;", "tokenExpirationHandlerProvider", "Lcom/sumsub/sns/core/data/listener/SNSStateChangedHandler;", "stateChangedHandlerProvider", "Lcom/sumsub/sns/core/data/listener/SNSErrorHandler;", "errorHandlerProvider", "Lcom/sumsub/sns/core/data/listener/SNSEventHandler;", "eventHandlerProvider", "Lcom/sumsub/sns/core/theme/SNSJsonCustomization;", "jsonCustomizationProvider", "Lcom/sumsub/sns/core/data/listener/SNSInstructionsViewHandler;", "instructionsViewHandlerProvider", "Lcom/sumsub/sns/core/data/listener/SNSActionResultHandler;", "actionResultHandlerProvider", "Lkotlin/Function1;", "moduleProvider", "Lcom/sumsub/sns/core/data/listener/SNSIconHandler;", "iconHandlerProvider", "Lcom/sumsub/sns/core/data/listener/SNSCountryPicker;", "countryPickerProvider", "Lcom/sumsub/sns/core/data/model/SNSDocumentDefinition;", "preferredDocumentsDefinitionProvider", "autoCloseOnApproveTimeoutProvider", "Lcom/sumsub/sns/core/data/listener/SNSUrlHandler;", "urlHandlerProvider", "", "Lcom/sumsub/sns/core/data/model/SNSSupportItem;", "supportItemsGetter", "supportItemsSetter", "<set-?>", "c", "Ljava/lang/String;", "getVersionName", "()Ljava/lang/String;", "d", "I", "getVersionCode", "()I", "e", "getPackageName", "f", "Ljava/util/Locale;", "getLocale", "()Ljava/util/Locale;", "g", "Z", "()Z", "Lcom/sumsub/sns/core/data/model/SNSSDKState;", "h", "Lcom/sumsub/sns/core/data/model/SNSSDKState;", "getState", "()Lcom/sumsub/sns/core/data/model/SNSSDKState;", "(Lcom/sumsub/sns/core/data/model/SNSSDKState;)V", "state", "i", "Lkotlin/jvm/functions/Function0;", "j", "k", "l", "m", "n", "o", "p", "q", "r", "Lkotlin/jvm/functions/Function1;", "s", "t", "u", "v", "w", "x", "y", "com/sumsub/sns/core/common/b0$b", "z", "Lcom/sumsub/sns/core/common/b0$b;", "stubIconHandler", "com/sumsub/sns/core/common/b0$a", "A", "Lcom/sumsub/sns/core/common/b0$a;", "stubCountryPicker", "getConf", "()Lcom/sumsub/sns/core/data/model/SNSInitConfig;", "conf", "getSettings", "()Ljava/util/Map;", "settings", "getTokenExpirationHandler", "()Lcom/sumsub/sns/core/data/listener/TokenExpirationHandler;", "tokenExpirationHandler", "getErrorHandler", "()Lcom/sumsub/sns/core/data/listener/SNSErrorHandler;", "errorHandler", "getStateChangedHandler", "()Lcom/sumsub/sns/core/data/listener/SNSStateChangedHandler;", "stateChangedHandler", "getIconHandler", "()Lcom/sumsub/sns/core/data/listener/SNSIconHandler;", "iconHandler", "getEventHandler", "()Lcom/sumsub/sns/core/data/listener/SNSEventHandler;", "eventHandler", "getCustomization", "()Lcom/sumsub/sns/core/theme/SNSJsonCustomization;", "customization", "getInstructionsViewHandler", "()Lcom/sumsub/sns/core/data/listener/SNSInstructionsViewHandler;", "instructionsViewHandler", "getActionResultHandler", "()Lcom/sumsub/sns/core/data/listener/SNSActionResultHandler;", "actionResultHandler", "getCountryPicker", "()Lcom/sumsub/sns/core/data/listener/SNSCountryPicker;", "countryPicker", "value", "getSupportItems", "()Ljava/util/List;", "setSupportItems", "(Ljava/util/List;)V", "supportItems", "getPreferredDocumentsDefinitions", "preferredDocumentsDefinitions", "getUrlHandler", "()Lcom/sumsub/sns/core/data/listener/SNSUrlHandler;", "urlHandler", "getAutoCloseOnApproveTimeout", "()Ljava/lang/Integer;", "autoCloseOnApproveTimeout", "<init>", "()V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
public final class b0 {
    @NotNull
    private static final a A = new a();
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final b0 f33428a = new b0();
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private static String f33429c = "";

    /* renamed from: d  reason: collision with root package name */
    private static int f33430d = -1;
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private static String f33431e = "";
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    private static Locale f33432f = h.a();

    /* renamed from: g  reason: collision with root package name */
    private static boolean f33433g;
    @NotNull

    /* renamed from: h  reason: collision with root package name */
    private static SNSSDKState f33434h = SNSSDKState.Initial.INSTANCE;

    /* renamed from: i  reason: collision with root package name */
    private static Function0<SNSInitConfig> f33435i;

    /* renamed from: j  reason: collision with root package name */
    private static Function0<? extends Map<String, String>> f33436j;

    /* renamed from: k  reason: collision with root package name */
    private static Function0<? extends TokenExpirationHandler> f33437k;

    /* renamed from: l  reason: collision with root package name */
    private static Function0<? extends SNSStateChangedHandler> f33438l;

    /* renamed from: m  reason: collision with root package name */
    private static Function0<? extends SNSErrorHandler> f33439m;

    /* renamed from: n  reason: collision with root package name */
    private static Function0<? extends SNSEventHandler> f33440n;

    /* renamed from: o  reason: collision with root package name */
    private static Function0<? extends SNSJsonCustomization> f33441o;

    /* renamed from: p  reason: collision with root package name */
    private static Function0<? extends SNSInstructionsViewHandler> f33442p;

    /* renamed from: q  reason: collision with root package name */
    private static Function0<? extends SNSActionResultHandler> f33443q;

    /* renamed from: r  reason: collision with root package name */
    private static Function1<? super String, ? extends SNSModule> f33444r;

    /* renamed from: s  reason: collision with root package name */
    private static Function0<? extends SNSIconHandler> f33445s;

    /* renamed from: t  reason: collision with root package name */
    private static Function0<? extends SNSCountryPicker> f33446t;

    /* renamed from: u  reason: collision with root package name */
    private static Function0<? extends List<SNSSupportItem>> f33447u;

    /* renamed from: v  reason: collision with root package name */
    private static Function1<? super List<SNSSupportItem>, Unit> f33448v;

    /* renamed from: w  reason: collision with root package name */
    private static Function0<? extends Map<String, SNSDocumentDefinition>> f33449w;

    /* renamed from: x  reason: collision with root package name */
    private static Function0<Integer> f33450x;

    /* renamed from: y  reason: collision with root package name */
    private static Function0<? extends SNSUrlHandler> f33451y;
    @NotNull

    /* renamed from: z  reason: collision with root package name */
    private static final b f33452z = new b();

    @Metadata(bv = {}, d1 = {"\u0000/\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J<\u0010\r\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u00072\b\u0010\n\u001a\u0004\u0018\u00010\t2\b\u0010\u000b\u001a\u0004\u0018\u00010\tH\u0016¨\u0006\u000e"}, d2 = {"com/sumsub/sns/core/common/b0$a", "Lcom/sumsub/sns/core/data/listener/SNSCountryPicker;", "Landroid/content/Context;", "context", "", "Lcom/sumsub/sns/core/data/listener/SNSCountryPicker$CountryItem;", "items", "Lcom/sumsub/sns/core/data/listener/SNSCountryPicker$SNSCountryPickerCallBack;", "callback", "", "requestKey", "resultKey", "", "pickCountry", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
    public static final class a implements SNSCountryPicker {
        a() {
        }

        public void pickCountry(@NotNull Context context, @NotNull List<SNSCountryPicker.CountryItem> list, SNSCountryPicker.SNSCountryPickerCallBack sNSCountryPickerCallBack, String str, String str2) {
            wg.a.a(com.sumsub.log.a.f32454a, "MobileSdkInternal", "Attempt to call uninitialized MobileSdkInternal", (Throwable) null, 4, (Object) null);
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001a\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¨\u0006\b"}, d2 = {"com/sumsub/sns/core/common/b0$b", "Lcom/sumsub/sns/core/data/listener/SNSIconHandler;", "Landroid/content/Context;", "context", "", "key", "Landroid/graphics/drawable/Drawable;", "onResolveIcon", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
    public static final class b implements SNSIconHandler {
        b() {
        }

        public Drawable onResolveIcon(@NotNull Context context, @NotNull String str) {
            wg.a.a(com.sumsub.log.a.f32454a, "MobileSdkInternal", "Attempt to call uninitialized MobileSdkInternal", (Throwable) null, 4, (Object) null);
            return null;
        }
    }

    private b0() {
    }

    public void a(@NotNull SNSSDKState sNSSDKState) {
        f33434h = sNSSDKState;
    }

    public SNSActionResultHandler getActionResultHandler() {
        Function0<? extends SNSActionResultHandler> function0 = f33443q;
        if (function0 != null) {
            return (SNSActionResultHandler) function0.invoke();
        }
        return null;
    }

    public Integer getAutoCloseOnApproveTimeout() {
        Function0<Integer> function0 = f33450x;
        if (function0 != null) {
            return function0.invoke();
        }
        return null;
    }

    public SNSInitConfig getConf() {
        Function0<SNSInitConfig> function0 = f33435i;
        if (function0 != null) {
            return function0.invoke();
        }
        return null;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x0004, code lost:
        r0 = (com.sumsub.sns.core.data.listener.SNSCountryPicker) r0.invoke();
     */
    @org.jetbrains.annotations.NotNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public com.sumsub.sns.core.data.listener.SNSCountryPicker getCountryPicker() {
        /*
            r1 = this;
            kotlin.jvm.functions.Function0<? extends com.sumsub.sns.core.data.listener.SNSCountryPicker> r0 = f33446t
            if (r0 == 0) goto L_0x000c
            java.lang.Object r0 = r0.invoke()
            com.sumsub.sns.core.data.listener.SNSCountryPicker r0 = (com.sumsub.sns.core.data.listener.SNSCountryPicker) r0
            if (r0 != 0) goto L_0x000e
        L_0x000c:
            com.sumsub.sns.core.common.b0$a r0 = A
        L_0x000e:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sns.core.common.b0.getCountryPicker():com.sumsub.sns.core.data.listener.SNSCountryPicker");
    }

    public SNSJsonCustomization getCustomization() {
        Function0<? extends SNSJsonCustomization> function0 = f33441o;
        if (function0 != null) {
            return (SNSJsonCustomization) function0.invoke();
        }
        return null;
    }

    public SNSErrorHandler getErrorHandler() {
        Function0<? extends SNSErrorHandler> function0 = f33439m;
        if (function0 != null) {
            return (SNSErrorHandler) function0.invoke();
        }
        return null;
    }

    public SNSEventHandler getEventHandler() {
        Function0<? extends SNSEventHandler> function0 = f33440n;
        if (function0 != null) {
            return (SNSEventHandler) function0.invoke();
        }
        return null;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x0004, code lost:
        r0 = (com.sumsub.sns.core.data.listener.SNSIconHandler) r0.invoke();
     */
    @org.jetbrains.annotations.NotNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public com.sumsub.sns.core.data.listener.SNSIconHandler getIconHandler() {
        /*
            r1 = this;
            kotlin.jvm.functions.Function0<? extends com.sumsub.sns.core.data.listener.SNSIconHandler> r0 = f33445s
            if (r0 == 0) goto L_0x000c
            java.lang.Object r0 = r0.invoke()
            com.sumsub.sns.core.data.listener.SNSIconHandler r0 = (com.sumsub.sns.core.data.listener.SNSIconHandler) r0
            if (r0 != 0) goto L_0x000e
        L_0x000c:
            com.sumsub.sns.core.common.b0$b r0 = f33452z
        L_0x000e:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sns.core.common.b0.getIconHandler():com.sumsub.sns.core.data.listener.SNSIconHandler");
    }

    public SNSInstructionsViewHandler getInstructionsViewHandler() {
        Function0<? extends SNSInstructionsViewHandler> function0 = f33442p;
        if (function0 != null) {
            return (SNSInstructionsViewHandler) function0.invoke();
        }
        return null;
    }

    @NotNull
    public Locale getLocale() {
        return f33432f;
    }

    @NotNull
    public String getPackageName() {
        return f33431e;
    }

    public SNSModule getPluggedModule(@NotNull String str) {
        Function1<? super String, ? extends SNSModule> function1 = f33444r;
        if (function1 != null) {
            return (SNSModule) function1.invoke(str);
        }
        return null;
    }

    public Map<String, SNSDocumentDefinition> getPreferredDocumentsDefinitions() {
        Function0<? extends Map<String, SNSDocumentDefinition>> function0 = f33449w;
        if (function0 != null) {
            return (Map) function0.invoke();
        }
        return null;
    }

    public Map<String, String> getSettings() {
        Function0<? extends Map<String, String>> function0 = f33436j;
        if (function0 != null) {
            return (Map) function0.invoke();
        }
        return null;
    }

    @NotNull
    public SNSSDKState getState() {
        return f33434h;
    }

    public SNSStateChangedHandler getStateChangedHandler() {
        Function0<? extends SNSStateChangedHandler> function0 = f33438l;
        if (function0 != null) {
            return (SNSStateChangedHandler) function0.invoke();
        }
        return null;
    }

    public List<SNSSupportItem> getSupportItems() {
        Function0<? extends List<SNSSupportItem>> function0 = f33447u;
        if (function0 != null) {
            return (List) function0.invoke();
        }
        return null;
    }

    public TokenExpirationHandler getTokenExpirationHandler() {
        Function0<? extends TokenExpirationHandler> function0 = f33437k;
        if (function0 != null) {
            return (TokenExpirationHandler) function0.invoke();
        }
        return null;
    }

    public SNSUrlHandler getUrlHandler() {
        Function0<? extends SNSUrlHandler> function0 = f33451y;
        if (function0 != null) {
            return (SNSUrlHandler) function0.invoke();
        }
        return null;
    }

    public int getVersionCode() {
        return f33430d;
    }

    @NotNull
    public String getVersionName() {
        return f33429c;
    }

    public boolean isDebug() {
        return f33433g;
    }

    public boolean isModuleAvailable(@NotNull String str) {
        return a(str);
    }

    public void setSupportItems(List<SNSSupportItem> list) {
        Function1<? super List<SNSSupportItem>, Unit> function1 = f33448v;
        if (function1 != null) {
            function1.invoke(list);
        }
    }

    private final boolean a(String str) {
        try {
            Class.forName(str);
            return true;
        } catch (ClassNotFoundException unused) {
            return false;
        }
    }

    public final void a(@NotNull String str, @NotNull String str2, int i10) {
        f33431e = str;
        f33429c = str2;
        f33430d = i10;
    }

    public final void a(boolean z10, @NotNull Locale locale) {
        f33433g = z10;
        f33432f = locale;
    }

    public final void a(@NotNull Function0<SNSInitConfig> function0, @NotNull Function0<? extends Map<String, String>> function02, @NotNull Function0<? extends TokenExpirationHandler> function03, @NotNull Function0<? extends SNSStateChangedHandler> function04, @NotNull Function0<? extends SNSErrorHandler> function05, @NotNull Function0<? extends SNSEventHandler> function06, @NotNull Function0<? extends SNSJsonCustomization> function07, @NotNull Function0<? extends SNSInstructionsViewHandler> function08, @NotNull Function0<? extends SNSActionResultHandler> function09, @NotNull Function1<? super String, ? extends SNSModule> function1, @NotNull Function0<? extends SNSIconHandler> function010, @NotNull Function0<? extends SNSCountryPicker> function011, @NotNull Function0<? extends Map<String, SNSDocumentDefinition>> function012, @NotNull Function0<Integer> function013, @NotNull Function0<? extends SNSUrlHandler> function014) {
        f33435i = function0;
        f33436j = function02;
        f33437k = function03;
        f33438l = function04;
        f33439m = function05;
        f33440n = function06;
        f33441o = function07;
        f33442p = function08;
        f33443q = function09;
        f33444r = function1;
        f33445s = function010;
        f33446t = function011;
        f33449w = function012;
        f33450x = function013;
        f33451y = function014;
    }

    public final void a(Function0<? extends List<SNSSupportItem>> function0, Function1<? super List<SNSSupportItem>, Unit> function1) {
        f33447u = function0;
        f33448v = function1;
    }
}
