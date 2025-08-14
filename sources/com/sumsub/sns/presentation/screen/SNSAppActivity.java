package com.sumsub.sns.presentation.screen;

import android.content.Intent;
import android.net.Uri;
import android.nfc.tech.IsoDep;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.KeyEvent;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.s0;
import androidx.lifecycle.w;
import androidx.lifecycle.w0;
import com.sumsub.log.a;
import com.sumsub.nfc.c;
import com.sumsub.sns.R$id;
import com.sumsub.sns.R$layout;
import com.sumsub.sns.core.SNSMobileSDK;
import com.sumsub.sns.core.analytics.Screen;
import com.sumsub.sns.core.common.NetworkManager;
import com.sumsub.sns.core.common.h0;
import com.sumsub.sns.core.common.i0;
import com.sumsub.sns.core.common.o;
import com.sumsub.sns.core.common.p0;
import com.sumsub.sns.core.data.listener.SNSUrlHandler;
import com.sumsub.sns.core.data.model.Document;
import com.sumsub.sns.core.data.model.SNSCompletionResult;
import com.sumsub.sns.core.data.model.SNSLivenessReason;
import com.sumsub.sns.core.data.model.n;
import com.sumsub.sns.core.data.source.applicant.remote.r;
import com.sumsub.sns.core.data.source.applicant.remote.t;
import com.sumsub.sns.core.presentation.BaseActivity;
import com.sumsub.sns.core.presentation.BaseFragment;
import com.sumsub.sns.core.presentation.base.SNSViewModel;
import com.sumsub.sns.core.presentation.form.model.CountriesData;
import com.sumsub.sns.core.presentation.intro.SNSIntroHelper;
import com.sumsub.sns.core.presentation.screen.verification.ValidationIdentifierType;
import com.sumsub.sns.core.widget.SNSProgressView;
import com.sumsub.sns.presentation.screen.SNSAppViewModel;
import com.sumsub.sns.presentation.screen.preview.photo.mrtd.a;
import com.sumsub.sns.presentation.screen.preview.selfie.b;
import com.sumsub.sns.presentation.screen.questionnary.SNSQuestionnaireFragment;
import com.sumsub.sns.presentation.utils.AnalyticMapperKt;
import com.sumsub.sns.prooface.presentation.SNSLiveness3dFaceFragment;
import com.sumsub.sns.videoident.presentation.SNSVideoIdentFragment;
import eh.e;
import java.io.File;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.d;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.n0;
import ln.c1;
import ln.o0;
import ln.y1;
import org.jetbrains.annotations.NotNull;
import sk.m;

@Metadata(bv = {}, d1 = {"\u0000æ\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\r\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 n2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u00020\u00042\u00020\u0005:\u0001nB\u0007¢\u0006\u0004\bl\u0010mJ\u0010\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002J\u0010\u0010\f\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0002J\u0010\u0010\u000f\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\rH\u0002J\b\u0010\u0010\u001a\u00020\bH\u0002J\b\u0010\u0011\u001a\u00020\bH\u0002J0\u0010\u0019\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\u00122\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00142\b\b\u0002\u0010\u0017\u001a\u00020\u00162\b\b\u0002\u0010\u0018\u001a\u00020\u0016H\u0002J\u0018\u0010\u001a\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0014H\u0002J\b\u0010\u001b\u001a\u00020\bH\u0002J\u0010\u0010\u001d\u001a\u00020\b2\u0006\u0010\u001c\u001a\u00020\u0016H\u0002J\b\u0010\u001e\u001a\u00020\bH\u0002J\b\u0010\u001f\u001a\u00020\bH\u0002J\u001a\u0010#\u001a\u00020\u00162\u0006\u0010!\u001a\u00020 2\b\u0010\u000e\u001a\u0004\u0018\u00010\"H\u0016J\u0012\u0010&\u001a\u00020\b2\b\u0010%\u001a\u0004\u0018\u00010$H\u0014J\u0010\u0010(\u001a\u00020\b2\u0006\u0010'\u001a\u00020\u0002H\u0014J\u001c\u0010+\u001a\u00020\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\u0010*\u001a\u0004\u0018\u00010)H\u0016J\b\u0010,\u001a\u00020 H\u0014J\u0010\u0010.\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020-H\u0014J\u0010\u00101\u001a\u00020\b2\u0006\u00100\u001a\u00020/H\u0016J\u0010\u00101\u001a\u00020\b2\u0006\u00103\u001a\u000202H\u0016J\b\u00104\u001a\u00020\bH\u0014J\b\u00105\u001a\u00020\bH\u0014J\u0010\u00106\u001a\u00020\b2\u0006\u00100\u001a\u00020/H\u0016J\u0010\u00101\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0016J\u0010\u00101\u001a\u00020\b2\u0006\u00107\u001a\u00020\u0016H\u0016J\b\u00108\u001a\u00020\bH\u0014J!\u00101\u001a\u00020\b2\u0006\u0010:\u001a\u0002092\b\u0010<\u001a\u0004\u0018\u00010;H\u0016¢\u0006\u0004\b1\u0010=J\b\u0010>\u001a\u00020\bH\u0016J\u0018\u00101\u001a\u00020\b2\u0006\u0010?\u001a\u00020\u00142\u0006\u0010@\u001a\u00020\u0014H\u0016J\u0012\u0010C\u001a\u00020\b2\b\u0010B\u001a\u0004\u0018\u00010AH\u0014J\u001c\u00101\u001a\u00020\b2\u0012\u0010F\u001a\u000e\u0012\u0004\u0012\u00020E\u0012\u0004\u0012\u00020\b0DH\u0016J\b\u00101\u001a\u00020\bH\u0016J\u001a\u00101\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\u00122\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0016J,\u00101\u001a\u00020\b2\u0006\u0010H\u001a\u00020G2\u0006\u0010I\u001a\u00020 2\b\u0010K\u001a\u0004\u0018\u00010J2\b\u0010?\u001a\u0004\u0018\u00010\u0014H\u0016J\u001a\u00101\u001a\u00020\b2\u0006\u0010M\u001a\u00020L2\b\u0010O\u001a\u0004\u0018\u00010NH\u0016J\u0010\u00101\u001a\u00020\b2\u0006\u0010P\u001a\u00020\u0014H\u0016R\u001b\u0010U\u001a\u00020\u00038TX\u0002¢\u0006\f\n\u0004\bQ\u0010R\u001a\u0004\bS\u0010TR\u001a\u0010W\u001a\u00020V8\u0016X\u0004¢\u0006\f\n\u0004\bW\u0010X\u001a\u0004\bY\u0010ZR\u0018\u0010\\\u001a\u0004\u0018\u00010[8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\\\u0010]R\u0014\u0010_\u001a\u00020^8\u0002X\u0004¢\u0006\u0006\n\u0004\b_\u0010`R\u0014\u0010b\u001a\u00020a8\u0002X\u0004¢\u0006\u0006\n\u0004\bb\u0010cR\u001e\u0010g\u001a\f\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0018\u00010d8BX\u0004¢\u0006\u0006\u001a\u0004\be\u0010fR\u0014\u0010k\u001a\u00020h8BX\u0004¢\u0006\u0006\u001a\u0004\bi\u0010j¨\u0006o"}, d2 = {"Lcom/sumsub/sns/presentation/screen/SNSAppActivity;", "Lcom/sumsub/sns/core/presentation/BaseActivity;", "Lcom/sumsub/sns/presentation/screen/SNSAppViewModel$ViewState;", "Lcom/sumsub/sns/presentation/screen/SNSAppViewModel;", "Lcom/sumsub/sns/core/common/h0;", "Lcom/sumsub/sns/core/common/i0;", "Lcom/sumsub/sns/core/presentation/intro/SNSIntroHelper$Companion$Instructions;", "instructions", "", "showInstructions", "Lcom/sumsub/sns/core/data/model/n;", "error", "handleError", "Lcom/sumsub/sns/presentation/screen/SNSAppViewModel$Event$Navigate;", "event", "navigateTo", "startNetworkManager", "stopNetworkManager", "Landroidx/fragment/app/Fragment;", "fragment", "", "tag", "", "allowStateLoss", "addToBackStack", "replaceFragment", "showFragment", "moveToNextDocument", "isCancelled", "moveToApplicantStatusScreen", "checkStepCancelled", "clearBackStack", "", "keyCode", "Landroid/view/KeyEvent;", "onKeyDown", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "state", "handleState", "", "buttonText", "onError", "getLayoutId", "Lcom/sumsub/sns/core/presentation/base/SNSViewModel$SNSViewModelEvent;", "handleEvent", "Lcom/sumsub/sns/core/data/model/Document;", "document", "a", "Lcom/sumsub/sns/core/data/model/r;", "mrtd", "onResume", "onPause", "b", "show", "onCancelByHost", "Lcom/sumsub/sns/core/common/o;", "reason", "", "delay", "(Lcom/sumsub/sns/core/common/o;Ljava/lang/Long;)V", "onBackPressed", "requestKey", "documentType", "Landroid/content/Intent;", "intent", "onNewIntent", "Lkotlin/Function1;", "Landroid/nfc/tech/IsoDep;", "callback", "Ljava/io/File;", "file", "rotation", "Landroid/view/View;", "sharedView", "Lcom/sumsub/sns/core/domain/model/c;", "introParams", "Landroid/os/Parcelable;", "payload", "url", "viewModel$delegate", "Lsk/m;", "getViewModel", "()Lcom/sumsub/sns/presentation/screen/SNSAppViewModel;", "viewModel", "Lcom/sumsub/sns/core/analytics/Screen;", "screen", "Lcom/sumsub/sns/core/analytics/Screen;", "getScreen", "()Lcom/sumsub/sns/core/analytics/Screen;", "Lcom/sumsub/sns/core/widget/SNSProgressView;", "vgProgress", "Lcom/sumsub/sns/core/widget/SNSProgressView;", "Lcom/sumsub/nfc/c;", "nfcManager", "Lcom/sumsub/nfc/c;", "Lcom/sumsub/sns/core/common/NetworkManager;", "networkManager", "Lcom/sumsub/sns/core/common/NetworkManager;", "Lcom/sumsub/sns/core/presentation/BaseFragment;", "getCurrentFragment", "()Lcom/sumsub/sns/core/presentation/BaseFragment;", "currentFragment", "Lcom/sumsub/sns/core/data/model/SNSCompletionResult;", "getCurrentFragmentCompletionResult", "()Lcom/sumsub/sns/core/data/model/SNSCompletionResult;", "currentFragmentCompletionResult", "<init>", "()V", "Companion", "idensic-mobile-sdk_release"}, k = 1, mv = {1, 7, 1})
public final class SNSAppActivity extends BaseActivity<SNSAppViewModel.ViewState, SNSAppViewModel> implements h0, i0 {
    @NotNull
    public static final Companion Companion = new Companion((DefaultConstructorMarker) null);
    @NotNull
    private final NetworkManager networkManager = new NetworkManager();
    @NotNull
    private final c nfcManager = new c();
    @NotNull
    private final Screen screen = AnalyticMapperKt.getScreenByActivity(this);
    private SNSProgressView vgProgress;
    @NotNull
    private final m viewModel$delegate = new w0(n0.b(SNSAppViewModel.class), new SNSAppActivity$special$$inlined$viewModels$2(this), new SNSAppActivity$viewModel$2(this));

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lcom/sumsub/sns/presentation/screen/SNSAppActivity$Companion;", "", "()V", "INSTRUCTIONS_REQUEST_KEY", "", "idensic-mobile-sdk_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private final void checkStepCancelled() {
        if (getSupportFragmentManager().u0() == 1) {
            getViewModel().onMoveToApplicantStatusScreen(true, false);
        }
    }

    private final void clearBackStack() {
        getSupportFragmentManager().k1((String) null, 1);
    }

    private final BaseFragment<?, ?> getCurrentFragment() {
        Fragment m02 = getSupportFragmentManager().m0(R$id.sns_container);
        if (m02 instanceof BaseFragment) {
            return (BaseFragment) m02;
        }
        return null;
    }

    private final SNSCompletionResult getCurrentFragmentCompletionResult() {
        SNSCompletionResult onCancelResult;
        BaseFragment<?, ?> currentFragment = getCurrentFragment();
        if (currentFragment == null || (onCancelResult = currentFragment.onCancelResult()) == null) {
            return new SNSCompletionResult.SuccessTermination((SNSLivenessReason) null, 1, (DefaultConstructorMarker) null);
        }
        return onCancelResult;
    }

    private final void handleError(n nVar) {
        BaseFragment baseFragment;
        for (Fragment fragment : getSupportFragmentManager().A0()) {
            if (fragment instanceof BaseFragment) {
                baseFragment = (BaseFragment) fragment;
            } else {
                baseFragment = null;
            }
            if (baseFragment != null) {
                baseFragment.onHandleError(nVar);
            }
        }
    }

    private final void moveToApplicantStatusScreen(boolean z10) {
        getViewModel().clearShownInstructions();
        clearBackStack();
        SNSAppViewModel.onMoveToApplicantStatusScreen$default(getViewModel(), z10, false, 2, (Object) null);
    }

    private final void moveToNextDocument() {
        clearBackStack();
        getViewModel().moveToNextDocument();
    }

    private final void navigateTo(SNSAppViewModel.Event.Navigate navigate) {
        SNSAppViewModel.Event.Navigate navigate2 = navigate;
        a aVar = a.f32454a;
        String a10 = com.sumsub.log.c.a(this);
        wg.a.c(aVar, a10, "Navigate to: " + navigate2, (Throwable) null, 4, (Object) null);
        if (navigate2 instanceof SNSAppViewModel.Event.Navigate.VideoIdent) {
            replaceFragment$default(this, SNSVideoIdentFragment.Companion.create(((SNSAppViewModel.Event.Navigate.VideoIdent) navigate2).getDocs()), "SNSVideoIdentFragment", false, false, 12, (Object) null);
        } else if (navigate2 instanceof SNSAppViewModel.Event.Navigate.PreviewIdentity) {
            replaceFragment$default(this, com.sumsub.sns.presentation.screen.preview.photo.identity.a.f35796v.a(((SNSAppViewModel.Event.Navigate.PreviewIdentity) navigate2).getDoc()), "SNSPreviewIdentityDocumentFragment", false, false, 12, (Object) null);
        } else if (navigate2 instanceof SNSAppViewModel.Event.Navigate.PreviewVideoSelfie) {
            replaceFragment$default(this, b.f35922k.a(((SNSAppViewModel.Event.Navigate.PreviewVideoSelfie) navigate2).getDoc()), "PreviewSelfieFragment", false, false, 12, (Object) null);
        } else if (navigate2 instanceof SNSAppViewModel.Event.Navigate.ApplicantData) {
            replaceFragment$default(this, com.sumsub.sns.presentation.screen.preview.applicantdata.b.f35297g.a(((SNSAppViewModel.Event.Navigate.ApplicantData) navigate2).getDoc()), "SNSApplicantDataDocumentFragment", false, false, 12, (Object) null);
        } else if (navigate2 instanceof SNSAppViewModel.Event.Navigate.PreviewSelfieWithDocument) {
            replaceFragment$default(this, com.sumsub.sns.presentation.screen.preview.photo.common.a.f35789u.a(((SNSAppViewModel.Event.Navigate.PreviewSelfieWithDocument) navigate2).getDoc()), "SNSPreviewCommonDocumentFragment", false, false, 12, (Object) null);
        } else if (navigate2 instanceof SNSAppViewModel.Event.Navigate.PreviewPhotoSelfie) {
            replaceFragment$default(this, com.sumsub.sns.presentation.screen.preview.photo.common.a.f35789u.a(((SNSAppViewModel.Event.Navigate.PreviewPhotoSelfie) navigate2).getDoc()), "SNSPreviewCommonDocumentFragment", false, false, 12, (Object) null);
        } else if (navigate2 instanceof SNSAppViewModel.Event.Navigate.ProofOfAddress) {
            replaceFragment$default(this, com.sumsub.sns.presentation.screen.preview.photo.common.a.f35789u.a(((SNSAppViewModel.Event.Navigate.ProofOfAddress) navigate2).getDoc()), "SNSPreviewCommonDocumentFragment", false, false, 12, (Object) null);
        } else if (navigate2 instanceof SNSAppViewModel.Event.Navigate.Geolocation) {
            replaceFragment$default(this, com.sumsub.sns.geo.presentation.c.f35017h.a(((SNSAppViewModel.Event.Navigate.Geolocation) navigate2).getDoc()), "SNSGeoFragment", false, false, 12, (Object) null);
        } else if (navigate2 instanceof SNSAppViewModel.Event.Navigate.ConfirmEmail) {
            replaceFragment$default(this, com.sumsub.sns.core.presentation.screen.verification.a.f34740p.a(ValidationIdentifierType.EMAIL), "SNSVerificationStepFragment", true, false, 8, (Object) null);
        } else if (navigate2 instanceof SNSAppViewModel.Event.Navigate.ConfirmPhone) {
            replaceFragment$default(this, com.sumsub.sns.core.presentation.screen.verification.a.f34740p.a(ValidationIdentifierType.PHONE), "SNSVerificationStepFragment", true, false, 8, (Object) null);
        } else if (navigate2 instanceof SNSAppViewModel.Event.Navigate.Questionnaire) {
            replaceFragment$default(this, SNSQuestionnaireFragment.Companion.newInstance$default(SNSQuestionnaireFragment.f35973f, (r) null, (t) null, (CountriesData) null, 7, (Object) null), "SNSQuestionnaireFragment", true, false, 8, (Object) null);
        } else if (navigate2 instanceof SNSAppViewModel.Event.Navigate.ApplicantStatus) {
            if (getSupportFragmentManager().n0("SNSApplicantStatusFragment") != null) {
                clearBackStack();
                return;
            }
            replaceFragment$default(this, com.sumsub.sns.presentation.screen.verification.a.f36064g.a(), "SNSApplicantStatusFragment", false, false, 4, (Object) null);
        } else if (navigate2 instanceof SNSAppViewModel.Event.Navigate.Liveness) {
            SNSAppViewModel.Event.Navigate.Liveness liveness = (SNSAppViewModel.Event.Navigate.Liveness) navigate2;
            replaceFragment$default(this, SNSLiveness3dFaceFragment.Companion.newInstance$default(SNSLiveness3dFaceFragment.Companion, liveness.getDoc().getType().c(), liveness.getDoc(), (String) null, (String) null, 12, (Object) null), (String) null, false, false, 14, (Object) null);
        } else if (navigate2 instanceof SNSAppViewModel.Event.Navigate.Action) {
            SNSAppViewModel.Event.Navigate.Action action = (SNSAppViewModel.Event.Navigate.Action) navigate2;
            replaceFragment$default(this, SNSLiveness3dFaceFragment.Companion.newInstance$default(SNSLiveness3dFaceFragment.Companion, action.getIdDocSetType(), (Document) null, action.getActionId(), action.getActionType(), 2, (Object) null), (String) null, false, false, 14, (Object) null);
        } else if (navigate2 instanceof SNSAppViewModel.Event.Navigate.Ekyc) {
            replaceFragment$default(this, com.sumsub.sns.presentation.screen.preview.ekyc.b.f35413u.a(((SNSAppViewModel.Event.Navigate.Ekyc) navigate2).getDoc()), "SNSEkycFragment", false, false, 12, (Object) null);
        } else if (navigate2 instanceof SNSAppViewModel.Event.Navigate.AgreementSelector) {
            replaceFragment$default(this, com.sumsub.sns.presentation.consent.a.f35170h.a(), "SNSConsentFragment", false, false, 12, (Object) null);
        }
    }

    /* access modifiers changed from: private */
    /* renamed from: onCreate$lambda-1  reason: not valid java name */
    public static final void m61onCreate$lambda1(SNSAppActivity sNSAppActivity, String str, Bundle bundle) {
        Unit unit;
        Document document = (Document) bundle.getParcelable("geo_fallback_document");
        if (document != null) {
            replaceFragment$default(sNSAppActivity, com.sumsub.sns.presentation.screen.preview.photo.common.a.f35789u.a(document), "SNSPreviewCommonDocumentFragment", false, false, 12, (Object) null);
            unit = Unit.f39065a;
        } else {
            unit = null;
        }
        if (unit == null) {
            sNSAppActivity.moveToApplicantStatusScreen(true);
        }
    }

    /* access modifiers changed from: private */
    /* renamed from: onCreate$lambda-2  reason: not valid java name */
    public static final void m62onCreate$lambda2(SNSAppActivity sNSAppActivity, String str, Bundle bundle) {
        if (BaseFragment.Companion.isSuccessResult(bundle)) {
            if (sNSAppActivity.getCurrentFragment() instanceof com.sumsub.sns.presentation.screen.intro.a) {
                sNSAppActivity.getSupportFragmentManager().i1();
            }
            sNSAppActivity.getViewModel().executeAfterInstructionsAction(true);
            return;
        }
        sNSAppActivity.getViewModel().executeAfterInstructionsAction(false);
    }

    private final void replaceFragment(Fragment fragment, String str, boolean z10, boolean z11) {
        a aVar = a.f32454a;
        String a10 = com.sumsub.log.c.a(this);
        wg.a.c(aVar, a10, "ReplaceFragment, tag = " + str, (Throwable) null, 4, (Object) null);
        s0 q10 = getSupportFragmentManager().q();
        q10.r(R$id.sns_container, fragment, str);
        if (z11) {
            q10.h(str);
        }
        if (z10) {
            q10.j();
        } else {
            q10.i();
        }
    }

    static /* synthetic */ void replaceFragment$default(SNSAppActivity sNSAppActivity, Fragment fragment, String str, boolean z10, boolean z11, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str = null;
        }
        if ((i10 & 4) != 0) {
            z10 = false;
        }
        if ((i10 & 8) != 0) {
            z11 = true;
        }
        sNSAppActivity.replaceFragment(fragment, str, z10, z11);
    }

    private final void showFragment(Fragment fragment, String str) {
        a aVar = a.f32454a;
        String a10 = com.sumsub.log.c.a(this);
        wg.a.c(aVar, a10, "ShowFragment, tag = " + str, (Throwable) null, 4, (Object) null);
        a(false);
        y1 unused = k.d(w.a(this), c1.c().b1(), (o0) null, new SNSAppActivity$showFragment$1(this, str, fragment, (d<? super SNSAppActivity$showFragment$1>) null), 2, (Object) null);
    }

    private final void showInstructions(SNSIntroHelper.Companion.Instructions instructions) {
        a aVar = a.f32454a;
        String a10 = com.sumsub.log.c.a(this);
        wg.a.d(aVar, a10, "showInstructions: " + instructions, (Throwable) null, 4, (Object) null);
        replaceFragment$default(this, com.sumsub.sns.presentation.screen.intro.a.f35274c.a(instructions.getIntro(), instructions.getCancelOnBackPressed(), instructions.getCountryCode()).forResult("instructions_request_key_internal"), "SNSIntroScreenFragment", false, false, 12, (Object) null);
    }

    private final void startNetworkManager() {
        this.networkManager.a(getApplicationContext(), (Function1<? super NetworkManager.NetworkType, Unit>) new SNSAppActivity$startNetworkManager$1(this));
    }

    private final void stopNetworkManager() {
        this.networkManager.c();
    }

    public void a(@NotNull Document document) {
        getViewModel().onDocumentUploaded(document);
        moveToNextDocument();
    }

    public void b(@NotNull Document document) {
        getViewModel().onDocumentClicked(document);
    }

    /* access modifiers changed from: protected */
    public int getLayoutId() {
        return R$layout.sns_activity_app;
    }

    @NotNull
    public Screen getScreen() {
        return this.screen;
    }

    /* access modifiers changed from: protected */
    public void handleEvent(@NotNull SNSViewModel.SNSViewModelEvent sNSViewModelEvent) {
        int i10;
        super.handleEvent(sNSViewModelEvent);
        if (sNSViewModelEvent instanceof SNSAppViewModel.Event.Navigate) {
            navigateTo((SNSAppViewModel.Event.Navigate) sNSViewModelEvent);
        } else if (sNSViewModelEvent instanceof SNSAppViewModel.Event.HandleError) {
            handleError(((SNSAppViewModel.Event.HandleError) sNSViewModelEvent).getError());
        } else if (sNSViewModelEvent instanceof SNSAppViewModel.Event.Cancel) {
            getServiceLocator().b();
            finish();
        } else if (sNSViewModelEvent instanceof SNSAppViewModel.Event.ShowInstructions) {
            showInstructions(((SNSAppViewModel.Event.ShowInstructions) sNSViewModelEvent).getInstructions());
        } else if (sNSViewModelEvent instanceof SNSViewModel.FinishEvent) {
            e.a(this, ((SNSViewModel.FinishEvent) sNSViewModelEvent).getReason(), (Long) null, 2, (Object) null);
        } else if (sNSViewModelEvent instanceof SNSAppViewModel.Event.AfterInstructionsEvent) {
            FragmentManager supportFragmentManager = getSupportFragmentManager();
            Bundle bundle = new Bundle();
            SNSAppViewModel.Event.AfterInstructionsEvent afterInstructionsEvent = (SNSAppViewModel.Event.AfterInstructionsEvent) sNSViewModelEvent;
            if (afterInstructionsEvent.getSuccess()) {
                i10 = -1;
            } else {
                i10 = 0;
            }
            bundle.putInt("fragment_result_key", i10);
            bundle.putParcelable("payload", afterInstructionsEvent.getPayload());
            Unit unit = Unit.f39065a;
            supportFragmentManager.B1("instructions_request_key", bundle);
        }
    }

    public void onBackPressed() {
        BaseFragment<?, ?> currentFragment = getCurrentFragment();
        if (currentFragment == null) {
            getViewModel().onCancel(getCurrentFragmentCompletionResult(), false);
        } else if (currentFragment.onFinishCalled(o.c.f33521a)) {
            checkStepCancelled();
            a(false);
            super.onBackPressed();
        }
    }

    /* access modifiers changed from: protected */
    public void onCancelByHost() {
        getViewModel().onCancel(getCurrentFragmentCompletionResult(), true);
    }

    /* access modifiers changed from: protected */
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        wg.a.c(a.f32454a, com.sumsub.log.c.a(this), SNSMobileSDK.INSTANCE.toString(), (Throwable) null, 4, (Object) null);
        this.vgProgress = (SNSProgressView) findViewById(R$id.sns_progress);
        getSupportFragmentManager().C1("geo_request_fallback", this, new xh.a(this));
        getSupportFragmentManager().C1("instructions_request_key_internal", this, new xh.b(this));
    }

    public void onError(n nVar, CharSequence charSequence) {
        a();
        if (nVar instanceof n.a) {
            showFragment(com.sumsub.sns.presentation.screen.error.common.a.f35225f.a((n.a) nVar), "CommonErrorFragment");
        } else if (nVar instanceof n.c) {
            showFragment(com.sumsub.sns.presentation.screen.error.network.a.f35255f.a((n.c) nVar), "NetworkErrorFragment");
        } else if (nVar instanceof n.b) {
            SNSAppViewModel.onCancel$default(getViewModel(), new SNSCompletionResult.AbnormalTermination(((n.b) nVar).a()), false, 2, (Object) null);
        } else if (nVar instanceof n.d) {
            com.sumsub.sns.presentation.screen.error.common.d.f35246a.a(((n.d) nVar).c(), charSequence).show(getSupportFragmentManager(), "SNSErrorDialog");
        }
    }

    public boolean onKeyDown(int i10, KeyEvent keyEvent) {
        p0 p0Var;
        Boolean a10;
        BaseFragment<?, ?> currentFragment = getCurrentFragment();
        if (currentFragment instanceof p0) {
            p0Var = (p0) currentFragment;
        } else {
            p0Var = null;
        }
        if (p0Var == null || (a10 = p0Var.a(i10, keyEvent)) == null) {
            return super.onKeyDown(i10, keyEvent);
        }
        return a10.booleanValue();
    }

    /* access modifiers changed from: protected */
    public void onNewIntent(Intent intent) {
        a aVar = a.f32454a;
        String a10 = com.sumsub.log.c.a(this);
        wg.a.a(aVar, a10, "onNewIntent = " + intent, (Throwable) null, 4, (Object) null);
        super.onNewIntent(intent);
        this.nfcManager.a(intent);
    }

    /* access modifiers changed from: protected */
    public void onPause() {
        super.onPause();
        stopNetworkManager();
    }

    /* access modifiers changed from: protected */
    public void onResume() {
        super.onResume();
        startNetworkManager();
    }

    /* access modifiers changed from: protected */
    @NotNull
    public SNSAppViewModel getViewModel() {
        return (SNSAppViewModel) this.viewModel$delegate.getValue();
    }

    /* access modifiers changed from: protected */
    public void handleState(@NotNull SNSAppViewModel.ViewState viewState) {
        SNSProgressView sNSProgressView;
        if (viewState.isSdkPrepared() && (sNSProgressView = this.vgProgress) != null) {
            sNSProgressView.setText(viewState.getPreparedText());
        }
        if (viewState.getLoadingIsTooLong()) {
            SNSProgressView sNSProgressView2 = this.vgProgress;
            if (sNSProgressView2 != null) {
                sNSProgressView2.setText(viewState.getLoadingTooLongText());
            }
        } else if (viewState.isLoading() == null) {
        } else {
            if (viewState.isLoading().booleanValue()) {
                SNSProgressView sNSProgressView3 = this.vgProgress;
                if (sNSProgressView3 != null) {
                    sNSProgressView3.setVisibility(0);
                    return;
                }
                return;
            }
            SNSProgressView sNSProgressView4 = this.vgProgress;
            if (sNSProgressView4 != null) {
                sNSProgressView4.setText(viewState.getPreparedText());
            }
            SNSProgressView sNSProgressView5 = this.vgProgress;
            if (sNSProgressView5 != null) {
                sNSProgressView5.setVisibility(8);
            }
        }
    }

    public void a(@NotNull com.sumsub.sns.core.data.model.r rVar) {
        a aVar = a.f32454a;
        String a10 = com.sumsub.log.c.a(this);
        wg.a.a(aVar, a10, "NFC is enabled. Show MRTD reading screen " + rVar, (Throwable) null, 4, (Object) null);
        String k10 = rVar.k();
        String i10 = rVar.i();
        String n10 = rVar.n();
        if (k10 != null && i10 != null && n10 != null) {
            a.C0624a aVar2 = com.sumsub.sns.presentation.screen.preview.photo.mrtd.a.f35839p;
            replaceFragment$default(this, aVar2.a(rVar.h(), k10, i10, n10, rVar.m(), rVar.l()), com.sumsub.log.c.a(aVar2), false, false, 12, (Object) null);
        }
    }

    public void a(@NotNull n nVar) {
        getViewModel().onHandleError(nVar);
    }

    public void a(boolean z10) {
        getViewModel().onProgress(z10);
    }

    public void a(@NotNull o oVar, Long l10) {
        if (l10 != null) {
            getViewModel().delayedFinish(oVar, l10.longValue());
        } else if (oVar instanceof o.c) {
            if (getSupportFragmentManager().u0() > 0) {
                checkStepCancelled();
                a(false);
                getSupportFragmentManager().i1();
                return;
            }
            getViewModel().onCancel(getCurrentFragmentCompletionResult(), false);
        } else if (oVar instanceof o.a) {
            moveToApplicantStatusScreen(true);
        } else if (oVar instanceof o.b) {
            if (((o.b) oVar).b()) {
                moveToNextDocument();
            } else {
                moveToApplicantStatusScreen(false);
            }
        } else if (oVar instanceof o.d) {
            SNSAppViewModel viewModel = getViewModel();
            SNSCompletionResult b10 = ((o.d) oVar).b();
            if (b10 == null) {
                b10 = getCurrentFragmentCompletionResult();
            }
            viewModel.onCancel(b10, false);
        }
    }

    public void a(@NotNull String str, @NotNull String str2) {
        replaceFragment$default(this, com.sumsub.sns.camera.photo.presentation.a.f33102k.a(str2).forResult(str), "SNSDocumentSelectorFragment", false, false, 12, (Object) null);
    }

    public void a(@NotNull Function1<? super IsoDep, Unit> function1) {
        wg.a.a(com.sumsub.log.a.f32454a, com.sumsub.log.c.a(this), "Start listening NFC", (Throwable) null, 4, (Object) null);
        this.nfcManager.a(this, function1);
    }

    public void a() {
        wg.a.a(com.sumsub.log.a.f32454a, com.sumsub.log.c.a(this), "Stop listening NFC", (Throwable) null, 4, (Object) null);
        this.nfcManager.a();
    }

    public void a(@NotNull Fragment fragment, String str) {
        replaceFragment$default(this, fragment, str, false, false, 12, (Object) null);
    }

    public void a(@NotNull File file, int i10, View view, String str) {
        BaseFragment forResult = com.sumsub.sns.core.presentation.screen.imageviewer.a.f34589h.a(file, i10).forResult(str);
        s0 q10 = getSupportFragmentManager().q();
        if (view != null) {
            q10.v(true);
            q10.g(view, view.getTransitionName());
        }
        q10.r(R$id.sns_container, forResult, "SNSImageViewerFragment");
        q10.h("SNSImageViewerFragment");
        q10.i();
    }

    public void a(@NotNull com.sumsub.sns.core.domain.model.c cVar, Parcelable parcelable) {
        getViewModel().resolveInstructions(cVar, parcelable);
    }

    public void a(@NotNull String str) {
        try {
            SNSUrlHandler urlHandler = SNSMobileSDK.INSTANCE.getUrlHandler();
            boolean z10 = true;
            if (urlHandler == null || !urlHandler.onUrl(this, str)) {
                z10 = false;
            }
            if (z10) {
                wg.a.c(com.sumsub.log.a.f32454a, com.sumsub.log.c.a(this), "handled by host application", (Throwable) null, 4, (Object) null);
                return;
            }
            wg.a.c(com.sumsub.log.a.f32454a, com.sumsub.log.c.a(this), "handle url using system default behaviour", (Throwable) null, 4, (Object) null);
            Intent intent = new Intent("android.intent.action.VIEW");
            intent.setData(Uri.parse(str));
            startActivity(intent);
        } catch (Exception e10) {
            com.sumsub.log.a aVar = com.sumsub.log.a.f32454a;
            String a10 = com.sumsub.log.c.a(this);
            aVar.e(a10, "Can't open deep link " + str, e10);
        }
    }
}
