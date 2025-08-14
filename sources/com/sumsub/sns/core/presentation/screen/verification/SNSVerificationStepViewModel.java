package com.sumsub.sns.core.presentation.screen.verification;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import androidx.lifecycle.n0;
import androidx.lifecycle.u0;
import androidx.lifecycle.v0;
import com.google.android.exoplayer2.ExoPlayer;
import com.sumsub.sns.core.data.source.applicant.remote.v;
import com.sumsub.sns.core.presentation.base.SNSViewModel;
import java.util.Iterator;
import java.util.concurrent.CancellationException;
import java.util.concurrent.Executors;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.i0;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.y;
import ln.m0;
import ln.o0;
import ln.q1;
import ln.w0;
import ln.y1;
import on.h0;
import on.l0;
import org.jetbrains.annotations.NotNull;
import sk.r;
import sk.u;

@Metadata(bv = {}, d1 = {"\u0000\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\r\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 M2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0006\u0007\u0013\u0015 N$B?\u0012\u0006\u0010\u0018\u001a\u00020\u0016\u0012\u0006\u0010\u001b\u001a\u00020\u0019\u0012\u0006\u0010\u001e\u001a\u00020\u001c\u0012\u0006\u0010\"\u001a\u00020\u001f\u0012\u0006\u0010H\u001a\u00020G\u0012\u0006\u0010J\u001a\u00020I\u0012\u0006\u0010&\u001a\u00020#¢\u0006\u0004\bK\u0010LJ\b\u0010\u0004\u001a\u00020\u0003H\u0014J\u0017\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0000¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\u0007\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u0005H\u0000¢\u0006\u0004\b\u0007\u0010\u000bJ\u0006\u0010\u0007\u001a\u00020\u0003J\u0006\u0010\f\u001a\u00020\u0003J\u0013\u0010\u0007\u001a\u00020\u0002H@ø\u0001\u0000¢\u0006\u0004\b\u0007\u0010\rJ\u001d\u0010\u0007\u001a\u00020\u00022\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH@ø\u0001\u0000¢\u0006\u0004\b\u0007\u0010\u0010J\u001d\u0010\u0013\u001a\u00020\u00022\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H@ø\u0001\u0000¢\u0006\u0004\b\u0013\u0010\u0014J\u001b\u0010\u0007\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u0011H@ø\u0001\u0000¢\u0006\u0004\b\u0007\u0010\u0014J\u0010\u0010\u0013\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u000eH\u0002J\u001b\u0010\u0015\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\u0011H@ø\u0001\u0000¢\u0006\u0004\b\u0015\u0010\u0014R\u0014\u0010\u0018\u001a\u00020\u00168\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0017R\u0014\u0010\u001b\u001a\u00020\u00198\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u001aR\u0014\u0010\u001e\u001a\u00020\u001c8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u001dR\u0014\u0010\"\u001a\u00020\u001f8\u0002X\u0004¢\u0006\u0006\n\u0004\b \u0010!R\u0014\u0010&\u001a\u00020#8\u0002X\u0004¢\u0006\u0006\n\u0004\b$\u0010%R\u0018\u0010*\u001a\u0004\u0018\u00010'8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b(\u0010)R\u0014\u0010-\u001a\u00020+8\u0002X\u0004¢\u0006\u0006\n\u0004\b\f\u0010,R+\u00104\u001a\u00020.2\u0006\u0010/\u001a\u00020.8B@BX\u0002¢\u0006\u0012\n\u0004\b0\u00101\u001a\u0004\b$\u00102\"\u0004\b\u0007\u00103R/\u00109\u001a\u0004\u0018\u0001052\b\u0010/\u001a\u0004\u0018\u0001058B@BX\u0002¢\u0006\u0012\n\u0004\b6\u00101\u001a\u0004\b \u00107\"\u0004\b\u0007\u00108R/\u0010=\u001a\u0004\u0018\u00010\u000e2\b\u0010/\u001a\u0004\u0018\u00010\u000e8B@BX\u0002¢\u0006\u0012\n\u0004\b:\u00101\u001a\u0004\b\u0015\u0010;\"\u0004\b\u0007\u0010<R/\u0010A\u001a\u0004\u0018\u00010\u00112\b\u0010/\u001a\u0004\u0018\u00010\u00118B@BX\u0002¢\u0006\u0012\n\u0004\b>\u00101\u001a\u0004\b\u0013\u0010?\"\u0004\b\u0007\u0010@R \u0010F\u001a\b\u0012\u0004\u0012\u00020\u00020B8\u0016X\u0004¢\u0006\f\n\u0004\bC\u0010D\u001a\u0004\b(\u0010E\u0002\u0004\n\u0002\b\u0019¨\u0006O"}, d2 = {"Lcom/sumsub/sns/core/presentation/screen/verification/SNSVerificationStepViewModel;", "Lcom/sumsub/sns/core/presentation/base/SNSViewModel;", "Lcom/sumsub/sns/core/presentation/screen/verification/SNSVerificationStepViewModel$e;", "", "onPrepared", "", "identifier", "a", "(Ljava/lang/String;)V", "verificationId", "code", "(Ljava/lang/String;Ljava/lang/String;)V", "g", "(Lkotlin/coroutines/d;)Ljava/lang/Object;", "Lcom/sumsub/sns/core/presentation/screen/verification/SNSVerificationStepViewModel$b;", "data", "(Lcom/sumsub/sns/core/presentation/screen/verification/SNSVerificationStepViewModel$b;Lkotlin/coroutines/d;)Ljava/lang/Object;", "Lcom/sumsub/sns/core/data/source/applicant/remote/v;", "response", "b", "(Lcom/sumsub/sns/core/data/source/applicant/remote/v;Lkotlin/coroutines/d;)Ljava/lang/Object;", "c", "Lcom/sumsub/sns/core/presentation/screen/verification/ValidationIdentifierType;", "Lcom/sumsub/sns/core/presentation/screen/verification/ValidationIdentifierType;", "type", "Lcom/sumsub/sns/core/domain/a;", "Lcom/sumsub/sns/core/domain/a;", "countriesUseCase", "Lcom/sumsub/sns/core/domain/n;", "Lcom/sumsub/sns/core/domain/n;", "requestCodeUseCase", "Lcom/sumsub/sns/core/domain/i;", "d", "Lcom/sumsub/sns/core/domain/i;", "checkCodeUseCase", "Landroidx/lifecycle/n0;", "e", "Landroidx/lifecycle/n0;", "savedStateHandle", "Lln/y1;", "f", "Lln/y1;", "countDownTimerJob", "Lln/m0;", "Lln/m0;", "timerScope", "Lcom/sumsub/sns/core/presentation/screen/verification/SNSVerificationStepViewModel$Step;", "<set-?>", "h", "Lcom/sumsub/sns/core/presentation/screen/base/a;", "()Lcom/sumsub/sns/core/presentation/screen/verification/SNSVerificationStepViewModel$Step;", "(Lcom/sumsub/sns/core/presentation/screen/verification/SNSVerificationStepViewModel$Step;)V", "step", "", "i", "()Ljava/lang/CharSequence;", "(Ljava/lang/CharSequence;)V", "currentError", "j", "()Lcom/sumsub/sns/core/presentation/screen/verification/SNSVerificationStepViewModel$b;", "(Lcom/sumsub/sns/core/presentation/screen/verification/SNSVerificationStepViewModel$b;)V", "countdown", "k", "()Lcom/sumsub/sns/core/data/source/applicant/remote/v;", "(Lcom/sumsub/sns/core/data/source/applicant/remote/v;)V", "codeResponse", "Lon/l0;", "l", "Lon/l0;", "()Lon/l0;", "viewState", "Lcom/sumsub/sns/core/data/source/common/a;", "commonRepository", "Lcom/sumsub/sns/core/data/source/dynamic/b;", "dataRepository", "<init>", "(Lcom/sumsub/sns/core/presentation/screen/verification/ValidationIdentifierType;Lcom/sumsub/sns/core/domain/a;Lcom/sumsub/sns/core/domain/n;Lcom/sumsub/sns/core/domain/i;Lcom/sumsub/sns/core/data/source/common/a;Lcom/sumsub/sns/core/data/source/dynamic/b;Landroidx/lifecycle/n0;)V", "m", "Step", "idensic-mobile-sdk-internal_release"}, k = 1, mv = {1, 7, 1})
public final class SNSVerificationStepViewModel extends SNSViewModel<e> {
    @NotNull

    /* renamed from: m  reason: collision with root package name */
    public static final a f34622m = new a((DefaultConstructorMarker) null);

    /* renamed from: n  reason: collision with root package name */
    static final /* synthetic */ kotlin.reflect.l<Object>[] f34623n;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public final ValidationIdentifierType f34624a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final com.sumsub.sns.core.domain.a f34625b;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    public final com.sumsub.sns.core.domain.n f34626c;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    public final com.sumsub.sns.core.domain.i f34627d;
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private final n0 f34628e;

    /* renamed from: f  reason: collision with root package name */
    private y1 f34629f;
    @NotNull

    /* renamed from: g  reason: collision with root package name */
    private final m0 f34630g = ln.n0.a(q1.b(Executors.newSingleThreadExecutor()));
    @NotNull

    /* renamed from: h  reason: collision with root package name */
    private final com.sumsub.sns.core.presentation.screen.base.a f34631h;
    @NotNull

    /* renamed from: i  reason: collision with root package name */
    private final com.sumsub.sns.core.presentation.screen.base.a f34632i;
    @NotNull

    /* renamed from: j  reason: collision with root package name */
    private final com.sumsub.sns.core.presentation.screen.base.a f34633j;
    @NotNull

    /* renamed from: k  reason: collision with root package name */
    private final com.sumsub.sns.core.presentation.screen.base.a f34634k;
    @NotNull

    /* renamed from: l  reason: collision with root package name */
    private final l0<e> f34635l;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/sumsub/sns/core/presentation/screen/verification/SNSVerificationStepViewModel$Step;", "", "(Ljava/lang/String;I)V", "INIT", "VERIFY_CODE", "STATUS", "idensic-mobile-sdk-internal_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    private enum Step {
        INIT,
        VERIFY_CODE,
        STATUS
    }

    @Metadata(bv = {}, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0018\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b!\u0010\"R\u0014\u0010\u0003\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0006\u001a\u00020\u00058\u0002XT¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\u00058\u0002XT¢\u0006\u0006\n\u0004\b\b\u0010\u0007R\u0014\u0010\t\u001a\u00020\u00058\u0002XT¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u0014\u0010\n\u001a\u00020\u00058\u0002XT¢\u0006\u0006\n\u0004\b\n\u0010\u0007R\u0014\u0010\f\u001a\u00020\u000b8\u0002XT¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\u000e\u001a\u00020\u000b8\u0002XT¢\u0006\u0006\n\u0004\b\u000e\u0010\rR\u0014\u0010\u000f\u001a\u00020\u00058\u0002XT¢\u0006\u0006\n\u0004\b\u000f\u0010\u0007R\u0014\u0010\u0010\u001a\u00020\u00058\u0002XT¢\u0006\u0006\n\u0004\b\u0010\u0010\u0007R\u0014\u0010\u0011\u001a\u00020\u00058\u0002XT¢\u0006\u0006\n\u0004\b\u0011\u0010\u0007R\u0014\u0010\u0012\u001a\u00020\u00058\u0002XT¢\u0006\u0006\n\u0004\b\u0012\u0010\u0007R\u0014\u0010\u0013\u001a\u00020\u00058\u0002XT¢\u0006\u0006\n\u0004\b\u0013\u0010\u0007R\u0014\u0010\u0014\u001a\u00020\u00058\u0002XT¢\u0006\u0006\n\u0004\b\u0014\u0010\u0007R\u0014\u0010\u0015\u001a\u00020\u00058\u0002XT¢\u0006\u0006\n\u0004\b\u0015\u0010\u0007R\u0014\u0010\u0016\u001a\u00020\u00058\u0002XT¢\u0006\u0006\n\u0004\b\u0016\u0010\u0007R\u0014\u0010\u0017\u001a\u00020\u00058\u0002XT¢\u0006\u0006\n\u0004\b\u0017\u0010\u0007R\u0014\u0010\u0018\u001a\u00020\u00058\u0002XT¢\u0006\u0006\n\u0004\b\u0018\u0010\u0007R\u0014\u0010\u0019\u001a\u00020\u00058\u0002XT¢\u0006\u0006\n\u0004\b\u0019\u0010\u0007R\u0014\u0010\u001a\u001a\u00020\u00058\u0002XT¢\u0006\u0006\n\u0004\b\u001a\u0010\u0007R\u0014\u0010\u001b\u001a\u00020\u00058\u0002XT¢\u0006\u0006\n\u0004\b\u001b\u0010\u0007R\u0014\u0010\u001c\u001a\u00020\u00058\u0002XT¢\u0006\u0006\n\u0004\b\u001c\u0010\u0007R\u0014\u0010\u001d\u001a\u00020\u00058\u0002XT¢\u0006\u0006\n\u0004\b\u001d\u0010\u0007R\u0014\u0010\u001e\u001a\u00020\u00058\u0002XT¢\u0006\u0006\n\u0004\b\u001e\u0010\u0007R\u0014\u0010\u001f\u001a\u00020\u00058\u0002XT¢\u0006\u0006\n\u0004\b\u001f\u0010\u0007R\u0014\u0010 \u001a\u00020\u00058\u0002XT¢\u0006\u0006\n\u0004\b \u0010\u0007¨\u0006#"}, d2 = {"Lcom/sumsub/sns/core/presentation/screen/verification/SNSVerificationStepViewModel$a;", "", "", "DEFAULT_CODE_LENGTH", "I", "", "KEY_COUNTDOWN", "Ljava/lang/String;", "KEY_CURRENT_ERROR", "KEY_RESPONSE", "KEY_STEP", "", "MILLIS_IN_SEC", "J", "SECS_IN_MINUTE", "SNS_CONFIRMATION_CODE_ACTION_RESEND", "SNS_CONFIRMATION_CODE_EMAIL_SUBTITLE", "SNS_CONFIRMATION_CODE_EMAIL_TITLE", "SNS_CONFIRMATION_CODE_ISNOTVALID", "SNS_CONFIRMATION_CODE_PHONE_SUBTITLE", "SNS_CONFIRMATION_CODE_PHONE_TITLE", "SNS_CONFIRMATION_CODE_RESENDCOUNTDOWN", "SNS_CONFIRMATION_CONTACT_ACTION_SEND", "SNS_CONFIRMATION_CONTACT_EMAIL_ISNOTVALID", "SNS_CONFIRMATION_CONTACT_EMAIL_PLACEHOLDER", "SNS_CONFIRMATION_CONTACT_EMAIL_SUBTITLE", "SNS_CONFIRMATION_CONTACT_EMAIL_TITLE", "SNS_CONFIRMATION_CONTACT_PHONE_SUBTITLE", "SNS_CONFIRMATION_CONTACT_PHONE_TITLE", "SNS_CONFIRMATION_RESULT_EMAIL_FAILURE_TITLE", "SNS_CONFIRMATION_RESULT_EMAIL_SUCCESS_TITLE", "SNS_CONFIRMATION_RESULT_PHONE_FAILURE_TITLE", "SNS_CONFIRMATION_RESULT_PHONE_SUCCESS_TITLE", "<init>", "()V", "idensic-mobile-sdk-internal_release"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0017\b\b\u0018\u00002\u00020\u0001B=\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0007\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b-\u0010.JR\u0010\f\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\u000b\u001a\u00020\nHÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u000e\u001a\u00020\u0007HÖ\u0001J\t\u0010\u000f\u001a\u00020\u0005HÖ\u0001J\u0013\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÖ\u0001J\u0019\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u0005HÖ\u0001R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001a\u001a\u0004\b\u001e\u0010\u001cR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&R\u0017\u0010\t\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b'\u0010$\u001a\u0004\b(\u0010&R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,¨\u0006/"}, d2 = {"Lcom/sumsub/sns/core/presentation/screen/verification/SNSVerificationStepViewModel$b;", "Landroid/os/Parcelable;", "", "title", "subtitle", "", "verificationCodeLength", "", "identifier", "id", "", "secondsRemaining", "a", "(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;J)Lcom/sumsub/sns/core/presentation/screen/verification/SNSVerificationStepViewModel$b;", "toString", "hashCode", "", "other", "", "equals", "describeContents", "Landroid/os/Parcel;", "parcel", "flags", "", "writeToParcel", "Ljava/lang/CharSequence;", "k", "()Ljava/lang/CharSequence;", "b", "j", "c", "Ljava/lang/Integer;", "l", "()Ljava/lang/Integer;", "d", "Ljava/lang/String;", "h", "()Ljava/lang/String;", "e", "g", "f", "J", "i", "()J", "<init>", "(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;J)V", "idensic-mobile-sdk-internal_release"}, k = 1, mv = {1, 7, 1})
    private static final class b implements Parcelable {
        @NotNull
        public static final Parcelable.Creator<b> CREATOR = new a();

        /* renamed from: a  reason: collision with root package name */
        private final CharSequence f34636a;

        /* renamed from: b  reason: collision with root package name */
        private final CharSequence f34637b;

        /* renamed from: c  reason: collision with root package name */
        private final Integer f34638c;
        @NotNull

        /* renamed from: d  reason: collision with root package name */
        private final String f34639d;
        @NotNull

        /* renamed from: e  reason: collision with root package name */
        private final String f34640e;

        /* renamed from: f  reason: collision with root package name */
        private final long f34641f;

        @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
        public static final class a implements Parcelable.Creator<b> {
            @NotNull
            /* renamed from: a */
            public final b createFromParcel(@NotNull Parcel parcel) {
                return new b((CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel), (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel), parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt()), parcel.readString(), parcel.readString(), parcel.readLong());
            }

            @NotNull
            /* renamed from: a */
            public final b[] newArray(int i10) {
                return new b[i10];
            }
        }

        public b(CharSequence charSequence, CharSequence charSequence2, Integer num, @NotNull String str, @NotNull String str2, long j10) {
            this.f34636a = charSequence;
            this.f34637b = charSequence2;
            this.f34638c = num;
            this.f34639d = str;
            this.f34640e = str2;
            this.f34641f = j10;
        }

        public static /* synthetic */ b a(b bVar, CharSequence charSequence, CharSequence charSequence2, Integer num, String str, String str2, long j10, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                charSequence = bVar.f34636a;
            }
            if ((i10 & 2) != 0) {
                charSequence2 = bVar.f34637b;
            }
            CharSequence charSequence3 = charSequence2;
            if ((i10 & 4) != 0) {
                num = bVar.f34638c;
            }
            Integer num2 = num;
            if ((i10 & 8) != 0) {
                str = bVar.f34639d;
            }
            String str3 = str;
            if ((i10 & 16) != 0) {
                str2 = bVar.f34640e;
            }
            String str4 = str2;
            if ((i10 & 32) != 0) {
                j10 = bVar.f34641f;
            }
            return bVar.a(charSequence, charSequence3, num2, str3, str4, j10);
        }

        @NotNull
        public final b a(CharSequence charSequence, CharSequence charSequence2, Integer num, @NotNull String str, @NotNull String str2, long j10) {
            return new b(charSequence, charSequence2, num, str, str2, j10);
        }

        public int describeContents() {
            return 0;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return Intrinsics.a(this.f34636a, bVar.f34636a) && Intrinsics.a(this.f34637b, bVar.f34637b) && Intrinsics.a(this.f34638c, bVar.f34638c) && Intrinsics.a(this.f34639d, bVar.f34639d) && Intrinsics.a(this.f34640e, bVar.f34640e) && this.f34641f == bVar.f34641f;
        }

        @NotNull
        public final String g() {
            return this.f34640e;
        }

        @NotNull
        public final String h() {
            return this.f34639d;
        }

        public int hashCode() {
            CharSequence charSequence = this.f34636a;
            int i10 = 0;
            int hashCode = (charSequence == null ? 0 : charSequence.hashCode()) * 31;
            CharSequence charSequence2 = this.f34637b;
            int hashCode2 = (hashCode + (charSequence2 == null ? 0 : charSequence2.hashCode())) * 31;
            Integer num = this.f34638c;
            if (num != null) {
                i10 = num.hashCode();
            }
            return ((((((hashCode2 + i10) * 31) + this.f34639d.hashCode()) * 31) + this.f34640e.hashCode()) * 31) + androidx.privacysandbox.ads.adservices.topics.d.a(this.f34641f);
        }

        public final long i() {
            return this.f34641f;
        }

        public final CharSequence j() {
            return this.f34637b;
        }

        public final CharSequence k() {
            return this.f34636a;
        }

        public final Integer l() {
            return this.f34638c;
        }

        @NotNull
        public String toString() {
            return "CountdownData(title=" + this.f34636a + ", subtitle=" + this.f34637b + ", verificationCodeLength=" + this.f34638c + ", identifier=" + this.f34639d + ", id=" + this.f34640e + ", secondsRemaining=" + this.f34641f + ')';
        }

        public void writeToParcel(@NotNull Parcel parcel, int i10) {
            int i11;
            TextUtils.writeToParcel(this.f34636a, parcel, i10);
            TextUtils.writeToParcel(this.f34637b, parcel, i10);
            Integer num = this.f34638c;
            if (num == null) {
                i11 = 0;
            } else {
                parcel.writeInt(1);
                i11 = num.intValue();
            }
            parcel.writeInt(i11);
            parcel.writeString(this.f34639d);
            parcel.writeString(this.f34640e);
            parcel.writeLong(this.f34641f);
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b0\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/sumsub/sns/core/presentation/screen/verification/SNSVerificationStepViewModel$c;", "Lcom/sumsub/sns/core/presentation/base/SNSViewModel$SNSViewModelEvent;", "<init>", "()V", "a", "b", "Lcom/sumsub/sns/core/presentation/screen/verification/SNSVerificationStepViewModel$c$a;", "Lcom/sumsub/sns/core/presentation/screen/verification/SNSVerificationStepViewModel$c$b;", "idensic-mobile-sdk-internal_release"}, k = 1, mv = {1, 7, 1})
    public static abstract class c implements SNSViewModel.SNSViewModelEvent {

        @Metadata(bv = {}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/sumsub/sns/core/presentation/screen/verification/SNSVerificationStepViewModel$c$a;", "Lcom/sumsub/sns/core/presentation/screen/verification/SNSVerificationStepViewModel$c;", "<init>", "()V", "idensic-mobile-sdk-internal_release"}, k = 1, mv = {1, 7, 1})
        public static final class a extends c {
            @NotNull

            /* renamed from: a  reason: collision with root package name */
            public static final a f34642a = new a();

            private a() {
                super((DefaultConstructorMarker) null);
            }
        }

        @Metadata(bv = {}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/sumsub/sns/core/presentation/screen/verification/SNSVerificationStepViewModel$c$b;", "Lcom/sumsub/sns/core/presentation/screen/verification/SNSVerificationStepViewModel$c;", "<init>", "()V", "idensic-mobile-sdk-internal_release"}, k = 1, mv = {1, 7, 1})
        public static final class b extends c {
            @NotNull

            /* renamed from: a  reason: collision with root package name */
            public static final b f34643a = new b();

            private b() {
                super((DefaultConstructorMarker) null);
            }
        }

        private c() {
        }

        public /* synthetic */ c(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\u0006\u0010\u000f\u001a\u00020\f\u0012\u0006\u0010\u0013\u001a\u00020\u0010\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0016¢\u0006\u0004\b\u0018\u0010\u0019J7\u0010\n\u001a\u00028\u0000\"\b\b\u0000\u0010\u0003*\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u00062\u0006\u0010\t\u001a\u00020\bH\u0014¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\u000f\u001a\u00020\f8\u0002X\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0014\u0010\u0013\u001a\u00020\u00108\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012¨\u0006\u001a"}, d2 = {"Lcom/sumsub/sns/core/presentation/screen/verification/SNSVerificationStepViewModel$d;", "Landroidx/lifecycle/a;", "Landroidx/lifecycle/u0;", "T", "", "key", "Ljava/lang/Class;", "modelClass", "Landroidx/lifecycle/n0;", "handle", "create", "(Ljava/lang/String;Ljava/lang/Class;Landroidx/lifecycle/n0;)Landroidx/lifecycle/u0;", "Lcom/sumsub/sns/core/presentation/screen/verification/ValidationIdentifierType;", "a", "Lcom/sumsub/sns/core/presentation/screen/verification/ValidationIdentifierType;", "type", "Lcom/sumsub/sns/core/a;", "b", "Lcom/sumsub/sns/core/a;", "serviceLocator", "Lb3/d;", "owner", "Landroid/os/Bundle;", "args", "<init>", "(Lb3/d;Lcom/sumsub/sns/core/presentation/screen/verification/ValidationIdentifierType;Lcom/sumsub/sns/core/a;Landroid/os/Bundle;)V", "idensic-mobile-sdk-internal_release"}, k = 1, mv = {1, 7, 1})
    public static final class d extends androidx.lifecycle.a {
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        private final ValidationIdentifierType f34644a;
        @NotNull

        /* renamed from: b  reason: collision with root package name */
        private final com.sumsub.sns.core.a f34645b;

        public d(@NotNull b3.d dVar, @NotNull ValidationIdentifierType validationIdentifierType, @NotNull com.sumsub.sns.core.a aVar, Bundle bundle) {
            super(dVar, bundle);
            this.f34644a = validationIdentifierType;
            this.f34645b = aVar;
        }

        /* access modifiers changed from: protected */
        @NotNull
        public <T extends u0> T create(@NotNull String str, @NotNull Class<T> cls, @NotNull n0 n0Var) {
            return new SNSVerificationStepViewModel(this.f34644a, new com.sumsub.sns.core.domain.a(this.f34645b.k(), this.f34645b.m()), new com.sumsub.sns.core.domain.n(this.f34645b.w(), this.f34645b.e()), new com.sumsub.sns.core.domain.i(this.f34645b.w(), this.f34645b.e()), this.f34645b.k(), this.f34645b.m(), n0Var);
        }
    }

    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public /* synthetic */ class f {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f34673a;

        static {
            int[] iArr = new int[ValidationIdentifierType.values().length];
            iArr[ValidationIdentifierType.EMAIL.ordinal()] = 1;
            iArr[ValidationIdentifierType.PHONE.ordinal()] = 2;
            f34673a = iArr;
        }
    }

    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    @kotlin.coroutines.jvm.internal.f(c = "com.sumsub.sns.core.presentation.screen.verification.SNSVerificationStepViewModel", f = "SNSVerificationStepViewModel.kt", l = {209, 211, 215, 219}, m = "buildCountDownData")
    static final class g extends kotlin.coroutines.jvm.internal.d {

        /* renamed from: a  reason: collision with root package name */
        Object f34674a;

        /* renamed from: b  reason: collision with root package name */
        Object f34675b;

        /* renamed from: c  reason: collision with root package name */
        /* synthetic */ Object f34676c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ SNSVerificationStepViewModel f34677d;

        /* renamed from: e  reason: collision with root package name */
        int f34678e;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        g(SNSVerificationStepViewModel sNSVerificationStepViewModel, kotlin.coroutines.d<? super g> dVar) {
            super(dVar);
            this.f34677d = sNSVerificationStepViewModel;
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            this.f34676c = obj;
            this.f34678e |= Integer.MIN_VALUE;
            return this.f34677d.a((v) null, (kotlin.coroutines.d<? super b>) this);
        }
    }

    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    @kotlin.coroutines.jvm.internal.f(c = "com.sumsub.sns.core.presentation.screen.verification.SNSVerificationStepViewModel", f = "SNSVerificationStepViewModel.kt", l = {82, 83, 84, 86, 91, 94, 95, 97, 102, 105}, m = "buildInitState")
    static final class h extends kotlin.coroutines.jvm.internal.d {

        /* renamed from: a  reason: collision with root package name */
        Object f34679a;

        /* renamed from: b  reason: collision with root package name */
        Object f34680b;

        /* renamed from: c  reason: collision with root package name */
        Object f34681c;

        /* renamed from: d  reason: collision with root package name */
        Object f34682d;

        /* renamed from: e  reason: collision with root package name */
        /* synthetic */ Object f34683e;

        /* renamed from: f  reason: collision with root package name */
        final /* synthetic */ SNSVerificationStepViewModel f34684f;

        /* renamed from: g  reason: collision with root package name */
        int f34685g;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        h(SNSVerificationStepViewModel sNSVerificationStepViewModel, kotlin.coroutines.d<? super h> dVar) {
            super(dVar);
            this.f34684f = sNSVerificationStepViewModel;
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            this.f34683e = obj;
            this.f34685g |= Integer.MIN_VALUE;
            return this.f34684f.a((kotlin.coroutines.d<? super e>) this);
        }
    }

    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    @kotlin.coroutines.jvm.internal.f(c = "com.sumsub.sns.core.presentation.screen.verification.SNSVerificationStepViewModel", f = "SNSVerificationStepViewModel.kt", l = {150, 152, 162, 164, 168}, m = "buildStatusState")
    static final class i extends kotlin.coroutines.jvm.internal.d {

        /* renamed from: a  reason: collision with root package name */
        Object f34686a;

        /* renamed from: b  reason: collision with root package name */
        Object f34687b;

        /* renamed from: c  reason: collision with root package name */
        /* synthetic */ Object f34688c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ SNSVerificationStepViewModel f34689d;

        /* renamed from: e  reason: collision with root package name */
        int f34690e;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        i(SNSVerificationStepViewModel sNSVerificationStepViewModel, kotlin.coroutines.d<? super i> dVar) {
            super(dVar);
            this.f34689d = sNSVerificationStepViewModel;
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            this.f34688c = obj;
            this.f34690e |= Integer.MIN_VALUE;
            return this.f34689d.b((v) null, (kotlin.coroutines.d<? super e>) this);
        }
    }

    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    @kotlin.coroutines.jvm.internal.f(c = "com.sumsub.sns.core.presentation.screen.verification.SNSVerificationStepViewModel", f = "SNSVerificationStepViewModel.kt", l = {123, 132}, m = "buildVerifyCodeState")
    static final class j extends kotlin.coroutines.jvm.internal.d {

        /* renamed from: a  reason: collision with root package name */
        Object f34691a;

        /* renamed from: b  reason: collision with root package name */
        Object f34692b;

        /* renamed from: c  reason: collision with root package name */
        Object f34693c;

        /* renamed from: d  reason: collision with root package name */
        Object f34694d;

        /* renamed from: e  reason: collision with root package name */
        Object f34695e;

        /* renamed from: f  reason: collision with root package name */
        long f34696f;

        /* renamed from: g  reason: collision with root package name */
        /* synthetic */ Object f34697g;

        /* renamed from: h  reason: collision with root package name */
        final /* synthetic */ SNSVerificationStepViewModel f34698h;

        /* renamed from: i  reason: collision with root package name */
        int f34699i;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        j(SNSVerificationStepViewModel sNSVerificationStepViewModel, kotlin.coroutines.d<? super j> dVar) {
            super(dVar);
            this.f34698h = sNSVerificationStepViewModel;
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            this.f34697g = obj;
            this.f34699i |= Integer.MIN_VALUE;
            return this.f34698h.a((b) null, (kotlin.coroutines.d<? super e>) this);
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0004\u001a\u00020\u0003\"\b\b\u0000\u0010\u0001*\u00020\u0000*\u00020\u0002H@"}, d2 = {"Lcom/sumsub/sns/core/presentation/base/SNSViewModel$SNSViewModelState;", "T", "Lln/m0;", "", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    @kotlin.coroutines.jvm.internal.f(c = "com.sumsub.sns.core.presentation.screen.verification.SNSVerificationStepViewModel$checkCode$$inlined$launchOnViewModelScope$1", f = "SNSVerificationStepViewModel.kt", l = {410, 412, 416}, m = "invokeSuspend")
    public static final class k extends kotlin.coroutines.jvm.internal.l implements Function2<m0, kotlin.coroutines.d<? super Unit>, Object> {

        /* renamed from: a  reason: collision with root package name */
        int f34700a;

        /* renamed from: b  reason: collision with root package name */
        private /* synthetic */ Object f34701b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ SNSViewModel f34702c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ SNSVerificationStepViewModel f34703d;

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ String f34704e;

        /* renamed from: f  reason: collision with root package name */
        final /* synthetic */ String f34705f;

        /* renamed from: g  reason: collision with root package name */
        Object f34706g;

        /* renamed from: h  reason: collision with root package name */
        Object f34707h;

        /* renamed from: i  reason: collision with root package name */
        Object f34708i;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public k(SNSViewModel sNSViewModel, kotlin.coroutines.d dVar, SNSVerificationStepViewModel sNSVerificationStepViewModel, String str, String str2) {
            super(2, dVar);
            this.f34702c = sNSViewModel;
            this.f34703d = sNSVerificationStepViewModel;
            this.f34704e = str;
            this.f34705f = str2;
        }

        /* renamed from: a */
        public final Object invoke(@NotNull m0 m0Var, kotlin.coroutines.d<? super Unit> dVar) {
            return ((k) create(m0Var, dVar)).invokeSuspend(Unit.f39065a);
        }

        @NotNull
        public final kotlin.coroutines.d<Unit> create(Object obj, @NotNull kotlin.coroutines.d<?> dVar) {
            k kVar = new k(this.f34702c, dVar, this.f34703d, this.f34704e, this.f34705f);
            kVar.f34701b = obj;
            return kVar;
        }

        /* JADX WARNING: Code restructure failed: missing block: B:14:0x0037, code lost:
            r3 = r6;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:20:0x004b, code lost:
            r3 = r1;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:41:0x00bd, code lost:
            r12 = move-exception;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:42:0x00be, code lost:
            com.sumsub.sns.core.presentation.base.SNSViewModel.throwError$default(r11.f34702c, r12, (java.lang.Object) null, 2, (java.lang.Object) null);
         */
        /* JADX WARNING: Code restructure failed: missing block: B:43:0x00c4, code lost:
            r3 = r12;
         */
        /* JADX WARNING: Exception block dominator not found, dom blocks: [B:6:0x001f, B:11:0x0032] */
        /* JADX WARNING: Exception block dominator not found, dom blocks: [B:6:0x001f, B:17:0x003e] */
        /* JADX WARNING: Exception block dominator not found, dom blocks: [B:6:0x001f, B:23:0x0055] */
        /* JADX WARNING: Removed duplicated region for block: B:35:0x0097 A[Catch:{ CancellationException -> 0x00c4, Exception -> 0x00bd }] */
        /* JADX WARNING: Removed duplicated region for block: B:41:0x00bd A[ExcHandler: Exception (r12v2 'e' java.lang.Exception A[CUSTOM_DECLARE]), Splitter:B:6:0x001f] */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r12) {
            /*
                r11 = this;
                java.lang.Object r0 = vk.d.f()
                int r1 = r11.f34700a
                r2 = 0
                r3 = 3
                r4 = 0
                r5 = 2
                r6 = 1
                if (r1 == 0) goto L_0x004e
                if (r1 == r6) goto L_0x003a
                if (r1 == r5) goto L_0x002c
                if (r1 != r3) goto L_0x0024
                java.lang.Object r0 = r11.f34708i
                com.sumsub.sns.core.presentation.screen.verification.SNSVerificationStepViewModel r0 = (com.sumsub.sns.core.presentation.screen.verification.SNSVerificationStepViewModel) r0
                java.lang.Object r1 = r11.f34707h
                java.lang.Throwable r1 = (java.lang.Throwable) r1
                java.lang.Object r3 = r11.f34701b
                ln.m0 r3 = (ln.m0) r3
                sk.u.b(r12)     // Catch:{ CancellationException -> 0x00c5, Exception -> 0x00bd }
                goto L_0x00ae
            L_0x0024:
                java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r12.<init>(r0)
                throw r12
            L_0x002c:
                java.lang.Object r1 = r11.f34706g
                java.lang.Object r6 = r11.f34701b
                ln.m0 r6 = (ln.m0) r6
                sk.u.b(r12)     // Catch:{ CancellationException -> 0x0037, Exception -> 0x00bd }
                r12 = r6
                goto L_0x008c
            L_0x0037:
                r3 = r6
                goto L_0x00c5
            L_0x003a:
                java.lang.Object r1 = r11.f34701b
                ln.m0 r1 = (ln.m0) r1
                sk.u.b(r12)     // Catch:{ CancellationException -> 0x004b, Exception -> 0x00bd }
                sk.t r12 = (sk.t) r12     // Catch:{ CancellationException -> 0x004b, Exception -> 0x00bd }
                java.lang.Object r12 = r12.j()     // Catch:{ CancellationException -> 0x004b, Exception -> 0x00bd }
                r10 = r1
                r1 = r12
                r12 = r10
                goto L_0x0074
            L_0x004b:
                r3 = r1
                goto L_0x00c5
            L_0x004e:
                sk.u.b(r12)
                java.lang.Object r12 = r11.f34701b
                ln.m0 r12 = (ln.m0) r12
                com.sumsub.sns.core.presentation.screen.verification.SNSVerificationStepViewModel r1 = r11.f34703d     // Catch:{ CancellationException -> 0x00c4, Exception -> 0x00bd }
                r1.a((java.lang.CharSequence) r4)     // Catch:{ CancellationException -> 0x00c4, Exception -> 0x00bd }
                com.sumsub.sns.core.presentation.screen.verification.SNSVerificationStepViewModel r1 = r11.f34703d     // Catch:{ CancellationException -> 0x00c4, Exception -> 0x00bd }
                r1.showProgress(r6)     // Catch:{ CancellationException -> 0x00c4, Exception -> 0x00bd }
                com.sumsub.sns.core.presentation.screen.verification.SNSVerificationStepViewModel r1 = r11.f34703d     // Catch:{ CancellationException -> 0x00c4, Exception -> 0x00bd }
                com.sumsub.sns.core.domain.i r1 = r1.f34627d     // Catch:{ CancellationException -> 0x00c4, Exception -> 0x00bd }
                java.lang.String r7 = r11.f34704e     // Catch:{ CancellationException -> 0x00c4, Exception -> 0x00bd }
                java.lang.String r8 = r11.f34705f     // Catch:{ CancellationException -> 0x00c4, Exception -> 0x00bd }
                r11.f34701b = r12     // Catch:{ CancellationException -> 0x00c4, Exception -> 0x00bd }
                r11.f34700a = r6     // Catch:{ CancellationException -> 0x00c4, Exception -> 0x00bd }
                java.lang.Object r1 = r1.a(r7, r8, r11)     // Catch:{ CancellationException -> 0x00c4, Exception -> 0x00bd }
                if (r1 != r0) goto L_0x0074
                return r0
            L_0x0074:
                boolean r6 = sk.t.h(r1)     // Catch:{ CancellationException -> 0x00c4, Exception -> 0x00bd }
                if (r6 == 0) goto L_0x0091
                r6 = r1
                com.sumsub.sns.core.data.source.applicant.remote.v r6 = (com.sumsub.sns.core.data.source.applicant.remote.v) r6     // Catch:{ CancellationException -> 0x00c4, Exception -> 0x00bd }
                com.sumsub.sns.core.presentation.screen.verification.SNSVerificationStepViewModel r7 = r11.f34703d     // Catch:{ CancellationException -> 0x00c4, Exception -> 0x00bd }
                r11.f34701b = r12     // Catch:{ CancellationException -> 0x00c4, Exception -> 0x00bd }
                r11.f34706g = r1     // Catch:{ CancellationException -> 0x00c4, Exception -> 0x00bd }
                r11.f34700a = r5     // Catch:{ CancellationException -> 0x00c4, Exception -> 0x00bd }
                java.lang.Object r6 = r7.c(r6, r11)     // Catch:{ CancellationException -> 0x00c4, Exception -> 0x00bd }
                if (r6 != r0) goto L_0x008c
                return r0
            L_0x008c:
                com.sumsub.sns.core.presentation.screen.verification.SNSVerificationStepViewModel r6 = r11.f34703d     // Catch:{ CancellationException -> 0x00c4, Exception -> 0x00bd }
                r6.showProgress(r2)     // Catch:{ CancellationException -> 0x00c4, Exception -> 0x00bd }
            L_0x0091:
                java.lang.Throwable r6 = sk.t.e(r1)     // Catch:{ CancellationException -> 0x00c4, Exception -> 0x00bd }
                if (r6 == 0) goto L_0x00d3
                com.sumsub.sns.core.presentation.screen.verification.SNSVerificationStepViewModel r7 = r11.f34703d     // Catch:{ CancellationException -> 0x00c4, Exception -> 0x00bd }
                r11.f34701b = r12     // Catch:{ CancellationException -> 0x00c4, Exception -> 0x00bd }
                r11.f34706g = r1     // Catch:{ CancellationException -> 0x00c4, Exception -> 0x00bd }
                r11.f34707h = r6     // Catch:{ CancellationException -> 0x00c4, Exception -> 0x00bd }
                r11.f34708i = r7     // Catch:{ CancellationException -> 0x00c4, Exception -> 0x00bd }
                r11.f34700a = r3     // Catch:{ CancellationException -> 0x00c4, Exception -> 0x00bd }
                java.lang.Object r1 = r7.getStrings(r11)     // Catch:{ CancellationException -> 0x00c4, Exception -> 0x00bd }
                if (r1 != r0) goto L_0x00aa
                return r0
            L_0x00aa:
                r3 = r12
                r12 = r1
                r1 = r6
                r0 = r7
            L_0x00ae:
                com.sumsub.sns.core.data.source.dynamic.b$c r12 = (com.sumsub.sns.core.data.source.dynamic.b.c) r12     // Catch:{ CancellationException -> 0x00c5, Exception -> 0x00bd }
                java.lang.String r12 = com.sumsub.sns.core.common.m.a((java.lang.Throwable) r1, (com.sumsub.sns.core.data.source.dynamic.b.c) r12)     // Catch:{ CancellationException -> 0x00c5, Exception -> 0x00bd }
                r0.a((java.lang.CharSequence) r12)     // Catch:{ CancellationException -> 0x00c5, Exception -> 0x00bd }
                com.sumsub.sns.core.presentation.screen.verification.SNSVerificationStepViewModel r12 = r11.f34703d     // Catch:{ CancellationException -> 0x00c5, Exception -> 0x00bd }
                r12.showProgress(r2)     // Catch:{ CancellationException -> 0x00c5, Exception -> 0x00bd }
                goto L_0x00d3
            L_0x00bd:
                r12 = move-exception
                com.sumsub.sns.core.presentation.base.SNSViewModel r0 = r11.f34702c
                com.sumsub.sns.core.presentation.base.SNSViewModel.throwError$default(r0, r12, r4, r5, r4)
                goto L_0x00d3
            L_0x00c4:
                r3 = r12
            L_0x00c5:
                com.sumsub.log.a r4 = com.sumsub.log.a.f32454a
                java.lang.String r5 = com.sumsub.log.c.a(r3)
                r7 = 0
                r8 = 4
                r9 = 0
                java.lang.String r6 = "CancellationException happened"
                wg.a.a(r4, r5, r6, r7, r8, r9)
            L_0x00d3:
                kotlin.Unit r12 = kotlin.Unit.f39065a
                return r12
            */
            throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sns.core.presentation.screen.verification.SNSVerificationStepViewModel.k.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H@"}, d2 = {"Lln/m0;", "", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    @kotlin.coroutines.jvm.internal.f(c = "com.sumsub.sns.core.presentation.screen.verification.SNSVerificationStepViewModel$onPrepared$2$1", f = "SNSVerificationStepViewModel.kt", l = {180}, m = "invokeSuspend")
    static final class l extends kotlin.coroutines.jvm.internal.l implements Function2<m0, kotlin.coroutines.d<? super Unit>, Object> {

        /* renamed from: a  reason: collision with root package name */
        int f34709a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ SNSVerificationStepViewModel f34710b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ v f34711c;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        l(SNSVerificationStepViewModel sNSVerificationStepViewModel, v vVar, kotlin.coroutines.d<? super l> dVar) {
            super(2, dVar);
            this.f34710b = sNSVerificationStepViewModel;
            this.f34711c = vVar;
        }

        /* renamed from: a */
        public final Object invoke(@NotNull m0 m0Var, kotlin.coroutines.d<? super Unit> dVar) {
            return ((l) create(m0Var, dVar)).invokeSuspend(Unit.f39065a);
        }

        @NotNull
        public final kotlin.coroutines.d<Unit> create(Object obj, @NotNull kotlin.coroutines.d<?> dVar) {
            return new l(this.f34710b, this.f34711c, dVar);
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            Object f10 = d.f();
            int i10 = this.f34709a;
            if (i10 == 0) {
                u.b(obj);
                SNSVerificationStepViewModel sNSVerificationStepViewModel = this.f34710b;
                v vVar = this.f34711c;
                this.f34709a = 1;
                if (sNSVerificationStepViewModel.c(vVar, this) == f10) {
                    return f10;
                }
            } else if (i10 == 1) {
                u.b(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            return Unit.f39065a;
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0004\u001a\u00020\u0003\"\b\b\u0000\u0010\u0001*\u00020\u0000*\u00020\u0002H@"}, d2 = {"Lcom/sumsub/sns/core/presentation/base/SNSViewModel$SNSViewModelState;", "T", "Lln/m0;", "", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    @kotlin.coroutines.jvm.internal.f(c = "com.sumsub.sns.core.presentation.screen.verification.SNSVerificationStepViewModel$requestCode$$inlined$launchOnViewModelScope$1", f = "SNSVerificationStepViewModel.kt", l = {412, 418, 420, 424}, m = "invokeSuspend")
    public static final class m extends kotlin.coroutines.jvm.internal.l implements Function2<m0, kotlin.coroutines.d<? super Unit>, Object> {

        /* renamed from: a  reason: collision with root package name */
        int f34712a;

        /* renamed from: b  reason: collision with root package name */
        private /* synthetic */ Object f34713b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ SNSViewModel f34714c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ SNSVerificationStepViewModel f34715d;

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ String f34716e;

        /* renamed from: f  reason: collision with root package name */
        Object f34717f;

        /* renamed from: g  reason: collision with root package name */
        Object f34718g;

        /* renamed from: h  reason: collision with root package name */
        Object f34719h;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public m(SNSViewModel sNSViewModel, kotlin.coroutines.d dVar, SNSVerificationStepViewModel sNSVerificationStepViewModel, String str) {
            super(2, dVar);
            this.f34714c = sNSViewModel;
            this.f34715d = sNSVerificationStepViewModel;
            this.f34716e = str;
        }

        /* renamed from: a */
        public final Object invoke(@NotNull m0 m0Var, kotlin.coroutines.d<? super Unit> dVar) {
            return ((m) create(m0Var, dVar)).invokeSuspend(Unit.f39065a);
        }

        @NotNull
        public final kotlin.coroutines.d<Unit> create(Object obj, @NotNull kotlin.coroutines.d<?> dVar) {
            m mVar = new m(this.f34714c, dVar, this.f34715d, this.f34716e);
            mVar.f34713b = obj;
            return mVar;
        }

        /* JADX WARNING: Code restructure failed: missing block: B:17:0x004d, code lost:
            r2 = r1;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:58:0x0127, code lost:
            r7 = r1;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:60:0x0129, code lost:
            r11 = move-exception;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:61:0x012a, code lost:
            com.sumsub.sns.core.presentation.base.SNSViewModel.throwError$default(r10.f34714c, r11, (java.lang.Object) null, 2, (java.lang.Object) null);
         */
        /* JADX WARNING: Code restructure failed: missing block: B:62:0x0130, code lost:
            r2 = r11;
         */
        /* JADX WARNING: Exception block dominator not found, dom blocks: [B:7:0x0022, B:12:0x0039] */
        /* JADX WARNING: Exception block dominator not found, dom blocks: [B:7:0x0022, B:15:0x0042] */
        /* JADX WARNING: Exception block dominator not found, dom blocks: [B:7:0x0022, B:23:0x0064] */
        /* JADX WARNING: Exception block dominator not found, dom blocks: [B:7:0x0022, B:39:0x00ca] */
        /* JADX WARNING: Removed duplicated region for block: B:42:0x00d0 A[Catch:{ CancellationException -> 0x0127, Exception -> 0x0129 }] */
        /* JADX WARNING: Removed duplicated region for block: B:52:0x00fb A[Catch:{ CancellationException -> 0x0127, Exception -> 0x0129 }] */
        /* JADX WARNING: Removed duplicated region for block: B:60:0x0129 A[ExcHandler: Exception (r11v2 'e' java.lang.Exception A[CUSTOM_DECLARE]), Splitter:B:7:0x0022] */
        /* JADX WARNING: Unknown top exception splitter block from list: {B:56:0x0111=Splitter:B:56:0x0111, B:32:0x0097=Splitter:B:32:0x0097, B:46:0x00e9=Splitter:B:46:0x00e9, B:34:0x00aa=Splitter:B:34:0x00aa, B:39:0x00ca=Splitter:B:39:0x00ca} */
        /* JADX WARNING: Unknown top exception splitter block from list: {B:56:0x0111=Splitter:B:56:0x0111, B:32:0x0097=Splitter:B:32:0x0097} */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r11) {
            /*
                r10 = this;
                java.lang.Object r0 = vk.d.f()
                int r1 = r10.f34712a
                r2 = 4
                r3 = 3
                r4 = 0
                r5 = 0
                r6 = 2
                r7 = 1
                if (r1 == 0) goto L_0x005d
                if (r1 == r7) goto L_0x0050
                if (r1 == r6) goto L_0x003e
                if (r1 == r3) goto L_0x002f
                if (r1 != r2) goto L_0x0027
                java.lang.Object r0 = r10.f34719h
                com.sumsub.sns.core.presentation.screen.verification.SNSVerificationStepViewModel r0 = (com.sumsub.sns.core.presentation.screen.verification.SNSVerificationStepViewModel) r0
                java.lang.Object r1 = r10.f34718g
                java.lang.Throwable r1 = (java.lang.Throwable) r1
                java.lang.Object r2 = r10.f34713b
                ln.m0 r2 = (ln.m0) r2
                sk.u.b(r11)     // Catch:{ CancellationException -> 0x0131, Exception -> 0x0129 }
                goto L_0x0111
            L_0x0027:
                java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r11.<init>(r0)
                throw r11
            L_0x002f:
                java.lang.Object r1 = r10.f34718g
                com.sumsub.sns.core.presentation.screen.verification.SNSVerificationStepViewModel r1 = (com.sumsub.sns.core.presentation.screen.verification.SNSVerificationStepViewModel) r1
                java.lang.Object r3 = r10.f34717f
                java.lang.Object r7 = r10.f34713b
                ln.m0 r7 = (ln.m0) r7
                sk.u.b(r11)     // Catch:{ CancellationException -> 0x0132, Exception -> 0x0129 }
                goto L_0x00e9
            L_0x003e:
                java.lang.Object r1 = r10.f34713b
                ln.m0 r1 = (ln.m0) r1
                sk.u.b(r11)     // Catch:{ CancellationException -> 0x004d, Exception -> 0x0129 }
                sk.t r11 = (sk.t) r11     // Catch:{ CancellationException -> 0x004d, Exception -> 0x0129 }
                java.lang.Object r11 = r11.j()     // Catch:{ CancellationException -> 0x004d, Exception -> 0x0129 }
                goto L_0x00ca
            L_0x004d:
                r2 = r1
                goto L_0x0131
            L_0x0050:
                java.lang.Object r0 = r10.f34717f
                com.sumsub.sns.core.presentation.screen.verification.SNSVerificationStepViewModel r0 = (com.sumsub.sns.core.presentation.screen.verification.SNSVerificationStepViewModel) r0
                java.lang.Object r1 = r10.f34713b
                r2 = r1
                ln.m0 r2 = (ln.m0) r2
                sk.u.b(r11)     // Catch:{ CancellationException -> 0x0131, Exception -> 0x0129 }
                goto L_0x0097
            L_0x005d:
                sk.u.b(r11)
                java.lang.Object r11 = r10.f34713b
                ln.m0 r11 = (ln.m0) r11
                com.sumsub.sns.core.presentation.screen.verification.SNSVerificationStepViewModel r1 = r10.f34715d     // Catch:{ CancellationException -> 0x0130, Exception -> 0x0129 }
                r1.a((java.lang.CharSequence) r5)     // Catch:{ CancellationException -> 0x0130, Exception -> 0x0129 }
                com.sumsub.sns.core.presentation.screen.verification.SNSVerificationStepViewModel r1 = r10.f34715d     // Catch:{ CancellationException -> 0x0130, Exception -> 0x0129 }
                r1.showProgress(r7)     // Catch:{ CancellationException -> 0x0130, Exception -> 0x0129 }
                com.sumsub.sns.core.presentation.screen.verification.SNSVerificationStepViewModel r1 = r10.f34715d     // Catch:{ CancellationException -> 0x0130, Exception -> 0x0129 }
                com.sumsub.sns.core.presentation.screen.verification.ValidationIdentifierType r1 = r1.f34624a     // Catch:{ CancellationException -> 0x0130, Exception -> 0x0129 }
                com.sumsub.sns.core.presentation.screen.verification.ValidationIdentifierType r8 = com.sumsub.sns.core.presentation.screen.verification.ValidationIdentifierType.EMAIL     // Catch:{ CancellationException -> 0x0130, Exception -> 0x0129 }
                if (r1 != r8) goto L_0x00aa
                com.sumsub.sns.core.presentation.screen.base.b r1 = com.sumsub.sns.core.presentation.screen.base.b.f34588a     // Catch:{ CancellationException -> 0x0130, Exception -> 0x0129 }
                java.lang.String r8 = r10.f34716e     // Catch:{ CancellationException -> 0x0130, Exception -> 0x0129 }
                boolean r1 = r1.a(r8)     // Catch:{ CancellationException -> 0x0130, Exception -> 0x0129 }
                if (r1 != 0) goto L_0x00aa
                com.sumsub.sns.core.presentation.screen.verification.SNSVerificationStepViewModel r1 = r10.f34715d     // Catch:{ CancellationException -> 0x0130, Exception -> 0x0129 }
                java.lang.String r2 = "sns_confirmation_contact_email_isNotValid"
                r10.f34713b = r11     // Catch:{ CancellationException -> 0x0130, Exception -> 0x0129 }
                r10.f34717f = r1     // Catch:{ CancellationException -> 0x0130, Exception -> 0x0129 }
                r10.f34712a = r7     // Catch:{ CancellationException -> 0x0130, Exception -> 0x0129 }
                java.lang.Object r2 = r1.getString(r2, r10)     // Catch:{ CancellationException -> 0x0130, Exception -> 0x0129 }
                if (r2 != r0) goto L_0x0093
                return r0
            L_0x0093:
                r0 = r1
                r9 = r2
                r2 = r11
                r11 = r9
            L_0x0097:
                java.lang.CharSequence r11 = (java.lang.CharSequence) r11     // Catch:{ CancellationException -> 0x0131, Exception -> 0x0129 }
                r0.a((java.lang.CharSequence) r11)     // Catch:{ CancellationException -> 0x0131, Exception -> 0x0129 }
                com.sumsub.sns.core.presentation.screen.verification.SNSVerificationStepViewModel r11 = r10.f34715d     // Catch:{ CancellationException -> 0x0131, Exception -> 0x0129 }
                com.sumsub.sns.core.presentation.screen.verification.SNSVerificationStepViewModel$Step r0 = com.sumsub.sns.core.presentation.screen.verification.SNSVerificationStepViewModel.Step.INIT     // Catch:{ CancellationException -> 0x0131, Exception -> 0x0129 }
                r11.a((com.sumsub.sns.core.presentation.screen.verification.SNSVerificationStepViewModel.Step) r0)     // Catch:{ CancellationException -> 0x0131, Exception -> 0x0129 }
                com.sumsub.sns.core.presentation.screen.verification.SNSVerificationStepViewModel r11 = r10.f34715d     // Catch:{ CancellationException -> 0x0131, Exception -> 0x0129 }
                r11.showProgress(r4)     // Catch:{ CancellationException -> 0x0131, Exception -> 0x0129 }
                goto L_0x0140
            L_0x00aa:
                com.sumsub.sns.core.presentation.screen.verification.SNSVerificationStepViewModel r1 = r10.f34715d     // Catch:{ CancellationException -> 0x0130, Exception -> 0x0129 }
                com.sumsub.sns.core.domain.n r1 = r1.f34626c     // Catch:{ CancellationException -> 0x0130, Exception -> 0x0129 }
                com.sumsub.sns.core.presentation.screen.verification.SNSVerificationStepViewModel r7 = r10.f34715d     // Catch:{ CancellationException -> 0x0130, Exception -> 0x0129 }
                com.sumsub.sns.core.presentation.screen.verification.ValidationIdentifierType r7 = r7.f34624a     // Catch:{ CancellationException -> 0x0130, Exception -> 0x0129 }
                java.lang.String r7 = r7.getType()     // Catch:{ CancellationException -> 0x0130, Exception -> 0x0129 }
                java.lang.String r8 = r10.f34716e     // Catch:{ CancellationException -> 0x0130, Exception -> 0x0129 }
                r10.f34713b = r11     // Catch:{ CancellationException -> 0x0130, Exception -> 0x0129 }
                r10.f34712a = r6     // Catch:{ CancellationException -> 0x0130, Exception -> 0x0129 }
                java.lang.Object r1 = r1.a(r7, r8, r10)     // Catch:{ CancellationException -> 0x0130, Exception -> 0x0129 }
                if (r1 != r0) goto L_0x00c7
                return r0
            L_0x00c7:
                r9 = r1
                r1 = r11
                r11 = r9
            L_0x00ca:
                boolean r7 = sk.t.h(r11)     // Catch:{ CancellationException -> 0x0127, Exception -> 0x0129 }
                if (r7 == 0) goto L_0x00f5
                r7 = r11
                com.sumsub.sns.core.data.source.applicant.remote.v r7 = (com.sumsub.sns.core.data.source.applicant.remote.v) r7     // Catch:{ CancellationException -> 0x0127, Exception -> 0x0129 }
                com.sumsub.sns.core.presentation.screen.verification.SNSVerificationStepViewModel r8 = r10.f34715d     // Catch:{ CancellationException -> 0x0127, Exception -> 0x0129 }
                r10.f34713b = r1     // Catch:{ CancellationException -> 0x0127, Exception -> 0x0129 }
                r10.f34717f = r11     // Catch:{ CancellationException -> 0x0127, Exception -> 0x0129 }
                r10.f34718g = r8     // Catch:{ CancellationException -> 0x0127, Exception -> 0x0129 }
                r10.f34712a = r3     // Catch:{ CancellationException -> 0x0127, Exception -> 0x0129 }
                java.lang.Object r3 = r8.a((com.sumsub.sns.core.data.source.applicant.remote.v) r7, (kotlin.coroutines.d<? super com.sumsub.sns.core.presentation.screen.verification.SNSVerificationStepViewModel.b>) r10)     // Catch:{ CancellationException -> 0x0127, Exception -> 0x0129 }
                if (r3 != r0) goto L_0x00e4
                return r0
            L_0x00e4:
                r7 = r1
                r1 = r8
                r9 = r3
                r3 = r11
                r11 = r9
            L_0x00e9:
                com.sumsub.sns.core.presentation.screen.verification.SNSVerificationStepViewModel$b r11 = (com.sumsub.sns.core.presentation.screen.verification.SNSVerificationStepViewModel.b) r11     // Catch:{ CancellationException -> 0x0132, Exception -> 0x0129 }
                r1.b((com.sumsub.sns.core.presentation.screen.verification.SNSVerificationStepViewModel.b) r11)     // Catch:{ CancellationException -> 0x0132, Exception -> 0x0129 }
                com.sumsub.sns.core.presentation.screen.verification.SNSVerificationStepViewModel r11 = r10.f34715d     // Catch:{ CancellationException -> 0x0132, Exception -> 0x0129 }
                r11.showProgress(r4)     // Catch:{ CancellationException -> 0x0132, Exception -> 0x0129 }
                r11 = r3
                r1 = r7
            L_0x00f5:
                java.lang.Throwable r3 = sk.t.e(r11)     // Catch:{ CancellationException -> 0x0127, Exception -> 0x0129 }
                if (r3 == 0) goto L_0x0140
                com.sumsub.sns.core.presentation.screen.verification.SNSVerificationStepViewModel r7 = r10.f34715d     // Catch:{ CancellationException -> 0x0127, Exception -> 0x0129 }
                r10.f34713b = r1     // Catch:{ CancellationException -> 0x0127, Exception -> 0x0129 }
                r10.f34717f = r11     // Catch:{ CancellationException -> 0x0127, Exception -> 0x0129 }
                r10.f34718g = r3     // Catch:{ CancellationException -> 0x0127, Exception -> 0x0129 }
                r10.f34719h = r7     // Catch:{ CancellationException -> 0x0127, Exception -> 0x0129 }
                r10.f34712a = r2     // Catch:{ CancellationException -> 0x0127, Exception -> 0x0129 }
                java.lang.Object r11 = r7.getStrings(r10)     // Catch:{ CancellationException -> 0x0127, Exception -> 0x0129 }
                if (r11 != r0) goto L_0x010e
                return r0
            L_0x010e:
                r2 = r1
                r1 = r3
                r0 = r7
            L_0x0111:
                com.sumsub.sns.core.data.source.dynamic.b$c r11 = (com.sumsub.sns.core.data.source.dynamic.b.c) r11     // Catch:{ CancellationException -> 0x0131, Exception -> 0x0129 }
                java.lang.String r11 = com.sumsub.sns.core.common.m.a((java.lang.Throwable) r1, (com.sumsub.sns.core.data.source.dynamic.b.c) r11)     // Catch:{ CancellationException -> 0x0131, Exception -> 0x0129 }
                r0.a((java.lang.CharSequence) r11)     // Catch:{ CancellationException -> 0x0131, Exception -> 0x0129 }
                com.sumsub.sns.core.presentation.screen.verification.SNSVerificationStepViewModel r11 = r10.f34715d     // Catch:{ CancellationException -> 0x0131, Exception -> 0x0129 }
                com.sumsub.sns.core.presentation.screen.verification.SNSVerificationStepViewModel$Step r0 = com.sumsub.sns.core.presentation.screen.verification.SNSVerificationStepViewModel.Step.INIT     // Catch:{ CancellationException -> 0x0131, Exception -> 0x0129 }
                r11.a((com.sumsub.sns.core.presentation.screen.verification.SNSVerificationStepViewModel.Step) r0)     // Catch:{ CancellationException -> 0x0131, Exception -> 0x0129 }
                com.sumsub.sns.core.presentation.screen.verification.SNSVerificationStepViewModel r11 = r10.f34715d     // Catch:{ CancellationException -> 0x0131, Exception -> 0x0129 }
                r11.showProgress(r4)     // Catch:{ CancellationException -> 0x0131, Exception -> 0x0129 }
                goto L_0x0140
            L_0x0127:
                r7 = r1
                goto L_0x0132
            L_0x0129:
                r11 = move-exception
                com.sumsub.sns.core.presentation.base.SNSViewModel r0 = r10.f34714c
                com.sumsub.sns.core.presentation.base.SNSViewModel.throwError$default(r0, r11, r5, r6, r5)
                goto L_0x0140
            L_0x0130:
                r2 = r11
            L_0x0131:
                r7 = r2
            L_0x0132:
                com.sumsub.log.a r0 = com.sumsub.log.a.f32454a
                java.lang.String r1 = com.sumsub.log.c.a(r7)
                r3 = 0
                r4 = 4
                r5 = 0
                java.lang.String r2 = "CancellationException happened"
                wg.a.a(r0, r1, r2, r3, r4, r5)
            L_0x0140:
                kotlin.Unit r11 = kotlin.Unit.f39065a
                return r11
            */
            throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sns.core.presentation.screen.verification.SNSVerificationStepViewModel.m.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H@"}, d2 = {"Lln/m0;", "", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    @kotlin.coroutines.jvm.internal.f(c = "com.sumsub.sns.core.presentation.screen.verification.SNSVerificationStepViewModel$startCountdownTimer$1", f = "SNSVerificationStepViewModel.kt", l = {240}, m = "invokeSuspend")
    static final class n extends kotlin.coroutines.jvm.internal.l implements Function2<m0, kotlin.coroutines.d<? super Unit>, Object> {

        /* renamed from: a  reason: collision with root package name */
        Object f34720a;

        /* renamed from: b  reason: collision with root package name */
        Object f34721b;

        /* renamed from: c  reason: collision with root package name */
        Object f34722c;

        /* renamed from: d  reason: collision with root package name */
        int f34723d;

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ b f34724e;

        /* renamed from: f  reason: collision with root package name */
        final /* synthetic */ SNSVerificationStepViewModel f34725f;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        n(b bVar, SNSVerificationStepViewModel sNSVerificationStepViewModel, kotlin.coroutines.d<? super n> dVar) {
            super(2, dVar);
            this.f34724e = bVar;
            this.f34725f = sNSVerificationStepViewModel;
        }

        /* renamed from: a */
        public final Object invoke(@NotNull m0 m0Var, kotlin.coroutines.d<? super Unit> dVar) {
            return ((n) create(m0Var, dVar)).invokeSuspend(Unit.f39065a);
        }

        @NotNull
        public final kotlin.coroutines.d<Unit> create(Object obj, @NotNull kotlin.coroutines.d<?> dVar) {
            return new n(this.f34724e, this.f34725f, dVar);
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            SNSVerificationStepViewModel sNSVerificationStepViewModel;
            b bVar;
            Iterator it;
            Object f10 = d.f();
            int i10 = this.f34723d;
            if (i10 == 0) {
                u.b(obj);
                hl.h n10 = m.n(this.f34724e.i(), 0);
                sNSVerificationStepViewModel = this.f34725f;
                bVar = this.f34724e;
                it = n10.iterator();
            } else if (i10 == 1) {
                it = (Iterator) this.f34722c;
                bVar = (b) this.f34721b;
                sNSVerificationStepViewModel = (SNSVerificationStepViewModel) this.f34720a;
                u.b(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            b bVar2 = bVar;
            SNSVerificationStepViewModel sNSVerificationStepViewModel2 = sNSVerificationStepViewModel;
            while (it.hasNext()) {
                sNSVerificationStepViewModel2.a(b.a(bVar2, (CharSequence) null, (CharSequence) null, (Integer) null, (String) null, (String) null, ((i0) it).nextLong(), 31, (Object) null));
                sNSVerificationStepViewModel2.a(Step.VERIFY_CODE);
                this.f34720a = sNSVerificationStepViewModel2;
                this.f34721b = bVar2;
                this.f34722c = it;
                this.f34723d = 1;
                if (w0.a(1000, this) == f10) {
                    return f10;
                }
            }
            this.f34725f.a((b) null);
            return Unit.f39065a;
        }
    }

    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    @kotlin.coroutines.jvm.internal.f(c = "com.sumsub.sns.core.presentation.screen.verification.SNSVerificationStepViewModel", f = "SNSVerificationStepViewModel.kt", l = {281, 282, 284}, m = "verifyCheckCodeResponse")
    static final class o extends kotlin.coroutines.jvm.internal.d {

        /* renamed from: a  reason: collision with root package name */
        Object f34726a;

        /* renamed from: b  reason: collision with root package name */
        Object f34727b;

        /* renamed from: c  reason: collision with root package name */
        Object f34728c;

        /* renamed from: d  reason: collision with root package name */
        /* synthetic */ Object f34729d;

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ SNSVerificationStepViewModel f34730e;

        /* renamed from: f  reason: collision with root package name */
        int f34731f;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        o(SNSVerificationStepViewModel sNSVerificationStepViewModel, kotlin.coroutines.d<? super o> dVar) {
            super(dVar);
            this.f34730e = sNSVerificationStepViewModel;
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            this.f34729d = obj;
            this.f34731f |= Integer.MIN_VALUE;
            return this.f34730e.c((v) null, this);
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H@"}, d2 = {"Lln/m0;", "", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    @kotlin.coroutines.jvm.internal.f(c = "com.sumsub.sns.core.presentation.screen.verification.SNSVerificationStepViewModel$verifyCheckCodeResponse$2", f = "SNSVerificationStepViewModel.kt", l = {269}, m = "invokeSuspend")
    static final class p extends kotlin.coroutines.jvm.internal.l implements Function2<m0, kotlin.coroutines.d<? super Unit>, Object> {

        /* renamed from: a  reason: collision with root package name */
        int f34732a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ SNSVerificationStepViewModel f34733b;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        p(SNSVerificationStepViewModel sNSVerificationStepViewModel, kotlin.coroutines.d<? super p> dVar) {
            super(2, dVar);
            this.f34733b = sNSVerificationStepViewModel;
        }

        /* renamed from: a */
        public final Object invoke(@NotNull m0 m0Var, kotlin.coroutines.d<? super Unit> dVar) {
            return ((p) create(m0Var, dVar)).invokeSuspend(Unit.f39065a);
        }

        @NotNull
        public final kotlin.coroutines.d<Unit> create(Object obj, @NotNull kotlin.coroutines.d<?> dVar) {
            return new p(this.f34733b, dVar);
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            Object f10 = d.f();
            int i10 = this.f34732a;
            if (i10 == 0) {
                u.b(obj);
                this.f34732a = 1;
                if (w0.a(ExoPlayer.DEFAULT_DETACH_SURFACE_TIMEOUT_MS, this) == f10) {
                    return f10;
                }
            } else if (i10 == 1) {
                u.b(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            this.f34733b.fireEvent(c.a.f34642a);
            return Unit.f39065a;
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\t\u001a\u00020\b2\u0006\u0010\u0001\u001a\u00020\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H@"}, d2 = {"Lcom/sumsub/sns/core/presentation/screen/verification/SNSVerificationStepViewModel$Step;", "step", "", "error", "Lcom/sumsub/sns/core/presentation/screen/verification/SNSVerificationStepViewModel$b;", "countdown", "Lcom/sumsub/sns/core/data/source/applicant/remote/v;", "response", "Lcom/sumsub/sns/core/presentation/screen/verification/SNSVerificationStepViewModel$e;", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    @kotlin.coroutines.jvm.internal.f(c = "com.sumsub.sns.core.presentation.screen.verification.SNSVerificationStepViewModel$viewState$1", f = "SNSVerificationStepViewModel.kt", l = {66, 67, 68}, m = "invokeSuspend")
    static final class q extends kotlin.coroutines.jvm.internal.l implements cl.p<Step, CharSequence, b, v, kotlin.coroutines.d<? super e>, Object> {

        /* renamed from: a  reason: collision with root package name */
        int f34734a;

        /* renamed from: b  reason: collision with root package name */
        /* synthetic */ Object f34735b;

        /* renamed from: c  reason: collision with root package name */
        /* synthetic */ Object f34736c;

        /* renamed from: d  reason: collision with root package name */
        /* synthetic */ Object f34737d;

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ SNSVerificationStepViewModel f34738e;

        @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
        public /* synthetic */ class a {

            /* renamed from: a  reason: collision with root package name */
            public static final /* synthetic */ int[] f34739a;

            static {
                int[] iArr = new int[Step.values().length];
                iArr[Step.INIT.ordinal()] = 1;
                iArr[Step.VERIFY_CODE.ordinal()] = 2;
                iArr[Step.STATUS.ordinal()] = 3;
                f34739a = iArr;
            }
        }

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        q(SNSVerificationStepViewModel sNSVerificationStepViewModel, kotlin.coroutines.d<? super q> dVar) {
            super(5, dVar);
            this.f34738e = sNSVerificationStepViewModel;
        }

        /* renamed from: a */
        public final Object invoke(@NotNull Step step, CharSequence charSequence, b bVar, v vVar, kotlin.coroutines.d<? super e> dVar) {
            q qVar = new q(this.f34738e, dVar);
            qVar.f34735b = step;
            qVar.f34736c = bVar;
            qVar.f34737d = vVar;
            return qVar.invokeSuspend(Unit.f39065a);
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            Object f10 = d.f();
            int i10 = this.f34734a;
            if (i10 == 0) {
                u.b(obj);
                b bVar = (b) this.f34736c;
                v vVar = (v) this.f34737d;
                int i11 = a.f34739a[((Step) this.f34735b).ordinal()];
                if (i11 == 1) {
                    SNSVerificationStepViewModel sNSVerificationStepViewModel = this.f34738e;
                    this.f34735b = null;
                    this.f34736c = null;
                    this.f34734a = 1;
                    obj = sNSVerificationStepViewModel.a((kotlin.coroutines.d<? super e>) this);
                    if (obj == f10) {
                        return f10;
                    }
                    return (e) obj;
                } else if (i11 == 2) {
                    SNSVerificationStepViewModel sNSVerificationStepViewModel2 = this.f34738e;
                    this.f34735b = null;
                    this.f34736c = null;
                    this.f34734a = 2;
                    obj = sNSVerificationStepViewModel2.a(bVar, (kotlin.coroutines.d<? super e>) this);
                    if (obj == f10) {
                        return f10;
                    }
                    return (e) obj;
                } else if (i11 == 3) {
                    SNSVerificationStepViewModel sNSVerificationStepViewModel3 = this.f34738e;
                    this.f34735b = null;
                    this.f34736c = null;
                    this.f34734a = 3;
                    obj = sNSVerificationStepViewModel3.b(vVar, (kotlin.coroutines.d<? super e>) this);
                    if (obj == f10) {
                        return f10;
                    }
                } else {
                    throw new r();
                }
            } else if (i10 == 1) {
                u.b(obj);
                return (e) obj;
            } else if (i10 == 2) {
                u.b(obj);
                return (e) obj;
            } else if (i10 == 3) {
                u.b(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            return (e) obj;
        }
    }

    static {
        Class<SNSVerificationStepViewModel> cls = SNSVerificationStepViewModel.class;
        f34623n = new kotlin.reflect.l[]{kotlin.jvm.internal.n0.f(new y(cls, "step", "getStep()Lcom/sumsub/sns/core/presentation/screen/verification/SNSVerificationStepViewModel$Step;", 0)), kotlin.jvm.internal.n0.f(new y(cls, "currentError", "getCurrentError()Ljava/lang/CharSequence;", 0)), kotlin.jvm.internal.n0.f(new y(cls, "countdown", "getCountdown()Lcom/sumsub/sns/core/presentation/screen/verification/SNSVerificationStepViewModel$CountdownData;", 0)), kotlin.jvm.internal.n0.f(new y(cls, "codeResponse", "getCodeResponse()Lcom/sumsub/sns/core/data/source/applicant/remote/RequestCodeResponse;", 0))};
    }

    public SNSVerificationStepViewModel(@NotNull ValidationIdentifierType validationIdentifierType, @NotNull com.sumsub.sns.core.domain.a aVar, @NotNull com.sumsub.sns.core.domain.n nVar, @NotNull com.sumsub.sns.core.domain.i iVar, @NotNull com.sumsub.sns.core.data.source.common.a aVar2, @NotNull com.sumsub.sns.core.data.source.dynamic.b bVar, @NotNull n0 n0Var) {
        super(aVar2, bVar);
        this.f34624a = validationIdentifierType;
        this.f34625b = aVar;
        this.f34626c = nVar;
        this.f34627d = iVar;
        this.f34628e = n0Var;
        Step step = Step.INIT;
        this.f34631h = new com.sumsub.sns.core.presentation.screen.base.a(n0Var, "sns_verification_step", step);
        this.f34632i = new com.sumsub.sns.core.presentation.screen.base.a(n0Var, "sns_verification_error", null);
        this.f34633j = new com.sumsub.sns.core.presentation.screen.base.a(n0Var, "sns_verification_countdown", null);
        this.f34634k = new com.sumsub.sns.core.presentation.screen.base.a(n0Var, "sns_verification_response", null);
        this.f34635l = on.h.O(on.h.k(n0Var.f("sns_verification_step", step), n0Var.f("sns_verification_error", null), n0Var.f("sns_verification_countdown", null), n0Var.f("sns_verification_response", null), new q(this, (kotlin.coroutines.d<? super q>) null)), v0.a(this), h0.a.b(h0.f44413a, 0, 0, 3, (Object) null), e.a.f34648c);
    }

    private final CharSequence d() {
        return (CharSequence) this.f34632i.a(this, f34623n[1]);
    }

    @NotNull
    /* renamed from: f */
    public l0<e> getViewState() {
        return this.f34635l;
    }

    public final void g() {
        a(Step.INIT);
    }

    /* access modifiers changed from: protected */
    public void onPrepared() {
        b c10 = c();
        if (c10 != null) {
            b(c10);
        }
        v b10 = b();
        if (b10 != null) {
            y1 unused = k.d(v0.a(this), (CoroutineContext) null, (o0) null, new l(this, b10, (kotlin.coroutines.d<? super l>) null), 3, (Object) null);
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0005\u0003\u0005\u000b\f\rB!\b\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\t\u0010\nR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0016X\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00028\u0016X\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0004\u001a\u0004\b\u0003\u0010\u0006\u0001\u0005\u000e\u000f\u0010\u0011\u0012¨\u0006\u0013"}, d2 = {"Lcom/sumsub/sns/core/presentation/screen/verification/SNSVerificationStepViewModel$e;", "Lcom/sumsub/sns/core/presentation/base/SNSViewModel$SNSViewModelState;", "", "a", "Ljava/lang/CharSequence;", "b", "()Ljava/lang/CharSequence;", "title", "subtitle", "<init>", "(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)V", "c", "d", "e", "Lcom/sumsub/sns/core/presentation/screen/verification/SNSVerificationStepViewModel$e$a;", "Lcom/sumsub/sns/core/presentation/screen/verification/SNSVerificationStepViewModel$e$b;", "Lcom/sumsub/sns/core/presentation/screen/verification/SNSVerificationStepViewModel$e$c;", "Lcom/sumsub/sns/core/presentation/screen/verification/SNSVerificationStepViewModel$e$d;", "Lcom/sumsub/sns/core/presentation/screen/verification/SNSVerificationStepViewModel$e$e;", "idensic-mobile-sdk-internal_release"}, k = 1, mv = {1, 7, 1})
    public static abstract class e implements SNSViewModel.SNSViewModelState {

        /* renamed from: a  reason: collision with root package name */
        private final CharSequence f34646a;

        /* renamed from: b  reason: collision with root package name */
        private final CharSequence f34647b;

        @Metadata(bv = {}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/sumsub/sns/core/presentation/screen/verification/SNSVerificationStepViewModel$e$a;", "Lcom/sumsub/sns/core/presentation/screen/verification/SNSVerificationStepViewModel$e;", "<init>", "()V", "idensic-mobile-sdk-internal_release"}, k = 1, mv = {1, 7, 1})
        public static final class a extends e {
            @NotNull

            /* renamed from: c  reason: collision with root package name */
            public static final a f34648c = new a();

            private a() {
                super((CharSequence) null, (CharSequence) null, 3, (DefaultConstructorMarker) null);
            }
        }

        @Metadata(bv = {}, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0007\u0018\u00002\u00020\u0001B5\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u000f\u001a\u00020\u000b\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0016\u001a\u00020\u0012¢\u0006\u0004\b\u0017\u0010\u0018R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0016X\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001c\u0010\n\u001a\u0004\u0018\u00010\u00028\u0016X\u0004¢\u0006\f\n\u0004\b\b\u0010\u0004\u001a\u0004\b\t\u0010\u0006R\u0017\u0010\u000f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u0003\u0010\u000eR\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0004\u001a\u0004\b\b\u0010\u0006R\u0017\u0010\u0016\u001a\u00020\u00128\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\f\u0010\u0015¨\u0006\u0019"}, d2 = {"Lcom/sumsub/sns/core/presentation/screen/verification/SNSVerificationStepViewModel$e$b;", "Lcom/sumsub/sns/core/presentation/screen/verification/SNSVerificationStepViewModel$e;", "", "c", "Ljava/lang/CharSequence;", "b", "()Ljava/lang/CharSequence;", "title", "d", "a", "subtitle", "", "e", "Ljava/lang/String;", "()Ljava/lang/String;", "icon", "f", "primaryButton", "", "g", "Z", "()Z", "isFailure", "<init>", "(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/String;Ljava/lang/CharSequence;Z)V", "idensic-mobile-sdk-internal_release"}, k = 1, mv = {1, 7, 1})
        public static final class b extends e {

            /* renamed from: c  reason: collision with root package name */
            private final CharSequence f34649c;

            /* renamed from: d  reason: collision with root package name */
            private final CharSequence f34650d;
            @NotNull

            /* renamed from: e  reason: collision with root package name */
            private final String f34651e;

            /* renamed from: f  reason: collision with root package name */
            private final CharSequence f34652f;

            /* renamed from: g  reason: collision with root package name */
            private final boolean f34653g;

            public b(CharSequence charSequence, CharSequence charSequence2, @NotNull String str, CharSequence charSequence3, boolean z10) {
                super(charSequence, charSequence2, (DefaultConstructorMarker) null);
                this.f34649c = charSequence;
                this.f34650d = charSequence2;
                this.f34651e = str;
                this.f34652f = charSequence3;
                this.f34653g = z10;
            }

            public CharSequence b() {
                return this.f34649c;
            }

            @NotNull
            public final String c() {
                return this.f34651e;
            }

            public final CharSequence d() {
                return this.f34652f;
            }

            public final boolean e() {
                return this.f34653g;
            }
        }

        @Metadata(bv = {}, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\r\n\u0002\b&\b\b\u0018\u00002\u00020\u0001Bm\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\n\u0012\b\b\u0002\u0010%\u001a\u00020\u0004\u0012\b\b\u0002\u0010*\u001a\u00020\u0002\u0012\b\b\u0002\u0010-\u001a\u00020\u0002¢\u0006\u0004\b.\u0010/J\t\u0010\u0003\u001a\u00020\u0002HÖ\u0001J\t\u0010\u0005\u001a\u00020\u0004HÖ\u0001J\u0013\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006HÖ\u0003R\u001c\u0010\u000f\u001a\u0004\u0018\u00010\n8\u0016X\u0004¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR\u001c\u0010\u0012\u001a\u0004\u0018\u00010\n8\u0016X\u0004¢\u0006\f\n\u0004\b\u0010\u0010\f\u001a\u0004\b\u0011\u0010\u000eR\u0019\u0010\u0015\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b\u0013\u0010\f\u001a\u0004\b\u0014\u0010\u000eR\u0019\u0010\u0018\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b\u0016\u0010\f\u001a\u0004\b\u0017\u0010\u000eR\u0019\u0010\u001d\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0019\u0010 \u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b\u001e\u0010\f\u001a\u0004\b\u001f\u0010\u000eR\u0017\u0010%\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R\u0017\u0010*\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)R\u0017\u0010-\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b+\u0010'\u001a\u0004\b,\u0010)¨\u00060"}, d2 = {"Lcom/sumsub/sns/core/presentation/screen/verification/SNSVerificationStepViewModel$e$c;", "Lcom/sumsub/sns/core/presentation/screen/verification/SNSVerificationStepViewModel$e;", "", "toString", "", "hashCode", "", "other", "", "equals", "", "c", "Ljava/lang/CharSequence;", "b", "()Ljava/lang/CharSequence;", "title", "d", "a", "subtitle", "e", "q", "timer", "f", "o", "resendButton", "g", "Ljava/lang/Integer;", "r", "()Ljava/lang/Integer;", "verificationCodeLength", "h", "l", "error", "i", "I", "p", "()I", "secondsRemaining", "j", "Ljava/lang/String;", "n", "()Ljava/lang/String;", "identifier", "k", "m", "id", "<init>", "(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/Integer;Ljava/lang/CharSequence;ILjava/lang/String;Ljava/lang/String;)V", "idensic-mobile-sdk-internal_release"}, k = 1, mv = {1, 7, 1})
        public static final class c extends e {

            /* renamed from: c  reason: collision with root package name */
            private final CharSequence f34654c;

            /* renamed from: d  reason: collision with root package name */
            private final CharSequence f34655d;

            /* renamed from: e  reason: collision with root package name */
            private final CharSequence f34656e;

            /* renamed from: f  reason: collision with root package name */
            private final CharSequence f34657f;

            /* renamed from: g  reason: collision with root package name */
            private final Integer f34658g;

            /* renamed from: h  reason: collision with root package name */
            private final CharSequence f34659h;

            /* renamed from: i  reason: collision with root package name */
            private final int f34660i;
            @NotNull

            /* renamed from: j  reason: collision with root package name */
            private final String f34661j;
            @NotNull

            /* renamed from: k  reason: collision with root package name */
            private final String f34662k;

            public c() {
                this((CharSequence) null, (CharSequence) null, (CharSequence) null, (CharSequence) null, (Integer) null, (CharSequence) null, 0, (String) null, (String) null, 511, (DefaultConstructorMarker) null);
            }

            /* JADX WARNING: Illegal instructions before constructor call */
            /* Code decompiled incorrectly, please refer to instructions dump. */
            public /* synthetic */ c(java.lang.CharSequence r11, java.lang.CharSequence r12, java.lang.CharSequence r13, java.lang.CharSequence r14, java.lang.Integer r15, java.lang.CharSequence r16, int r17, java.lang.String r18, java.lang.String r19, int r20, kotlin.jvm.internal.DefaultConstructorMarker r21) {
                /*
                    r10 = this;
                    r0 = r20
                    r1 = r0 & 1
                    r2 = 0
                    if (r1 == 0) goto L_0x0009
                    r1 = r2
                    goto L_0x000a
                L_0x0009:
                    r1 = r11
                L_0x000a:
                    r3 = r0 & 2
                    if (r3 == 0) goto L_0x0010
                    r3 = r2
                    goto L_0x0011
                L_0x0010:
                    r3 = r12
                L_0x0011:
                    r4 = r0 & 4
                    if (r4 == 0) goto L_0x0017
                    r4 = r2
                    goto L_0x0018
                L_0x0017:
                    r4 = r13
                L_0x0018:
                    r5 = r0 & 8
                    if (r5 == 0) goto L_0x001e
                    r5 = r2
                    goto L_0x001f
                L_0x001e:
                    r5 = r14
                L_0x001f:
                    r6 = r0 & 16
                    if (r6 == 0) goto L_0x0025
                    r6 = r2
                    goto L_0x0026
                L_0x0025:
                    r6 = r15
                L_0x0026:
                    r7 = r0 & 32
                    if (r7 == 0) goto L_0x002b
                    goto L_0x002d
                L_0x002b:
                    r2 = r16
                L_0x002d:
                    r7 = r0 & 64
                    if (r7 == 0) goto L_0x0033
                    r7 = 0
                    goto L_0x0035
                L_0x0033:
                    r7 = r17
                L_0x0035:
                    r8 = r0 & 128(0x80, float:1.794E-43)
                    java.lang.String r9 = ""
                    if (r8 == 0) goto L_0x003d
                    r8 = r9
                    goto L_0x003f
                L_0x003d:
                    r8 = r18
                L_0x003f:
                    r0 = r0 & 256(0x100, float:3.59E-43)
                    if (r0 == 0) goto L_0x0044
                    goto L_0x0046
                L_0x0044:
                    r9 = r19
                L_0x0046:
                    r11 = r10
                    r12 = r1
                    r13 = r3
                    r14 = r4
                    r15 = r5
                    r16 = r6
                    r17 = r2
                    r18 = r7
                    r19 = r8
                    r20 = r9
                    r11.<init>(r12, r13, r14, r15, r16, r17, r18, r19, r20)
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sns.core.presentation.screen.verification.SNSVerificationStepViewModel.e.c.<init>(java.lang.CharSequence, java.lang.CharSequence, java.lang.CharSequence, java.lang.CharSequence, java.lang.Integer, java.lang.CharSequence, int, java.lang.String, java.lang.String, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
            }

            public CharSequence a() {
                return this.f34655d;
            }

            public CharSequence b() {
                return this.f34654c;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof c)) {
                    return false;
                }
                c cVar = (c) obj;
                return Intrinsics.a(b(), cVar.b()) && Intrinsics.a(a(), cVar.a()) && Intrinsics.a(this.f34656e, cVar.f34656e) && Intrinsics.a(this.f34657f, cVar.f34657f) && Intrinsics.a(this.f34658g, cVar.f34658g) && Intrinsics.a(this.f34659h, cVar.f34659h) && this.f34660i == cVar.f34660i && Intrinsics.a(this.f34661j, cVar.f34661j) && Intrinsics.a(this.f34662k, cVar.f34662k);
            }

            public int hashCode() {
                int i10 = 0;
                int hashCode = (((b() == null ? 0 : b().hashCode()) * 31) + (a() == null ? 0 : a().hashCode())) * 31;
                CharSequence charSequence = this.f34656e;
                int hashCode2 = (hashCode + (charSequence == null ? 0 : charSequence.hashCode())) * 31;
                CharSequence charSequence2 = this.f34657f;
                int hashCode3 = (hashCode2 + (charSequence2 == null ? 0 : charSequence2.hashCode())) * 31;
                Integer num = this.f34658g;
                int hashCode4 = (hashCode3 + (num == null ? 0 : num.hashCode())) * 31;
                CharSequence charSequence3 = this.f34659h;
                if (charSequence3 != null) {
                    i10 = charSequence3.hashCode();
                }
                return ((((((hashCode4 + i10) * 31) + this.f34660i) * 31) + this.f34661j.hashCode()) * 31) + this.f34662k.hashCode();
            }

            public final CharSequence l() {
                return this.f34659h;
            }

            @NotNull
            public final String m() {
                return this.f34662k;
            }

            @NotNull
            public final String n() {
                return this.f34661j;
            }

            public final CharSequence o() {
                return this.f34657f;
            }

            public final CharSequence q() {
                return this.f34656e;
            }

            public final Integer r() {
                return this.f34658g;
            }

            @NotNull
            public String toString() {
                return "VerifyCode(title=" + b() + ", subtitle=" + a() + ", timer=" + this.f34656e + ", resendButton=" + this.f34657f + ", verificationCodeLength=" + this.f34658g + ", error=" + this.f34659h + ", secondsRemaining=" + this.f34660i + ", identifier=" + this.f34661j + ", id=" + this.f34662k + ')';
            }

            public c(CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, CharSequence charSequence4, Integer num, CharSequence charSequence5, int i10, @NotNull String str, @NotNull String str2) {
                super(charSequence, charSequence2, (DefaultConstructorMarker) null);
                this.f34654c = charSequence;
                this.f34655d = charSequence2;
                this.f34656e = charSequence3;
                this.f34657f = charSequence4;
                this.f34658g = num;
                this.f34659h = charSequence5;
                this.f34660i = i10;
                this.f34661j = str;
                this.f34662k = str2;
            }
        }

        @Metadata(bv = {}, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\r\n\u0002\b\u0014\b\b\u0018\u00002\u00020\u0001B9\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\n\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\n\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\n\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\n\u0012\b\u0010\u001b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u001c\u0010\u001dJ\t\u0010\u0003\u001a\u00020\u0002HÖ\u0001J\t\u0010\u0005\u001a\u00020\u0004HÖ\u0001J\u0013\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006HÖ\u0003R\u001c\u0010\u000f\u001a\u0004\u0018\u00010\n8\u0016X\u0004¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR\u001c\u0010\u0012\u001a\u0004\u0018\u00010\n8\u0016X\u0004¢\u0006\f\n\u0004\b\u0010\u0010\f\u001a\u0004\b\u0011\u0010\u000eR\u0019\u0010\u0015\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b\u0013\u0010\f\u001a\u0004\b\u0014\u0010\u000eR\u0019\u0010\u0018\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b\u0016\u0010\f\u001a\u0004\b\u0017\u0010\u000eR\u0019\u0010\u001b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b\u0019\u0010\f\u001a\u0004\b\u001a\u0010\u000e¨\u0006\u001e"}, d2 = {"Lcom/sumsub/sns/core/presentation/screen/verification/SNSVerificationStepViewModel$e$d;", "Lcom/sumsub/sns/core/presentation/screen/verification/SNSVerificationStepViewModel$e;", "", "toString", "", "hashCode", "", "other", "", "equals", "", "c", "Ljava/lang/CharSequence;", "b", "()Ljava/lang/CharSequence;", "title", "d", "a", "subtitle", "e", "i", "hint", "f", "h", "error", "g", "j", "primaryButton", "<init>", "(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;)V", "idensic-mobile-sdk-internal_release"}, k = 1, mv = {1, 7, 1})
        public static final class d extends e {

            /* renamed from: c  reason: collision with root package name */
            private final CharSequence f34663c;

            /* renamed from: d  reason: collision with root package name */
            private final CharSequence f34664d;

            /* renamed from: e  reason: collision with root package name */
            private final CharSequence f34665e;

            /* renamed from: f  reason: collision with root package name */
            private final CharSequence f34666f;

            /* renamed from: g  reason: collision with root package name */
            private final CharSequence f34667g;

            public d(CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, CharSequence charSequence4, CharSequence charSequence5) {
                super(charSequence, charSequence2, (DefaultConstructorMarker) null);
                this.f34663c = charSequence;
                this.f34664d = charSequence2;
                this.f34665e = charSequence3;
                this.f34666f = charSequence4;
                this.f34667g = charSequence5;
            }

            public CharSequence a() {
                return this.f34664d;
            }

            public CharSequence b() {
                return this.f34663c;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof d)) {
                    return false;
                }
                d dVar = (d) obj;
                return Intrinsics.a(b(), dVar.b()) && Intrinsics.a(a(), dVar.a()) && Intrinsics.a(this.f34665e, dVar.f34665e) && Intrinsics.a(this.f34666f, dVar.f34666f) && Intrinsics.a(this.f34667g, dVar.f34667g);
            }

            public final CharSequence h() {
                return this.f34666f;
            }

            public int hashCode() {
                int i10 = 0;
                int hashCode = (((b() == null ? 0 : b().hashCode()) * 31) + (a() == null ? 0 : a().hashCode())) * 31;
                CharSequence charSequence = this.f34665e;
                int hashCode2 = (hashCode + (charSequence == null ? 0 : charSequence.hashCode())) * 31;
                CharSequence charSequence2 = this.f34666f;
                int hashCode3 = (hashCode2 + (charSequence2 == null ? 0 : charSequence2.hashCode())) * 31;
                CharSequence charSequence3 = this.f34667g;
                if (charSequence3 != null) {
                    i10 = charSequence3.hashCode();
                }
                return hashCode3 + i10;
            }

            public final CharSequence i() {
                return this.f34665e;
            }

            public final CharSequence j() {
                return this.f34667g;
            }

            @NotNull
            public String toString() {
                return "VerifyEmail(title=" + b() + ", subtitle=" + a() + ", hint=" + this.f34665e + ", error=" + this.f34666f + ", primaryButton=" + this.f34667g + ')';
            }
        }

        @Metadata(bv = {}, d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\r\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u000e\b\b\u0018\u00002\u00020\u0001B7\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\n\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\n\u0012\u0006\u0010\u0018\u001a\u00020\u0013\u0012\b\u0010\u001b\u001a\u0004\u0018\u00010\n\u0012\b\u0010\u001e\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u001f\u0010 J\t\u0010\u0003\u001a\u00020\u0002HÖ\u0001J\t\u0010\u0005\u001a\u00020\u0004HÖ\u0001J\u0013\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006HÖ\u0003R\u001c\u0010\u000f\u001a\u0004\u0018\u00010\n8\u0016X\u0004¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR\u001c\u0010\u0012\u001a\u0004\u0018\u00010\n8\u0016X\u0004¢\u0006\f\n\u0004\b\u0010\u0010\f\u001a\u0004\b\u0011\u0010\u000eR\u0017\u0010\u0018\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0019\u0010\u001b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b\u0019\u0010\f\u001a\u0004\b\u001a\u0010\u000eR\u0019\u0010\u001e\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b\u001c\u0010\f\u001a\u0004\b\u001d\u0010\u000e¨\u0006!"}, d2 = {"Lcom/sumsub/sns/core/presentation/screen/verification/SNSVerificationStepViewModel$e$e;", "Lcom/sumsub/sns/core/presentation/screen/verification/SNSVerificationStepViewModel$e;", "", "toString", "", "hashCode", "", "other", "", "equals", "", "c", "Ljava/lang/CharSequence;", "b", "()Ljava/lang/CharSequence;", "title", "d", "a", "subtitle", "Lcom/sumsub/sns/core/domain/b;", "e", "Lcom/sumsub/sns/core/domain/b;", "h", "()Lcom/sumsub/sns/core/domain/b;", "countryResultData", "f", "i", "error", "g", "j", "primaryButton", "<init>", "(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Lcom/sumsub/sns/core/domain/b;Ljava/lang/CharSequence;Ljava/lang/CharSequence;)V", "idensic-mobile-sdk-internal_release"}, k = 1, mv = {1, 7, 1})
        /* renamed from: com.sumsub.sns.core.presentation.screen.verification.SNSVerificationStepViewModel$e$e  reason: collision with other inner class name */
        public static final class C0584e extends e {

            /* renamed from: c  reason: collision with root package name */
            private final CharSequence f34668c;

            /* renamed from: d  reason: collision with root package name */
            private final CharSequence f34669d;
            @NotNull

            /* renamed from: e  reason: collision with root package name */
            private final com.sumsub.sns.core.domain.b f34670e;

            /* renamed from: f  reason: collision with root package name */
            private final CharSequence f34671f;

            /* renamed from: g  reason: collision with root package name */
            private final CharSequence f34672g;

            public C0584e(CharSequence charSequence, CharSequence charSequence2, @NotNull com.sumsub.sns.core.domain.b bVar, CharSequence charSequence3, CharSequence charSequence4) {
                super(charSequence, charSequence2, (DefaultConstructorMarker) null);
                this.f34668c = charSequence;
                this.f34669d = charSequence2;
                this.f34670e = bVar;
                this.f34671f = charSequence3;
                this.f34672g = charSequence4;
            }

            public CharSequence a() {
                return this.f34669d;
            }

            public CharSequence b() {
                return this.f34668c;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof C0584e)) {
                    return false;
                }
                C0584e eVar = (C0584e) obj;
                return Intrinsics.a(b(), eVar.b()) && Intrinsics.a(a(), eVar.a()) && Intrinsics.a(this.f34670e, eVar.f34670e) && Intrinsics.a(this.f34671f, eVar.f34671f) && Intrinsics.a(this.f34672g, eVar.f34672g);
            }

            @NotNull
            public final com.sumsub.sns.core.domain.b h() {
                return this.f34670e;
            }

            public int hashCode() {
                int i10 = 0;
                int hashCode = (((((b() == null ? 0 : b().hashCode()) * 31) + (a() == null ? 0 : a().hashCode())) * 31) + this.f34670e.hashCode()) * 31;
                CharSequence charSequence = this.f34671f;
                int hashCode2 = (hashCode + (charSequence == null ? 0 : charSequence.hashCode())) * 31;
                CharSequence charSequence2 = this.f34672g;
                if (charSequence2 != null) {
                    i10 = charSequence2.hashCode();
                }
                return hashCode2 + i10;
            }

            public final CharSequence i() {
                return this.f34671f;
            }

            public final CharSequence j() {
                return this.f34672g;
            }

            @NotNull
            public String toString() {
                return "VerifyPhone(title=" + b() + ", subtitle=" + a() + ", countryResultData=" + this.f34670e + ", error=" + this.f34671f + ", primaryButton=" + this.f34672g + ')';
            }
        }

        private e(CharSequence charSequence, CharSequence charSequence2) {
            this.f34646a = charSequence;
            this.f34647b = charSequence2;
        }

        public /* synthetic */ e(CharSequence charSequence, CharSequence charSequence2, DefaultConstructorMarker defaultConstructorMarker) {
            this(charSequence, charSequence2);
        }

        /* JADX INFO: this call moved to the top of the method (can break code semantics) */
        public /* synthetic */ e(CharSequence charSequence, CharSequence charSequence2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this((i10 & 1) != 0 ? null : charSequence, (i10 & 2) != 0 ? null : charSequence2, (DefaultConstructorMarker) null);
        }
    }

    private final b c() {
        return (b) this.f34633j.a(this, f34623n[2]);
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Removed duplicated region for block: B:16:0x0069  */
    /* JADX WARNING: Removed duplicated region for block: B:34:0x010a A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:35:0x010b  */
    /* JADX WARNING: Removed duplicated region for block: B:38:0x011e A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x002c  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object c(com.sumsub.sns.core.data.source.applicant.remote.v r18, kotlin.coroutines.d<? super kotlin.Unit> r19) {
        /*
            r17 = this;
            r0 = r17
            r1 = r18
            r2 = r19
            boolean r3 = r2 instanceof com.sumsub.sns.core.presentation.screen.verification.SNSVerificationStepViewModel.o
            if (r3 == 0) goto L_0x0019
            r3 = r2
            com.sumsub.sns.core.presentation.screen.verification.SNSVerificationStepViewModel$o r3 = (com.sumsub.sns.core.presentation.screen.verification.SNSVerificationStepViewModel.o) r3
            int r4 = r3.f34731f
            r5 = -2147483648(0xffffffff80000000, float:-0.0)
            r6 = r4 & r5
            if (r6 == 0) goto L_0x0019
            int r4 = r4 - r5
            r3.f34731f = r4
            goto L_0x001e
        L_0x0019:
            com.sumsub.sns.core.presentation.screen.verification.SNSVerificationStepViewModel$o r3 = new com.sumsub.sns.core.presentation.screen.verification.SNSVerificationStepViewModel$o
            r3.<init>(r0, r2)
        L_0x001e:
            java.lang.Object r2 = r3.f34729d
            java.lang.Object r4 = vk.d.f()
            int r5 = r3.f34731f
            r6 = 3
            r7 = 2
            r8 = 1
            r9 = 0
            if (r5 == 0) goto L_0x0069
            if (r5 == r8) goto L_0x0052
            if (r5 == r7) goto L_0x0043
            if (r5 != r6) goto L_0x003b
            java.lang.Object r1 = r3.f34726a
            com.sumsub.sns.core.presentation.screen.verification.SNSVerificationStepViewModel r1 = (com.sumsub.sns.core.presentation.screen.verification.SNSVerificationStepViewModel) r1
            sk.u.b(r2)
            goto L_0x011f
        L_0x003b:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r2)
            throw r1
        L_0x0043:
            java.lang.Object r1 = r3.f34727b
            com.sumsub.sns.core.data.source.applicant.remote.v r1 = (com.sumsub.sns.core.data.source.applicant.remote.v) r1
            java.lang.Object r5 = r3.f34726a
            com.sumsub.sns.core.presentation.screen.verification.SNSVerificationStepViewModel r5 = (com.sumsub.sns.core.presentation.screen.verification.SNSVerificationStepViewModel) r5
            sk.u.b(r2)
            r2 = r1
            r1 = r5
            goto L_0x010d
        L_0x0052:
            java.lang.Object r1 = r3.f34728c
            com.sumsub.sns.core.presentation.screen.verification.SNSVerificationStepViewModel r1 = (com.sumsub.sns.core.presentation.screen.verification.SNSVerificationStepViewModel) r1
            java.lang.Object r5 = r3.f34727b
            com.sumsub.sns.core.data.source.applicant.remote.v r5 = (com.sumsub.sns.core.data.source.applicant.remote.v) r5
            java.lang.Object r8 = r3.f34726a
            com.sumsub.sns.core.presentation.screen.verification.SNSVerificationStepViewModel r8 = (com.sumsub.sns.core.presentation.screen.verification.SNSVerificationStepViewModel) r8
            sk.u.b(r2)
            r16 = r2
            r2 = r1
            r1 = r5
            r5 = r16
            goto L_0x00f5
        L_0x0069:
            sk.u.b(r2)
            com.sumsub.log.a r10 = com.sumsub.log.a.f32454a
            java.lang.String r11 = com.sumsub.log.c.a(r17)
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r5 = "checkCodeResponse "
            r2.append(r5)
            r2.append(r1)
            java.lang.String r12 = r2.toString()
            r13 = 0
            r14 = 4
            r15 = 0
            wg.a.d(r10, r11, r12, r13, r14, r15)
            java.lang.String r2 = r18.r()
            com.sumsub.sns.core.data.source.applicant.remote.Status r5 = com.sumsub.sns.core.data.source.applicant.remote.Status.VERIFIED
            java.lang.String r5 = r5.getValue()
            boolean r5 = kotlin.jvm.internal.Intrinsics.a(r2, r5)
            if (r5 == 0) goto L_0x00bd
            ln.y1 r2 = r0.f34629f
            if (r2 == 0) goto L_0x00a0
            ln.y1.a.a(r2, r9, r8, r9)
        L_0x00a0:
            r0.a((com.sumsub.sns.core.presentation.screen.verification.SNSVerificationStepViewModel.b) r9)
            r17.a((com.sumsub.sns.core.data.source.applicant.remote.v) r18)
            com.sumsub.sns.core.presentation.screen.verification.SNSVerificationStepViewModel$Step r1 = com.sumsub.sns.core.presentation.screen.verification.SNSVerificationStepViewModel.Step.STATUS
            r0.a((com.sumsub.sns.core.presentation.screen.verification.SNSVerificationStepViewModel.Step) r1)
            ln.m0 r2 = androidx.lifecycle.v0.a(r17)
            com.sumsub.sns.core.presentation.screen.verification.SNSVerificationStepViewModel$p r5 = new com.sumsub.sns.core.presentation.screen.verification.SNSVerificationStepViewModel$p
            r5.<init>(r0, r9)
            r3 = 0
            r4 = 0
            r6 = 3
            r7 = 0
            ln.y1 unused = ln.k.d(r2, r3, r4, r5, r6, r7)
            goto L_0x0133
        L_0x00bd:
            com.sumsub.sns.core.data.source.applicant.remote.Status r5 = com.sumsub.sns.core.data.source.applicant.remote.Status.REJECTED
            java.lang.String r5 = r5.getValue()
            boolean r2 = kotlin.jvm.internal.Intrinsics.a(r2, r5)
            if (r2 == 0) goto L_0x00e1
            ln.y1 r2 = r0.f34629f
            if (r2 == 0) goto L_0x00d0
            ln.y1.a.a(r2, r9, r8, r9)
        L_0x00d0:
            r0.a((com.sumsub.sns.core.presentation.screen.verification.SNSVerificationStepViewModel.b) r9)
            r17.a((com.sumsub.sns.core.data.source.applicant.remote.v) r18)
            com.sumsub.sns.core.presentation.screen.verification.SNSVerificationStepViewModel$Step r1 = com.sumsub.sns.core.presentation.screen.verification.SNSVerificationStepViewModel.Step.STATUS
            r0.a((com.sumsub.sns.core.presentation.screen.verification.SNSVerificationStepViewModel.Step) r1)
            com.sumsub.sns.core.presentation.screen.verification.SNSVerificationStepViewModel$c$b r1 = com.sumsub.sns.core.presentation.screen.verification.SNSVerificationStepViewModel.c.b.f34643a
            r0.fireEvent(r1)
            goto L_0x0133
        L_0x00e1:
            r3.f34726a = r0
            r3.f34727b = r1
            r3.f34728c = r0
            r3.f34731f = r8
            java.lang.String r2 = "sns_confirmation_code_isNotValid"
            java.lang.Object r2 = r0.getString(r2, r3)
            if (r2 != r4) goto L_0x00f2
            return r4
        L_0x00f2:
            r8 = r0
            r5 = r2
            r2 = r8
        L_0x00f5:
            java.lang.CharSequence r5 = (java.lang.CharSequence) r5
            r2.a((java.lang.CharSequence) r5)
            r3.f34726a = r8
            r3.f34727b = r1
            r3.f34728c = r9
            r3.f34731f = r7
            r10 = 1000(0x3e8, double:4.94E-321)
            java.lang.Object r2 = ln.w0.a(r10, r3)
            if (r2 != r4) goto L_0x010b
            return r4
        L_0x010b:
            r2 = r1
            r1 = r8
        L_0x010d:
            com.sumsub.sns.core.presentation.screen.verification.SNSVerificationStepViewModel$c$b r5 = com.sumsub.sns.core.presentation.screen.verification.SNSVerificationStepViewModel.c.b.f34643a
            r1.fireEvent(r5)
            r3.f34726a = r1
            r3.f34727b = r9
            r3.f34731f = r6
            java.lang.Object r2 = r1.a((com.sumsub.sns.core.data.source.applicant.remote.v) r2, (kotlin.coroutines.d<? super com.sumsub.sns.core.presentation.screen.verification.SNSVerificationStepViewModel.b>) r3)
            if (r2 != r4) goto L_0x011f
            return r4
        L_0x011f:
            r3 = r2
            com.sumsub.sns.core.presentation.screen.verification.SNSVerificationStepViewModel$b r3 = (com.sumsub.sns.core.presentation.screen.verification.SNSVerificationStepViewModel.b) r3
            r4 = 0
            r5 = 0
            r6 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            r11 = 31
            r12 = 0
            com.sumsub.sns.core.presentation.screen.verification.SNSVerificationStepViewModel$b r2 = com.sumsub.sns.core.presentation.screen.verification.SNSVerificationStepViewModel.b.a(r3, r4, r5, r6, r7, r8, r9, r11, r12)
            r1.a((com.sumsub.sns.core.presentation.screen.verification.SNSVerificationStepViewModel.b) r2)
        L_0x0133:
            kotlin.Unit r1 = kotlin.Unit.f39065a
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sns.core.presentation.screen.verification.SNSVerificationStepViewModel.c(com.sumsub.sns.core.data.source.applicant.remote.v, kotlin.coroutines.d):java.lang.Object");
    }

    private final v b() {
        return (v) this.f34634k.a(this, f34623n[3]);
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Removed duplicated region for block: B:20:0x0068  */
    /* JADX WARNING: Removed duplicated region for block: B:52:0x010c A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:53:0x010d  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x002d  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object b(com.sumsub.sns.core.data.source.applicant.remote.v r18, kotlin.coroutines.d<? super com.sumsub.sns.core.presentation.screen.verification.SNSVerificationStepViewModel.e> r19) {
        /*
            r17 = this;
            r0 = r17
            r1 = r18
            r2 = r19
            boolean r3 = r2 instanceof com.sumsub.sns.core.presentation.screen.verification.SNSVerificationStepViewModel.i
            if (r3 == 0) goto L_0x0019
            r3 = r2
            com.sumsub.sns.core.presentation.screen.verification.SNSVerificationStepViewModel$i r3 = (com.sumsub.sns.core.presentation.screen.verification.SNSVerificationStepViewModel.i) r3
            int r4 = r3.f34690e
            r5 = -2147483648(0xffffffff80000000, float:-0.0)
            r6 = r4 & r5
            if (r6 == 0) goto L_0x0019
            int r4 = r4 - r5
            r3.f34690e = r4
            goto L_0x001e
        L_0x0019:
            com.sumsub.sns.core.presentation.screen.verification.SNSVerificationStepViewModel$i r3 = new com.sumsub.sns.core.presentation.screen.verification.SNSVerificationStepViewModel$i
            r3.<init>(r0, r2)
        L_0x001e:
            java.lang.Object r2 = r3.f34688c
            java.lang.Object r4 = vk.d.f()
            int r5 = r3.f34690e
            r6 = 5
            r7 = 4
            r8 = 3
            r9 = 2
            r10 = 1
            if (r5 == 0) goto L_0x0068
            if (r5 == r10) goto L_0x0064
            if (r5 == r9) goto L_0x0060
            if (r5 == r8) goto L_0x0057
            if (r5 == r7) goto L_0x004e
            if (r5 != r6) goto L_0x0046
            java.lang.Object r1 = r3.f34687b
            java.lang.String r1 = (java.lang.String) r1
            java.lang.Object r3 = r3.f34686a
            java.lang.CharSequence r3 = (java.lang.CharSequence) r3
            sk.u.b(r2)
            r9 = r1
            r7 = r3
            goto L_0x0110
        L_0x0046:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r2)
            throw r1
        L_0x004e:
            java.lang.Object r1 = r3.f34686a
            com.sumsub.sns.core.presentation.screen.verification.SNSVerificationStepViewModel r1 = (com.sumsub.sns.core.presentation.screen.verification.SNSVerificationStepViewModel) r1
            sk.u.b(r2)
            goto L_0x00f6
        L_0x0057:
            java.lang.Object r1 = r3.f34686a
            com.sumsub.sns.core.presentation.screen.verification.SNSVerificationStepViewModel r1 = (com.sumsub.sns.core.presentation.screen.verification.SNSVerificationStepViewModel) r1
            sk.u.b(r2)
            goto L_0x00e5
        L_0x0060:
            sk.u.b(r2)
            goto L_0x00be
        L_0x0064:
            sk.u.b(r2)
            goto L_0x00af
        L_0x0068:
            sk.u.b(r2)
            com.sumsub.log.a r11 = com.sumsub.log.a.f32454a
            java.lang.String r12 = com.sumsub.log.c.a(r17)
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r5 = "buildStatusState "
            r2.append(r5)
            r2.append(r1)
            java.lang.String r13 = r2.toString()
            r14 = 0
            r15 = 4
            r16 = 0
            wg.a.d(r11, r12, r13, r14, r15, r16)
            if (r1 != 0) goto L_0x008e
            com.sumsub.sns.core.presentation.screen.verification.SNSVerificationStepViewModel$e$a r1 = com.sumsub.sns.core.presentation.screen.verification.SNSVerificationStepViewModel.e.a.f34648c
            return r1
        L_0x008e:
            java.lang.String r1 = r18.r()
            com.sumsub.sns.core.data.source.applicant.remote.Status r2 = com.sumsub.sns.core.data.source.applicant.remote.Status.VERIFIED
            java.lang.String r2 = r2.getValue()
            boolean r1 = kotlin.jvm.internal.Intrinsics.a(r1, r2)
            if (r1 == 0) goto L_0x00d1
            com.sumsub.sns.core.presentation.screen.verification.ValidationIdentifierType r1 = r0.f34624a
            com.sumsub.sns.core.presentation.screen.verification.ValidationIdentifierType r2 = com.sumsub.sns.core.presentation.screen.verification.ValidationIdentifierType.EMAIL
            if (r1 != r2) goto L_0x00b3
            r3.f34690e = r10
            java.lang.String r1 = "sns_confirmation_result_email_success_title"
            java.lang.Object r2 = r0.getString(r1, r3)
            if (r2 != r4) goto L_0x00af
            return r4
        L_0x00af:
            java.lang.String r2 = (java.lang.String) r2
        L_0x00b1:
            r4 = r2
            goto L_0x00c1
        L_0x00b3:
            r3.f34690e = r9
            java.lang.String r1 = "sns_confirmation_result_phone_success_title"
            java.lang.Object r2 = r0.getString(r1, r3)
            if (r2 != r4) goto L_0x00be
            return r4
        L_0x00be:
            java.lang.String r2 = (java.lang.String) r2
            goto L_0x00b1
        L_0x00c1:
            com.sumsub.sns.core.data.listener.SNSIconHandler$SNSResultIcons r1 = com.sumsub.sns.core.data.listener.SNSIconHandler.SNSResultIcons.SUCCESS
            java.lang.String r6 = r1.getImageName()
            com.sumsub.sns.core.presentation.screen.verification.SNSVerificationStepViewModel$e$b r1 = new com.sumsub.sns.core.presentation.screen.verification.SNSVerificationStepViewModel$e$b
            r5 = 0
            r7 = 0
            r8 = 0
            r3 = r1
            r3.<init>(r4, r5, r6, r7, r8)
            goto L_0x011b
        L_0x00d1:
            com.sumsub.sns.core.presentation.screen.verification.ValidationIdentifierType r1 = r0.f34624a
            com.sumsub.sns.core.presentation.screen.verification.ValidationIdentifierType r2 = com.sumsub.sns.core.presentation.screen.verification.ValidationIdentifierType.EMAIL
            if (r1 != r2) goto L_0x00e8
            r3.f34686a = r0
            r3.f34690e = r8
            java.lang.String r1 = "sns_confirmation_result_email_failure_title"
            java.lang.Object r2 = r0.getString(r1, r3)
            if (r2 != r4) goto L_0x00e4
            return r4
        L_0x00e4:
            r1 = r0
        L_0x00e5:
            java.lang.String r2 = (java.lang.String) r2
            goto L_0x00f8
        L_0x00e8:
            r3.f34686a = r0
            r3.f34690e = r7
            java.lang.String r1 = "sns_confirmation_result_phone_failure_title"
            java.lang.Object r2 = r0.getString(r1, r3)
            if (r2 != r4) goto L_0x00f5
            return r4
        L_0x00f5:
            r1 = r0
        L_0x00f6:
            java.lang.String r2 = (java.lang.String) r2
        L_0x00f8:
            com.sumsub.sns.core.data.listener.SNSIconHandler$SNSResultIcons r5 = com.sumsub.sns.core.data.listener.SNSIconHandler.SNSResultIcons.FAILURE
            java.lang.String r5 = r5.getImageName()
            r3.f34686a = r2
            r3.f34687b = r5
            r3.f34690e = r6
            java.lang.String r6 = "sns_confirmation_result_action_tryAgain"
            java.lang.Object r1 = r1.getString(r6, r3)
            if (r1 != r4) goto L_0x010d
            return r4
        L_0x010d:
            r7 = r2
            r9 = r5
            r2 = r1
        L_0x0110:
            r10 = r2
            java.lang.CharSequence r10 = (java.lang.CharSequence) r10
            com.sumsub.sns.core.presentation.screen.verification.SNSVerificationStepViewModel$e$b r1 = new com.sumsub.sns.core.presentation.screen.verification.SNSVerificationStepViewModel$e$b
            r8 = 0
            r11 = 1
            r6 = r1
            r6.<init>(r7, r8, r9, r10, r11)
        L_0x011b:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sns.core.presentation.screen.verification.SNSVerificationStepViewModel.b(com.sumsub.sns.core.data.source.applicant.remote.v, kotlin.coroutines.d):java.lang.Object");
    }

    /* access modifiers changed from: private */
    public final void a(Step step) {
        this.f34631h.a(this, f34623n[0], step);
    }

    /* access modifiers changed from: private */
    public final void a(CharSequence charSequence) {
        this.f34632i.a(this, f34623n[1], charSequence);
    }

    /* access modifiers changed from: private */
    public final void a(b bVar) {
        this.f34633j.a(this, f34623n[2], bVar);
    }

    private final void a(v vVar) {
        this.f34634k.a(this, f34623n[3], vVar);
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Code restructure failed: missing block: B:28:0x010d, code lost:
        if (sk.t.h(r2) == false) goto L_0x0167;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:29:0x010f, code lost:
        r0.f34679a = r13;
        r0.f34680b = r2;
        r0.f34685g = 6;
        r4 = r13.getString("sns_confirmation_contact_phone_title", r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:30:0x011c, code lost:
        if (r4 != r1) goto L_0x011f;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:31:0x011e, code lost:
        return r1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:32:0x011f, code lost:
        r5 = r13;
        r13 = r4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:33:0x0121, code lost:
        r13 = (java.lang.String) r13;
        r0.f34679a = r5;
        r0.f34680b = r2;
        r0.f34681c = r13;
        r0.f34685g = 7;
        r4 = r5.getString("sns_confirmation_contact_phone_subtitle", r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:34:0x0132, code lost:
        if (r4 != r1) goto L_0x0135;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:35:0x0134, code lost:
        return r1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:36:0x0135, code lost:
        r11 = r4;
        r4 = r13;
        r13 = r11;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:37:0x0138, code lost:
        r13 = (java.lang.String) r13;
        r6 = r5.d();
        r0.f34679a = r2;
        r0.f34680b = r4;
        r0.f34681c = r13;
        r0.f34682d = r6;
        r0.f34685g = 8;
        r0 = r5.getString("sns_confirmation_contact_action_send", r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:38:0x014e, code lost:
        if (r0 != r1) goto L_0x0151;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:39:0x0150, code lost:
        return r1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:40:0x0151, code lost:
        r3 = r13;
        r13 = r0;
        r0 = r2;
        r2 = r4;
        r5 = r6;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:41:0x0156, code lost:
        sk.u.b(r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:42:0x0167, code lost:
        r0.f34679a = r13;
        r0.f34680b = r2;
        r0.f34685g = 9;
        r3 = r13.getString("sns_confirmation_result_phone_failure_title", r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:43:0x0175, code lost:
        if (r3 != r1) goto L_0x0178;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:44:0x0177, code lost:
        return r1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:45:0x0178, code lost:
        r11 = r3;
        r3 = r13;
        r13 = r11;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:46:0x017b, code lost:
        r13 = (java.lang.CharSequence) r13;
        r2 = sk.t.e(r2);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:47:0x0184, code lost:
        if ((r2 instanceof java.lang.Exception) == false) goto L_0x0189;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:48:0x0186, code lost:
        r2 = (java.lang.Exception) r2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:49:0x0189, code lost:
        r2 = null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:50:0x018a, code lost:
        if (r2 == null) goto L_0x0191;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:51:0x018c, code lost:
        r2 = r2.getMessage();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:52:0x0191, code lost:
        r2 = null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:53:0x0192, code lost:
        r4 = com.sumsub.sns.core.data.listener.SNSIconHandler.SNSResultIcons.FAILURE.getImageName();
        r0.f34679a = r13;
        r0.f34680b = r2;
        r0.f34681c = r4;
        r0.f34685g = 10;
        r0 = r3.getString("sns_confirmation_result_action_tryAgain", r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:54:0x01a8, code lost:
        if (r0 != r1) goto L_0x01ab;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:55:0x01aa, code lost:
        return r1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:56:0x01ab, code lost:
        r1 = r13;
        r13 = r0;
        r3 = r4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:64:0x01d7, code lost:
        r13 = (java.lang.CharSequence) r13;
        r0.f34679a = r2;
        r0.f34680b = r13;
        r0.f34685g = 2;
        r4 = r2.getString("sns_confirmation_contact_email_subtitle", r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:65:0x01e5, code lost:
        if (r4 != r1) goto L_0x01e8;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:66:0x01e7, code lost:
        return r1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:67:0x01e8, code lost:
        r5 = r2;
        r2 = r13;
        r13 = r4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:68:0x01eb, code lost:
        r13 = (java.lang.CharSequence) r13;
        r0.f34679a = r5;
        r0.f34680b = r2;
        r0.f34681c = r13;
        r0.f34685g = 3;
        r4 = r5.getString("sns_confirmation_contact_email_placeholder", r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:69:0x01fc, code lost:
        if (r4 != r1) goto L_0x01ff;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:70:0x01fe, code lost:
        return r1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:71:0x01ff, code lost:
        r11 = r4;
        r4 = r13;
        r13 = r11;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:72:0x0202, code lost:
        r13 = (java.lang.CharSequence) r13;
        r6 = r5.d();
        r0.f34679a = r2;
        r0.f34680b = r4;
        r0.f34681c = r13;
        r0.f34682d = r6;
        r0.f34685g = 4;
        r0 = r5.getString("sns_confirmation_contact_action_send", r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:73:0x0217, code lost:
        if (r0 != r1) goto L_0x021a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:74:0x0219, code lost:
        return r1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:75:0x021a, code lost:
        r3 = r13;
        r13 = r0;
        r1 = r2;
        r2 = r4;
        r4 = r6;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:77:?, code lost:
        return new com.sumsub.sns.core.presentation.screen.verification.SNSVerificationStepViewModel.e.d(r1, r2, r3, r4, (java.lang.CharSequence) r13);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:78:?, code lost:
        return new com.sumsub.sns.core.presentation.screen.verification.SNSVerificationStepViewModel.e.C0584e(r2, r3, (com.sumsub.sns.core.domain.b) r0, r5, (java.lang.String) r13);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:79:?, code lost:
        return new com.sumsub.sns.core.presentation.screen.verification.SNSVerificationStepViewModel.e.b(r1, r2, r3, (java.lang.CharSequence) r13, false);
     */
    /* JADX WARNING: Removed duplicated region for block: B:10:0x002e  */
    /* JADX WARNING: Removed duplicated region for block: B:11:0x0041  */
    /* JADX WARNING: Removed duplicated region for block: B:12:0x004c  */
    /* JADX WARNING: Removed duplicated region for block: B:13:0x0063  */
    /* JADX WARNING: Removed duplicated region for block: B:14:0x0075  */
    /* JADX WARNING: Removed duplicated region for block: B:15:0x0081  */
    /* JADX WARNING: Removed duplicated region for block: B:16:0x0093  */
    /* JADX WARNING: Removed duplicated region for block: B:17:0x00ad  */
    /* JADX WARNING: Removed duplicated region for block: B:18:0x00c1  */
    /* JADX WARNING: Removed duplicated region for block: B:19:0x00cf  */
    /* JADX WARNING: Removed duplicated region for block: B:20:0x00d8  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0026  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object a(kotlin.coroutines.d<? super com.sumsub.sns.core.presentation.screen.verification.SNSVerificationStepViewModel.e> r13) {
        /*
            r12 = this;
            boolean r0 = r13 instanceof com.sumsub.sns.core.presentation.screen.verification.SNSVerificationStepViewModel.h
            if (r0 == 0) goto L_0x0013
            r0 = r13
            com.sumsub.sns.core.presentation.screen.verification.SNSVerificationStepViewModel$h r0 = (com.sumsub.sns.core.presentation.screen.verification.SNSVerificationStepViewModel.h) r0
            int r1 = r0.f34685g
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.f34685g = r1
            goto L_0x0018
        L_0x0013:
            com.sumsub.sns.core.presentation.screen.verification.SNSVerificationStepViewModel$h r0 = new com.sumsub.sns.core.presentation.screen.verification.SNSVerificationStepViewModel$h
            r0.<init>(r12, r13)
        L_0x0018:
            java.lang.Object r13 = r0.f34683e
            java.lang.Object r1 = vk.d.f()
            int r2 = r0.f34685g
            java.lang.String r3 = "sns_confirmation_contact_action_send"
            r4 = 2
            switch(r2) {
                case 0: goto L_0x00d8;
                case 1: goto L_0x00cf;
                case 2: goto L_0x00c1;
                case 3: goto L_0x00ad;
                case 4: goto L_0x0093;
                case 5: goto L_0x0081;
                case 6: goto L_0x0075;
                case 7: goto L_0x0063;
                case 8: goto L_0x004c;
                case 9: goto L_0x0041;
                case 10: goto L_0x002e;
                default: goto L_0x0026;
            }
        L_0x0026:
            java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r13.<init>(r0)
            throw r13
        L_0x002e:
            java.lang.Object r1 = r0.f34681c
            java.lang.String r1 = (java.lang.String) r1
            java.lang.Object r2 = r0.f34680b
            java.lang.CharSequence r2 = (java.lang.CharSequence) r2
            java.lang.Object r0 = r0.f34679a
            java.lang.CharSequence r0 = (java.lang.CharSequence) r0
            sk.u.b(r13)
            r3 = r1
            r1 = r0
            goto L_0x01ae
        L_0x0041:
            java.lang.Object r2 = r0.f34680b
            java.lang.Object r3 = r0.f34679a
            com.sumsub.sns.core.presentation.screen.verification.SNSVerificationStepViewModel r3 = (com.sumsub.sns.core.presentation.screen.verification.SNSVerificationStepViewModel) r3
            sk.u.b(r13)
            goto L_0x017b
        L_0x004c:
            java.lang.Object r1 = r0.f34682d
            java.lang.CharSequence r1 = (java.lang.CharSequence) r1
            java.lang.Object r2 = r0.f34681c
            java.lang.String r2 = (java.lang.String) r2
            java.lang.Object r3 = r0.f34680b
            java.lang.String r3 = (java.lang.String) r3
            java.lang.Object r0 = r0.f34679a
            sk.u.b(r13)
            r5 = r1
            r11 = r3
            r3 = r2
            r2 = r11
            goto L_0x0156
        L_0x0063:
            java.lang.Object r2 = r0.f34681c
            java.lang.String r2 = (java.lang.String) r2
            java.lang.Object r4 = r0.f34680b
            java.lang.Object r5 = r0.f34679a
            com.sumsub.sns.core.presentation.screen.verification.SNSVerificationStepViewModel r5 = (com.sumsub.sns.core.presentation.screen.verification.SNSVerificationStepViewModel) r5
            sk.u.b(r13)
            r11 = r4
            r4 = r2
            r2 = r11
            goto L_0x0138
        L_0x0075:
            java.lang.Object r2 = r0.f34680b
            java.lang.Object r4 = r0.f34679a
            com.sumsub.sns.core.presentation.screen.verification.SNSVerificationStepViewModel r4 = (com.sumsub.sns.core.presentation.screen.verification.SNSVerificationStepViewModel) r4
            sk.u.b(r13)
            r5 = r4
            goto L_0x0121
        L_0x0081:
            java.lang.Object r2 = r0.f34679a
            com.sumsub.sns.core.presentation.screen.verification.SNSVerificationStepViewModel r2 = (com.sumsub.sns.core.presentation.screen.verification.SNSVerificationStepViewModel) r2
            sk.u.b(r13)
            sk.t r13 = (sk.t) r13
            java.lang.Object r13 = r13.j()
            r11 = r2
            r2 = r13
            r13 = r11
            goto L_0x0109
        L_0x0093:
            java.lang.Object r1 = r0.f34682d
            java.lang.CharSequence r1 = (java.lang.CharSequence) r1
            java.lang.Object r2 = r0.f34681c
            java.lang.CharSequence r2 = (java.lang.CharSequence) r2
            java.lang.Object r3 = r0.f34680b
            java.lang.CharSequence r3 = (java.lang.CharSequence) r3
            java.lang.Object r0 = r0.f34679a
            java.lang.CharSequence r0 = (java.lang.CharSequence) r0
            sk.u.b(r13)
            r4 = r1
            r1 = r0
            r11 = r3
            r3 = r2
            r2 = r11
            goto L_0x021f
        L_0x00ad:
            java.lang.Object r2 = r0.f34681c
            java.lang.CharSequence r2 = (java.lang.CharSequence) r2
            java.lang.Object r4 = r0.f34680b
            java.lang.CharSequence r4 = (java.lang.CharSequence) r4
            java.lang.Object r5 = r0.f34679a
            com.sumsub.sns.core.presentation.screen.verification.SNSVerificationStepViewModel r5 = (com.sumsub.sns.core.presentation.screen.verification.SNSVerificationStepViewModel) r5
            sk.u.b(r13)
            r11 = r4
            r4 = r2
            r2 = r11
            goto L_0x0202
        L_0x00c1:
            java.lang.Object r2 = r0.f34680b
            java.lang.CharSequence r2 = (java.lang.CharSequence) r2
            java.lang.Object r4 = r0.f34679a
            com.sumsub.sns.core.presentation.screen.verification.SNSVerificationStepViewModel r4 = (com.sumsub.sns.core.presentation.screen.verification.SNSVerificationStepViewModel) r4
            sk.u.b(r13)
            r5 = r4
            goto L_0x01eb
        L_0x00cf:
            java.lang.Object r2 = r0.f34679a
            com.sumsub.sns.core.presentation.screen.verification.SNSVerificationStepViewModel r2 = (com.sumsub.sns.core.presentation.screen.verification.SNSVerificationStepViewModel) r2
            sk.u.b(r13)
            goto L_0x01d7
        L_0x00d8:
            sk.u.b(r13)
            com.sumsub.log.a r5 = com.sumsub.log.a.f32454a
            java.lang.String r6 = com.sumsub.log.c.a(r12)
            r8 = 0
            r9 = 4
            r10 = 0
            java.lang.String r7 = "buildInitState"
            wg.a.d(r5, r6, r7, r8, r9, r10)
            com.sumsub.sns.core.presentation.screen.verification.ValidationIdentifierType r13 = r12.f34624a
            int[] r2 = com.sumsub.sns.core.presentation.screen.verification.SNSVerificationStepViewModel.f.f34673a
            int r13 = r13.ordinal()
            r13 = r2[r13]
            r2 = 0
            r5 = 1
            if (r13 == r5) goto L_0x01c6
            if (r13 != r4) goto L_0x01ba
            com.sumsub.sns.core.domain.a r13 = r12.f34625b
            r0.f34679a = r12
            r4 = 5
            r0.f34685g = r4
            java.lang.Object r13 = r13.a(r2, r0)
            if (r13 != r1) goto L_0x0107
            return r1
        L_0x0107:
            r2 = r13
            r13 = r12
        L_0x0109:
            boolean r4 = sk.t.h(r2)
            if (r4 == 0) goto L_0x0167
            r0.f34679a = r13
            r0.f34680b = r2
            r4 = 6
            r0.f34685g = r4
            java.lang.String r4 = "sns_confirmation_contact_phone_title"
            java.lang.Object r4 = r13.getString(r4, r0)
            if (r4 != r1) goto L_0x011f
            return r1
        L_0x011f:
            r5 = r13
            r13 = r4
        L_0x0121:
            java.lang.String r13 = (java.lang.String) r13
            r0.f34679a = r5
            r0.f34680b = r2
            r0.f34681c = r13
            r4 = 7
            r0.f34685g = r4
            java.lang.String r4 = "sns_confirmation_contact_phone_subtitle"
            java.lang.Object r4 = r5.getString(r4, r0)
            if (r4 != r1) goto L_0x0135
            return r1
        L_0x0135:
            r11 = r4
            r4 = r13
            r13 = r11
        L_0x0138:
            java.lang.String r13 = (java.lang.String) r13
            java.lang.CharSequence r6 = r5.d()
            r0.f34679a = r2
            r0.f34680b = r4
            r0.f34681c = r13
            r0.f34682d = r6
            r7 = 8
            r0.f34685g = r7
            java.lang.Object r0 = r5.getString(r3, r0)
            if (r0 != r1) goto L_0x0151
            return r1
        L_0x0151:
            r3 = r13
            r13 = r0
            r0 = r2
            r2 = r4
            r5 = r6
        L_0x0156:
            r6 = r13
            java.lang.String r6 = (java.lang.String) r6
            sk.u.b(r0)
            r4 = r0
            com.sumsub.sns.core.domain.b r4 = (com.sumsub.sns.core.domain.b) r4
            com.sumsub.sns.core.presentation.screen.verification.SNSVerificationStepViewModel$e$e r13 = new com.sumsub.sns.core.presentation.screen.verification.SNSVerificationStepViewModel$e$e
            r1 = r13
            r1.<init>(r2, r3, r4, r5, r6)
            goto L_0x0228
        L_0x0167:
            r0.f34679a = r13
            r0.f34680b = r2
            r3 = 9
            r0.f34685g = r3
            java.lang.String r3 = "sns_confirmation_result_phone_failure_title"
            java.lang.Object r3 = r13.getString(r3, r0)
            if (r3 != r1) goto L_0x0178
            return r1
        L_0x0178:
            r11 = r3
            r3 = r13
            r13 = r11
        L_0x017b:
            java.lang.CharSequence r13 = (java.lang.CharSequence) r13
            java.lang.Throwable r2 = sk.t.e(r2)
            boolean r4 = r2 instanceof java.lang.Exception
            r5 = 0
            if (r4 == 0) goto L_0x0189
            java.lang.Exception r2 = (java.lang.Exception) r2
            goto L_0x018a
        L_0x0189:
            r2 = r5
        L_0x018a:
            if (r2 == 0) goto L_0x0191
            java.lang.String r2 = r2.getMessage()
            goto L_0x0192
        L_0x0191:
            r2 = r5
        L_0x0192:
            com.sumsub.sns.core.data.listener.SNSIconHandler$SNSResultIcons r4 = com.sumsub.sns.core.data.listener.SNSIconHandler.SNSResultIcons.FAILURE
            java.lang.String r4 = r4.getImageName()
            r0.f34679a = r13
            r0.f34680b = r2
            r0.f34681c = r4
            r5 = 10
            r0.f34685g = r5
            java.lang.String r5 = "sns_confirmation_result_action_tryAgain"
            java.lang.Object r0 = r3.getString(r5, r0)
            if (r0 != r1) goto L_0x01ab
            return r1
        L_0x01ab:
            r1 = r13
            r13 = r0
            r3 = r4
        L_0x01ae:
            r4 = r13
            java.lang.CharSequence r4 = (java.lang.CharSequence) r4
            com.sumsub.sns.core.presentation.screen.verification.SNSVerificationStepViewModel$e$b r13 = new com.sumsub.sns.core.presentation.screen.verification.SNSVerificationStepViewModel$e$b
            r5 = 0
            r0 = r13
            r0.<init>(r1, r2, r3, r4, r5)
            goto L_0x0228
        L_0x01ba:
            java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
            java.lang.String r0 = "Invalid type"
            java.lang.String r0 = r0.toString()
            r13.<init>(r0)
            throw r13
        L_0x01c6:
            r12.showProgress(r2)
            r0.f34679a = r12
            r0.f34685g = r5
            java.lang.String r13 = "sns_confirmation_contact_email_title"
            java.lang.Object r13 = r12.getString(r13, r0)
            if (r13 != r1) goto L_0x01d6
            return r1
        L_0x01d6:
            r2 = r12
        L_0x01d7:
            java.lang.CharSequence r13 = (java.lang.CharSequence) r13
            r0.f34679a = r2
            r0.f34680b = r13
            r0.f34685g = r4
            java.lang.String r4 = "sns_confirmation_contact_email_subtitle"
            java.lang.Object r4 = r2.getString(r4, r0)
            if (r4 != r1) goto L_0x01e8
            return r1
        L_0x01e8:
            r5 = r2
            r2 = r13
            r13 = r4
        L_0x01eb:
            java.lang.CharSequence r13 = (java.lang.CharSequence) r13
            r0.f34679a = r5
            r0.f34680b = r2
            r0.f34681c = r13
            r4 = 3
            r0.f34685g = r4
            java.lang.String r4 = "sns_confirmation_contact_email_placeholder"
            java.lang.Object r4 = r5.getString(r4, r0)
            if (r4 != r1) goto L_0x01ff
            return r1
        L_0x01ff:
            r11 = r4
            r4 = r13
            r13 = r11
        L_0x0202:
            java.lang.CharSequence r13 = (java.lang.CharSequence) r13
            java.lang.CharSequence r6 = r5.d()
            r0.f34679a = r2
            r0.f34680b = r4
            r0.f34681c = r13
            r0.f34682d = r6
            r7 = 4
            r0.f34685g = r7
            java.lang.Object r0 = r5.getString(r3, r0)
            if (r0 != r1) goto L_0x021a
            return r1
        L_0x021a:
            r3 = r13
            r13 = r0
            r1 = r2
            r2 = r4
            r4 = r6
        L_0x021f:
            r5 = r13
            java.lang.CharSequence r5 = (java.lang.CharSequence) r5
            com.sumsub.sns.core.presentation.screen.verification.SNSVerificationStepViewModel$e$d r13 = new com.sumsub.sns.core.presentation.screen.verification.SNSVerificationStepViewModel$e$d
            r0 = r13
            r0.<init>(r1, r2, r3, r4, r5)
        L_0x0228:
            return r13
        */
        throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sns.core.presentation.screen.verification.SNSVerificationStepViewModel.a(kotlin.coroutines.d):java.lang.Object");
    }

    /* access modifiers changed from: private */
    public final void b(b bVar) {
        y1 y1Var = this.f34629f;
        if (y1Var != null) {
            y1.a.a(y1Var, (CancellationException) null, 1, (Object) null);
        }
        this.f34629f = k.d(this.f34630g, (CoroutineContext) null, (o0) null, new n(bVar, this, (kotlin.coroutines.d<? super n>) null), 3, (Object) null);
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Removed duplicated region for block: B:14:0x0068  */
    /* JADX WARNING: Removed duplicated region for block: B:24:0x0101  */
    /* JADX WARNING: Removed duplicated region for block: B:27:0x010a  */
    /* JADX WARNING: Removed duplicated region for block: B:32:0x012c  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x002b  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object a(com.sumsub.sns.core.presentation.screen.verification.SNSVerificationStepViewModel.b r19, kotlin.coroutines.d<? super com.sumsub.sns.core.presentation.screen.verification.SNSVerificationStepViewModel.e> r20) {
        /*
            r18 = this;
            r0 = r18
            r1 = r19
            r2 = r20
            boolean r3 = r2 instanceof com.sumsub.sns.core.presentation.screen.verification.SNSVerificationStepViewModel.j
            if (r3 == 0) goto L_0x0019
            r3 = r2
            com.sumsub.sns.core.presentation.screen.verification.SNSVerificationStepViewModel$j r3 = (com.sumsub.sns.core.presentation.screen.verification.SNSVerificationStepViewModel.j) r3
            int r4 = r3.f34699i
            r5 = -2147483648(0xffffffff80000000, float:-0.0)
            r6 = r4 & r5
            if (r6 == 0) goto L_0x0019
            int r4 = r4 - r5
            r3.f34699i = r4
            goto L_0x001e
        L_0x0019:
            com.sumsub.sns.core.presentation.screen.verification.SNSVerificationStepViewModel$j r3 = new com.sumsub.sns.core.presentation.screen.verification.SNSVerificationStepViewModel$j
            r3.<init>(r0, r2)
        L_0x001e:
            java.lang.Object r2 = r3.f34697g
            java.lang.Object r4 = vk.d.f()
            int r5 = r3.f34699i
            r6 = 0
            r7 = 2
            r8 = 1
            if (r5 == 0) goto L_0x0068
            if (r5 == r8) goto L_0x0050
            if (r5 != r7) goto L_0x0048
            java.lang.Object r1 = r3.f34695e
            java.lang.CharSequence r1 = (java.lang.CharSequence) r1
            java.lang.Object r4 = r3.f34694d
            java.lang.CharSequence r4 = (java.lang.CharSequence) r4
            java.lang.Object r5 = r3.f34693c
            java.lang.CharSequence r5 = (java.lang.CharSequence) r5
            java.lang.Object r6 = r3.f34692b
            com.sumsub.sns.core.presentation.screen.verification.SNSVerificationStepViewModel$b r6 = (com.sumsub.sns.core.presentation.screen.verification.SNSVerificationStepViewModel.b) r6
            java.lang.Object r3 = r3.f34691a
            com.sumsub.sns.core.presentation.screen.verification.SNSVerificationStepViewModel r3 = (com.sumsub.sns.core.presentation.screen.verification.SNSVerificationStepViewModel) r3
            sk.u.b(r2)
            goto L_0x0124
        L_0x0048:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r2)
            throw r1
        L_0x0050:
            long r8 = r3.f34696f
            java.lang.Object r1 = r3.f34693c
            java.lang.String r1 = (java.lang.String) r1
            java.lang.Object r5 = r3.f34692b
            com.sumsub.sns.core.presentation.screen.verification.SNSVerificationStepViewModel$b r5 = (com.sumsub.sns.core.presentation.screen.verification.SNSVerificationStepViewModel.b) r5
            java.lang.Object r10 = r3.f34691a
            com.sumsub.sns.core.presentation.screen.verification.SNSVerificationStepViewModel r10 = (com.sumsub.sns.core.presentation.screen.verification.SNSVerificationStepViewModel) r10
            sk.u.b(r2)
            r17 = r2
            r2 = r1
            r1 = r5
            r5 = r17
            goto L_0x00cd
        L_0x0068:
            sk.u.b(r2)
            com.sumsub.log.a r11 = com.sumsub.log.a.f32454a
            java.lang.String r12 = com.sumsub.log.c.a(r18)
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r5 = "buildVerifyCodeState "
            r2.append(r5)
            r2.append(r1)
            java.lang.String r13 = r2.toString()
            r14 = 0
            r15 = 4
            r16 = 0
            wg.a.d(r11, r12, r13, r14, r15, r16)
            if (r1 != 0) goto L_0x008e
            com.sumsub.sns.core.presentation.screen.verification.SNSVerificationStepViewModel$e$a r1 = com.sumsub.sns.core.presentation.screen.verification.SNSVerificationStepViewModel.e.a.f34648c
            return r1
        L_0x008e:
            java.util.concurrent.TimeUnit r2 = java.util.concurrent.TimeUnit.SECONDS
            long r9 = r19.i()
            long r9 = r2.toMinutes(r9)
            kotlin.jvm.internal.s0 r2 = kotlin.jvm.internal.s0.f39155a
            java.lang.Object[] r2 = new java.lang.Object[r8]
            long r11 = r19.i()
            java.util.concurrent.TimeUnit r5 = java.util.concurrent.TimeUnit.MINUTES
            long r13 = r5.toSeconds(r9)
            long r11 = r11 - r13
            java.lang.Long r5 = kotlin.coroutines.jvm.internal.b.d(r11)
            r11 = 0
            r2[r11] = r5
            java.lang.Object[] r2 = java.util.Arrays.copyOf(r2, r8)
            java.lang.String r5 = "%02d"
            java.lang.String r2 = java.lang.String.format(r5, r2)
            r3.f34691a = r0
            r3.f34692b = r1
            r3.f34693c = r2
            r3.f34696f = r9
            r3.f34699i = r8
            java.lang.String r5 = "sns_confirmation_code_resendCountdown"
            java.lang.Object r5 = r0.getString(r5, r3)
            if (r5 != r4) goto L_0x00cb
            return r4
        L_0x00cb:
            r8 = r9
            r10 = r0
        L_0x00cd:
            java.lang.String r11 = java.lang.String.valueOf(r5)
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            r5.append(r8)
            r8 = 58
            r5.append(r8)
            r5.append(r2)
            java.lang.String r13 = r5.toString()
            r14 = 0
            r15 = 4
            r16 = 0
            java.lang.String r12 = "{time}"
            java.lang.String r2 = kotlin.text.r.L(r11, r12, r13, r14, r15, r16)
            java.lang.CharSequence r5 = r1.k()
            java.lang.CharSequence r8 = r1.j()
            long r11 = r1.i()
            r13 = 0
            int r9 = (r11 > r13 ? 1 : (r11 == r13 ? 0 : -1))
            if (r9 != 0) goto L_0x0102
            r2 = r6
        L_0x0102:
            long r11 = r1.i()
            int r9 = (r11 > r13 ? 1 : (r11 == r13 ? 0 : -1))
            if (r9 != 0) goto L_0x012c
            r3.f34691a = r10
            r3.f34692b = r1
            r3.f34693c = r5
            r3.f34694d = r8
            r3.f34695e = r2
            r3.f34699i = r7
            java.lang.String r6 = "sns_confirmation_code_action_resend"
            java.lang.Object r3 = r10.getString(r6, r3)
            if (r3 != r4) goto L_0x011f
            return r4
        L_0x011f:
            r6 = r1
            r1 = r2
            r2 = r3
            r4 = r8
            r3 = r10
        L_0x0124:
            java.lang.String r2 = (java.lang.String) r2
            r10 = r3
            r3 = r5
            r5 = r1
            r1 = r6
            r6 = r2
            goto L_0x012f
        L_0x012c:
            r3 = r5
            r4 = r8
            r5 = r2
        L_0x012f:
            java.lang.Integer r7 = r1.l()
            java.lang.CharSequence r8 = r10.d()
            long r9 = r1.i()
            int r9 = (int) r9
            java.lang.String r10 = r1.h()
            java.lang.String r11 = r1.g()
            com.sumsub.sns.core.presentation.screen.verification.SNSVerificationStepViewModel$e$c r1 = new com.sumsub.sns.core.presentation.screen.verification.SNSVerificationStepViewModel$e$c
            r2 = r1
            r2.<init>(r3, r4, r5, r6, r7, r8, r9, r10, r11)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sns.core.presentation.screen.verification.SNSVerificationStepViewModel.a(com.sumsub.sns.core.presentation.screen.verification.SNSVerificationStepViewModel$b, kotlin.coroutines.d):java.lang.Object");
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Removed duplicated region for block: B:18:0x0070  */
    /* JADX WARNING: Removed duplicated region for block: B:33:0x00be  */
    /* JADX WARNING: Removed duplicated region for block: B:39:0x00dc  */
    /* JADX WARNING: Removed duplicated region for block: B:40:0x00de  */
    /* JADX WARNING: Removed duplicated region for block: B:43:0x00eb  */
    /* JADX WARNING: Removed duplicated region for block: B:49:0x0109  */
    /* JADX WARNING: Removed duplicated region for block: B:50:0x010b  */
    /* JADX WARNING: Removed duplicated region for block: B:54:0x011c  */
    /* JADX WARNING: Removed duplicated region for block: B:55:0x0121  */
    /* JADX WARNING: Removed duplicated region for block: B:58:0x012b  */
    /* JADX WARNING: Removed duplicated region for block: B:59:0x0130  */
    /* JADX WARNING: Removed duplicated region for block: B:62:0x0137  */
    /* JADX WARNING: Removed duplicated region for block: B:63:0x0139  */
    /* JADX WARNING: Removed duplicated region for block: B:66:0x0140  */
    /* JADX WARNING: Removed duplicated region for block: B:67:0x0143  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x002e  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object a(com.sumsub.sns.core.data.source.applicant.remote.v r21, kotlin.coroutines.d<? super com.sumsub.sns.core.presentation.screen.verification.SNSVerificationStepViewModel.b> r22) {
        /*
            r20 = this;
            r0 = r20
            r1 = r21
            r2 = r22
            boolean r3 = r2 instanceof com.sumsub.sns.core.presentation.screen.verification.SNSVerificationStepViewModel.g
            if (r3 == 0) goto L_0x0019
            r3 = r2
            com.sumsub.sns.core.presentation.screen.verification.SNSVerificationStepViewModel$g r3 = (com.sumsub.sns.core.presentation.screen.verification.SNSVerificationStepViewModel.g) r3
            int r4 = r3.f34678e
            r5 = -2147483648(0xffffffff80000000, float:-0.0)
            r6 = r4 & r5
            if (r6 == 0) goto L_0x0019
            int r4 = r4 - r5
            r3.f34678e = r4
            goto L_0x001e
        L_0x0019:
            com.sumsub.sns.core.presentation.screen.verification.SNSVerificationStepViewModel$g r3 = new com.sumsub.sns.core.presentation.screen.verification.SNSVerificationStepViewModel$g
            r3.<init>(r0, r2)
        L_0x001e:
            java.lang.Object r2 = r3.f34676c
            java.lang.Object r4 = vk.d.f()
            int r5 = r3.f34678e
            r6 = 4
            r7 = 3
            r8 = 2
            r9 = 1
            java.lang.String r10 = ""
            if (r5 == 0) goto L_0x0070
            if (r5 == r9) goto L_0x0064
            if (r5 == r8) goto L_0x0058
            if (r5 == r7) goto L_0x004b
            if (r5 != r6) goto L_0x0043
            java.lang.Object r1 = r3.f34675b
            java.lang.String r1 = (java.lang.String) r1
            java.lang.Object r3 = r3.f34674a
            com.sumsub.sns.core.data.source.applicant.remote.v r3 = (com.sumsub.sns.core.data.source.applicant.remote.v) r3
            sk.u.b(r2)
            goto L_0x00ff
        L_0x0043:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r2)
            throw r1
        L_0x004b:
            java.lang.Object r1 = r3.f34675b
            java.lang.String r1 = (java.lang.String) r1
            java.lang.Object r3 = r3.f34674a
            com.sumsub.sns.core.data.source.applicant.remote.v r3 = (com.sumsub.sns.core.data.source.applicant.remote.v) r3
            sk.u.b(r2)
            goto L_0x00d2
        L_0x0058:
            java.lang.Object r1 = r3.f34675b
            com.sumsub.sns.core.data.source.applicant.remote.v r1 = (com.sumsub.sns.core.data.source.applicant.remote.v) r1
            java.lang.Object r5 = r3.f34674a
            com.sumsub.sns.core.presentation.screen.verification.SNSVerificationStepViewModel r5 = (com.sumsub.sns.core.presentation.screen.verification.SNSVerificationStepViewModel) r5
            sk.u.b(r2)
            goto L_0x00ab
        L_0x0064:
            java.lang.Object r1 = r3.f34675b
            com.sumsub.sns.core.data.source.applicant.remote.v r1 = (com.sumsub.sns.core.data.source.applicant.remote.v) r1
            java.lang.Object r5 = r3.f34674a
            com.sumsub.sns.core.presentation.screen.verification.SNSVerificationStepViewModel r5 = (com.sumsub.sns.core.presentation.screen.verification.SNSVerificationStepViewModel) r5
            sk.u.b(r2)
            goto L_0x0093
        L_0x0070:
            sk.u.b(r2)
            java.lang.String r2 = r21.p()
            com.sumsub.sns.core.presentation.screen.verification.ValidationIdentifierType r5 = com.sumsub.sns.core.presentation.screen.verification.ValidationIdentifierType.EMAIL
            java.lang.String r5 = r5.getType()
            boolean r2 = kotlin.jvm.internal.Intrinsics.a(r2, r5)
            if (r2 == 0) goto L_0x009b
            r3.f34674a = r0
            r3.f34675b = r1
            r3.f34678e = r9
            java.lang.String r2 = "sns_confirmation_code_email_title"
            java.lang.Object r2 = r0.getString(r2, r3)
            if (r2 != r4) goto L_0x0092
            return r4
        L_0x0092:
            r5 = r0
        L_0x0093:
            java.lang.String r2 = (java.lang.String) r2
        L_0x0095:
            r19 = r2
            r2 = r1
            r1 = r19
            goto L_0x00ae
        L_0x009b:
            r3.f34674a = r0
            r3.f34675b = r1
            r3.f34678e = r8
            java.lang.String r2 = "sns_confirmation_code_phone_title"
            java.lang.Object r2 = r0.getString(r2, r3)
            if (r2 != r4) goto L_0x00aa
            return r4
        L_0x00aa:
            r5 = r0
        L_0x00ab:
            java.lang.String r2 = (java.lang.String) r2
            goto L_0x0095
        L_0x00ae:
            java.lang.String r8 = r2.p()
            com.sumsub.sns.core.presentation.screen.verification.ValidationIdentifierType r9 = com.sumsub.sns.core.presentation.screen.verification.ValidationIdentifierType.EMAIL
            java.lang.String r9 = r9.getType()
            boolean r8 = kotlin.jvm.internal.Intrinsics.a(r8, r9)
            if (r8 == 0) goto L_0x00eb
            r3.f34674a = r2
            r3.f34675b = r1
            r3.f34678e = r7
            java.lang.String r6 = "sns_confirmation_code_email_subtitle"
            java.lang.Object r3 = r5.getString(r6, r3)
            if (r3 != r4) goto L_0x00cd
            return r4
        L_0x00cd:
            r19 = r3
            r3 = r2
            r2 = r19
        L_0x00d2:
            java.lang.String r4 = java.lang.String.valueOf(r2)
            java.lang.String r2 = r3.n()
            if (r2 != 0) goto L_0x00de
            r6 = r10
            goto L_0x00df
        L_0x00de:
            r6 = r2
        L_0x00df:
            r7 = 0
            r8 = 4
            r9 = 0
            java.lang.String r5 = "{email}"
            java.lang.String r2 = kotlin.text.r.L(r4, r5, r6, r7, r8, r9)
        L_0x00e8:
            r12 = r1
            r13 = r2
            goto L_0x0116
        L_0x00eb:
            r3.f34674a = r2
            r3.f34675b = r1
            r3.f34678e = r6
            java.lang.String r6 = "sns_confirmation_code_phone_subtitle"
            java.lang.Object r3 = r5.getString(r6, r3)
            if (r3 != r4) goto L_0x00fa
            return r4
        L_0x00fa:
            r19 = r3
            r3 = r2
            r2 = r19
        L_0x00ff:
            java.lang.String r4 = java.lang.String.valueOf(r2)
            java.lang.String r2 = r3.n()
            if (r2 != 0) goto L_0x010b
            r6 = r10
            goto L_0x010c
        L_0x010b:
            r6 = r2
        L_0x010c:
            r7 = 0
            r8 = 4
            r9 = 0
            java.lang.String r5 = "{phone}"
            java.lang.String r2 = kotlin.text.r.L(r4, r5, r6, r7, r8, r9)
            goto L_0x00e8
        L_0x0116:
            java.lang.Long r1 = r3.x()
            if (r1 == 0) goto L_0x0121
            long r1 = r1.longValue()
            goto L_0x0123
        L_0x0121:
            r1 = 60
        L_0x0123:
            r17 = r1
            java.lang.Integer r1 = r3.z()
            if (r1 == 0) goto L_0x0130
            int r1 = r1.intValue()
            goto L_0x0131
        L_0x0130:
            r1 = 6
        L_0x0131:
            java.lang.String r2 = r3.n()
            if (r2 != 0) goto L_0x0139
            r15 = r10
            goto L_0x013a
        L_0x0139:
            r15 = r2
        L_0x013a:
            java.lang.String r2 = r3.l()
            if (r2 != 0) goto L_0x0143
            r16 = r10
            goto L_0x0145
        L_0x0143:
            r16 = r2
        L_0x0145:
            com.sumsub.sns.core.presentation.screen.verification.SNSVerificationStepViewModel$b r2 = new com.sumsub.sns.core.presentation.screen.verification.SNSVerificationStepViewModel$b
            java.lang.Integer r14 = kotlin.coroutines.jvm.internal.b.c(r1)
            r11 = r2
            r11.<init>(r12, r13, r14, r15, r16, r17)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sns.core.presentation.screen.verification.SNSVerificationStepViewModel.a(com.sumsub.sns.core.data.source.applicant.remote.v, kotlin.coroutines.d):java.lang.Object");
    }

    public final void a() {
        a((CharSequence) null);
    }

    public final void a(@NotNull String str) {
        y1 unused = k.d(v0.a(this), (CoroutineContext) null, (o0) null, new m(this, (kotlin.coroutines.d) null, this, str), 3, (Object) null);
    }

    public final void a(@NotNull String str, @NotNull String str2) {
        y1 unused = k.d(v0.a(this), (CoroutineContext) null, (o0) null, new k(this, (kotlin.coroutines.d) null, this, str, str2), 3, (Object) null);
    }
}
