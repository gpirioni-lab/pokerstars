package com.sumsub.sns.presentation.screen;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.lifecycle.n0;
import androidx.lifecycle.v0;
import com.sumsub.sns.core.SNSMobileSDK;
import com.sumsub.sns.core.analytics.GlobalStatePayload;
import com.sumsub.sns.core.analytics.SdkEvent;
import com.sumsub.sns.core.common.o;
import com.sumsub.sns.core.common.q0;
import com.sumsub.sns.core.data.listener.SNSCompleteHandler;
import com.sumsub.sns.core.data.listener.SNSEvent;
import com.sumsub.sns.core.data.listener.SNSEventHandler;
import com.sumsub.sns.core.data.model.Document;
import com.sumsub.sns.core.data.model.DocumentType;
import com.sumsub.sns.core.data.model.FlowType;
import com.sumsub.sns.core.data.model.ReviewStatusType;
import com.sumsub.sns.core.data.model.SNSCompletionResult;
import com.sumsub.sns.core.data.model.SNSLivenessReason;
import com.sumsub.sns.core.data.model.SNSTrackEvents;
import com.sumsub.sns.core.data.model.VideoRequiredType;
import com.sumsub.sns.core.data.model.g;
import com.sumsub.sns.core.data.model.n;
import com.sumsub.sns.core.data.model.s;
import com.sumsub.sns.core.data.source.common.a;
import com.sumsub.sns.core.data.source.dynamic.b;
import com.sumsub.sns.core.domain.model.c;
import com.sumsub.sns.core.presentation.base.SNSViewModel;
import com.sumsub.sns.core.presentation.intro.SNSIntroHelper;
import com.sumsub.sns.domain.e;
import com.sumsub.sns.prooface.SNSProoface;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.d;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.y;
import kotlin.reflect.l;
import ln.m0;
import ln.o0;
import ln.y1;
import on.f;
import on.h;
import on.x;
import org.jetbrains.annotations.NotNull;
import sk.u;

@Metadata(bv = {}, d1 = {"\u0000\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u001c\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010#\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u0000 ¤\u00012\b\u0012\u0004\u0012\u00020\u00020\u0001:\b¤\u0001¥\u0001¦\u0001§\u0001BA\u0012\u0006\u0010[\u001a\u00020Z\u0012\u0006\u0010^\u001a\u00020]\u0012\u0006\u0010a\u001a\u00020`\u0012\u0006\u0010d\u001a\u00020c\u0012\u0006\u0010g\u001a\u00020f\u0012\u0006\u0010j\u001a\u00020i\u0012\u0006\u0010m\u001a\u00020l¢\u0006\u0006\b¢\u0001\u0010£\u0001J\b\u0010\u0004\u001a\u00020\u0003H\u0002J\b\u0010\u0005\u001a\u00020\u0003H\u0002J\b\u0010\u0006\u001a\u00020\u0003H\u0002J\b\u0010\u0007\u001a\u00020\u0003H\u0002J\b\u0010\b\u001a\u00020\u0003H\u0002J\u0012\u0010\u000b\u001a\u00020\u00032\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0002J\u0018\u0010\u0010\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002J\u0010\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u0011H\u0002J#\u0010\u0019\u001a\u00020\u00032\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u0017H@ø\u0001\u0000¢\u0006\u0004\b\u0019\u0010\u001aJ\u001b\u0010\u001b\u001a\u00020\u00032\u0006\u0010\u0018\u001a\u00020\u0017H@ø\u0001\u0000¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001f\u001a\u00020\u00032\u0006\u0010\u001e\u001a\u00020\u001dH\u0002J)\u0010\"\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\f2\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\u000e0 H@ø\u0001\u0000¢\u0006\u0004\b\"\u0010#J\u0016\u0010$\u001a\u00020\u00032\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\u000e0 H\u0002J\u001b\u0010&\u001a\u00020\u00032\u0006\u0010%\u001a\u00020\u0015H@ø\u0001\u0000¢\u0006\u0004\b&\u0010'J\u0010\u0010(\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u000eH\u0002J\u0010\u0010)\u001a\u00020\u00032\u0006\u0010%\u001a\u00020\u0015H\u0002J\u0010\u0010,\u001a\u00020\u00032\u0006\u0010+\u001a\u00020*H\u0002J\u001b\u0010-\u001a\u00020\u00032\u0006\u0010%\u001a\u00020\u0015H@ø\u0001\u0000¢\u0006\u0004\b-\u0010'J \u0010.\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010%\u001a\u00020\u0015H\u0002J&\u0010/\u001a\u00020\u00152\u0006\u0010\r\u001a\u00020\f2\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\u000e0 2\u0006\u0010%\u001a\u00020\u0015H\u0002J(\u0010-\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u00100\u001a\u00020\u00152\u0006\u0010%\u001a\u00020\u0015H\u0002J\u0010\u00102\u001a\u00020\u00032\u0006\u00101\u001a\u00020\u0015H\u0002J6\u00108\u001a\u00020\u00032\"\u00107\u001a\u001e\b\u0001\u0012\u0004\u0012\u000204\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000305\u0012\u0006\u0012\u0004\u0018\u00010603H\u0002ø\u0001\u0000¢\u0006\u0004\b8\u00109J\b\u0010:\u001a\u00020\u0002H\u0014J\b\u0010;\u001a\u00020\u0003H\u0014J\b\u0010<\u001a\u00020\u0003H\u0014J\b\u0010=\u001a\u00020\u0003H\u0014J\u0006\u0010\"\u001a\u00020\u0003J\u0018\u0010?\u001a\u00020\u00032\u0006\u0010%\u001a\u00020\u00152\b\b\u0002\u0010>\u001a\u00020\u0015J\u000e\u0010@\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u000eJ\u000e\u0010A\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u000eJ\u0018\u0010E\u001a\u00020\u00032\u0006\u0010C\u001a\u00020B2\b\b\u0002\u0010D\u001a\u00020\u0015J\u0010\u0010G\u001a\u00020\u00032\u0006\u0010+\u001a\u00020FH\u0014J\u000e\u0010I\u001a\u00020\u00032\u0006\u0010H\u001a\u00020\u0015J\u0010\u0010L\u001a\u00020\u00032\u0006\u0010K\u001a\u00020JH\u0016J\u000e\u0010N\u001a\u00020\u00032\u0006\u0010M\u001a\u00020\u0015J\u0018\u0010Q\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\u00112\b\u0010P\u001a\u0004\u0018\u00010OJ\u0006\u0010R\u001a\u00020\u0003J\u000e\u0010T\u001a\u00020\u00032\u0006\u0010S\u001a\u00020\u0013J\u0016\u0010Y\u001a\u00020\u00032\u0006\u0010V\u001a\u00020U2\u0006\u0010X\u001a\u00020WR\u0014\u0010[\u001a\u00020Z8\u0002X\u0004¢\u0006\u0006\n\u0004\b[\u0010\\R\u0014\u0010^\u001a\u00020]8\u0002X\u0004¢\u0006\u0006\n\u0004\b^\u0010_R\u0014\u0010a\u001a\u00020`8\u0002X\u0004¢\u0006\u0006\n\u0004\ba\u0010bR\u0014\u0010d\u001a\u00020c8\u0002X\u0004¢\u0006\u0006\n\u0004\bd\u0010eR\u0014\u0010g\u001a\u00020f8\u0002X\u0004¢\u0006\u0006\n\u0004\bg\u0010hR\u0014\u0010j\u001a\u00020i8\u0002X\u0004¢\u0006\u0006\n\u0004\bj\u0010kR\u0014\u0010m\u001a\u00020l8\u0002X\u0004¢\u0006\u0006\n\u0004\bm\u0010nR\u0016\u0010o\u001a\u00020W8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bo\u0010pR\u0018\u0010r\u001a\u0004\u0018\u00010q8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\br\u0010sR/\u0010{\u001a\u0004\u0018\u00010\u00132\b\u0010t\u001a\u0004\u0018\u00010\u00138B@BX\u0002¢\u0006\u0012\n\u0004\bu\u0010v\u001a\u0004\bw\u0010x\"\u0004\by\u0010zR,\u0010}\u001a\u00020\u00152\u0006\u0010t\u001a\u00020\u00158B@BX\u0002¢\u0006\u0013\n\u0004\b|\u0010v\u001a\u0004\b}\u0010~\"\u0005\b\u0010\u0001R\u001a\u0010\u0001\u001a\u0004\u0018\u00010q8\u0002@\u0002X\u000e¢\u0006\u0007\n\u0005\b\u0001\u0010sR\u0019\u0010\u0001\u001a\u00020\u00158\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0001\u0010\u0001R0\u0010\u0001\u001a\u00020\u00152\u0006\u0010t\u001a\u00020\u00158B@BX\u0002¢\u0006\u0016\n\u0005\b\u0001\u0010v\u001a\u0005\b\u0001\u0010~\"\u0006\b\u0001\u0010\u0001R.\u0010\u0001\u001a\u0004\u0018\u00010\u000e2\t\u0010\u0001\u001a\u0004\u0018\u00010\u000e8\u0002@BX\u000e¢\u0006\u0010\n\u0006\b\u0001\u0010\u0001\"\u0006\b\u0001\u0010\u0001R\u0019\u0010\u0001\u001a\u00020\u00158\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0001\u0010\u0001R\u001e\u0010\u0001\u001a\t\u0012\u0004\u0012\u00020\u00150\u00018\u0002X\u0004¢\u0006\b\n\u0006\b\u0001\u0010\u0001R\u001f\u0010\u0001\u001a\n\u0012\u0005\u0012\u00030\u00010\u00018\u0002X\u0004¢\u0006\b\n\u0006\b\u0001\u0010\u0001R7\u0010\u0001\u001a\u0005\u0018\u00010\u00012\t\u0010t\u001a\u0005\u0018\u00010\u00018B@BX\u0002¢\u0006\u0017\n\u0005\b\u0001\u0010v\u001a\u0006\b\u0001\u0010\u0001\"\u0006\b\u0001\u0010\u0001R\u001e\u0010\u0001\u001a\t\u0012\u0004\u0012\u00020\u00130\u00018\u0002X\u0004¢\u0006\b\n\u0006\b\u0001\u0010\u0001R!\u0010N\u001a\t\u0012\u0004\u0012\u00020\u00150\u00018\u0006¢\u0006\u000f\n\u0005\bN\u0010\u0001\u001a\u0006\b\u0001\u0010 \u0001R\u0016\u0010¡\u0001\u001a\u00020\u00158BX\u0004¢\u0006\u0007\u001a\u0005\b¡\u0001\u0010~\u0002\u0004\n\u0002\b\u0019¨\u0006¨\u0001"}, d2 = {"Lcom/sumsub/sns/presentation/screen/SNSAppViewModel;", "Lcom/sumsub/sns/core/presentation/base/SNSViewModel;", "Lcom/sumsub/sns/presentation/screen/SNSAppViewModel$ViewState;", "", "scheduleSlowConnectionTimer", "cancelSlowConnectionJob", "cancelWaitForLevelChange", "setDefaultSDKState", "observeData", "Lcom/sumsub/sns/core/data/source/dynamic/b$a;", "aData", "handleDataUpdated", "Lcom/sumsub/sns/core/data/model/g;", "applicant", "Lcom/sumsub/sns/core/data/model/Document;", "document", "showPreview", "Lcom/sumsub/sns/core/domain/model/c;", "introParams", "", "prepareInstructionsKey", "", "isRestoring", "Lcom/sumsub/sns/core/data/model/e;", "config", "onSdkPreparedSuccess", "(ZLcom/sumsub/sns/core/data/model/e;Lkotlin/coroutines/d;)Ljava/lang/Object;", "handleAction", "(Lcom/sumsub/sns/core/data/model/e;Lkotlin/coroutines/d;)Ljava/lang/Object;", "", "exception", "onSdkPreparedFailure", "", "documents", "moveToNextDocument", "(Lcom/sumsub/sns/core/data/model/g;Ljava/util/List;Lkotlin/coroutines/d;)Ljava/lang/Object;", "startVideoIdentification", "isCancelled", "onStepComplete", "(ZLkotlin/coroutines/d;)Ljava/lang/Object;", "fireOnStartStep", "fireOnStepCompleted", "Lcom/sumsub/sns/core/data/listener/SNSEvent;", "event", "fireSNSEvent", "resolveApplicantStatus", "resolveApplicantStatusWithLevelChangeWaiting", "resolveApplicantStatusWithVideoIdent", "hasDocumentsToSubmit", "isLoading", "onLoadingInternalData", "Lkotlin/Function2;", "Lln/m0;", "Lkotlin/coroutines/d;", "", "block", "launchWithProgress", "(Lkotlin/jvm/functions/Function2;)V", "getDefaultState", "onPrepared", "onCleared", "onLoad", "reload", "onMoveToApplicantStatusScreen", "onDocumentUploaded", "onDocumentClicked", "Lcom/sumsub/sns/core/data/model/SNSCompletionResult;", "result", "isClosedByHost", "onCancel", "Lcom/sumsub/sns/core/presentation/base/SNSViewModel$SNSViewModelEvent;", "fireEvent", "success", "executeAfterInstructionsAction", "Lcom/sumsub/sns/core/data/model/n;", "error", "onHandleError", "show", "onProgress", "Landroid/os/Parcelable;", "payload", "resolveInstructions", "clearShownInstructions", "networkType", "setNetworkState", "Lcom/sumsub/sns/core/common/o;", "reason", "", "delayMs", "delayedFinish", "Landroidx/lifecycle/n0;", "savedStateHandle", "Landroidx/lifecycle/n0;", "Lcom/sumsub/sns/domain/f;", "prepareSDKUseCase", "Lcom/sumsub/sns/domain/f;", "Lcom/sumsub/sns/domain/e;", "getApplicantDataAndUpdateStatusUseCase", "Lcom/sumsub/sns/domain/e;", "Lcom/sumsub/sns/core/data/source/common/a;", "commonRepository", "Lcom/sumsub/sns/core/data/source/common/a;", "Lcom/sumsub/sns/core/data/source/settings/b;", "settingsRepository", "Lcom/sumsub/sns/core/data/source/settings/b;", "Lcom/sumsub/sns/core/data/source/dynamic/b;", "dataRepository", "Lcom/sumsub/sns/core/data/source/dynamic/b;", "Lcom/sumsub/sns/core/data/source/extensions/a;", "extensionProvider", "Lcom/sumsub/sns/core/data/source/extensions/a;", "levelChangeTimeout", "J", "Lln/y1;", "waitForLevelChangeJob", "Lln/y1;", "<set-?>", "currentLevelName$delegate", "Lcom/sumsub/sns/core/presentation/screen/base/a;", "getCurrentLevelName", "()Ljava/lang/String;", "setCurrentLevelName", "(Ljava/lang/String;)V", "currentLevelName", "isSDKPrepared$delegate", "isSDKPrepared", "()Z", "setSDKPrepared", "(Z)V", "slowConnectionJob", "videoIdentShown", "Z", "verificationStarted$delegate", "getVerificationStarted", "setVerificationStarted", "verificationStarted", "value", "documentStarted", "Lcom/sumsub/sns/core/data/model/Document;", "setDocumentStarted", "(Lcom/sumsub/sns/core/data/model/Document;)V", "isInitialStatusShown", "Lon/x;", "progressState", "Lon/x;", "", "internalProgressState", "Lcom/sumsub/sns/presentation/screen/SNSAppViewModel$PendingInstructionsData;", "pendingInstructionsData$delegate", "getPendingInstructionsData", "()Lcom/sumsub/sns/presentation/screen/SNSAppViewModel$PendingInstructionsData;", "setPendingInstructionsData", "(Lcom/sumsub/sns/presentation/screen/SNSAppViewModel$PendingInstructionsData;)V", "pendingInstructionsData", "", "shownInstructions", "Ljava/util/Set;", "Lon/f;", "Lon/f;", "getOnProgress", "()Lon/f;", "isWaitingForLevelChange", "<init>", "(Landroidx/lifecycle/n0;Lcom/sumsub/sns/domain/f;Lcom/sumsub/sns/domain/e;Lcom/sumsub/sns/core/data/source/common/a;Lcom/sumsub/sns/core/data/source/settings/b;Lcom/sumsub/sns/core/data/source/dynamic/b;Lcom/sumsub/sns/core/data/source/extensions/a;)V", "Companion", "Event", "PendingInstructionsData", "ViewState", "idensic-mobile-sdk_release"}, k = 1, mv = {1, 7, 1})
public final class SNSAppViewModel extends SNSViewModel<ViewState> {
    static final /* synthetic */ l<Object>[] $$delegatedProperties;
    @NotNull
    public static final Companion Companion = new Companion((DefaultConstructorMarker) null);
    /* access modifiers changed from: private */
    @NotNull
    public final a commonRepository;
    @NotNull
    private final com.sumsub.sns.core.presentation.screen.base.a currentLevelName$delegate;
    /* access modifiers changed from: private */
    @NotNull
    public final b dataRepository;
    private Document documentStarted;
    /* access modifiers changed from: private */
    @NotNull
    public final com.sumsub.sns.core.data.source.extensions.a extensionProvider;
    /* access modifiers changed from: private */
    @NotNull
    public final e getApplicantDataAndUpdateStatusUseCase;
    @NotNull
    private final x<Integer> internalProgressState;
    private boolean isInitialStatusShown;
    @NotNull
    private final com.sumsub.sns.core.presentation.screen.base.a isSDKPrepared$delegate;
    /* access modifiers changed from: private */
    public long levelChangeTimeout = 5000;
    @NotNull
    private final f<Boolean> onProgress;
    @NotNull
    private final com.sumsub.sns.core.presentation.screen.base.a pendingInstructionsData$delegate;
    /* access modifiers changed from: private */
    @NotNull
    public final com.sumsub.sns.domain.f prepareSDKUseCase;
    @NotNull
    private final x<Boolean> progressState;
    @NotNull
    private final n0 savedStateHandle;
    /* access modifiers changed from: private */
    @NotNull
    public final com.sumsub.sns.core.data.source.settings.b settingsRepository;
    /* access modifiers changed from: private */
    @NotNull
    public final Set<String> shownInstructions;
    private y1 slowConnectionJob;
    @NotNull
    private final com.sumsub.sns.core.presentation.screen.base.a verificationStarted$delegate;
    /* access modifiers changed from: private */
    public boolean videoIdentShown;
    /* access modifiers changed from: private */
    public y1 waitForLevelChangeJob;

    @Metadata(bv = {}, d1 = {"\u0000\f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H@"}, d2 = {"", "showProgress", "", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    @kotlin.coroutines.jvm.internal.f(c = "com.sumsub.sns.presentation.screen.SNSAppViewModel$1", f = "SNSAppViewModel.kt", l = {}, m = "invokeSuspend")
    /* renamed from: com.sumsub.sns.presentation.screen.SNSAppViewModel$1  reason: invalid class name */
    static final class AnonymousClass1 extends kotlin.coroutines.jvm.internal.l implements Function2<Boolean, d<? super Unit>, Object> {
        /* synthetic */ boolean Z$0;
        int label;
        final /* synthetic */ SNSAppViewModel this$0;

        {
            this.this$0 = r1;
        }

        @NotNull
        public final d<Unit> create(Object obj, @NotNull d<?> dVar) {
            AnonymousClass1 r02 = new AnonymousClass1(this.this$0, dVar);
            r02.Z$0 = ((Boolean) obj).booleanValue();
            return r02;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            return invoke(((Boolean) obj).booleanValue(), (d<? super Unit>) (d) obj2);
        }

        public final Object invoke(boolean z10, d<? super Unit> dVar) {
            return ((AnonymousClass1) create(Boolean.valueOf(z10), dVar)).invokeSuspend(Unit.f39065a);
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            Object unused = d.f();
            if (this.label == 0) {
                u.b(obj);
                final boolean z10 = this.Z$0;
                com.sumsub.log.a aVar = com.sumsub.log.a.f32454a;
                String a10 = com.sumsub.log.c.a(this.this$0);
                wg.a.d(aVar, a10, "Show progress = " + z10, (Throwable) null, 4, (Object) null);
                this.this$0.updateState(true, new Function2<ViewState, d<? super ViewState>, Object>((d<? super AnonymousClass1>) null) {
                    /* synthetic */ Object L$0;
                    int label;

                    @NotNull
                    public final d<Unit> create(Object obj, @NotNull d<?> dVar) {
                        AnonymousClass1 r02 = 

                        @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0006XT¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0006XT¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/sumsub/sns/presentation/screen/SNSAppViewModel$Companion;", "", "()V", "KEY_VIDEO_IDENT_SHOWN", "", "LEVEL_CHANGE_TIMEOUT", "", "PROGRESS_HIDE_DELAY", "SLOW_CONNECTION_TIMEOUT", "idensic-mobile-sdk_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
                        public static final class Companion {
                            private Companion() {
                            }

                            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                                this();
                            }
                        }

                        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0010\u0018\u00002\u00020\u0001:\u0006\u0003\u0004\u0005\u0006\u0007\bB\u0005¢\u0006\u0002\u0010\u0002¨\u0006\t"}, d2 = {"Lcom/sumsub/sns/presentation/screen/SNSAppViewModel$Event;", "Lcom/sumsub/sns/core/presentation/base/SNSViewModel$SNSViewModelEvent;", "()V", "AfterInstructionsEvent", "Cancel", "HandleError", "Navigate", "ShowInstructions", "WaitingForLevelChange", "idensic-mobile-sdk_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
                        public static class Event implements SNSViewModel.SNSViewModelEvent {

                            @Metadata(bv = {}, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\b\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\n\u001a\u00020\b\u0012\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0013\u0010\u0014J\t\u0010\u0003\u001a\u00020\u0002HÖ\u0001J\t\u0010\u0005\u001a\u00020\u0004HÖ\u0001J\u0013\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006HÖ\u0003R\u0017\u0010\n\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR\u0017\u0010\u000f\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0015"}, d2 = {"Lcom/sumsub/sns/presentation/screen/SNSAppViewModel$Event$AfterInstructionsEvent;", "Lcom/sumsub/sns/presentation/screen/SNSAppViewModel$Event;", "", "toString", "", "hashCode", "", "other", "", "equals", "success", "Z", "getSuccess", "()Z", "Landroid/os/Parcelable;", "payload", "Landroid/os/Parcelable;", "getPayload", "()Landroid/os/Parcelable;", "<init>", "(ZLandroid/os/Parcelable;)V", "idensic-mobile-sdk_release"}, k = 1, mv = {1, 7, 1})
                            public static final class AfterInstructionsEvent extends Event {
                                @NotNull
                                private final Parcelable payload;
                                private final boolean success;

                                public AfterInstructionsEvent(boolean z10, @NotNull Parcelable parcelable) {
                                    this.success = z10;
                                    this.payload = parcelable;
                                }

                                public boolean equals(Object obj) {
                                    if (this == obj) {
                                        return true;
                                    }
                                    if (!(obj instanceof AfterInstructionsEvent)) {
                                        return false;
                                    }
                                    AfterInstructionsEvent afterInstructionsEvent = (AfterInstructionsEvent) obj;
                                    return this.success == afterInstructionsEvent.success && Intrinsics.a(this.payload, afterInstructionsEvent.payload);
                                }

                                @NotNull
                                public final Parcelable getPayload() {
                                    return this.payload;
                                }

                                public final boolean getSuccess() {
                                    return this.success;
                                }

                                public int hashCode() {
                                    boolean z10 = this.success;
                                    if (z10) {
                                        z10 = true;
                                    }
                                    return ((z10 ? 1 : 0) * true) + this.payload.hashCode();
                                }

                                @NotNull
                                public String toString() {
                                    return "AfterInstructionsEvent(success=" + this.success + ", payload=" + this.payload + ')';
                                }
                            }

                            @Metadata(bv = {}, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u000f\u0010\u0010J\t\u0010\u0003\u001a\u00020\u0002HÖ\u0001J\t\u0010\u0005\u001a\u00020\u0004HÖ\u0001J\u0013\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006HÖ\u0003R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e¨\u0006\u0011"}, d2 = {"Lcom/sumsub/sns/presentation/screen/SNSAppViewModel$Event$Cancel;", "Lcom/sumsub/sns/presentation/screen/SNSAppViewModel$Event;", "", "toString", "", "hashCode", "", "other", "", "equals", "Lcom/sumsub/sns/core/data/model/SNSCompletionResult;", "result", "Lcom/sumsub/sns/core/data/model/SNSCompletionResult;", "getResult", "()Lcom/sumsub/sns/core/data/model/SNSCompletionResult;", "<init>", "(Lcom/sumsub/sns/core/data/model/SNSCompletionResult;)V", "idensic-mobile-sdk_release"}, k = 1, mv = {1, 7, 1})
                            public static final class Cancel extends Event {
                                @NotNull
                                private final SNSCompletionResult result;

                                public Cancel(@NotNull SNSCompletionResult sNSCompletionResult) {
                                    this.result = sNSCompletionResult;
                                }

                                public boolean equals(Object obj) {
                                    if (this == obj) {
                                        return true;
                                    }
                                    return (obj instanceof Cancel) && Intrinsics.a(this.result, ((Cancel) obj).result);
                                }

                                public int hashCode() {
                                    return this.result.hashCode();
                                }

                                @NotNull
                                public String toString() {
                                    return "Cancel(result=" + this.result + ')';
                                }
                            }

                            @Metadata(bv = {}, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u000f\u0010\u0010J\t\u0010\u0003\u001a\u00020\u0002HÖ\u0001J\t\u0010\u0005\u001a\u00020\u0004HÖ\u0001J\u0013\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006HÖ\u0003R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e¨\u0006\u0011"}, d2 = {"Lcom/sumsub/sns/presentation/screen/SNSAppViewModel$Event$HandleError;", "Lcom/sumsub/sns/presentation/screen/SNSAppViewModel$Event;", "", "toString", "", "hashCode", "", "other", "", "equals", "Lcom/sumsub/sns/core/data/model/n;", "error", "Lcom/sumsub/sns/core/data/model/n;", "getError", "()Lcom/sumsub/sns/core/data/model/n;", "<init>", "(Lcom/sumsub/sns/core/data/model/n;)V", "idensic-mobile-sdk_release"}, k = 1, mv = {1, 7, 1})
                            public static final class HandleError extends Event {
                                @NotNull
                                private final n error;

                                public HandleError(@NotNull n nVar) {
                                    this.error = nVar;
                                }

                                public boolean equals(Object obj) {
                                    if (this == obj) {
                                        return true;
                                    }
                                    return (obj instanceof HandleError) && Intrinsics.a(this.error, ((HandleError) obj).error);
                                }

                                @NotNull
                                public final n getError() {
                                    return this.error;
                                }

                                public int hashCode() {
                                    return this.error.hashCode();
                                }

                                @NotNull
                                public String toString() {
                                    return "HandleError(error=" + this.error + ')';
                                }
                            }

                            @Metadata(bv = {}, d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u00012\u00020\u0002:\u0010\u000b\f\r\u000e\u000f\u0010\u0011\u0012\u0013\u0014\u0015\u0016\u0017\u0018\u0019\u001aB\u0015\b\u0004\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\n\u0010\tR$\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\t\u0001\u0010\u001b\u001c\u001d\u001e\u001f !\"#$%&'()*¨\u0006+"}, d2 = {"Lcom/sumsub/sns/presentation/screen/SNSAppViewModel$Event$Navigate;", "Lcom/sumsub/sns/presentation/screen/SNSAppViewModel$Event;", "Landroid/os/Parcelable;", "Lcom/sumsub/sns/core/domain/model/c;", "introParams", "Lcom/sumsub/sns/core/domain/model/c;", "getIntroParams", "()Lcom/sumsub/sns/core/domain/model/c;", "setIntroParams", "(Lcom/sumsub/sns/core/domain/model/c;)V", "<init>", "Action", "AgreementSelector", "ApplicantData", "ApplicantStatus", "ConfirmEmail", "ConfirmPhone", "Ekyc", "Geolocation", "Liveness", "PreviewIdentity", "PreviewPhotoSelfie", "PreviewSelfieWithDocument", "PreviewVideoSelfie", "ProofOfAddress", "Questionnaire", "VideoIdent", "Lcom/sumsub/sns/presentation/screen/SNSAppViewModel$Event$Navigate$Action;", "Lcom/sumsub/sns/presentation/screen/SNSAppViewModel$Event$Navigate$AgreementSelector;", "Lcom/sumsub/sns/presentation/screen/SNSAppViewModel$Event$Navigate$ApplicantData;", "Lcom/sumsub/sns/presentation/screen/SNSAppViewModel$Event$Navigate$ApplicantStatus;", "Lcom/sumsub/sns/presentation/screen/SNSAppViewModel$Event$Navigate$ConfirmEmail;", "Lcom/sumsub/sns/presentation/screen/SNSAppViewModel$Event$Navigate$ConfirmPhone;", "Lcom/sumsub/sns/presentation/screen/SNSAppViewModel$Event$Navigate$Ekyc;", "Lcom/sumsub/sns/presentation/screen/SNSAppViewModel$Event$Navigate$Geolocation;", "Lcom/sumsub/sns/presentation/screen/SNSAppViewModel$Event$Navigate$Liveness;", "Lcom/sumsub/sns/presentation/screen/SNSAppViewModel$Event$Navigate$PreviewIdentity;", "Lcom/sumsub/sns/presentation/screen/SNSAppViewModel$Event$Navigate$PreviewPhotoSelfie;", "Lcom/sumsub/sns/presentation/screen/SNSAppViewModel$Event$Navigate$PreviewSelfieWithDocument;", "Lcom/sumsub/sns/presentation/screen/SNSAppViewModel$Event$Navigate$PreviewVideoSelfie;", "Lcom/sumsub/sns/presentation/screen/SNSAppViewModel$Event$Navigate$ProofOfAddress;", "Lcom/sumsub/sns/presentation/screen/SNSAppViewModel$Event$Navigate$Questionnaire;", "Lcom/sumsub/sns/presentation/screen/SNSAppViewModel$Event$Navigate$VideoIdent;", "idensic-mobile-sdk_release"}, k = 1, mv = {1, 7, 1})
                            public static abstract class Navigate extends Event implements Parcelable {
                                private c introParams;

                                @Metadata(bv = {}, d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\f\b\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0010\u001a\u00020\u0002\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0016\u001a\u00020\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\t\u0010\u0003\u001a\u00020\u0002HÖ\u0001J\t\u0010\u0005\u001a\u00020\u0004HÖ\u0001J\u0013\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006HÖ\u0003J\t\u0010\n\u001a\u00020\u0004HÖ\u0001J\u0019\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u0004HÖ\u0001R\u0017\u0010\u0010\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0019\u0010\u0014\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0011\u001a\u0004\b\u0015\u0010\u0013R\u0017\u0010\u0016\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0011\u001a\u0004\b\u0017\u0010\u0013¨\u0006\u001a"}, d2 = {"Lcom/sumsub/sns/presentation/screen/SNSAppViewModel$Event$Navigate$Action;", "Lcom/sumsub/sns/presentation/screen/SNSAppViewModel$Event$Navigate;", "", "toString", "", "hashCode", "", "other", "", "equals", "describeContents", "Landroid/os/Parcel;", "parcel", "flags", "", "writeToParcel", "idDocSetType", "Ljava/lang/String;", "getIdDocSetType", "()Ljava/lang/String;", "actionId", "getActionId", "actionType", "getActionType", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "idensic-mobile-sdk_release"}, k = 1, mv = {1, 7, 1})
                                public static final class Action extends Navigate {
                                    @NotNull
                                    public static final Parcelable.Creator<Action> CREATOR = new Creator();
                                    private final String actionId;
                                    @NotNull
                                    private final String actionType;
                                    @NotNull
                                    private final String idDocSetType;

                                    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
                                    public static final class Creator implements Parcelable.Creator<Action> {
                                        @NotNull
                                        public final Action createFromParcel(@NotNull Parcel parcel) {
                                            return new Action(parcel.readString(), parcel.readString(), parcel.readString());
                                        }

                                        @NotNull
                                        public final Action[] newArray(int i10) {
                                            return new Action[i10];
                                        }
                                    }

                                    public Action(@NotNull String str, String str2, @NotNull String str3) {
                                        super(new c(str, SNSIntroHelper.Companion.IntroScene.FACESCAN.getSceneName(), (String) null, true, 4, (DefaultConstructorMarker) null), (DefaultConstructorMarker) null);
                                        this.idDocSetType = str;
                                        this.actionId = str2;
                                        this.actionType = str3;
                                    }

                                    public int describeContents() {
                                        return 0;
                                    }

                                    public boolean equals(Object obj) {
                                        if (this == obj) {
                                            return true;
                                        }
                                        if (!(obj instanceof Action)) {
                                            return false;
                                        }
                                        Action action = (Action) obj;
                                        return Intrinsics.a(this.idDocSetType, action.idDocSetType) && Intrinsics.a(this.actionId, action.actionId) && Intrinsics.a(this.actionType, action.actionType);
                                    }

                                    public final String getActionId() {
                                        return this.actionId;
                                    }

                                    @NotNull
                                    public final String getActionType() {
                                        return this.actionType;
                                    }

                                    @NotNull
                                    public final String getIdDocSetType() {
                                        return this.idDocSetType;
                                    }

                                    public int hashCode() {
                                        int hashCode = this.idDocSetType.hashCode() * 31;
                                        String str = this.actionId;
                                        return ((hashCode + (str == null ? 0 : str.hashCode())) * 31) + this.actionType.hashCode();
                                    }

                                    @NotNull
                                    public String toString() {
                                        return "Action(idDocSetType=" + this.idDocSetType + ", actionId=" + this.actionId + ", actionType=" + this.actionType + ')';
                                    }

                                    public void writeToParcel(@NotNull Parcel parcel, int i10) {
                                        parcel.writeString(this.idDocSetType);
                                        parcel.writeString(this.actionId);
                                        parcel.writeString(this.actionType);
                                    }
                                }

                                @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\t\u0010\u0003\u001a\u00020\u0004HÖ\u0001J\u0019\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0004HÖ\u0001¨\u0006\n"}, d2 = {"Lcom/sumsub/sns/presentation/screen/SNSAppViewModel$Event$Navigate$AgreementSelector;", "Lcom/sumsub/sns/presentation/screen/SNSAppViewModel$Event$Navigate;", "()V", "describeContents", "", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "idensic-mobile-sdk_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
                                public static final class AgreementSelector extends Navigate {
                                    @NotNull
                                    public static final Parcelable.Creator<AgreementSelector> CREATOR = new Creator();
                                    @NotNull
                                    public static final AgreementSelector INSTANCE = new AgreementSelector();

                                    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
                                    public static final class Creator implements Parcelable.Creator<AgreementSelector> {
                                        @NotNull
                                        public final AgreementSelector createFromParcel(@NotNull Parcel parcel) {
                                            parcel.readInt();
                                            return AgreementSelector.INSTANCE;
                                        }

                                        @NotNull
                                        public final AgreementSelector[] newArray(int i10) {
                                            return new AgreementSelector[i10];
                                        }
                                    }

                                    private AgreementSelector() {
                                        super((c) null, 1, (DefaultConstructorMarker) null);
                                    }

                                    public int describeContents() {
                                        return 0;
                                    }

                                    public void writeToParcel(@NotNull Parcel parcel, int i10) {
                                        parcel.writeInt(1);
                                    }
                                }

                                @Metadata(bv = {}, d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0015\u0010\u0016J\t\u0010\u0003\u001a\u00020\u0002HÖ\u0001J\t\u0010\u0005\u001a\u00020\u0004HÖ\u0001J\u0013\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006HÖ\u0003J\t\u0010\n\u001a\u00020\u0004HÖ\u0001J\u0019\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u0004HÖ\u0001R\u0017\u0010\u0011\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0017"}, d2 = {"Lcom/sumsub/sns/presentation/screen/SNSAppViewModel$Event$Navigate$ApplicantData;", "Lcom/sumsub/sns/presentation/screen/SNSAppViewModel$Event$Navigate;", "", "toString", "", "hashCode", "", "other", "", "equals", "describeContents", "Landroid/os/Parcel;", "parcel", "flags", "", "writeToParcel", "Lcom/sumsub/sns/core/data/model/Document;", "doc", "Lcom/sumsub/sns/core/data/model/Document;", "getDoc", "()Lcom/sumsub/sns/core/data/model/Document;", "<init>", "(Lcom/sumsub/sns/core/data/model/Document;)V", "idensic-mobile-sdk_release"}, k = 1, mv = {1, 7, 1})
                                public static final class ApplicantData extends Navigate {
                                    @NotNull
                                    public static final Parcelable.Creator<ApplicantData> CREATOR = new Creator();
                                    @NotNull
                                    private final Document doc;

                                    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
                                    public static final class Creator implements Parcelable.Creator<ApplicantData> {
                                        @NotNull
                                        public final ApplicantData createFromParcel(@NotNull Parcel parcel) {
                                            return new ApplicantData((Document) parcel.readParcelable(ApplicantData.class.getClassLoader()));
                                        }

                                        @NotNull
                                        public final ApplicantData[] newArray(int i10) {
                                            return new ApplicantData[i10];
                                        }
                                    }

                                    public ApplicantData(@NotNull Document document) {
                                        super(new c(document.getType().c(), SNSIntroHelper.Companion.IntroScene.DATA.getSceneName(), (String) null, false, 12, (DefaultConstructorMarker) null), (DefaultConstructorMarker) null);
                                        this.doc = document;
                                    }

                                    public int describeContents() {
                                        return 0;
                                    }

                                    public boolean equals(Object obj) {
                                        if (this == obj) {
                                            return true;
                                        }
                                        return (obj instanceof ApplicantData) && Intrinsics.a(this.doc, ((ApplicantData) obj).doc);
                                    }

                                    @NotNull
                                    public final Document getDoc() {
                                        return this.doc;
                                    }

                                    public int hashCode() {
                                        return this.doc.hashCode();
                                    }

                                    @NotNull
                                    public String toString() {
                                        return "ApplicantData(doc=" + this.doc + ')';
                                    }

                                    public void writeToParcel(@NotNull Parcel parcel, int i10) {
                                        parcel.writeParcelable(this.doc, i10);
                                    }
                                }

                                @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\t\u0010\u0003\u001a\u00020\u0004HÖ\u0001J\u0019\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0004HÖ\u0001¨\u0006\n"}, d2 = {"Lcom/sumsub/sns/presentation/screen/SNSAppViewModel$Event$Navigate$ApplicantStatus;", "Lcom/sumsub/sns/presentation/screen/SNSAppViewModel$Event$Navigate;", "()V", "describeContents", "", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "idensic-mobile-sdk_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
                                public static final class ApplicantStatus extends Navigate {
                                    @NotNull
                                    public static final Parcelable.Creator<ApplicantStatus> CREATOR = new Creator();
                                    @NotNull
                                    public static final ApplicantStatus INSTANCE = new ApplicantStatus();

                                    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
                                    public static final class Creator implements Parcelable.Creator<ApplicantStatus> {
                                        @NotNull
                                        public final ApplicantStatus createFromParcel(@NotNull Parcel parcel) {
                                            parcel.readInt();
                                            return ApplicantStatus.INSTANCE;
                                        }

                                        @NotNull
                                        public final ApplicantStatus[] newArray(int i10) {
                                            return new ApplicantStatus[i10];
                                        }
                                    }

                                    private ApplicantStatus() {
                                        super((c) null, 1, (DefaultConstructorMarker) null);
                                    }

                                    public int describeContents() {
                                        return 0;
                                    }

                                    public void writeToParcel(@NotNull Parcel parcel, int i10) {
                                        parcel.writeInt(1);
                                    }
                                }

                                @Metadata(bv = {}, d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0015\u0010\u0016J\t\u0010\u0003\u001a\u00020\u0002HÖ\u0001J\t\u0010\u0005\u001a\u00020\u0004HÖ\u0001J\u0013\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006HÖ\u0003J\t\u0010\n\u001a\u00020\u0004HÖ\u0001J\u0019\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u0004HÖ\u0001R\u0017\u0010\u0011\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0017"}, d2 = {"Lcom/sumsub/sns/presentation/screen/SNSAppViewModel$Event$Navigate$ConfirmEmail;", "Lcom/sumsub/sns/presentation/screen/SNSAppViewModel$Event$Navigate;", "", "toString", "", "hashCode", "", "other", "", "equals", "describeContents", "Landroid/os/Parcel;", "parcel", "flags", "", "writeToParcel", "Lcom/sumsub/sns/core/data/model/Document;", "doc", "Lcom/sumsub/sns/core/data/model/Document;", "getDoc", "()Lcom/sumsub/sns/core/data/model/Document;", "<init>", "(Lcom/sumsub/sns/core/data/model/Document;)V", "idensic-mobile-sdk_release"}, k = 1, mv = {1, 7, 1})
                                public static final class ConfirmEmail extends Navigate {
                                    @NotNull
                                    public static final Parcelable.Creator<ConfirmEmail> CREATOR = new Creator();
                                    @NotNull
                                    private final Document doc;

                                    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
                                    public static final class Creator implements Parcelable.Creator<ConfirmEmail> {
                                        @NotNull
                                        public final ConfirmEmail createFromParcel(@NotNull Parcel parcel) {
                                            return new ConfirmEmail((Document) parcel.readParcelable(ConfirmEmail.class.getClassLoader()));
                                        }

                                        @NotNull
                                        public final ConfirmEmail[] newArray(int i10) {
                                            return new ConfirmEmail[i10];
                                        }
                                    }

                                    public ConfirmEmail(@NotNull Document document) {
                                        super(new c(document.getType().c(), SNSIntroHelper.Companion.IntroScene.CONFIRMATION.getSceneName(), (String) null, false, 12, (DefaultConstructorMarker) null), (DefaultConstructorMarker) null);
                                        this.doc = document;
                                    }

                                    public int describeContents() {
                                        return 0;
                                    }

                                    public boolean equals(Object obj) {
                                        if (this == obj) {
                                            return true;
                                        }
                                        return (obj instanceof ConfirmEmail) && Intrinsics.a(this.doc, ((ConfirmEmail) obj).doc);
                                    }

                                    public int hashCode() {
                                        return this.doc.hashCode();
                                    }

                                    @NotNull
                                    public String toString() {
                                        return "ConfirmEmail(doc=" + this.doc + ')';
                                    }

                                    public void writeToParcel(@NotNull Parcel parcel, int i10) {
                                        parcel.writeParcelable(this.doc, i10);
                                    }
                                }

                                @Metadata(bv = {}, d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0015\u0010\u0016J\t\u0010\u0003\u001a\u00020\u0002HÖ\u0001J\t\u0010\u0005\u001a\u00020\u0004HÖ\u0001J\u0013\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006HÖ\u0003J\t\u0010\n\u001a\u00020\u0004HÖ\u0001J\u0019\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u0004HÖ\u0001R\u0017\u0010\u0011\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0017"}, d2 = {"Lcom/sumsub/sns/presentation/screen/SNSAppViewModel$Event$Navigate$ConfirmPhone;", "Lcom/sumsub/sns/presentation/screen/SNSAppViewModel$Event$Navigate;", "", "toString", "", "hashCode", "", "other", "", "equals", "describeContents", "Landroid/os/Parcel;", "parcel", "flags", "", "writeToParcel", "Lcom/sumsub/sns/core/data/model/Document;", "doc", "Lcom/sumsub/sns/core/data/model/Document;", "getDoc", "()Lcom/sumsub/sns/core/data/model/Document;", "<init>", "(Lcom/sumsub/sns/core/data/model/Document;)V", "idensic-mobile-sdk_release"}, k = 1, mv = {1, 7, 1})
                                public static final class ConfirmPhone extends Navigate {
                                    @NotNull
                                    public static final Parcelable.Creator<ConfirmPhone> CREATOR = new Creator();
                                    @NotNull
                                    private final Document doc;

                                    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
                                    public static final class Creator implements Parcelable.Creator<ConfirmPhone> {
                                        @NotNull
                                        public final ConfirmPhone createFromParcel(@NotNull Parcel parcel) {
                                            return new ConfirmPhone((Document) parcel.readParcelable(ConfirmPhone.class.getClassLoader()));
                                        }

                                        @NotNull
                                        public final ConfirmPhone[] newArray(int i10) {
                                            return new ConfirmPhone[i10];
                                        }
                                    }

                                    public ConfirmPhone(@NotNull Document document) {
                                        super(new c(document.getType().c(), SNSIntroHelper.Companion.IntroScene.CONFIRMATION.getSceneName(), (String) null, false, 12, (DefaultConstructorMarker) null), (DefaultConstructorMarker) null);
                                        this.doc = document;
                                    }

                                    public int describeContents() {
                                        return 0;
                                    }

                                    public boolean equals(Object obj) {
                                        if (this == obj) {
                                            return true;
                                        }
                                        return (obj instanceof ConfirmPhone) && Intrinsics.a(this.doc, ((ConfirmPhone) obj).doc);
                                    }

                                    public int hashCode() {
                                        return this.doc.hashCode();
                                    }

                                    @NotNull
                                    public String toString() {
                                        return "ConfirmPhone(doc=" + this.doc + ')';
                                    }

                                    public void writeToParcel(@NotNull Parcel parcel, int i10) {
                                        parcel.writeParcelable(this.doc, i10);
                                    }
                                }

                                @Metadata(bv = {}, d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0015\u0010\u0016J\t\u0010\u0003\u001a\u00020\u0002HÖ\u0001J\t\u0010\u0005\u001a\u00020\u0004HÖ\u0001J\u0013\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006HÖ\u0003J\t\u0010\n\u001a\u00020\u0004HÖ\u0001J\u0019\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u0004HÖ\u0001R\u0017\u0010\u0011\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0017"}, d2 = {"Lcom/sumsub/sns/presentation/screen/SNSAppViewModel$Event$Navigate$Ekyc;", "Lcom/sumsub/sns/presentation/screen/SNSAppViewModel$Event$Navigate;", "", "toString", "", "hashCode", "", "other", "", "equals", "describeContents", "Landroid/os/Parcel;", "parcel", "flags", "", "writeToParcel", "Lcom/sumsub/sns/core/data/model/Document;", "doc", "Lcom/sumsub/sns/core/data/model/Document;", "getDoc", "()Lcom/sumsub/sns/core/data/model/Document;", "<init>", "(Lcom/sumsub/sns/core/data/model/Document;)V", "idensic-mobile-sdk_release"}, k = 1, mv = {1, 7, 1})
                                public static final class Ekyc extends Navigate {
                                    @NotNull
                                    public static final Parcelable.Creator<Ekyc> CREATOR = new Creator();
                                    @NotNull
                                    private final Document doc;

                                    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
                                    public static final class Creator implements Parcelable.Creator<Ekyc> {
                                        @NotNull
                                        public final Ekyc createFromParcel(@NotNull Parcel parcel) {
                                            return new Ekyc((Document) parcel.readParcelable(Ekyc.class.getClassLoader()));
                                        }

                                        @NotNull
                                        public final Ekyc[] newArray(int i10) {
                                            return new Ekyc[i10];
                                        }
                                    }

                                    public Ekyc(@NotNull Document document) {
                                        super(new c(document.getType().c(), SNSIntroHelper.Companion.IntroScene.EKYC.getSceneName(), (String) null, false, 12, (DefaultConstructorMarker) null), (DefaultConstructorMarker) null);
                                        this.doc = document;
                                    }

                                    public int describeContents() {
                                        return 0;
                                    }

                                    public boolean equals(Object obj) {
                                        if (this == obj) {
                                            return true;
                                        }
                                        return (obj instanceof Ekyc) && Intrinsics.a(this.doc, ((Ekyc) obj).doc);
                                    }

                                    @NotNull
                                    public final Document getDoc() {
                                        return this.doc;
                                    }

                                    public int hashCode() {
                                        return this.doc.hashCode();
                                    }

                                    @NotNull
                                    public String toString() {
                                        return "Ekyc(doc=" + this.doc + ')';
                                    }

                                    public void writeToParcel(@NotNull Parcel parcel, int i10) {
                                        parcel.writeParcelable(this.doc, i10);
                                    }
                                }

                                @Metadata(bv = {}, d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0015\u0010\u0016J\t\u0010\u0003\u001a\u00020\u0002HÖ\u0001J\t\u0010\u0005\u001a\u00020\u0004HÖ\u0001J\u0013\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006HÖ\u0003J\t\u0010\n\u001a\u00020\u0004HÖ\u0001J\u0019\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u0004HÖ\u0001R\u0017\u0010\u0011\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0017"}, d2 = {"Lcom/sumsub/sns/presentation/screen/SNSAppViewModel$Event$Navigate$Geolocation;", "Lcom/sumsub/sns/presentation/screen/SNSAppViewModel$Event$Navigate;", "", "toString", "", "hashCode", "", "other", "", "equals", "describeContents", "Landroid/os/Parcel;", "parcel", "flags", "", "writeToParcel", "Lcom/sumsub/sns/core/data/model/Document;", "doc", "Lcom/sumsub/sns/core/data/model/Document;", "getDoc", "()Lcom/sumsub/sns/core/data/model/Document;", "<init>", "(Lcom/sumsub/sns/core/data/model/Document;)V", "idensic-mobile-sdk_release"}, k = 1, mv = {1, 7, 1})
                                public static final class Geolocation extends Navigate {
                                    @NotNull
                                    public static final Parcelable.Creator<Geolocation> CREATOR = new Creator();
                                    @NotNull
                                    private final Document doc;

                                    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
                                    public static final class Creator implements Parcelable.Creator<Geolocation> {
                                        @NotNull
                                        public final Geolocation createFromParcel(@NotNull Parcel parcel) {
                                            return new Geolocation((Document) parcel.readParcelable(Geolocation.class.getClassLoader()));
                                        }

                                        @NotNull
                                        public final Geolocation[] newArray(int i10) {
                                            return new Geolocation[i10];
                                        }
                                    }

                                    public Geolocation(@NotNull Document document) {
                                        super(new c(document.getType().c(), SNSIntroHelper.Companion.IntroScene.GEO.getSceneName(), (String) null, false, 12, (DefaultConstructorMarker) null), (DefaultConstructorMarker) null);
                                        this.doc = document;
                                    }

                                    public int describeContents() {
                                        return 0;
                                    }

                                    public boolean equals(Object obj) {
                                        if (this == obj) {
                                            return true;
                                        }
                                        return (obj instanceof Geolocation) && Intrinsics.a(this.doc, ((Geolocation) obj).doc);
                                    }

                                    @NotNull
                                    public final Document getDoc() {
                                        return this.doc;
                                    }

                                    public int hashCode() {
                                        return this.doc.hashCode();
                                    }

                                    @NotNull
                                    public String toString() {
                                        return "Geolocation(doc=" + this.doc + ')';
                                    }

                                    public void writeToParcel(@NotNull Parcel parcel, int i10) {
                                        parcel.writeParcelable(this.doc, i10);
                                    }
                                }

                                @Metadata(bv = {}, d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0015\u0010\u0016J\t\u0010\u0003\u001a\u00020\u0002HÖ\u0001J\t\u0010\u0005\u001a\u00020\u0004HÖ\u0001J\u0013\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006HÖ\u0003J\t\u0010\n\u001a\u00020\u0004HÖ\u0001J\u0019\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u0004HÖ\u0001R\u0017\u0010\u0011\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0017"}, d2 = {"Lcom/sumsub/sns/presentation/screen/SNSAppViewModel$Event$Navigate$Liveness;", "Lcom/sumsub/sns/presentation/screen/SNSAppViewModel$Event$Navigate;", "", "toString", "", "hashCode", "", "other", "", "equals", "describeContents", "Landroid/os/Parcel;", "parcel", "flags", "", "writeToParcel", "Lcom/sumsub/sns/core/data/model/Document;", "doc", "Lcom/sumsub/sns/core/data/model/Document;", "getDoc", "()Lcom/sumsub/sns/core/data/model/Document;", "<init>", "(Lcom/sumsub/sns/core/data/model/Document;)V", "idensic-mobile-sdk_release"}, k = 1, mv = {1, 7, 1})
                                public static final class Liveness extends Navigate {
                                    @NotNull
                                    public static final Parcelable.Creator<Liveness> CREATOR = new Creator();
                                    @NotNull
                                    private final Document doc;

                                    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
                                    public static final class Creator implements Parcelable.Creator<Liveness> {
                                        @NotNull
                                        public final Liveness createFromParcel(@NotNull Parcel parcel) {
                                            return new Liveness((Document) parcel.readParcelable(Liveness.class.getClassLoader()));
                                        }

                                        @NotNull
                                        public final Liveness[] newArray(int i10) {
                                            return new Liveness[i10];
                                        }
                                    }

                                    public Liveness(@NotNull Document document) {
                                        super(new c(document.getType().c(), SNSIntroHelper.Companion.IntroScene.FACESCAN.getSceneName(), (String) null, false, 12, (DefaultConstructorMarker) null), (DefaultConstructorMarker) null);
                                        this.doc = document;
                                    }

                                    public int describeContents() {
                                        return 0;
                                    }

                                    public boolean equals(Object obj) {
                                        if (this == obj) {
                                            return true;
                                        }
                                        return (obj instanceof Liveness) && Intrinsics.a(this.doc, ((Liveness) obj).doc);
                                    }

                                    @NotNull
                                    public final Document getDoc() {
                                        return this.doc;
                                    }

                                    public int hashCode() {
                                        return this.doc.hashCode();
                                    }

                                    @NotNull
                                    public String toString() {
                                        return "Liveness(doc=" + this.doc + ')';
                                    }

                                    public void writeToParcel(@NotNull Parcel parcel, int i10) {
                                        parcel.writeParcelable(this.doc, i10);
                                    }
                                }

                                @Metadata(bv = {}, d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0015\u0010\u0016J\t\u0010\u0003\u001a\u00020\u0002HÖ\u0001J\t\u0010\u0005\u001a\u00020\u0004HÖ\u0001J\u0013\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006HÖ\u0003J\t\u0010\n\u001a\u00020\u0004HÖ\u0001J\u0019\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u0004HÖ\u0001R\u0017\u0010\u0011\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0017"}, d2 = {"Lcom/sumsub/sns/presentation/screen/SNSAppViewModel$Event$Navigate$PreviewIdentity;", "Lcom/sumsub/sns/presentation/screen/SNSAppViewModel$Event$Navigate;", "", "toString", "", "hashCode", "", "other", "", "equals", "describeContents", "Landroid/os/Parcel;", "parcel", "flags", "", "writeToParcel", "Lcom/sumsub/sns/core/data/model/Document;", "doc", "Lcom/sumsub/sns/core/data/model/Document;", "getDoc", "()Lcom/sumsub/sns/core/data/model/Document;", "<init>", "(Lcom/sumsub/sns/core/data/model/Document;)V", "idensic-mobile-sdk_release"}, k = 1, mv = {1, 7, 1})
                                public static final class PreviewIdentity extends Navigate {
                                    @NotNull
                                    public static final Parcelable.Creator<PreviewIdentity> CREATOR = new Creator();
                                    @NotNull
                                    private final Document doc;

                                    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
                                    public static final class Creator implements Parcelable.Creator<PreviewIdentity> {
                                        @NotNull
                                        public final PreviewIdentity createFromParcel(@NotNull Parcel parcel) {
                                            return new PreviewIdentity((Document) parcel.readParcelable(PreviewIdentity.class.getClassLoader()));
                                        }

                                        @NotNull
                                        public final PreviewIdentity[] newArray(int i10) {
                                            return new PreviewIdentity[i10];
                                        }
                                    }

                                    public PreviewIdentity(@NotNull Document document) {
                                        super((c) null, 1, (DefaultConstructorMarker) null);
                                        this.doc = document;
                                    }

                                    public int describeContents() {
                                        return 0;
                                    }

                                    public boolean equals(Object obj) {
                                        if (this == obj) {
                                            return true;
                                        }
                                        return (obj instanceof PreviewIdentity) && Intrinsics.a(this.doc, ((PreviewIdentity) obj).doc);
                                    }

                                    @NotNull
                                    public final Document getDoc() {
                                        return this.doc;
                                    }

                                    public int hashCode() {
                                        return this.doc.hashCode();
                                    }

                                    @NotNull
                                    public String toString() {
                                        return "PreviewIdentity(doc=" + this.doc + ')';
                                    }

                                    public void writeToParcel(@NotNull Parcel parcel, int i10) {
                                        parcel.writeParcelable(this.doc, i10);
                                    }
                                }

                                @Metadata(bv = {}, d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0015\u0010\u0016J\t\u0010\u0003\u001a\u00020\u0002HÖ\u0001J\t\u0010\u0005\u001a\u00020\u0004HÖ\u0001J\u0013\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006HÖ\u0003J\t\u0010\n\u001a\u00020\u0004HÖ\u0001J\u0019\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u0004HÖ\u0001R\u0017\u0010\u0011\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0017"}, d2 = {"Lcom/sumsub/sns/presentation/screen/SNSAppViewModel$Event$Navigate$PreviewPhotoSelfie;", "Lcom/sumsub/sns/presentation/screen/SNSAppViewModel$Event$Navigate;", "", "toString", "", "hashCode", "", "other", "", "equals", "describeContents", "Landroid/os/Parcel;", "parcel", "flags", "", "writeToParcel", "Lcom/sumsub/sns/core/data/model/Document;", "doc", "Lcom/sumsub/sns/core/data/model/Document;", "getDoc", "()Lcom/sumsub/sns/core/data/model/Document;", "<init>", "(Lcom/sumsub/sns/core/data/model/Document;)V", "idensic-mobile-sdk_release"}, k = 1, mv = {1, 7, 1})
                                public static final class PreviewPhotoSelfie extends Navigate {
                                    @NotNull
                                    public static final Parcelable.Creator<PreviewPhotoSelfie> CREATOR = new Creator();
                                    @NotNull
                                    private final Document doc;

                                    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
                                    public static final class Creator implements Parcelable.Creator<PreviewPhotoSelfie> {
                                        @NotNull
                                        public final PreviewPhotoSelfie createFromParcel(@NotNull Parcel parcel) {
                                            return new PreviewPhotoSelfie((Document) parcel.readParcelable(PreviewPhotoSelfie.class.getClassLoader()));
                                        }

                                        @NotNull
                                        public final PreviewPhotoSelfie[] newArray(int i10) {
                                            return new PreviewPhotoSelfie[i10];
                                        }
                                    }

                                    public PreviewPhotoSelfie(@NotNull Document document) {
                                        super(new c(document.getType().c(), SNSIntroHelper.Companion.IntroScene.PORTRAIT_SELFIE.getSceneName(), (String) null, false, 12, (DefaultConstructorMarker) null), (DefaultConstructorMarker) null);
                                        this.doc = document;
                                    }

                                    public int describeContents() {
                                        return 0;
                                    }

                                    public boolean equals(Object obj) {
                                        if (this == obj) {
                                            return true;
                                        }
                                        return (obj instanceof PreviewPhotoSelfie) && Intrinsics.a(this.doc, ((PreviewPhotoSelfie) obj).doc);
                                    }

                                    @NotNull
                                    public final Document getDoc() {
                                        return this.doc;
                                    }

                                    public int hashCode() {
                                        return this.doc.hashCode();
                                    }

                                    @NotNull
                                    public String toString() {
                                        return "PreviewPhotoSelfie(doc=" + this.doc + ')';
                                    }

                                    public void writeToParcel(@NotNull Parcel parcel, int i10) {
                                        parcel.writeParcelable(this.doc, i10);
                                    }
                                }

                                @Metadata(bv = {}, d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0015\u0010\u0016J\t\u0010\u0003\u001a\u00020\u0002HÖ\u0001J\t\u0010\u0005\u001a\u00020\u0004HÖ\u0001J\u0013\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006HÖ\u0003J\t\u0010\n\u001a\u00020\u0004HÖ\u0001J\u0019\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u0004HÖ\u0001R\u0017\u0010\u0011\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0017"}, d2 = {"Lcom/sumsub/sns/presentation/screen/SNSAppViewModel$Event$Navigate$PreviewSelfieWithDocument;", "Lcom/sumsub/sns/presentation/screen/SNSAppViewModel$Event$Navigate;", "", "toString", "", "hashCode", "", "other", "", "equals", "describeContents", "Landroid/os/Parcel;", "parcel", "flags", "", "writeToParcel", "Lcom/sumsub/sns/core/data/model/Document;", "doc", "Lcom/sumsub/sns/core/data/model/Document;", "getDoc", "()Lcom/sumsub/sns/core/data/model/Document;", "<init>", "(Lcom/sumsub/sns/core/data/model/Document;)V", "idensic-mobile-sdk_release"}, k = 1, mv = {1, 7, 1})
                                public static final class PreviewSelfieWithDocument extends Navigate {
                                    @NotNull
                                    public static final Parcelable.Creator<PreviewSelfieWithDocument> CREATOR = new Creator();
                                    @NotNull
                                    private final Document doc;

                                    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
                                    public static final class Creator implements Parcelable.Creator<PreviewSelfieWithDocument> {
                                        @NotNull
                                        public final PreviewSelfieWithDocument createFromParcel(@NotNull Parcel parcel) {
                                            return new PreviewSelfieWithDocument((Document) parcel.readParcelable(PreviewSelfieWithDocument.class.getClassLoader()));
                                        }

                                        @NotNull
                                        public final PreviewSelfieWithDocument[] newArray(int i10) {
                                            return new PreviewSelfieWithDocument[i10];
                                        }
                                    }

                                    public PreviewSelfieWithDocument(@NotNull Document document) {
                                        super(new c(document.getType().c(), SNSIntroHelper.Companion.IntroScene.PHOTOSELFIE.getSceneName(), (String) null, false, 12, (DefaultConstructorMarker) null), (DefaultConstructorMarker) null);
                                        this.doc = document;
                                    }

                                    public int describeContents() {
                                        return 0;
                                    }

                                    public boolean equals(Object obj) {
                                        if (this == obj) {
                                            return true;
                                        }
                                        return (obj instanceof PreviewSelfieWithDocument) && Intrinsics.a(this.doc, ((PreviewSelfieWithDocument) obj).doc);
                                    }

                                    @NotNull
                                    public final Document getDoc() {
                                        return this.doc;
                                    }

                                    public int hashCode() {
                                        return this.doc.hashCode();
                                    }

                                    @NotNull
                                    public String toString() {
                                        return "PreviewSelfieWithDocument(doc=" + this.doc + ')';
                                    }

                                    public void writeToParcel(@NotNull Parcel parcel, int i10) {
                                        parcel.writeParcelable(this.doc, i10);
                                    }
                                }

                                @Metadata(bv = {}, d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0015\u0010\u0016J\t\u0010\u0003\u001a\u00020\u0002HÖ\u0001J\t\u0010\u0005\u001a\u00020\u0004HÖ\u0001J\u0013\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006HÖ\u0003J\t\u0010\n\u001a\u00020\u0004HÖ\u0001J\u0019\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u0004HÖ\u0001R\u0017\u0010\u0011\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0017"}, d2 = {"Lcom/sumsub/sns/presentation/screen/SNSAppViewModel$Event$Navigate$PreviewVideoSelfie;", "Lcom/sumsub/sns/presentation/screen/SNSAppViewModel$Event$Navigate;", "", "toString", "", "hashCode", "", "other", "", "equals", "describeContents", "Landroid/os/Parcel;", "parcel", "flags", "", "writeToParcel", "Lcom/sumsub/sns/core/data/model/Document;", "doc", "Lcom/sumsub/sns/core/data/model/Document;", "getDoc", "()Lcom/sumsub/sns/core/data/model/Document;", "<init>", "(Lcom/sumsub/sns/core/data/model/Document;)V", "idensic-mobile-sdk_release"}, k = 1, mv = {1, 7, 1})
                                public static final class PreviewVideoSelfie extends Navigate {
                                    @NotNull
                                    public static final Parcelable.Creator<PreviewVideoSelfie> CREATOR = new Creator();
                                    @NotNull
                                    private final Document doc;

                                    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
                                    public static final class Creator implements Parcelable.Creator<PreviewVideoSelfie> {
                                        @NotNull
                                        public final PreviewVideoSelfie createFromParcel(@NotNull Parcel parcel) {
                                            return new PreviewVideoSelfie((Document) parcel.readParcelable(PreviewVideoSelfie.class.getClassLoader()));
                                        }

                                        @NotNull
                                        public final PreviewVideoSelfie[] newArray(int i10) {
                                            return new PreviewVideoSelfie[i10];
                                        }
                                    }

                                    public PreviewVideoSelfie(@NotNull Document document) {
                                        super(new c(document.getType().c(), SNSIntroHelper.Companion.IntroScene.VIDEOSELFIE.getSceneName(), (String) null, false, 12, (DefaultConstructorMarker) null), (DefaultConstructorMarker) null);
                                        this.doc = document;
                                    }

                                    public int describeContents() {
                                        return 0;
                                    }

                                    public boolean equals(Object obj) {
                                        if (this == obj) {
                                            return true;
                                        }
                                        return (obj instanceof PreviewVideoSelfie) && Intrinsics.a(this.doc, ((PreviewVideoSelfie) obj).doc);
                                    }

                                    @NotNull
                                    public final Document getDoc() {
                                        return this.doc;
                                    }

                                    public int hashCode() {
                                        return this.doc.hashCode();
                                    }

                                    @NotNull
                                    public String toString() {
                                        return "PreviewVideoSelfie(doc=" + this.doc + ')';
                                    }

                                    public void writeToParcel(@NotNull Parcel parcel, int i10) {
                                        parcel.writeParcelable(this.doc, i10);
                                    }
                                }

                                @Metadata(bv = {}, d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0015\u0010\u0016J\t\u0010\u0003\u001a\u00020\u0002HÖ\u0001J\t\u0010\u0005\u001a\u00020\u0004HÖ\u0001J\u0013\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006HÖ\u0003J\t\u0010\n\u001a\u00020\u0004HÖ\u0001J\u0019\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u0004HÖ\u0001R\u0017\u0010\u0011\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0017"}, d2 = {"Lcom/sumsub/sns/presentation/screen/SNSAppViewModel$Event$Navigate$ProofOfAddress;", "Lcom/sumsub/sns/presentation/screen/SNSAppViewModel$Event$Navigate;", "", "toString", "", "hashCode", "", "other", "", "equals", "describeContents", "Landroid/os/Parcel;", "parcel", "flags", "", "writeToParcel", "Lcom/sumsub/sns/core/data/model/Document;", "doc", "Lcom/sumsub/sns/core/data/model/Document;", "getDoc", "()Lcom/sumsub/sns/core/data/model/Document;", "<init>", "(Lcom/sumsub/sns/core/data/model/Document;)V", "idensic-mobile-sdk_release"}, k = 1, mv = {1, 7, 1})
                                public static final class ProofOfAddress extends Navigate {
                                    @NotNull
                                    public static final Parcelable.Creator<ProofOfAddress> CREATOR = new Creator();
                                    @NotNull
                                    private final Document doc;

                                    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
                                    public static final class Creator implements Parcelable.Creator<ProofOfAddress> {
                                        @NotNull
                                        public final ProofOfAddress createFromParcel(@NotNull Parcel parcel) {
                                            return new ProofOfAddress((Document) parcel.readParcelable(ProofOfAddress.class.getClassLoader()));
                                        }

                                        @NotNull
                                        public final ProofOfAddress[] newArray(int i10) {
                                            return new ProofOfAddress[i10];
                                        }
                                    }

                                    public ProofOfAddress(@NotNull Document document) {
                                        super(new c(document.getType().c(), SNSIntroHelper.Companion.IntroScene.SCAN_FRONTSIDE.getSceneName(), (String) null, false, 12, (DefaultConstructorMarker) null), (DefaultConstructorMarker) null);
                                        this.doc = document;
                                    }

                                    public int describeContents() {
                                        return 0;
                                    }

                                    public boolean equals(Object obj) {
                                        if (this == obj) {
                                            return true;
                                        }
                                        return (obj instanceof ProofOfAddress) && Intrinsics.a(this.doc, ((ProofOfAddress) obj).doc);
                                    }

                                    @NotNull
                                    public final Document getDoc() {
                                        return this.doc;
                                    }

                                    public int hashCode() {
                                        return this.doc.hashCode();
                                    }

                                    @NotNull
                                    public String toString() {
                                        return "ProofOfAddress(doc=" + this.doc + ')';
                                    }

                                    public void writeToParcel(@NotNull Parcel parcel, int i10) {
                                        parcel.writeParcelable(this.doc, i10);
                                    }
                                }

                                @Metadata(bv = {}, d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0015\u0010\u0016J\t\u0010\u0003\u001a\u00020\u0002HÖ\u0001J\t\u0010\u0005\u001a\u00020\u0004HÖ\u0001J\u0013\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006HÖ\u0003J\t\u0010\n\u001a\u00020\u0004HÖ\u0001J\u0019\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u0004HÖ\u0001R\u0017\u0010\u0011\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0017"}, d2 = {"Lcom/sumsub/sns/presentation/screen/SNSAppViewModel$Event$Navigate$Questionnaire;", "Lcom/sumsub/sns/presentation/screen/SNSAppViewModel$Event$Navigate;", "", "toString", "", "hashCode", "", "other", "", "equals", "describeContents", "Landroid/os/Parcel;", "parcel", "flags", "", "writeToParcel", "Lcom/sumsub/sns/core/data/model/Document;", "doc", "Lcom/sumsub/sns/core/data/model/Document;", "getDoc", "()Lcom/sumsub/sns/core/data/model/Document;", "<init>", "(Lcom/sumsub/sns/core/data/model/Document;)V", "idensic-mobile-sdk_release"}, k = 1, mv = {1, 7, 1})
                                public static final class Questionnaire extends Navigate {
                                    @NotNull
                                    public static final Parcelable.Creator<Questionnaire> CREATOR = new Creator();
                                    @NotNull
                                    private final Document doc;

                                    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
                                    public static final class Creator implements Parcelable.Creator<Questionnaire> {
                                        @NotNull
                                        public final Questionnaire createFromParcel(@NotNull Parcel parcel) {
                                            return new Questionnaire((Document) parcel.readParcelable(Questionnaire.class.getClassLoader()));
                                        }

                                        @NotNull
                                        public final Questionnaire[] newArray(int i10) {
                                            return new Questionnaire[i10];
                                        }
                                    }

                                    public Questionnaire(@NotNull Document document) {
                                        super(new c(document.getType().c(), SNSIntroHelper.Companion.IntroScene.QUESTIONNAIRE.getSceneName(), (String) null, false, 12, (DefaultConstructorMarker) null), (DefaultConstructorMarker) null);
                                        this.doc = document;
                                    }

                                    public int describeContents() {
                                        return 0;
                                    }

                                    public boolean equals(Object obj) {
                                        if (this == obj) {
                                            return true;
                                        }
                                        return (obj instanceof Questionnaire) && Intrinsics.a(this.doc, ((Questionnaire) obj).doc);
                                    }

                                    public int hashCode() {
                                        return this.doc.hashCode();
                                    }

                                    @NotNull
                                    public String toString() {
                                        return "Questionnaire(doc=" + this.doc + ')';
                                    }

                                    public void writeToParcel(@NotNull Parcel parcel, int i10) {
                                        parcel.writeParcelable(this.doc, i10);
                                    }
                                }

                                @Metadata(bv = {}, d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\b\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010¢\u0006\u0004\b\u0016\u0010\u0017J\t\u0010\u0003\u001a\u00020\u0002HÖ\u0001J\t\u0010\u0005\u001a\u00020\u0004HÖ\u0001J\u0013\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006HÖ\u0003J\t\u0010\n\u001a\u00020\u0004HÖ\u0001J\u0019\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u0004HÖ\u0001R\u001d\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u00108\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0018"}, d2 = {"Lcom/sumsub/sns/presentation/screen/SNSAppViewModel$Event$Navigate$VideoIdent;", "Lcom/sumsub/sns/presentation/screen/SNSAppViewModel$Event$Navigate;", "", "toString", "", "hashCode", "", "other", "", "equals", "describeContents", "Landroid/os/Parcel;", "parcel", "flags", "", "writeToParcel", "", "Lcom/sumsub/sns/core/data/model/Document;", "docs", "Ljava/util/List;", "getDocs", "()Ljava/util/List;", "<init>", "(Ljava/util/List;)V", "idensic-mobile-sdk_release"}, k = 1, mv = {1, 7, 1})
                                public static final class VideoIdent extends Navigate {
                                    @NotNull
                                    public static final Parcelable.Creator<VideoIdent> CREATOR = new Creator();
                                    @NotNull
                                    private final List<Document> docs;

                                    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
                                    public static final class Creator implements Parcelable.Creator<VideoIdent> {
                                        @NotNull
                                        public final VideoIdent createFromParcel(@NotNull Parcel parcel) {
                                            int readInt = parcel.readInt();
                                            ArrayList arrayList = new ArrayList(readInt);
                                            for (int i10 = 0; i10 != readInt; i10++) {
                                                arrayList.add(parcel.readParcelable(VideoIdent.class.getClassLoader()));
                                            }
                                            return new VideoIdent(arrayList);
                                        }

                                        @NotNull
                                        public final VideoIdent[] newArray(int i10) {
                                            return new VideoIdent[i10];
                                        }
                                    }

                                    public VideoIdent(@NotNull List<Document> list) {
                                        super(new c("VIDEO_IDENT", SNSIntroHelper.Companion.IntroScene.VIDEO_IDENT.getSceneName(), (String) null, false, 12, (DefaultConstructorMarker) null), (DefaultConstructorMarker) null);
                                        this.docs = list;
                                    }

                                    public int describeContents() {
                                        return 0;
                                    }

                                    public boolean equals(Object obj) {
                                        if (this == obj) {
                                            return true;
                                        }
                                        return (obj instanceof VideoIdent) && Intrinsics.a(this.docs, ((VideoIdent) obj).docs);
                                    }

                                    @NotNull
                                    public final List<Document> getDocs() {
                                        return this.docs;
                                    }

                                    public int hashCode() {
                                        return this.docs.hashCode();
                                    }

                                    @NotNull
                                    public String toString() {
                                        return "VideoIdent(docs=" + this.docs + ')';
                                    }

                                    public void writeToParcel(@NotNull Parcel parcel, int i10) {
                                        List<Document> list = this.docs;
                                        parcel.writeInt(list.size());
                                        for (Document writeParcelable : list) {
                                            parcel.writeParcelable(writeParcelable, i10);
                                        }
                                    }
                                }

                                private Navigate(c cVar) {
                                    this.introParams = cVar;
                                }

                                public /* synthetic */ Navigate(c cVar, DefaultConstructorMarker defaultConstructorMarker) {
                                    this(cVar);
                                }

                                public final c getIntroParams() {
                                    return this.introParams;
                                }

                                public final void setIntroParams(c cVar) {
                                    this.introParams = cVar;
                                }

                                /* JADX INFO: this call moved to the top of the method (can break code semantics) */
                                public /* synthetic */ Navigate(c cVar, int i10, DefaultConstructorMarker defaultConstructorMarker) {
                                    this((i10 & 1) != 0 ? null : cVar, (DefaultConstructorMarker) null);
                                }
                            }

                            @Metadata(bv = {}, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u000f\u0010\u0010J\t\u0010\u0003\u001a\u00020\u0002HÖ\u0001J\t\u0010\u0005\u001a\u00020\u0004HÖ\u0001J\u0013\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006HÖ\u0003R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e¨\u0006\u0011"}, d2 = {"Lcom/sumsub/sns/presentation/screen/SNSAppViewModel$Event$ShowInstructions;", "Lcom/sumsub/sns/presentation/screen/SNSAppViewModel$Event;", "", "toString", "", "hashCode", "", "other", "", "equals", "Lcom/sumsub/sns/core/presentation/intro/SNSIntroHelper$Companion$Instructions;", "instructions", "Lcom/sumsub/sns/core/presentation/intro/SNSIntroHelper$Companion$Instructions;", "getInstructions", "()Lcom/sumsub/sns/core/presentation/intro/SNSIntroHelper$Companion$Instructions;", "<init>", "(Lcom/sumsub/sns/core/presentation/intro/SNSIntroHelper$Companion$Instructions;)V", "idensic-mobile-sdk_release"}, k = 1, mv = {1, 7, 1})
                            public static final class ShowInstructions extends Event {
                                @NotNull
                                private final SNSIntroHelper.Companion.Instructions instructions;

                                public ShowInstructions(@NotNull SNSIntroHelper.Companion.Instructions instructions2) {
                                    this.instructions = instructions2;
                                }

                                public boolean equals(Object obj) {
                                    if (this == obj) {
                                        return true;
                                    }
                                    return (obj instanceof ShowInstructions) && Intrinsics.a(this.instructions, ((ShowInstructions) obj).instructions);
                                }

                                @NotNull
                                public final SNSIntroHelper.Companion.Instructions getInstructions() {
                                    return this.instructions;
                                }

                                public int hashCode() {
                                    return this.instructions.hashCode();
                                }

                                @NotNull
                                public String toString() {
                                    return "ShowInstructions(instructions=" + this.instructions + ')';
                                }
                            }

                            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/sumsub/sns/presentation/screen/SNSAppViewModel$Event$WaitingForLevelChange;", "Lcom/sumsub/sns/presentation/screen/SNSAppViewModel$Event;", "()V", "idensic-mobile-sdk_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
                            public static final class WaitingForLevelChange extends Event {
                                @NotNull
                                public static final WaitingForLevelChange INSTANCE = new WaitingForLevelChange();

                                private WaitingForLevelChange() {
                                }
                            }
                        }

                        @Metadata(bv = {}, d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\b\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0015\u001a\u00020\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\t\u0010\u0003\u001a\u00020\u0002HÖ\u0001J\t\u0010\u0005\u001a\u00020\u0004HÖ\u0001J\u0013\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006HÖ\u0003J\t\u0010\n\u001a\u00020\u0004HÖ\u0001J\u0019\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u0004HÖ\u0001R\u0017\u0010\u0011\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0015\u001a\u00020\u00018\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u001b"}, d2 = {"Lcom/sumsub/sns/presentation/screen/SNSAppViewModel$PendingInstructionsData;", "Landroid/os/Parcelable;", "", "toString", "", "hashCode", "", "other", "", "equals", "describeContents", "Landroid/os/Parcel;", "parcel", "flags", "", "writeToParcel", "Lcom/sumsub/sns/core/domain/model/c;", "introParams", "Lcom/sumsub/sns/core/domain/model/c;", "getIntroParams", "()Lcom/sumsub/sns/core/domain/model/c;", "payload", "Landroid/os/Parcelable;", "getPayload", "()Landroid/os/Parcelable;", "<init>", "(Lcom/sumsub/sns/core/domain/model/c;Landroid/os/Parcelable;)V", "idensic-mobile-sdk_release"}, k = 1, mv = {1, 7, 1})
                        public static final class PendingInstructionsData implements Parcelable {
                            @NotNull
                            public static final Parcelable.Creator<PendingInstructionsData> CREATOR = new Creator();
                            @NotNull
                            private final c introParams;
                            @NotNull
                            private final Parcelable payload;

                            @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
                            public static final class Creator implements Parcelable.Creator<PendingInstructionsData> {
                                @NotNull
                                public final PendingInstructionsData createFromParcel(@NotNull Parcel parcel) {
                                    return new PendingInstructionsData((c) parcel.readParcelable(PendingInstructionsData.class.getClassLoader()), parcel.readParcelable(PendingInstructionsData.class.getClassLoader()));
                                }

                                @NotNull
                                public final PendingInstructionsData[] newArray(int i10) {
                                    return new PendingInstructionsData[i10];
                                }
                            }

                            public PendingInstructionsData(@NotNull c cVar, @NotNull Parcelable parcelable) {
                                this.introParams = cVar;
                                this.payload = parcelable;
                            }

                            public int describeContents() {
                                return 0;
                            }

                            public boolean equals(Object obj) {
                                if (this == obj) {
                                    return true;
                                }
                                if (!(obj instanceof PendingInstructionsData)) {
                                    return false;
                                }
                                PendingInstructionsData pendingInstructionsData = (PendingInstructionsData) obj;
                                return Intrinsics.a(this.introParams, pendingInstructionsData.introParams) && Intrinsics.a(this.payload, pendingInstructionsData.payload);
                            }

                            @NotNull
                            public final c getIntroParams() {
                                return this.introParams;
                            }

                            @NotNull
                            public final Parcelable getPayload() {
                                return this.payload;
                            }

                            public int hashCode() {
                                return (this.introParams.hashCode() * 31) + this.payload.hashCode();
                            }

                            @NotNull
                            public String toString() {
                                return "PendingInstructionsData(introParams=" + this.introParams + ", payload=" + this.payload + ')';
                            }

                            public void writeToParcel(@NotNull Parcel parcel, int i10) {
                                parcel.writeParcelable(this.introParams, i10);
                                parcel.writeParcelable(this.payload, i10);
                            }
                        }

                        @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
                        public /* synthetic */ class WhenMappings {
                            public static final /* synthetic */ int[] $EnumSwitchMapping$0;
                            public static final /* synthetic */ int[] $EnumSwitchMapping$1;

                            static {
                                int[] iArr = new int[FlowType.values().length];
                                iArr[FlowType.Standalone.ordinal()] = 1;
                                iArr[FlowType.Actions.ordinal()] = 2;
                                iArr[FlowType.Module.ordinal()] = 3;
                                $EnumSwitchMapping$0 = iArr;
                                int[] iArr2 = new int[ReviewStatusType.values().length];
                                iArr2[ReviewStatusType.Pending.ordinal()] = 1;
                                iArr2[ReviewStatusType.Queued.ordinal()] = 2;
                                $EnumSwitchMapping$1 = iArr2;
                            }
                        }

                        static {
                            Class<SNSAppViewModel> cls = SNSAppViewModel.class;
                            $$delegatedProperties = new l[]{kotlin.jvm.internal.n0.f(new y(cls, "currentLevelName", "getCurrentLevelName()Ljava/lang/String;", 0)), kotlin.jvm.internal.n0.f(new y(cls, "isSDKPrepared", "isSDKPrepared()Z", 0)), kotlin.jvm.internal.n0.f(new y(cls, "verificationStarted", "getVerificationStarted()Z", 0)), kotlin.jvm.internal.n0.f(new y(cls, "pendingInstructionsData", "getPendingInstructionsData()Lcom/sumsub/sns/presentation/screen/SNSAppViewModel$PendingInstructionsData;", 0))};
                        }

                        public SNSAppViewModel(@NotNull n0 n0Var, @NotNull com.sumsub.sns.domain.f fVar, @NotNull e eVar, @NotNull a aVar, @NotNull com.sumsub.sns.core.data.source.settings.b bVar, @NotNull b bVar2, @NotNull com.sumsub.sns.core.data.source.extensions.a aVar2) {
                            super(aVar, bVar2);
                            boolean z10;
                            this.savedStateHandle = n0Var;
                            this.prepareSDKUseCase = fVar;
                            this.getApplicantDataAndUpdateStatusUseCase = eVar;
                            this.commonRepository = aVar;
                            this.settingsRepository = bVar;
                            this.dataRepository = bVar2;
                            this.extensionProvider = aVar2;
                            this.currentLevelName$delegate = new com.sumsub.sns.core.presentation.screen.base.a(n0Var, "KEY_CURRENT_LEVEL", null);
                            Boolean bool = Boolean.FALSE;
                            this.isSDKPrepared$delegate = new com.sumsub.sns.core.presentation.screen.base.a(n0Var, "KEY_SDK_PREPARED", bool);
                            Boolean bool2 = (Boolean) n0Var.e("video_ident_shown");
                            if (bool2 != null) {
                                z10 = bool2.booleanValue();
                            } else {
                                z10 = false;
                            }
                            this.videoIdentShown = z10;
                            this.verificationStarted$delegate = new com.sumsub.sns.core.presentation.screen.base.a(n0Var, "VERIFICATION_STARTED", bool);
                            x<Boolean> a10 = on.n0.a(bool);
                            this.progressState = a10;
                            x<Integer> a11 = on.n0.a(0);
                            this.internalProgressState = a11;
                            this.pendingInstructionsData$delegate = new com.sumsub.sns.core.presentation.screen.base.a(n0Var, "KEY_AFTER_INSTRUCTIONS_DATA", null);
                            this.shownInstructions = new LinkedHashSet();
                            f<Boolean> q10 = h.q(new SNSAppViewModel$special$$inlined$map$1(h.p(h.m(getViewModelInternalState(), a10, a11, new SNSAppViewModel$onProgress$1(this, (d<? super SNSAppViewModel$onProgress$1>) null)), SNSAppViewModel$onProgress$2.INSTANCE)));
                            this.onProgress = q10;
                            com.sumsub.sns.core.common.x.a(q10, v0.a(this), new AnonymousClass1(this, (d<? super AnonymousClass1>) null));
                            onLoad();
                        }

                        /* access modifiers changed from: private */
                        public final void cancelSlowConnectionJob() {
                            y1 y1Var = this.slowConnectionJob;
                            if (y1Var != null) {
                                y1.a.a(y1Var, (CancellationException) null, 1, (Object) null);
                            }
                            this.slowConnectionJob = null;
                            SNSViewModel.updateState$default(this, false, new SNSAppViewModel$cancelSlowConnectionJob$1((d<? super SNSAppViewModel$cancelSlowConnectionJob$1>) null), 1, (Object) null);
                        }

                        /* access modifiers changed from: private */
                        public final void cancelWaitForLevelChange() {
                            onLoadingInternalData(false);
                            if (this.waitForLevelChangeJob != null) {
                                wg.a.c(com.sumsub.log.a.f32454a, com.sumsub.log.c.a(this), "cancelWaitForLevelChange", (Throwable) null, 4, (Object) null);
                            }
                            y1 y1Var = this.waitForLevelChangeJob;
                            if (y1Var != null) {
                                y1.a.a(y1Var, (CancellationException) null, 1, (Object) null);
                            }
                            this.waitForLevelChangeJob = null;
                        }

                        /* access modifiers changed from: private */
                        public final void fireOnStartStep(Document document) {
                            setDocumentStarted(document);
                            com.sumsub.sns.core.analytics.b.f33346a.a(GlobalStatePayload.IdDocSetType, document.getType().c());
                            fireSNSEvent(new SNSEvent.SNSEventStepInitiated(this.settingsRepository.d(), document.getType().c()));
                        }

                        /* access modifiers changed from: private */
                        public final void fireOnStepCompleted(boolean z10) {
                            Document document = this.documentStarted;
                            if (document != null) {
                                setDocumentStarted((Document) null);
                                com.sumsub.sns.core.analytics.b.f33346a.a(GlobalStatePayload.IdDocSetType);
                                fireSNSEvent(new SNSEvent.SNSEventStepCompleted(this.settingsRepository.d(), document.getType().c(), z10));
                            }
                        }

                        /* access modifiers changed from: private */
                        public final void fireSNSEvent(SNSEvent sNSEvent) {
                            try {
                                SNSEventHandler eventHandler = SNSMobileSDK.INSTANCE.getEventHandler();
                                if (eventHandler != null) {
                                    eventHandler.onEvent(sNSEvent);
                                }
                            } catch (Throwable th2) {
                                com.sumsub.log.a aVar = com.sumsub.log.a.f32454a;
                                String a10 = com.sumsub.log.c.a(this);
                                aVar.e(a10, "Can't fire sns event " + sNSEvent, th2);
                            }
                        }

                        private final String getCurrentLevelName() {
                            return (String) this.currentLevelName$delegate.a(this, $$delegatedProperties[0]);
                        }

                        private final PendingInstructionsData getPendingInstructionsData() {
                            return (PendingInstructionsData) this.pendingInstructionsData$delegate.a(this, $$delegatedProperties[3]);
                        }

                        /* access modifiers changed from: private */
                        public final boolean getVerificationStarted() {
                            return ((Boolean) this.verificationStarted$delegate.a(this, $$delegatedProperties[2])).booleanValue();
                        }

                        /* access modifiers changed from: private */
                        /* JADX WARNING: Removed duplicated region for block: B:12:0x003a  */
                        /* JADX WARNING: Removed duplicated region for block: B:21:0x0068  */
                        /* JADX WARNING: Removed duplicated region for block: B:26:0x007f  */
                        /* JADX WARNING: Removed duplicated region for block: B:33:0x00c6  */
                        /* JADX WARNING: Removed duplicated region for block: B:37:0x007a A[SYNTHETIC] */
                        /* JADX WARNING: Removed duplicated region for block: B:8:0x0024  */
                        /* Code decompiled incorrectly, please refer to instructions dump. */
                        public final java.lang.Object handleAction(com.sumsub.sns.core.data.model.e r11, kotlin.coroutines.d<? super kotlin.Unit> r12) {
                            /*
                                r10 = this;
                                boolean r0 = r12 instanceof com.sumsub.sns.presentation.screen.SNSAppViewModel$handleAction$1
                                if (r0 == 0) goto L_0x0013
                                r0 = r12
                                com.sumsub.sns.presentation.screen.SNSAppViewModel$handleAction$1 r0 = (com.sumsub.sns.presentation.screen.SNSAppViewModel$handleAction$1) r0
                                int r1 = r0.label
                                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                                r3 = r1 & r2
                                if (r3 == 0) goto L_0x0013
                                int r1 = r1 - r2
                                r0.label = r1
                                goto L_0x0018
                            L_0x0013:
                                com.sumsub.sns.presentation.screen.SNSAppViewModel$handleAction$1 r0 = new com.sumsub.sns.presentation.screen.SNSAppViewModel$handleAction$1
                                r0.<init>(r10, r12)
                            L_0x0018:
                                r4 = r0
                                java.lang.Object r12 = r4.result
                                java.lang.Object r0 = vk.d.f()
                                int r1 = r4.label
                                r2 = 1
                                if (r1 == 0) goto L_0x003a
                                if (r1 != r2) goto L_0x0032
                                java.lang.Object r11 = r4.L$1
                                java.lang.String r11 = (java.lang.String) r11
                                java.lang.Object r0 = r4.L$0
                                com.sumsub.sns.presentation.screen.SNSAppViewModel r0 = (com.sumsub.sns.presentation.screen.SNSAppViewModel) r0
                                sk.u.b(r12)
                                goto L_0x0057
                            L_0x0032:
                                java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
                                java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
                                r11.<init>(r12)
                                throw r11
                            L_0x003a:
                                sk.u.b(r12)
                                java.lang.String r11 = r11.p()
                                if (r11 == 0) goto L_0x00ce
                                com.sumsub.sns.core.data.source.common.a r1 = r10.commonRepository
                                r4.L$0 = r10
                                r4.L$1 = r11
                                r4.label = r2
                                r3 = 0
                                r5 = 2
                                r6 = 0
                                r2 = r11
                                java.lang.Object r12 = hh.a.a(r1, r2, r3, r4, r5, r6)
                                if (r12 != r0) goto L_0x0056
                                return r0
                            L_0x0056:
                                r0 = r10
                            L_0x0057:
                                com.sumsub.sns.core.data.model.a r12 = (com.sumsub.sns.core.data.model.a) r12
                                java.util.List r1 = r12.j()
                                java.util.Iterator r1 = r1.iterator()
                            L_0x0061:
                                boolean r2 = r1.hasNext()
                                r3 = 0
                                if (r2 == 0) goto L_0x007a
                                java.lang.Object r2 = r1.next()
                                r4 = r2
                                com.sumsub.sns.core.data.model.a$a r4 = (com.sumsub.sns.core.data.model.a.C0548a) r4
                                com.sumsub.sns.core.data.model.DocumentType r4 = r4.d()
                                boolean r4 = r4.k()
                                if (r4 == 0) goto L_0x0061
                                goto L_0x007b
                            L_0x007a:
                                r2 = r3
                            L_0x007b:
                                com.sumsub.sns.core.data.model.a$a r2 = (com.sumsub.sns.core.data.model.a.C0548a) r2
                                if (r2 == 0) goto L_0x00c6
                                r1 = 0
                                com.sumsub.sns.prooface.SNSProoface$Companion r4 = com.sumsub.sns.prooface.SNSProoface.Companion     // Catch:{ Exception -> 0x009b }
                                com.sumsub.sns.presentation.screen.SNSAppViewModel$Event$Navigate$Action r4 = new com.sumsub.sns.presentation.screen.SNSAppViewModel$Event$Navigate$Action     // Catch:{ Exception -> 0x009b }
                                com.sumsub.sns.core.data.model.DocumentType r2 = r2.d()     // Catch:{ Exception -> 0x009b }
                                java.lang.String r2 = r2.c()     // Catch:{ Exception -> 0x009b }
                                com.sumsub.sns.core.data.model.FlowActionType r12 = r12.n()     // Catch:{ Exception -> 0x009b }
                                java.lang.String r12 = r12.getValue()     // Catch:{ Exception -> 0x009b }
                                r4.<init>(r2, r11, r12)     // Catch:{ Exception -> 0x009b }
                                r0.fireEvent(r4)     // Catch:{ Exception -> 0x009b }
                                goto L_0x00c0
                            L_0x009b:
                                r11 = move-exception
                                com.sumsub.log.a r4 = com.sumsub.log.a.f32454a
                                java.lang.String r5 = com.sumsub.log.c.a(r0)
                                java.lang.StringBuilder r12 = new java.lang.StringBuilder
                                r12.<init>()
                                java.lang.String r2 = "Prooface is not available: "
                                r12.append(r2)
                                r12.append(r11)
                                java.lang.String r6 = r12.toString()
                                r7 = 0
                                r8 = 4
                                r9 = 0
                                wg.a.b(r4, r5, r6, r7, r8, r9)
                                r0.onProgress(r1)
                                r12 = 2
                                com.sumsub.sns.core.presentation.base.SNSViewModel.throwError$default(r0, r11, r3, r12, r3)
                            L_0x00c0:
                                r0.onProgress(r1)
                                kotlin.Unit r11 = kotlin.Unit.f39065a
                                return r11
                            L_0x00c6:
                                java.security.InvalidParameterException r11 = new java.security.InvalidParameterException
                                java.lang.String r12 = "Only isSelfie supported"
                                r11.<init>(r12)
                                throw r11
                            L_0x00ce:
                                java.security.InvalidParameterException r11 = new java.security.InvalidParameterException
                                java.lang.String r12 = "ActionId is not found"
                                r11.<init>(r12)
                                throw r11
                            */
                            throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sns.presentation.screen.SNSAppViewModel.handleAction(com.sumsub.sns.core.data.model.e, kotlin.coroutines.d):java.lang.Object");
                        }

                        /* access modifiers changed from: private */
                        public final void handleDataUpdated(b.a aVar) {
                            String str;
                            boolean z10;
                            com.sumsub.sns.core.data.model.remote.response.c e10;
                            String str2;
                            com.sumsub.sns.core.data.model.remote.response.c e11;
                            if (aVar != null) {
                                if (getCurrentLevelName() == null) {
                                    s d10 = aVar.h().d();
                                    if (d10 == null || (e11 = d10.e()) == null) {
                                        str2 = null;
                                    } else {
                                        str2 = e11.b();
                                    }
                                    setCurrentLevelName(str2);
                                }
                                s d11 = aVar.h().d();
                                if (d11 == null || (e10 = d11.e()) == null) {
                                    str = null;
                                } else {
                                    str = e10.b();
                                }
                                boolean z11 = true;
                                if (Intrinsics.a(getCurrentLevelName(), str) || str == null) {
                                    z10 = false;
                                } else {
                                    z10 = true;
                                }
                                setCurrentLevelName(str);
                                com.sumsub.log.a aVar2 = com.sumsub.log.a.f32454a;
                                wg.a.d(aVar2, com.sumsub.log.c.a(this), "Data updated: levelChanged=" + z10 + ", level=" + getCurrentLevelName() + ", isWaitingForLevelChange=" + isWaitingForLevelChange(), (Throwable) null, 4, (Object) null);
                                if (isWaitingForLevelChange() && z10) {
                                    cancelWaitForLevelChange();
                                    g d12 = aVar.f().d();
                                    if (d12 == null || !d12.y()) {
                                        z11 = false;
                                    }
                                    if (z11) {
                                        wg.a.c(aVar2, com.sumsub.log.c.a(this), "Data updated: Applicant has VI only, moving to status screen", (Throwable) null, 4, (Object) null);
                                        onMoveToApplicantStatusScreen$default(this, false, false, 2, (Object) null);
                                        return;
                                    }
                                    wg.a.c(aVar2, com.sumsub.log.c.a(this), "Data updated: moving to next document", (Throwable) null, 4, (Object) null);
                                    moveToNextDocument();
                                }
                            }
                        }

                        /* access modifiers changed from: private */
                        public final boolean isSDKPrepared() {
                            return ((Boolean) this.isSDKPrepared$delegate.a(this, $$delegatedProperties[1])).booleanValue();
                        }

                        private final boolean isWaitingForLevelChange() {
                            return this.waitForLevelChangeJob != null;
                        }

                        private final void launchWithProgress(Function2<? super m0, ? super d<? super Unit>, ? extends Object> function2) {
                            onLoadingInternalData(true);
                            y1 unused = k.d(v0.a(this), (CoroutineContext) null, (o0) null, new SNSAppViewModel$launchWithProgress$1(function2, this, (d<? super SNSAppViewModel$launchWithProgress$1>) null), 3, (Object) null);
                        }

                        /* access modifiers changed from: private */
                        public final void observeData() {
                            com.sumsub.sns.core.common.x.a(h.f(this.dataRepository.a(), new SNSAppViewModel$observeData$1(this, (d<? super SNSAppViewModel$observeData$1>) null)), v0.a(this), (Function2) null, 2, (Object) null);
                            com.sumsub.sns.core.common.x.a(this.dataRepository.b(), v0.a(this), new SNSAppViewModel$observeData$2(this, (d<? super SNSAppViewModel$observeData$2>) null));
                        }

                        public static /* synthetic */ void onCancel$default(SNSAppViewModel sNSAppViewModel, SNSCompletionResult sNSCompletionResult, boolean z10, int i10, Object obj) {
                            if ((i10 & 2) != 0) {
                                z10 = false;
                            }
                            sNSAppViewModel.onCancel(sNSCompletionResult, z10);
                        }

                        /* access modifiers changed from: private */
                        public final void onLoadingInternalData(boolean z10) {
                            x<Integer> xVar = this.internalProgressState;
                            xVar.setValue(Integer.valueOf(xVar.getValue().intValue() + (z10 ? 1 : -1)));
                        }

                        public static /* synthetic */ void onMoveToApplicantStatusScreen$default(SNSAppViewModel sNSAppViewModel, boolean z10, boolean z11, int i10, Object obj) {
                            if ((i10 & 2) != 0) {
                                z11 = true;
                            }
                            sNSAppViewModel.onMoveToApplicantStatusScreen(z10, z11);
                        }

                        /* access modifiers changed from: private */
                        public final void onSdkPreparedFailure(Throwable th2) {
                            if (!(th2 instanceof CancellationException)) {
                                onProgress(false);
                                com.sumsub.log.a.f32454a.e(com.sumsub.log.c.a(this), "An error while preparing the sdk...", th2);
                                throwError(new n.b(th2, (Object) null, 2, (DefaultConstructorMarker) null));
                            }
                        }

                        /* access modifiers changed from: private */
                        public final Object onSdkPreparedSuccess(boolean z10, com.sumsub.sns.core.data.model.e eVar, d<? super Unit> dVar) {
                            com.sumsub.log.a aVar = com.sumsub.log.a.f32454a;
                            String a10 = com.sumsub.log.c.a(this);
                            wg.a.a(aVar, a10, "SDK is prepared. Applicant - " + eVar.r(), (Throwable) null, 4, (Object) null);
                            SNSViewModel.updateState$default(this, false, new SNSAppViewModel$onSdkPreparedSuccess$2((d<? super SNSAppViewModel$onSdkPreparedSuccess$2>) null), 1, (Object) null);
                            setSDKPrepared(true);
                            fireSNSEvent(new SNSEvent.VerificationStarted(eVar.r()));
                            if (z10) {
                                setDefaultSDKState();
                            } else {
                                int i10 = WhenMappings.$EnumSwitchMapping$0[eVar.x().ordinal()];
                                if (i10 == 1) {
                                    Object resolveApplicantStatus = resolveApplicantStatus(false, dVar);
                                    if (resolveApplicantStatus == d.f()) {
                                        return resolveApplicantStatus;
                                    }
                                    return Unit.f39065a;
                                } else if (i10 == 2) {
                                    Object handleAction = handleAction(eVar, dVar);
                                    if (handleAction == d.f()) {
                                        return handleAction;
                                    }
                                    return Unit.f39065a;
                                } else if (i10 == 3) {
                                    moveToNextDocument();
                                }
                            }
                            return Unit.f39065a;
                        }

                        /* access modifiers changed from: private */
                        /* JADX WARNING: Removed duplicated region for block: B:14:0x0041  */
                        /* JADX WARNING: Removed duplicated region for block: B:20:0x0079  */
                        /* JADX WARNING: Removed duplicated region for block: B:22:0x007f  */
                        /* JADX WARNING: Removed duplicated region for block: B:8:0x0026  */
                        /* Code decompiled incorrectly, please refer to instructions dump. */
                        public final java.lang.Object onStepComplete(boolean r14, kotlin.coroutines.d<? super kotlin.Unit> r15) {
                            /*
                                r13 = this;
                                boolean r0 = r15 instanceof com.sumsub.sns.presentation.screen.SNSAppViewModel$onStepComplete$1
                                if (r0 == 0) goto L_0x0013
                                r0 = r15
                                com.sumsub.sns.presentation.screen.SNSAppViewModel$onStepComplete$1 r0 = (com.sumsub.sns.presentation.screen.SNSAppViewModel$onStepComplete$1) r0
                                int r1 = r0.label
                                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                                r3 = r1 & r2
                                if (r3 == 0) goto L_0x0013
                                int r1 = r1 - r2
                                r0.label = r1
                                goto L_0x0018
                            L_0x0013:
                                com.sumsub.sns.presentation.screen.SNSAppViewModel$onStepComplete$1 r0 = new com.sumsub.sns.presentation.screen.SNSAppViewModel$onStepComplete$1
                                r0.<init>(r13, r15)
                            L_0x0018:
                                java.lang.Object r15 = r0.result
                                java.lang.Object r1 = vk.d.f()
                                int r2 = r0.label
                                r3 = 0
                                r4 = 2
                                r5 = 1
                                r6 = 0
                                if (r2 == 0) goto L_0x0041
                                if (r2 == r5) goto L_0x0037
                                if (r2 != r4) goto L_0x002f
                                sk.u.b(r15)
                                goto L_0x00b2
                            L_0x002f:
                                java.lang.IllegalStateException r14 = new java.lang.IllegalStateException
                                java.lang.String r15 = "call to 'resume' before 'invoke' with coroutine"
                                r14.<init>(r15)
                                throw r14
                            L_0x0037:
                                boolean r14 = r0.Z$0
                                java.lang.Object r2 = r0.L$0
                                com.sumsub.sns.presentation.screen.SNSAppViewModel r2 = (com.sumsub.sns.presentation.screen.SNSAppViewModel) r2
                                sk.u.b(r15)
                                goto L_0x0071
                            L_0x0041:
                                sk.u.b(r15)
                                com.sumsub.log.a r7 = com.sumsub.log.a.f32454a
                                java.lang.String r8 = com.sumsub.log.c.a(r13)
                                java.lang.StringBuilder r15 = new java.lang.StringBuilder
                                r15.<init>()
                                java.lang.String r2 = "onStepComplete, isCancelled="
                                r15.append(r2)
                                r15.append(r14)
                                java.lang.String r9 = r15.toString()
                                r10 = 0
                                r11 = 4
                                r12 = 0
                                wg.a.d(r7, r8, r9, r10, r11, r12)
                                com.sumsub.sns.core.data.source.dynamic.b r15 = r13.dataRepository
                                r0.L$0 = r13
                                r0.Z$0 = r14
                                r0.label = r5
                                java.lang.Object r15 = ih.a.e(r15, r3, r0, r5, r6)
                                if (r15 != r1) goto L_0x0070
                                return r1
                            L_0x0070:
                                r2 = r13
                            L_0x0071:
                                com.sumsub.sns.core.data.source.dynamic.d r15 = (com.sumsub.sns.core.data.source.dynamic.d) r15
                                java.lang.Throwable r7 = r15.a()
                                if (r7 == 0) goto L_0x007f
                                r2.onSdkPreparedFailure(r7)
                                kotlin.Unit r14 = kotlin.Unit.f39065a
                                return r14
                            L_0x007f:
                                java.lang.Object r15 = r15.d()
                                com.sumsub.sns.core.data.model.e r15 = (com.sumsub.sns.core.data.model.e) r15
                                if (r15 == 0) goto L_0x008c
                                com.sumsub.sns.core.data.model.FlowType r15 = r15.x()
                                goto L_0x008d
                            L_0x008c:
                                r15 = r6
                            L_0x008d:
                                if (r15 != 0) goto L_0x0091
                                r15 = -1
                                goto L_0x0099
                            L_0x0091:
                                int[] r7 = com.sumsub.sns.presentation.screen.SNSAppViewModel.WhenMappings.$EnumSwitchMapping$0
                                int r15 = r15.ordinal()
                                r15 = r7[r15]
                            L_0x0099:
                                r7 = 3
                                if (r15 != r7) goto L_0x00a7
                                com.sumsub.sns.core.data.model.SNSCompletionResult$SuccessTermination r14 = new com.sumsub.sns.core.data.model.SNSCompletionResult$SuccessTermination
                                r14.<init>(r6, r5, r6)
                                onCancel$default(r2, r14, r3, r4, r6)
                                kotlin.Unit r14 = kotlin.Unit.f39065a
                                return r14
                            L_0x00a7:
                                r0.L$0 = r6
                                r0.label = r4
                                java.lang.Object r14 = r2.resolveApplicantStatus(r14, r0)
                                if (r14 != r1) goto L_0x00b2
                                return r1
                            L_0x00b2:
                                kotlin.Unit r14 = kotlin.Unit.f39065a
                                return r14
                            */
                            throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sns.presentation.screen.SNSAppViewModel.onStepComplete(boolean, kotlin.coroutines.d):java.lang.Object");
                        }

                        /* access modifiers changed from: private */
                        public final String prepareInstructionsKey(c cVar) {
                            return cVar.g() + '|' + cVar.f() + '|' + cVar.e();
                        }

                        /* access modifiers changed from: private */
                        /* JADX WARNING: Removed duplicated region for block: B:18:0x008a  */
                        /* JADX WARNING: Removed duplicated region for block: B:24:0x00d4 A[RETURN] */
                        /* JADX WARNING: Removed duplicated region for block: B:25:0x00d5  */
                        /* JADX WARNING: Removed duplicated region for block: B:29:0x00e5  */
                        /* JADX WARNING: Removed duplicated region for block: B:41:0x0133  */
                        /* JADX WARNING: Removed duplicated region for block: B:42:0x0138  */
                        /* JADX WARNING: Removed duplicated region for block: B:46:0x0147  */
                        /* JADX WARNING: Removed duplicated region for block: B:47:0x0149  */
                        /* JADX WARNING: Removed duplicated region for block: B:50:0x0150  */
                        /* JADX WARNING: Removed duplicated region for block: B:52:0x0158  */
                        /* JADX WARNING: Removed duplicated region for block: B:80:0x01be  */
                        /* JADX WARNING: Removed duplicated region for block: B:88:0x01df A[ADDED_TO_REGION] */
                        /* JADX WARNING: Removed duplicated region for block: B:8:0x002e  */
                        /* JADX WARNING: Removed duplicated region for block: B:94:0x01ed  */
                        /* JADX WARNING: Removed duplicated region for block: B:97:0x01f4  */
                        /* Code decompiled incorrectly, please refer to instructions dump. */
                        public final java.lang.Object resolveApplicantStatus(boolean r21, kotlin.coroutines.d<? super kotlin.Unit> r22) {
                            /*
                                r20 = this;
                                r0 = r20
                                r1 = r21
                                r2 = r22
                                boolean r3 = r2 instanceof com.sumsub.sns.presentation.screen.SNSAppViewModel$resolveApplicantStatus$1
                                if (r3 == 0) goto L_0x0019
                                r3 = r2
                                com.sumsub.sns.presentation.screen.SNSAppViewModel$resolveApplicantStatus$1 r3 = (com.sumsub.sns.presentation.screen.SNSAppViewModel$resolveApplicantStatus$1) r3
                                int r4 = r3.label
                                r5 = -2147483648(0xffffffff80000000, float:-0.0)
                                r6 = r4 & r5
                                if (r6 == 0) goto L_0x0019
                                int r4 = r4 - r5
                                r3.label = r4
                                goto L_0x001e
                            L_0x0019:
                                com.sumsub.sns.presentation.screen.SNSAppViewModel$resolveApplicantStatus$1 r3 = new com.sumsub.sns.presentation.screen.SNSAppViewModel$resolveApplicantStatus$1
                                r3.<init>(r0, r2)
                            L_0x001e:
                                java.lang.Object r2 = r3.result
                                java.lang.Object r4 = vk.d.f()
                                int r5 = r3.label
                                r6 = 4
                                r7 = 3
                                r8 = 2
                                r9 = 0
                                r10 = 0
                                r11 = 1
                                if (r5 == 0) goto L_0x008a
                                if (r5 == r11) goto L_0x0080
                                if (r5 == r8) goto L_0x006a
                                if (r5 == r7) goto L_0x0053
                                if (r5 != r6) goto L_0x004b
                                int r1 = r3.I$0
                                boolean r4 = r3.Z$0
                                java.lang.Object r5 = r3.L$2
                                com.sumsub.sns.core.data.model.g r5 = (com.sumsub.sns.core.data.model.g) r5
                                java.lang.Object r6 = r3.L$1
                                com.sumsub.sns.core.data.model.e r6 = (com.sumsub.sns.core.data.model.e) r6
                                java.lang.Object r3 = r3.L$0
                                com.sumsub.sns.presentation.screen.SNSAppViewModel r3 = (com.sumsub.sns.presentation.screen.SNSAppViewModel) r3
                                sk.u.b(r2)
                                goto L_0x01b8
                            L_0x004b:
                                java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
                                java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
                                r1.<init>(r2)
                                throw r1
                            L_0x0053:
                                boolean r1 = r3.Z$0
                                java.lang.Object r5 = r3.L$3
                                java.util.List r5 = (java.util.List) r5
                                java.lang.Object r7 = r3.L$2
                                com.sumsub.sns.core.data.model.g r7 = (com.sumsub.sns.core.data.model.g) r7
                                java.lang.Object r8 = r3.L$1
                                com.sumsub.sns.core.data.model.e r8 = (com.sumsub.sns.core.data.model.e) r8
                                java.lang.Object r12 = r3.L$0
                                com.sumsub.sns.presentation.screen.SNSAppViewModel r12 = (com.sumsub.sns.presentation.screen.SNSAppViewModel) r12
                                sk.u.b(r2)
                                goto L_0x012b
                            L_0x006a:
                                boolean r1 = r3.Z$0
                                java.lang.Object r5 = r3.L$1
                                com.sumsub.sns.core.data.model.e r5 = (com.sumsub.sns.core.data.model.e) r5
                                java.lang.Object r8 = r3.L$0
                                com.sumsub.sns.presentation.screen.SNSAppViewModel r8 = (com.sumsub.sns.presentation.screen.SNSAppViewModel) r8
                                sk.u.b(r2)
                                sk.t r2 = (sk.t) r2
                                java.lang.Object r2 = r2.j()
                                r12 = r8
                                r8 = r5
                                goto L_0x00db
                            L_0x0080:
                                boolean r1 = r3.Z$0
                                java.lang.Object r5 = r3.L$0
                                com.sumsub.sns.presentation.screen.SNSAppViewModel r5 = (com.sumsub.sns.presentation.screen.SNSAppViewModel) r5
                                sk.u.b(r2)
                                goto L_0x00bc
                            L_0x008a:
                                sk.u.b(r2)
                                com.sumsub.log.a r12 = com.sumsub.log.a.f32454a
                                java.lang.String r13 = com.sumsub.log.c.a(r20)
                                java.lang.StringBuilder r2 = new java.lang.StringBuilder
                                r2.<init>()
                                java.lang.String r5 = "resolveApplicantStatus: isCancelled="
                                r2.append(r5)
                                r2.append(r1)
                                java.lang.String r14 = r2.toString()
                                r15 = 0
                                r16 = 4
                                r17 = 0
                                wg.a.d(r12, r13, r14, r15, r16, r17)
                                com.sumsub.sns.core.data.source.dynamic.b r2 = r0.dataRepository
                                r3.L$0 = r0
                                r3.Z$0 = r1
                                r3.label = r11
                                java.lang.Object r2 = ih.a.e(r2, r10, r3, r11, r9)
                                if (r2 != r4) goto L_0x00bb
                                return r4
                            L_0x00bb:
                                r5 = r0
                            L_0x00bc:
                                com.sumsub.sns.core.data.source.dynamic.d r2 = (com.sumsub.sns.core.data.source.dynamic.d) r2
                                java.lang.Object r2 = r2.d()
                                com.sumsub.sns.core.data.model.e r2 = (com.sumsub.sns.core.data.model.e) r2
                                com.sumsub.sns.domain.e r12 = r5.getApplicantDataAndUpdateStatusUseCase
                                r3.L$0 = r5
                                r3.L$1 = r2
                                r3.Z$0 = r1
                                r3.label = r8
                                java.lang.Object r8 = com.sumsub.sns.domain.e.a(r12, r10, r3, r11, r9)
                                if (r8 != r4) goto L_0x00d5
                                return r4
                            L_0x00d5:
                                r12 = r5
                                r19 = r8
                                r8 = r2
                                r2 = r19
                            L_0x00db:
                                if (r8 == 0) goto L_0x01f4
                                boolean r5 = sk.t.g(r2)
                                if (r5 == 0) goto L_0x00e5
                                goto L_0x01f4
                            L_0x00e5:
                                boolean r5 = r12.isWaitingForLevelChange()
                                if (r5 == 0) goto L_0x00ff
                                com.sumsub.log.a r13 = com.sumsub.log.a.f32454a
                                java.lang.String r14 = com.sumsub.log.c.a(r12)
                                r16 = 0
                                r17 = 4
                                r18 = 0
                                java.lang.String r15 = "resolveApplicantStatus: waiting for level change, do nothing"
                                wg.a.d(r13, r14, r15, r16, r17, r18)
                                kotlin.Unit r1 = kotlin.Unit.f39065a
                                return r1
                            L_0x00ff:
                                sk.u.b(r2)
                                com.sumsub.sns.domain.e$a r2 = (com.sumsub.sns.domain.e.a) r2
                                com.sumsub.sns.core.data.model.g r5 = r2.a()
                                java.util.List r2 = r2.b()
                                com.sumsub.sns.core.data.model.b r13 = r5.q()
                                if (r13 != 0) goto L_0x014b
                                r3.L$0 = r12
                                r3.L$1 = r8
                                r3.L$2 = r5
                                r3.L$3 = r2
                                r3.Z$0 = r1
                                r3.label = r7
                                java.lang.Object r7 = r12.getStrings(r3)
                                if (r7 != r4) goto L_0x0125
                                return r4
                            L_0x0125:
                                r19 = r5
                                r5 = r2
                                r2 = r7
                                r7 = r19
                            L_0x012b:
                                com.sumsub.sns.core.data.source.dynamic.b$c r2 = (com.sumsub.sns.core.data.source.dynamic.b.c) r2
                                java.util.List r2 = r2.c()
                                if (r2 == 0) goto L_0x0138
                                int r2 = r2.size()
                                goto L_0x0139
                            L_0x0138:
                                r2 = 0
                            L_0x0139:
                                if (r2 <= r11) goto L_0x0149
                                com.sumsub.ff.a r2 = com.sumsub.ff.a.f32415a
                                com.sumsub.ff.core.a r2 = r2.k()
                                boolean r2 = r2.g()
                                if (r2 != 0) goto L_0x0149
                                r2 = 1
                                goto L_0x014e
                            L_0x0149:
                                r2 = r5
                                r5 = r7
                            L_0x014b:
                                r7 = r5
                                r5 = r2
                                r2 = 0
                            L_0x014e:
                                if (r2 == 0) goto L_0x0158
                                com.sumsub.sns.presentation.screen.SNSAppViewModel$Event$Navigate$AgreementSelector r1 = com.sumsub.sns.presentation.screen.SNSAppViewModel.Event.Navigate.AgreementSelector.INSTANCE
                                r12.fireEvent(r1)
                                kotlin.Unit r1 = kotlin.Unit.f39065a
                                return r1
                            L_0x0158:
                                boolean r2 = r5 instanceof java.util.Collection
                                if (r2 == 0) goto L_0x0163
                                boolean r2 = r5.isEmpty()
                                if (r2 == 0) goto L_0x0163
                                goto L_0x0187
                            L_0x0163:
                                java.util.Iterator r2 = r5.iterator()
                            L_0x0167:
                                boolean r13 = r2.hasNext()
                                if (r13 == 0) goto L_0x0187
                                java.lang.Object r13 = r2.next()
                                com.sumsub.sns.core.data.model.Document r13 = (com.sumsub.sns.core.data.model.Document) r13
                                boolean r14 = r13.isSubmitted()
                                if (r14 == 0) goto L_0x0182
                                boolean r13 = r13.isRejected()
                                if (r13 == 0) goto L_0x0180
                                goto L_0x0182
                            L_0x0180:
                                r13 = 0
                                goto L_0x0183
                            L_0x0182:
                                r13 = 1
                            L_0x0183:
                                if (r13 == 0) goto L_0x0167
                                r2 = 1
                                goto L_0x0188
                            L_0x0187:
                                r2 = 0
                            L_0x0188:
                                com.sumsub.sns.core.data.model.g$c r13 = r7.G()
                                boolean r13 = r13.k()
                                if (r13 == 0) goto L_0x019b
                                boolean r5 = r12.resolveApplicantStatusWithVideoIdent(r7, r5, r1)
                                if (r5 == 0) goto L_0x019b
                                kotlin.Unit r1 = kotlin.Unit.f39065a
                                return r1
                            L_0x019b:
                                com.sumsub.sns.core.data.source.dynamic.b r5 = r12.dataRepository
                                r3.L$0 = r12
                                r3.L$1 = r8
                                r3.L$2 = r7
                                r3.L$3 = r9
                                r3.Z$0 = r1
                                r3.I$0 = r2
                                r3.label = r6
                                java.lang.Object r3 = r5.b(r10, r3)
                                if (r3 != r4) goto L_0x01b2
                                return r4
                            L_0x01b2:
                                r4 = r1
                                r1 = r2
                                r2 = r3
                                r5 = r7
                                r6 = r8
                                r3 = r12
                            L_0x01b8:
                                com.sumsub.sns.core.data.source.dynamic.d r2 = (com.sumsub.sns.core.data.source.dynamic.d) r2
                                boolean r7 = r2 instanceof com.sumsub.sns.core.data.source.dynamic.d.C0578d
                                if (r7 == 0) goto L_0x01dc
                                java.lang.Object r2 = r2.e()
                                com.sumsub.sns.core.data.model.s r2 = (com.sumsub.sns.core.data.model.s) r2
                                com.sumsub.sns.core.data.model.remote.response.h r2 = r2.f()
                                if (r2 == 0) goto L_0x01d7
                                java.lang.Boolean r2 = r2.e()
                                java.lang.Boolean r7 = kotlin.coroutines.jvm.internal.b.a(r11)
                                boolean r2 = kotlin.jvm.internal.Intrinsics.a(r2, r7)
                                goto L_0x01d8
                            L_0x01d7:
                                r2 = 0
                            L_0x01d8:
                                if (r2 == 0) goto L_0x01dc
                                r2 = 1
                                goto L_0x01dd
                            L_0x01dc:
                                r2 = 0
                            L_0x01dd:
                                if (r2 == 0) goto L_0x01eb
                                if (r1 != 0) goto L_0x01eb
                                boolean r2 = r3.isInitialStatusShown
                                if (r2 == 0) goto L_0x01eb
                                r3.resolveApplicantStatusWithLevelChangeWaiting(r5, r6, r4)
                                kotlin.Unit r1 = kotlin.Unit.f39065a
                                return r1
                            L_0x01eb:
                                if (r1 == 0) goto L_0x01ee
                                r10 = 1
                            L_0x01ee:
                                r3.resolveApplicantStatus(r5, r6, r10, r4)
                                kotlin.Unit r1 = kotlin.Unit.f39065a
                                return r1
                            L_0x01f4:
                                com.sumsub.log.a r1 = com.sumsub.log.a.f32454a
                                java.lang.String r3 = com.sumsub.log.c.a(r12)
                                java.lang.StringBuilder r4 = new java.lang.StringBuilder
                                r4.<init>()
                                java.lang.String r5 = "Config is null ("
                                r4.append(r5)
                                if (r8 != 0) goto L_0x0207
                                r10 = 1
                            L_0x0207:
                                r4.append(r10)
                                java.lang.String r5 = ") or applicant update result ("
                                r4.append(r5)
                                boolean r2 = sk.t.g(r2)
                                r4.append(r2)
                                java.lang.String r2 = "), going to status screen"
                                r4.append(r2)
                                java.lang.String r4 = r4.toString()
                                r5 = 0
                                r6 = 4
                                r7 = 0
                                r2 = r1
                                wg.a.c(r2, r3, r4, r5, r6, r7)
                                com.sumsub.sns.presentation.screen.SNSAppViewModel$Event$Navigate$ApplicantStatus r1 = com.sumsub.sns.presentation.screen.SNSAppViewModel.Event.Navigate.ApplicantStatus.INSTANCE
                                r12.fireEvent(r1)
                                kotlin.Unit r1 = kotlin.Unit.f39065a
                                return r1
                            */
                            throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sns.presentation.screen.SNSAppViewModel.resolveApplicantStatus(boolean, kotlin.coroutines.d):java.lang.Object");
                        }

                        private final void resolveApplicantStatusWithLevelChangeWaiting(g gVar, com.sumsub.sns.core.data.model.e eVar, boolean z10) {
                            onLoadingInternalData(true);
                            wg.a.c(com.sumsub.log.a.f32454a, com.sumsub.log.c.a(this), "waiting for possible level change ...", (Throwable) null, 4, (Object) null);
                            fireEvent(Event.WaitingForLevelChange.INSTANCE);
                            this.waitForLevelChangeJob = k.d(v0.a(this), (CoroutineContext) null, (o0) null, new SNSAppViewModel$resolveApplicantStatusWithLevelChangeWaiting$1(this, gVar, eVar, z10, (d<? super SNSAppViewModel$resolveApplicantStatusWithLevelChangeWaiting$1>) null), 3, (Object) null);
                        }

                        private final boolean resolveApplicantStatusWithVideoIdent(g gVar, List<Document> list, boolean z10) {
                            List<Document> filterVideoIdentUnSubmittedAndRejectedDocuments = SNSAppViewModelUtilsKt.filterVideoIdentUnSubmittedAndRejectedDocuments(list, gVar);
                            if (filterVideoIdentUnSubmittedAndRejectedDocuments != null) {
                                com.sumsub.log.a aVar = com.sumsub.log.a.f32454a;
                                String a10 = com.sumsub.log.c.a(this);
                                wg.a.d(aVar, a10, "resolveApplicantStatusWithVideoIdent: videoIdentShown=" + this.videoIdentShown + ", applicantStatus=" + gVar.H().p() + ", unsubmitted docs=" + filterVideoIdentUnSubmittedAndRejectedDocuments.size(), (Throwable) null, 4, (Object) null);
                                if (gVar.H().p() == ReviewStatusType.Pending || gVar.H().p() == ReviewStatusType.Queued) {
                                    if (!this.videoIdentShown || !z10 || gVar.y()) {
                                        if (gVar.y()) {
                                            fireEvent(Event.Navigate.ApplicantStatus.INSTANCE);
                                        } else {
                                            startVideoIdentification(com.sumsub.sns.core.common.h.a(list, gVar));
                                        }
                                        return true;
                                    }
                                    onCancel$default(this, new SNSCompletionResult.SuccessTermination((SNSLivenessReason) null, 1, (DefaultConstructorMarker) null), false, 2, (Object) null);
                                    return true;
                                }
                            }
                            return false;
                        }

                        /* access modifiers changed from: private */
                        public final void scheduleSlowConnectionTimer() {
                            cancelSlowConnectionJob();
                            this.slowConnectionJob = k.d(v0.a(this), (CoroutineContext) null, (o0) null, new SNSAppViewModel$scheduleSlowConnectionTimer$1(this, (d<? super SNSAppViewModel$scheduleSlowConnectionTimer$1>) null), 3, (Object) null);
                        }

                        private final void setCurrentLevelName(String str) {
                            this.currentLevelName$delegate.a(this, $$delegatedProperties[0], str);
                        }

                        private final void setDefaultSDKState() {
                            y1 unused = k.d(v0.a(this), (CoroutineContext) null, (o0) null, new SNSAppViewModel$setDefaultSDKState$$inlined$launchOnViewModelScope$1(this, (d) null, this), 3, (Object) null);
                        }

                        private final void setDocumentStarted(Document document) {
                            this.documentStarted = document;
                            setVerificationStarted(true);
                        }

                        private final void setPendingInstructionsData(PendingInstructionsData pendingInstructionsData) {
                            this.pendingInstructionsData$delegate.a(this, $$delegatedProperties[3], pendingInstructionsData);
                        }

                        private final void setSDKPrepared(boolean z10) {
                            this.isSDKPrepared$delegate.a(this, $$delegatedProperties[1], Boolean.valueOf(z10));
                        }

                        private final void setVerificationStarted(boolean z10) {
                            this.verificationStarted$delegate.a(this, $$delegatedProperties[2], Boolean.valueOf(z10));
                        }

                        /* access modifiers changed from: private */
                        public final void showPreview(g gVar, Document document) {
                            boolean z10;
                            String str;
                            wg.a.a(com.sumsub.log.a.f32454a, com.sumsub.log.c.a(this), "Show preview for document: " + document.getType().c(), (Throwable) null, 4, (Object) null);
                            DocumentType type = document.getType();
                            boolean z11 = false;
                            onProgress(false);
                            if (type.g()) {
                                fireEvent(new Event.Navigate.PreviewIdentity(document));
                            } else if (type.f()) {
                                fireEvent(new Event.Navigate.ConfirmEmail(document));
                            } else if (type.i()) {
                                fireEvent(new Event.Navigate.ConfirmPhone(document));
                            } else if (type.j()) {
                                fireEvent(new Event.Navigate.Questionnaire(document));
                            } else {
                                boolean z12 = true;
                                if (type.k()) {
                                    g.c.a a10 = gVar.a(type);
                                    if (a10 == null || !a10.u()) {
                                        z10 = false;
                                    } else {
                                        z10 = true;
                                    }
                                    if (z10) {
                                        fireEvent(new Event.Navigate.PreviewSelfieWithDocument(document));
                                        return;
                                    }
                                    if (a10 == null || !a10.t()) {
                                        z12 = false;
                                    }
                                    if (z12) {
                                        fireEvent(new Event.Navigate.PreviewPhotoSelfie(document));
                                        return;
                                    }
                                    if (a10 != null) {
                                        str = a10.r();
                                    } else {
                                        str = null;
                                    }
                                    if (Intrinsics.a(str, VideoRequiredType.Enabled.getValue())) {
                                        fireEvent(new Event.Navigate.PreviewVideoSelfie(document));
                                        return;
                                    }
                                    try {
                                        SNSProoface.Companion companion = SNSProoface.Companion;
                                        fireEvent(new Event.Navigate.Liveness(document));
                                    } catch (Exception e10) {
                                        wg.a.b(com.sumsub.log.a.f32454a, com.sumsub.log.c.a(this), "Prooface is not available: " + e10, (Throwable) null, 4, (Object) null);
                                        onProgress(false);
                                        SNSViewModel.throwError$default(this, e10, (Object) null, 2, (Object) null);
                                    }
                                } else if (type.d()) {
                                    fireEvent(new Event.Navigate.ApplicantData(document));
                                } else if (type.h()) {
                                    g.c.a a11 = gVar.a(type);
                                    if (a11 != null && a11.s()) {
                                        z11 = true;
                                    }
                                    if (z11) {
                                        fireEvent(new Event.Navigate.Geolocation(document));
                                    } else {
                                        fireEvent(new Event.Navigate.ProofOfAddress(document));
                                    }
                                } else if (type.e()) {
                                    fireEvent(new Event.Navigate.Ekyc(document));
                                } else {
                                    fireEvent(new Event.Navigate.PreviewPhotoSelfie(document));
                                }
                            }
                        }

                        /* access modifiers changed from: private */
                        public final void startVideoIdentification(List<Document> list) {
                            com.sumsub.log.a aVar = com.sumsub.log.a.f32454a;
                            String a10 = com.sumsub.log.c.a(this);
                            wg.a.d(aVar, a10, "startVideoIdentification: docs " + list.size(), (Throwable) null, 4, (Object) null);
                            if (q0.a()) {
                                this.videoIdentShown = true;
                                fireEvent(new Event.Navigate.VideoIdent(list));
                                return;
                            }
                            onProgress(false);
                            SNSViewModel.throwError$default(this, new Exception("VideoIdent not available"), (Object) null, 2, (Object) null);
                        }

                        public final void clearShownInstructions() {
                            this.shownInstructions.clear();
                        }

                        public final void delayedFinish(@NotNull o oVar, long j10) {
                            y1 unused = k.d(v0.a(this), (CoroutineContext) null, (o0) null, new SNSAppViewModel$delayedFinish$$inlined$launchOnViewModelScope$1(this, (d) null, this, j10, oVar), 3, (Object) null);
                        }

                        public final void executeAfterInstructionsAction(boolean z10) {
                            PendingInstructionsData pendingInstructionsData = getPendingInstructionsData();
                            if (pendingInstructionsData != null) {
                                setPendingInstructionsData((PendingInstructionsData) null);
                                if (z10) {
                                    if (pendingInstructionsData.getPayload() instanceof Event.Navigate) {
                                        ((Event.Navigate) pendingInstructionsData.getPayload()).setIntroParams((c) null);
                                    }
                                    this.shownInstructions.add(prepareInstructionsKey(pendingInstructionsData.getIntroParams()));
                                    if (pendingInstructionsData.getPayload() instanceof Event) {
                                        fireEvent((SNSViewModel.SNSViewModelEvent) pendingInstructionsData.getPayload());
                                    } else {
                                        fireEvent(new Event.AfterInstructionsEvent(true, pendingInstructionsData.getPayload()));
                                    }
                                } else {
                                    fireEvent(new Event.AfterInstructionsEvent(false, pendingInstructionsData.getPayload()));
                                }
                            }
                        }

                        /* access modifiers changed from: protected */
                        public void fireEvent(@NotNull SNSViewModel.SNSViewModelEvent sNSViewModelEvent) {
                            if (sNSViewModelEvent instanceof Event.Navigate) {
                                Event.Navigate navigate = (Event.Navigate) sNSViewModelEvent;
                                if (navigate.getIntroParams() != null) {
                                    c introParams = navigate.getIntroParams();
                                    if (introParams != null) {
                                        resolveInstructions(new c(introParams.g(), introParams.f(), introParams.e(), introParams.h()), (Parcelable) sNSViewModelEvent);
                                        return;
                                    }
                                    return;
                                }
                            }
                            super.fireEvent(sNSViewModelEvent);
                        }

                        public final void moveToNextDocument() {
                            launchWithProgress(new SNSAppViewModel$moveToNextDocument$1(this, (d<? super SNSAppViewModel$moveToNextDocument$1>) null));
                        }

                        public final void onCancel(@NotNull SNSCompletionResult sNSCompletionResult, boolean z10) {
                            com.sumsub.log.a aVar = com.sumsub.log.a.f32454a;
                            String a10 = com.sumsub.log.c.a(this);
                            wg.a.a(aVar, a10, "Cancel verification with reason - " + sNSCompletionResult, (Throwable) null, 4, (Object) null);
                            com.sumsub.sns.core.analytics.f.a(0, 1, (Object) null).a(SdkEvent.Dismiss).a((Pair<String, ? extends Object>[]) new Pair[]{sk.y.a("isDismissMethodCalled", Boolean.valueOf(z10))}).a(true);
                            fireEvent(new Event.Cancel(sNSCompletionResult));
                            try {
                                SNSMobileSDK sNSMobileSDK = SNSMobileSDK.INSTANCE;
                                SNSCompleteHandler completeHandler = sNSMobileSDK.getCompleteHandler();
                                if (completeHandler != null) {
                                    completeHandler.onComplete(sNSCompletionResult, sNSMobileSDK.getState());
                                }
                            } catch (Exception e10) {
                                com.sumsub.log.a aVar2 = com.sumsub.log.a.f32454a;
                                String a11 = com.sumsub.log.c.a(this);
                                String message = e10.getMessage();
                                if (message == null) {
                                    message = "";
                                }
                                aVar2.e(a11, message, e10);
                            }
                            SNSMobileSDK.INSTANCE.shutdown();
                            cancelWaitForLevelChange();
                        }

                        /* access modifiers changed from: protected */
                        public void onCleared() {
                            com.sumsub.sns.core.analytics.b.f33346a.a((Function1<? super SNSTrackEvents, Unit>) null);
                            cancelWaitForLevelChange();
                            super.onCleared();
                        }

                        public final void onDocumentClicked(@NotNull Document document) {
                            launchWithProgress(new SNSAppViewModel$onDocumentClicked$1(this, document, (d<? super SNSAppViewModel$onDocumentClicked$1>) null));
                        }

                        public final void onDocumentUploaded(@NotNull Document document) {
                            com.sumsub.log.a aVar = com.sumsub.log.a.f32454a;
                            String a10 = com.sumsub.log.c.a(this);
                            wg.a.a(aVar, a10, "A user has uploaded document: " + document.getType().c(), (Throwable) null, 4, (Object) null);
                        }

                        public void onHandleError(@NotNull n nVar) {
                            com.sumsub.log.a aVar = com.sumsub.log.a.f32454a;
                            String a10 = com.sumsub.log.c.a(this);
                            wg.a.a(aVar, a10, "On handle error - " + nVar, (Throwable) null, 4, (Object) null);
                            if (nVar instanceof n.a) {
                                onCancel$default(this, new SNSCompletionResult.AbnormalTermination(nVar.a()), false, 2, (Object) null);
                            } else if (nVar instanceof n.b) {
                                onLoad();
                            } else {
                                fireEvent(new Event.HandleError(nVar));
                            }
                        }

                        /* access modifiers changed from: protected */
                        public void onLoad() {
                            launchWithProgress(new SNSAppViewModel$onLoad$1(this, (d<? super SNSAppViewModel$onLoad$1>) null));
                        }

                        public final void onMoveToApplicantStatusScreen(boolean z10, boolean z11) {
                            y1 unused = k.d(v0.a(this), (CoroutineContext) null, (o0) null, new SNSAppViewModel$onMoveToApplicantStatusScreen$$inlined$launchOnViewModelScope$1(this, (d) null, this, z10, z11), 3, (Object) null);
                        }

                        /* access modifiers changed from: protected */
                        public void onPrepared() {
                            super.onPrepared();
                            SNSViewModel.updateState$default(this, false, new SNSAppViewModel$onPrepared$1(this, (d<? super SNSAppViewModel$onPrepared$1>) null), 1, (Object) null);
                        }

                        public final void onProgress(boolean z10) {
                            this.progressState.setValue(Boolean.valueOf(z10));
                        }

                        public final void resolveInstructions(@NotNull c cVar, Parcelable parcelable) {
                            if (parcelable != null) {
                                setPendingInstructionsData(new PendingInstructionsData(cVar, parcelable));
                            }
                            y1 unused = k.d(v0.a(this), (CoroutineContext) null, (o0) null, new SNSAppViewModel$resolveInstructions$1(this, cVar, (d<? super SNSAppViewModel$resolveInstructions$1>) null), 3, (Object) null);
                        }

                        public final void setNetworkState(@NotNull String str) {
                            y1 unused = k.d(v0.a(this), (CoroutineContext) null, (o0) null, new SNSAppViewModel$setNetworkState$$inlined$launchOnViewModelScope$1(this, (d) null, this, str), 3, (Object) null);
                        }

                        /* access modifiers changed from: private */
                        public final Object moveToNextDocument(g gVar, List<Document> list, d<? super Unit> dVar) {
                            Document nextDocument = SNSAppViewModelUtilsKt.nextDocument(list, gVar);
                            if (nextDocument != null) {
                                showPreview(gVar, nextDocument);
                                fireOnStartStep(nextDocument);
                                return Unit.f39065a;
                            } else if (SNSAppViewModelUtilsKt.filterVideoIdentUnSubmittedAndRejectedDocuments(list, gVar) != null) {
                                com.sumsub.log.a aVar = com.sumsub.log.a.f32454a;
                                String a10 = com.sumsub.log.c.a(this);
                                wg.a.d(aVar, a10, "moveToNextStep: videoIdentShown=" + this.videoIdentShown + ", applicantStatus=" + gVar.H().p(), (Throwable) null, 4, (Object) null);
                                if (!this.videoIdentShown || gVar.y()) {
                                    startVideoIdentification(com.sumsub.sns.core.common.h.a(list, gVar));
                                    return Unit.f39065a;
                                }
                                int i10 = WhenMappings.$EnumSwitchMapping$1[gVar.H().p().ordinal()];
                                if (i10 == 1 || i10 == 2) {
                                    onCancel$default(this, new SNSCompletionResult.SuccessTermination((SNSLivenessReason) null, 1, (DefaultConstructorMarker) null), false, 2, (Object) null);
                                } else {
                                    this.videoIdentShown = false;
                                    Object resolveApplicantStatus = resolveApplicantStatus(true, dVar);
                                    if (resolveApplicantStatus == d.f()) {
                                        return resolveApplicantStatus;
                                    }
                                }
                                return Unit.f39065a;
                            } else {
                                Object onStepComplete = onStepComplete(false, dVar);
                                return onStepComplete == d.f() ? onStepComplete : Unit.f39065a;
                            }
                        }

                        /* access modifiers changed from: protected */
                        @NotNull
                        public ViewState getDefaultState() {
                            return new ViewState(false, (Boolean) null, false, (CharSequence) null, (CharSequence) null, 31, (DefaultConstructorMarker) null);
                        }

                        @Metadata(bv = {}, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\r\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u000e\b\b\u0018\u00002\u00020\u0001B?\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u001b\u0010\u001cJH\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0006HÆ\u0001¢\u0006\u0004\b\t\u0010\nJ\t\u0010\f\u001a\u00020\u000bHÖ\u0001J\t\u0010\u000e\u001a\u00020\rHÖ\u0001J\u0013\u0010\u0011\u001a\u00020\u00022\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fHÖ\u0003R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0012\u001a\u0004\b\u0003\u0010\u0013R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0014\u001a\u0004\b\u0004\u0010\u0015R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0012\u001a\u0004\b\u0016\u0010\u0013R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\b\u0010\u0017\u001a\u0004\b\u001a\u0010\u0019¨\u0006\u001d"}, d2 = {"Lcom/sumsub/sns/presentation/screen/SNSAppViewModel$ViewState;", "Lcom/sumsub/sns/core/presentation/base/SNSViewModel$SNSViewModelState;", "", "isSdkPrepared", "isLoading", "loadingIsTooLong", "", "preparedText", "loadingTooLongText", "copy", "(ZLjava/lang/Boolean;ZLjava/lang/CharSequence;Ljava/lang/CharSequence;)Lcom/sumsub/sns/presentation/screen/SNSAppViewModel$ViewState;", "", "toString", "", "hashCode", "", "other", "equals", "Z", "()Z", "Ljava/lang/Boolean;", "()Ljava/lang/Boolean;", "getLoadingIsTooLong", "Ljava/lang/CharSequence;", "getPreparedText", "()Ljava/lang/CharSequence;", "getLoadingTooLongText", "<init>", "(ZLjava/lang/Boolean;ZLjava/lang/CharSequence;Ljava/lang/CharSequence;)V", "idensic-mobile-sdk_release"}, k = 1, mv = {1, 7, 1})
                        public static final class ViewState implements SNSViewModel.SNSViewModelState {
                            private final Boolean isLoading;
                            private final boolean isSdkPrepared;
                            private final boolean loadingIsTooLong;
                            private final CharSequence loadingTooLongText;
                            private final CharSequence preparedText;

                            public ViewState() {
                                this(false, (Boolean) null, false, (CharSequence) null, (CharSequence) null, 31, (DefaultConstructorMarker) null);
                            }

                            public ViewState(boolean z10, Boolean bool, boolean z11, CharSequence charSequence, CharSequence charSequence2) {
                                this.isSdkPrepared = z10;
                                this.isLoading = bool;
                                this.loadingIsTooLong = z11;
                                this.preparedText = charSequence;
                                this.loadingTooLongText = charSequence2;
                            }

                            public static /* synthetic */ ViewState copy$default(ViewState viewState, boolean z10, Boolean bool, boolean z11, CharSequence charSequence, CharSequence charSequence2, int i10, Object obj) {
                                if ((i10 & 1) != 0) {
                                    z10 = viewState.isSdkPrepared;
                                }
                                if ((i10 & 2) != 0) {
                                    bool = viewState.isLoading;
                                }
                                Boolean bool2 = bool;
                                if ((i10 & 4) != 0) {
                                    z11 = viewState.loadingIsTooLong;
                                }
                                boolean z12 = z11;
                                if ((i10 & 8) != 0) {
                                    charSequence = viewState.preparedText;
                                }
                                CharSequence charSequence3 = charSequence;
                                if ((i10 & 16) != 0) {
                                    charSequence2 = viewState.loadingTooLongText;
                                }
                                return viewState.copy(z10, bool2, z12, charSequence3, charSequence2);
                            }

                            @NotNull
                            public final ViewState copy(boolean z10, Boolean bool, boolean z11, CharSequence charSequence, CharSequence charSequence2) {
                                return new ViewState(z10, bool, z11, charSequence, charSequence2);
                            }

                            public boolean equals(Object obj) {
                                if (this == obj) {
                                    return true;
                                }
                                if (!(obj instanceof ViewState)) {
                                    return false;
                                }
                                ViewState viewState = (ViewState) obj;
                                return this.isSdkPrepared == viewState.isSdkPrepared && Intrinsics.a(this.isLoading, viewState.isLoading) && this.loadingIsTooLong == viewState.loadingIsTooLong && Intrinsics.a(this.preparedText, viewState.preparedText) && Intrinsics.a(this.loadingTooLongText, viewState.loadingTooLongText);
                            }

                            public final boolean getLoadingIsTooLong() {
                                return this.loadingIsTooLong;
                            }

                            public final CharSequence getLoadingTooLongText() {
                                return this.loadingTooLongText;
                            }

                            public final CharSequence getPreparedText() {
                                return this.preparedText;
                            }

                            public int hashCode() {
                                boolean z10 = this.isSdkPrepared;
                                boolean z11 = true;
                                if (z10) {
                                    z10 = true;
                                }
                                int i10 = (z10 ? 1 : 0) * true;
                                Boolean bool = this.isLoading;
                                int i11 = 0;
                                int hashCode = (i10 + (bool == null ? 0 : bool.hashCode())) * 31;
                                boolean z12 = this.loadingIsTooLong;
                                if (!z12) {
                                    z11 = z12;
                                }
                                int i12 = (hashCode + (z11 ? 1 : 0)) * 31;
                                CharSequence charSequence = this.preparedText;
                                int hashCode2 = (i12 + (charSequence == null ? 0 : charSequence.hashCode())) * 31;
                                CharSequence charSequence2 = this.loadingTooLongText;
                                if (charSequence2 != null) {
                                    i11 = charSequence2.hashCode();
                                }
                                return hashCode2 + i11;
                            }

                            public final Boolean isLoading() {
                                return this.isLoading;
                            }

                            public final boolean isSdkPrepared() {
                                return this.isSdkPrepared;
                            }

                            @NotNull
                            public String toString() {
                                return "ViewState(isSdkPrepared=" + this.isSdkPrepared + ", isLoading=" + this.isLoading + ", loadingIsTooLong=" + this.loadingIsTooLong + ", preparedText=" + this.preparedText + ", loadingTooLongText=" + this.loadingTooLongText + ')';
                            }

                            /* JADX WARNING: Illegal instructions before constructor call */
                            /* Code decompiled incorrectly, please refer to instructions dump. */
                            public /* synthetic */ ViewState(boolean r5, java.lang.Boolean r6, boolean r7, java.lang.CharSequence r8, java.lang.CharSequence r9, int r10, kotlin.jvm.internal.DefaultConstructorMarker r11) {
                                /*
                                    r4 = this;
                                    r11 = r10 & 1
                                    r0 = 0
                                    if (r11 == 0) goto L_0x0007
                                    r11 = 0
                                    goto L_0x0008
                                L_0x0007:
                                    r11 = r5
                                L_0x0008:
                                    r5 = r10 & 2
                                    r1 = 0
                                    if (r5 == 0) goto L_0x000f
                                    r2 = r1
                                    goto L_0x0010
                                L_0x000f:
                                    r2 = r6
                                L_0x0010:
                                    r5 = r10 & 4
                                    if (r5 == 0) goto L_0x0015
                                    goto L_0x0016
                                L_0x0015:
                                    r0 = r7
                                L_0x0016:
                                    r5 = r10 & 8
                                    if (r5 == 0) goto L_0x001c
                                    r3 = r1
                                    goto L_0x001d
                                L_0x001c:
                                    r3 = r8
                                L_0x001d:
                                    r5 = r10 & 16
                                    if (r5 == 0) goto L_0x0023
                                    r10 = r1
                                    goto L_0x0024
                                L_0x0023:
                                    r10 = r9
                                L_0x0024:
                                    r5 = r4
                                    r6 = r11
                                    r7 = r2
                                    r8 = r0
                                    r9 = r3
                                    r5.<init>(r6, r7, r8, r9, r10)
                                    return
                                */
                                throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sns.presentation.screen.SNSAppViewModel.ViewState.<init>(boolean, java.lang.Boolean, boolean, java.lang.CharSequence, java.lang.CharSequence, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
                            }
                        }

                        /* access modifiers changed from: private */
                        public final void resolveApplicantStatus(g gVar, com.sumsub.sns.core.data.model.e eVar, boolean z10, boolean z11) {
                            com.sumsub.log.a aVar = com.sumsub.log.a.f32454a;
                            String a10 = com.sumsub.log.c.a(this);
                            wg.a.d(aVar, a10, "resolveNextScreenByApplicantStatus: status=" + gVar.I() + ", isCancelled=" + z11, (Throwable) null, 4, (Object) null);
                            this.isInitialStatusShown = true;
                            ReviewStatusType I = gVar.I();
                            ReviewStatusType reviewStatusType = ReviewStatusType.Init;
                            if (I != reviewStatusType || !com.sumsub.sns.core.data.model.f.f(eVar) || !z10 || gVar.y()) {
                                if (gVar.I() == reviewStatusType && com.sumsub.sns.core.data.model.f.d(eVar) && !z10) {
                                    onCancel$default(this, new SNSCompletionResult.SuccessTermination((SNSLivenessReason) null, 1, (DefaultConstructorMarker) null), false, 2, (Object) null);
                                } else if (gVar.I() == ReviewStatusType.Pending && com.sumsub.sns.core.data.model.f.d(eVar)) {
                                    onCancel$default(this, new SNSCompletionResult.SuccessTermination((SNSLivenessReason) null, 1, (DefaultConstructorMarker) null), false, 2, (Object) null);
                                } else if (gVar.L() && com.sumsub.sns.core.data.model.f.b(eVar)) {
                                    onCancel$default(this, new SNSCompletionResult.SuccessTermination((SNSLivenessReason) null, 1, (DefaultConstructorMarker) null), false, 2, (Object) null);
                                } else if (!gVar.M() || !com.sumsub.sns.core.data.model.f.h(eVar)) {
                                    fireEvent(Event.Navigate.ApplicantStatus.INSTANCE);
                                } else if (!z10 || z11) {
                                    onCancel$default(this, new SNSCompletionResult.SuccessTermination((SNSLivenessReason) null, 1, (DefaultConstructorMarker) null), false, 2, (Object) null);
                                } else {
                                    moveToNextDocument();
                                }
                            } else if (z11) {
                                onCancel$default(this, new SNSCompletionResult.SuccessTermination((SNSLivenessReason) null, 1, (DefaultConstructorMarker) null), false, 2, (Object) null);
                            } else {
                                moveToNextDocument();
                            }
                        }
                    }
