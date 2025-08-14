package com.sumsub.sns.core.presentation.screen.verification;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.x0;
import androidx.lifecycle.a1;
import androidx.lifecycle.b1;
import androidx.lifecycle.x0;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;
import com.sumsub.internal.R$id;
import com.sumsub.internal.R$layout;
import com.sumsub.sns.core.analytics.Control;
import com.sumsub.sns.core.analytics.Screen;
import com.sumsub.sns.core.common.LifecycleAwareFindView;
import com.sumsub.sns.core.common.b0;
import com.sumsub.sns.core.common.o;
import com.sumsub.sns.core.common.w;
import com.sumsub.sns.core.data.listener.SNSCountryPicker;
import com.sumsub.sns.core.presentation.BaseFragment;
import com.sumsub.sns.core.presentation.base.SNSViewModel;
import com.sumsub.sns.core.presentation.screen.verification.SNSVerificationStepViewModel;
import com.sumsub.sns.core.widget.SNSFlaggedInputLayout;
import com.sumsub.sns.core.widget.SNSStepState;
import com.sumsub.sns.core.widget.SNSStepStateKt;
import com.sumsub.sns.core.widget.autocompletePhone.PhoneNumberKit;
import com.sumsub.sns.core.widget.pincode.SNSPinView;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.e0;
import kotlin.jvm.internal.n0;
import kotlin.jvm.internal.t;
import kotlin.reflect.l;
import org.jetbrains.annotations.NotNull;
import sk.m;

@Metadata(bv = {}, d1 = {"\u0000\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \"2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u0007B\u0007¢\u0006\u0004\bR\u0010SJ\u0010\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002J\u001a\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\b2\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0002J\u0010\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u000bH\u0002J\u0010\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\fH\u0002J\b\u0010\r\u001a\u00020\u0006H\u0002J\b\u0010\u000e\u001a\u00020\u0006H\u0002J\b\u0010\u000f\u001a\u00020\u0006H\u0002J\b\u0010\u0010\u001a\u00020\u0006H\u0002J\b\u0010\u0007\u001a\u00020\u0006H\u0002J\b\u0010\u0012\u001a\u00020\u0011H\u0014J\u0010\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u0013H\u0014J\u0010\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0017\u001a\u00020\u0016H\u0016J\u001a\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00022\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0014J\b\u0010\u001a\u001a\u00020\u0006H\u0016J\u0010\u0010\u001c\u001a\u00020\u00062\u0006\u0010\u001b\u001a\u00020\tH\u0016R\u001d\u0010!\u001a\u0004\u0018\u00010\u001d8BX\u0002¢\u0006\f\n\u0004\b\u0007\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u001d\u0010#\u001a\u0004\u0018\u00010\u001d8BX\u0002¢\u0006\f\n\u0004\b\r\u0010\u001e\u001a\u0004\b\"\u0010 R\u001d\u0010'\u001a\u0004\u0018\u00010$8FX\u0002¢\u0006\f\n\u0004\b\u0010\u0010\u001e\u001a\u0004\b%\u0010&R\u001d\u0010+\u001a\u0004\u0018\u00010(8FX\u0002¢\u0006\f\n\u0004\b\u000f\u0010\u001e\u001a\u0004\b)\u0010*R\u001d\u0010/\u001a\u0004\u0018\u00010,8FX\u0002¢\u0006\f\n\u0004\b\u000e\u0010\u001e\u001a\u0004\b-\u0010.R\u001d\u00102\u001a\u0004\u0018\u00010(8BX\u0002¢\u0006\f\n\u0004\b0\u0010\u001e\u001a\u0004\b1\u0010*R\u001d\u00106\u001a\u0004\u0018\u0001038FX\u0002¢\u0006\f\n\u0004\b)\u0010\u001e\u001a\u0004\b4\u00105R\u001d\u00108\u001a\u0004\u0018\u00010\u001d8BX\u0002¢\u0006\f\n\u0004\b1\u0010\u001e\u001a\u0004\b7\u0010 R\u001d\u0010<\u001a\u0004\u0018\u0001098BX\u0002¢\u0006\f\n\u0004\b:\u0010\u001e\u001a\u0004\b:\u0010;R\u001d\u0010?\u001a\u0004\u0018\u00010\u001d8BX\u0002¢\u0006\f\n\u0004\b=\u0010\u001e\u001a\u0004\b>\u0010 R\u001d\u0010B\u001a\u0004\u0018\u00010@8FX\u0002¢\u0006\f\n\u0004\b4\u0010\u001e\u001a\u0004\b0\u0010AR\u001d\u0010C\u001a\u0004\u0018\u00010\u001d8BX\u0002¢\u0006\f\n\u0004\b%\u0010\u001e\u001a\u0004\b=\u0010 R\u0018\u0010F\u001a\u0004\u0018\u00010D8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b-\u0010ER\u001b\u0010J\u001a\u00020\u00038TX\u0002¢\u0006\f\n\u0004\b7\u0010G\u001a\u0004\bH\u0010IR\u0018\u0010M\u001a\u0004\u0018\u00010K8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b>\u0010LR\u0014\u0010Q\u001a\u00020N8VX\u0004¢\u0006\u0006\u001a\u0004\bO\u0010P¨\u0006T"}, d2 = {"Lcom/sumsub/sns/core/presentation/screen/verification/a;", "Lcom/sumsub/sns/core/presentation/BaseFragment;", "Lcom/sumsub/sns/core/presentation/screen/verification/SNSVerificationStepViewModel$e;", "Lcom/sumsub/sns/core/presentation/screen/verification/SNSVerificationStepViewModel;", "Lcom/sumsub/sns/core/presentation/screen/verification/SNSVerificationStepViewModel$e$d;", "state", "", "a", "Lcom/sumsub/sns/core/presentation/screen/verification/SNSVerificationStepViewModel$e$e;", "Landroid/os/Bundle;", "savedInstanceState", "Lcom/sumsub/sns/core/presentation/screen/verification/SNSVerificationStepViewModel$e$c;", "Lcom/sumsub/sns/core/presentation/screen/verification/SNSVerificationStepViewModel$e$b;", "b", "e", "d", "c", "", "getLayoutId", "Lcom/sumsub/sns/core/presentation/base/SNSViewModel$SNSViewModelEvent;", "event", "handleEvent", "Lcom/sumsub/sns/core/common/o;", "finishReason", "", "onFinishCalled", "onDestroyView", "outState", "onSaveInstanceState", "Landroid/widget/TextView;", "Lcom/sumsub/sns/core/common/LifecycleAwareFindView;", "q", "()Landroid/widget/TextView;", "tvTitle", "p", "tvSubtitle", "Lcom/google/android/material/textfield/TextInputLayout;", "l", "()Lcom/google/android/material/textfield/TextInputLayout;", "tlEmail", "Lcom/google/android/material/textfield/TextInputEditText;", "g", "()Lcom/google/android/material/textfield/TextInputEditText;", "etEmailId", "Lcom/sumsub/sns/core/widget/SNSFlaggedInputLayout;", "m", "()Lcom/sumsub/sns/core/widget/SNSFlaggedInputLayout;", "tlPhone", "f", "h", "etPhone", "Lcom/sumsub/sns/core/widget/pincode/SNSPinView;", "k", "()Lcom/sumsub/sns/core/widget/pincode/SNSPinView;", "pinCode", "n", "tvResendCode", "Landroid/widget/ImageView;", "i", "()Landroid/widget/ImageView;", "ivIcon", "j", "o", "tvStatus", "Landroid/widget/Button;", "()Landroid/widget/Button;", "btnPrimary", "otpErrorText", "Landroid/text/TextWatcher;", "Landroid/text/TextWatcher;", "emailTextWatcher", "Lsk/m;", "r", "()Lcom/sumsub/sns/core/presentation/screen/verification/SNSVerificationStepViewModel;", "viewModel", "Lcom/sumsub/sns/core/widget/autocompletePhone/PhoneNumberKit;", "Lcom/sumsub/sns/core/widget/autocompletePhone/PhoneNumberKit;", "phoneNumberKit", "Lcom/sumsub/sns/core/analytics/Screen;", "getScreen", "()Lcom/sumsub/sns/core/analytics/Screen;", "screen", "<init>", "()V", "idensic-mobile-sdk-internal_release"}, k = 1, mv = {1, 7, 1})
public final class a extends BaseFragment<SNSVerificationStepViewModel.e, SNSVerificationStepViewModel> {
    @NotNull

    /* renamed from: p  reason: collision with root package name */
    public static final C0585a f34740p = new C0585a((DefaultConstructorMarker) null);

    /* renamed from: q  reason: collision with root package name */
    static final /* synthetic */ l<Object>[] f34741q = {n0.j(new e0(a.class, "tvTitle", "getTvTitle()Landroid/widget/TextView;", 0)), n0.j(new e0(a.class, "tvSubtitle", "getTvSubtitle()Landroid/widget/TextView;", 0)), n0.j(new e0(a.class, "tlEmail", "getTlEmail()Lcom/google/android/material/textfield/TextInputLayout;", 0)), n0.j(new e0(a.class, "etEmailId", "getEtEmailId()Lcom/google/android/material/textfield/TextInputEditText;", 0)), n0.j(new e0(a.class, "tlPhone", "getTlPhone()Lcom/sumsub/sns/core/widget/SNSFlaggedInputLayout;", 0)), n0.j(new e0(a.class, "etPhone", "getEtPhone()Lcom/google/android/material/textfield/TextInputEditText;", 0)), n0.j(new e0(a.class, "pinCode", "getPinCode()Lcom/sumsub/sns/core/widget/pincode/SNSPinView;", 0)), n0.j(new e0(a.class, "tvResendCode", "getTvResendCode()Landroid/widget/TextView;", 0)), n0.j(new e0(a.class, "ivIcon", "getIvIcon()Landroid/widget/ImageView;", 0)), n0.j(new e0(a.class, "tvStatus", "getTvStatus()Landroid/widget/TextView;", 0)), n0.j(new e0(a.class, "btnPrimary", "getBtnPrimary()Landroid/widget/Button;", 0)), n0.j(new e0(a.class, "otpErrorText", "getOtpErrorText()Landroid/widget/TextView;", 0))};
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final LifecycleAwareFindView f34742a = w.a(this, R$id.sns_title);
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final LifecycleAwareFindView f34743b = w.a(this, R$id.sns_subtitle);
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final LifecycleAwareFindView f34744c = w.a(this, R$id.sns_email);
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private final LifecycleAwareFindView f34745d = w.a(this, R$id.sns_email_id);
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private final LifecycleAwareFindView f34746e = w.a(this, R$id.sns_phone);
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    private final LifecycleAwareFindView f34747f = w.a(this, R$id.sns_phone_id);
    @NotNull

    /* renamed from: g  reason: collision with root package name */
    private final LifecycleAwareFindView f34748g = w.a(this, R$id.sns_pin_code);
    @NotNull

    /* renamed from: h  reason: collision with root package name */
    private final LifecycleAwareFindView f34749h = w.a(this, R$id.sns_resend_verification_code);
    @NotNull

    /* renamed from: i  reason: collision with root package name */
    private final LifecycleAwareFindView f34750i = w.a(this, R$id.sns_status_icon);
    @NotNull

    /* renamed from: j  reason: collision with root package name */
    private final LifecycleAwareFindView f34751j = w.a(this, R$id.sns_status_comment);
    @NotNull

    /* renamed from: k  reason: collision with root package name */
    private final LifecycleAwareFindView f34752k = w.a(this, R$id.sns_primary_button);
    @NotNull

    /* renamed from: l  reason: collision with root package name */
    private final LifecycleAwareFindView f34753l = w.a(this, R$id.sns_otp_error);

    /* renamed from: m  reason: collision with root package name */
    private TextWatcher f34754m;
    @NotNull

    /* renamed from: n  reason: collision with root package name */
    private final m f34755n = x0.c(this, n0.b(SNSVerificationStepViewModel.class), new g(new f(this)), new x0.a(this), new h(this));

    /* renamed from: o  reason: collision with root package name */
    private PhoneNumberKit f34756o;

    @Metadata(bv = {}, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002R\u0014\u0010\u0007\u001a\u00020\u00068\u0002XT¢\u0006\u0006\n\u0004\b\u0007\u0010\bR\u0014\u0010\n\u001a\u00020\t8\u0002XT¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\u00068\u0006XT¢\u0006\u0006\n\u0004\b\f\u0010\bR\u0014\u0010\r\u001a\u00020\u00068\u0006XT¢\u0006\u0006\n\u0004\b\r\u0010\bR\u0014\u0010\u000e\u001a\u00020\u00068\u0006XT¢\u0006\u0006\n\u0004\b\u000e\u0010\bR\u0014\u0010\u000f\u001a\u00020\u00068\u0006XT¢\u0006\u0006\n\u0004\b\u000f\u0010\bR\u0014\u0010\u0010\u001a\u00020\u00068\u0006XT¢\u0006\u0006\n\u0004\b\u0010\u0010\bR\u0014\u0010\u0011\u001a\u00020\t8\u0006XT¢\u0006\u0006\n\u0004\b\u0011\u0010\u000b¨\u0006\u0014"}, d2 = {"Lcom/sumsub/sns/core/presentation/screen/verification/a$a;", "", "Lcom/sumsub/sns/core/presentation/screen/verification/ValidationIdentifierType;", "type", "Lcom/sumsub/sns/core/presentation/screen/verification/a;", "a", "", "DEFAULT_CODE_LENGTH", "I", "", "EXTRA_TYPE", "Ljava/lang/String;", "RESULT_CODE_CANCELLED", "RESULT_CODE_INVALID_CODE", "RESULT_CODE_RESEND_CODE", "RESULT_CODE_SEND_CODE", "RESULT_CODE_VERIFIED", "TAG", "<init>", "()V", "idensic-mobile-sdk-internal_release"}, k = 1, mv = {1, 7, 1})
    /* renamed from: com.sumsub.sns.core.presentation.screen.verification.a$a  reason: collision with other inner class name */
    public static final class C0585a {
        private C0585a() {
        }

        public /* synthetic */ C0585a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final a a(@NotNull ValidationIdentifierType validationIdentifierType) {
            a aVar = new a();
            Bundle bundle = new Bundle();
            bundle.putSerializable("ValidationIdentifier", validationIdentifierType);
            aVar.setArguments(bundle);
            return aVar;
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016J*\u0010\f\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\bH\u0016J*\u0010\u000e\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\bH\u0016¨\u0006\u000f"}, d2 = {"com/sumsub/sns/core/presentation/screen/verification/a$b", "Landroid/text/TextWatcher;", "Landroid/text/Editable;", "s", "", "afterTextChanged", "", "text", "", "start", "count", "after", "beforeTextChanged", "before", "onTextChanged", "idensic-mobile-sdk-ui_release"}, k = 1, mv = {1, 7, 1})
    public static final class b implements TextWatcher {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ TextView f34757a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ a f34758b;

        public b(TextView textView, a aVar) {
            this.f34757a = textView;
            this.f34758b = aVar;
        }

        public void afterTextChanged(Editable editable) {
        }

        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }

        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
            this.f34758b.getViewModel().a();
            this.f34757a.removeTextChangedListener(this);
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016J*\u0010\f\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\bH\u0016J*\u0010\u000e\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\bH\u0016¨\u0006\u000f"}, d2 = {"androidx/core/widget/TextViewKt$addTextChangedListener$textWatcher$1", "Landroid/text/TextWatcher;", "Landroid/text/Editable;", "s", "", "afterTextChanged", "", "text", "", "start", "count", "after", "beforeTextChanged", "before", "onTextChanged", "core-ktx_release"}, k = 1, mv = {1, 7, 1})
    public static final class c implements TextWatcher {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ a f34759a;

        public c(a aVar) {
            this.f34759a = aVar;
        }

        public void afterTextChanged(Editable editable) {
        }

        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }

        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
            Editable editable;
            boolean z10;
            this.f34759a.getViewModel().a();
            Button f10 = this.f34759a.f();
            if (f10 != null) {
                TextInputEditText g10 = this.f34759a.g();
                if (g10 != null) {
                    editable = g10.getText();
                } else {
                    editable = null;
                }
                if (editable == null || r.E(editable)) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                f10.setEnabled(!z10);
            }
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0018\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0016¨\u0006\u0007"}, d2 = {"com/sumsub/sns/core/presentation/screen/verification/a$d", "Lcom/sumsub/sns/core/widget/autocompletePhone/PhoneNumberKit$ValidationListener;", "", "isValid", "isBlank", "", "onValidate", "idensic-mobile-sdk-internal_release"}, k = 1, mv = {1, 7, 1})
    public static final class d implements PhoneNumberKit.ValidationListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ a f34760a;

        d(a aVar) {
            this.f34760a = aVar;
        }

        public void onValidate(boolean z10, boolean z11) {
            Button f10 = this.f34760a.f();
            if (f10 != null) {
                f10.setEnabled(z10);
            }
            SNSFlaggedInputLayout m10 = this.f34760a.m();
            if (m10 != null) {
                m10.setError((CharSequence) null);
            }
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\u0006"}, d2 = {"com/sumsub/sns/core/presentation/screen/verification/a$e", "Lcom/sumsub/sns/core/widget/pincode/SNSPinView$OnTextCompleteListener;", "", "enteredText", "", "onTextComplete", "idensic-mobile-sdk-internal_release"}, k = 1, mv = {1, 7, 1})
    public static final class e implements SNSPinView.OnTextCompleteListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ a f34761a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ SNSVerificationStepViewModel.e.c f34762b;

        e(a aVar, SNSVerificationStepViewModel.e.c cVar) {
            this.f34761a = aVar;
            this.f34762b = cVar;
        }

        public boolean onTextComplete(@NotNull String str) {
            this.f34761a.getViewModel().a(this.f34762b.m(), str);
            SNSPinView k10 = this.f34761a.k();
            if (k10 == null) {
                return true;
            }
            com.sumsub.sns.core.common.h.b((View) k10);
            return true;
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/lifecycle/u0;", "VM", "Landroidx/fragment/app/Fragment;", "a", "()Landroidx/fragment/app/Fragment;"}, k = 3, mv = {1, 7, 1})
    public static final class f extends t implements Function0<Fragment> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Fragment f34763a;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public f(Fragment fragment) {
            super(0);
            this.f34763a = fragment;
        }

        @NotNull
        /* renamed from: a */
        public final Fragment invoke() {
            return this.f34763a;
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/lifecycle/u0;", "VM", "Landroidx/lifecycle/a1;", "a", "()Landroidx/lifecycle/a1;"}, k = 3, mv = {1, 7, 1})
    public static final class g extends t implements Function0<a1> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Function0 f34764a;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public g(Function0 function0) {
            super(0);
            this.f34764a = function0;
        }

        @NotNull
        /* renamed from: a */
        public final a1 invoke() {
            return ((b1) this.f34764a.invoke()).getViewModelStore();
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Landroidx/lifecycle/x0$b;", "a", "()Landroidx/lifecycle/x0$b;"}, k = 3, mv = {1, 7, 1})
    static final class h extends t implements Function0<x0.b> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ a f34765a;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        h(a aVar) {
            super(0);
            this.f34765a = aVar;
        }

        @NotNull
        /* renamed from: a */
        public final x0.b invoke() {
            Object obj;
            Bundle arguments = this.f34765a.getArguments();
            ValidationIdentifierType validationIdentifierType = null;
            if (arguments != null) {
                obj = arguments.get("ValidationIdentifier");
            } else {
                obj = null;
            }
            if (obj instanceof ValidationIdentifierType) {
                validationIdentifierType = (ValidationIdentifierType) obj;
            }
            if (validationIdentifierType == null) {
                validationIdentifierType = ValidationIdentifierType.UNKNOWN;
            }
            a aVar = this.f34765a;
            return new SNSVerificationStepViewModel.d(aVar, validationIdentifierType, aVar.getServiceLocator(), this.f34765a.getArguments());
        }
    }

    /* access modifiers changed from: private */
    public static final void b(a aVar, View view) {
        Button f10 = aVar.f();
        if (f10 != null) {
            f10.setEnabled(false);
        }
        SNSVerificationStepViewModel r10 = aVar.getViewModel();
        TextInputEditText g10 = aVar.g();
        r10.a(String.valueOf(g10 != null ? g10.getText() : null));
        TextInputEditText g11 = aVar.g();
        if (g11 != null) {
            com.sumsub.sns.core.common.h.b((View) g11);
        }
        aVar.e();
    }

    /* access modifiers changed from: private */
    public static final void c(a aVar, View view) {
        Button f10 = aVar.f();
        if (f10 != null) {
            f10.setEnabled(false);
        }
        SNSVerificationStepViewModel r10 = aVar.getViewModel();
        TextInputEditText h10 = aVar.h();
        r10.a(String.valueOf(h10 != null ? h10.getText() : null));
        TextInputEditText h11 = aVar.h();
        if (h11 != null) {
            com.sumsub.sns.core.common.h.b((View) h11);
        }
        aVar.e();
    }

    private final void d() {
        BaseFragment.setResult$default(this, 3, (Bundle) null, 2, (Object) null);
    }

    private final void e() {
        BaseFragment.setResult$default(this, 2, (Bundle) null, 2, (Object) null);
    }

    private final TextInputEditText h() {
        return (TextInputEditText) this.f34747f.a(this, f34741q[5]);
    }

    private final ImageView i() {
        return (ImageView) this.f34750i.a(this, f34741q[8]);
    }

    private final TextView j() {
        return (TextView) this.f34753l.a(this, f34741q[11]);
    }

    private final TextView n() {
        return (TextView) this.f34749h.a(this, f34741q[7]);
    }

    private final TextView o() {
        return (TextView) this.f34751j.a(this, f34741q[9]);
    }

    private final TextView p() {
        return (TextView) this.f34743b.a(this, f34741q[1]);
    }

    private final TextView q() {
        return (TextView) this.f34742a.a(this, f34741q[0]);
    }

    public final Button f() {
        return (Button) this.f34752k.a(this, f34741q[10]);
    }

    public final TextInputEditText g() {
        return (TextInputEditText) this.f34745d.a(this, f34741q[3]);
    }

    /* access modifiers changed from: protected */
    public int getLayoutId() {
        return R$layout.sns_fragment_verification_step;
    }

    @NotNull
    public Screen getScreen() {
        return Screen.ConfirmationContactScreen;
    }

    /* access modifiers changed from: protected */
    public void handleEvent(@NotNull SNSViewModel.SNSViewModelEvent sNSViewModelEvent) {
        if (sNSViewModelEvent instanceof SNSVerificationStepViewModel.c.b) {
            SNSPinView k10 = k();
            if (k10 != null) {
                k10.setText((CharSequence) null);
            }
            SNSPinView k11 = k();
            if (k11 != null) {
                com.sumsub.sns.core.common.h.c((View) k11);
            }
            SNSPinView k12 = k();
            if (k12 != null) {
                k12.addTextChangedListener(new b(k12, this));
            }
        } else if (sNSViewModelEvent instanceof SNSVerificationStepViewModel.c.a) {
            b();
        } else {
            super.handleEvent(sNSViewModelEvent);
        }
    }

    public final SNSPinView k() {
        return (SNSPinView) this.f34748g.a(this, f34741q[6]);
    }

    public final TextInputLayout l() {
        return (TextInputLayout) this.f34744c.a(this, f34741q[2]);
    }

    public final SNSFlaggedInputLayout m() {
        return (SNSFlaggedInputLayout) this.f34746e.a(this, f34741q[4]);
    }

    public void onDestroyView() {
        super.onDestroyView();
        PhoneNumberKit phoneNumberKit = this.f34756o;
        if (phoneNumberKit != null) {
            phoneNumberKit.detach(getContext());
        }
    }

    public boolean onFinishCalled(@NotNull o oVar) {
        if (Intrinsics.a(oVar, o.c.f33521a)) {
            a();
        }
        return super.onFinishCalled(oVar);
    }

    public void onSaveInstanceState(@NotNull Bundle bundle) {
        super.onSaveInstanceState(bundle);
        PhoneNumberKit phoneNumberKit = this.f34756o;
        if (phoneNumberKit != null) {
            phoneNumberKit.saveInstanceState(bundle);
        }
    }

    /* access modifiers changed from: protected */
    @NotNull
    /* renamed from: r */
    public SNSVerificationStepViewModel getViewModel() {
        return (SNSVerificationStepViewModel) this.f34755n.getValue();
    }

    /* access modifiers changed from: protected */
    /* renamed from: a */
    public void handleState(@NotNull SNSVerificationStepViewModel.e eVar, Bundle bundle) {
        if (eVar instanceof SNSVerificationStepViewModel.e.d) {
            a((SNSVerificationStepViewModel.e.d) eVar);
        } else if (eVar instanceof SNSVerificationStepViewModel.e.C0584e) {
            a((SNSVerificationStepViewModel.e.C0584e) eVar, bundle);
        } else if (eVar instanceof SNSVerificationStepViewModel.e.c) {
            a((SNSVerificationStepViewModel.e.c) eVar);
        } else if (eVar instanceof SNSVerificationStepViewModel.e.b) {
            a((SNSVerificationStepViewModel.e.b) eVar);
        }
    }

    /* access modifiers changed from: private */
    public static final boolean b(a aVar, TextView textView, int i10, KeyEvent keyEvent) {
        if (i10 != 6) {
            return false;
        }
        PhoneNumberKit phoneNumberKit = aVar.f34756o;
        if (phoneNumberKit != null && phoneNumberKit.isValid()) {
            Button f10 = aVar.f();
            if (f10 != null) {
                f10.setEnabled(false);
            }
            SNSVerificationStepViewModel r10 = aVar.getViewModel();
            TextInputEditText h10 = aVar.h();
            r10.a(String.valueOf(h10 != null ? h10.getText() : null));
            aVar.e();
        }
        com.sumsub.sns.core.common.h.b((View) textView);
        return true;
    }

    private final void c() {
        BaseFragment.setResult$default(this, 4, (Bundle) null, 2, (Object) null);
    }

    private final void a(SNSVerificationStepViewModel.e.d dVar) {
        c cVar;
        TextInputEditText g10;
        wg.a.d(com.sumsub.log.a.f32454a, com.sumsub.log.c.a(this), "showValidateEmailForm " + dVar, (Throwable) null, 4, (Object) null);
        boolean z10 = false;
        com.sumsub.sns.core.common.h.c(q(), p(), l(), g(), f());
        com.sumsub.sns.core.common.h.a(m(), h(), k(), j(), n(), i(), o());
        TextView q10 = q();
        Editable editable = null;
        if (q10 != null) {
            CharSequence b10 = dVar.b();
            q10.setText(b10 != null ? com.sumsub.sns.core.common.h.a(b10, requireContext()) : null);
        }
        TextView p10 = p();
        if (p10 != null) {
            CharSequence a10 = dVar.a();
            p10.setText(a10 != null ? com.sumsub.sns.core.common.h.a(a10, requireContext()) : null);
        }
        TextInputLayout l10 = l();
        if (l10 != null) {
            l10.setError(dVar.h());
        }
        TextInputEditText g11 = g();
        if (g11 != null) {
            g11.setHint(dVar.i());
        }
        TextInputEditText g12 = g();
        if (g12 != null) {
            g12.setOnEditorActionListener(new c(this));
        }
        TextWatcher textWatcher = this.f34754m;
        if (!(textWatcher == null || (g10 = g()) == null)) {
            g10.removeTextChangedListener(textWatcher);
        }
        TextInputEditText g13 = g();
        if (g13 != null) {
            cVar = new c(this);
            g13.addTextChangedListener(cVar);
        } else {
            cVar = null;
        }
        this.f34754m = cVar;
        TextInputEditText g14 = g();
        if (g14 != null) {
            com.sumsub.sns.core.common.h.c((View) g14);
        }
        Button f10 = f();
        if (f10 != null) {
            f10.setText(dVar.j());
        }
        Button f11 = f();
        if (f11 != null) {
            TextInputEditText g15 = g();
            if (g15 != null) {
                editable = g15.getText();
            }
            if (editable == null || r.E(editable)) {
                z10 = true;
            }
            f11.setEnabled(!z10);
        }
        Button f12 = f();
        if (f12 != null) {
            f12.setOnClickListener(new d(this));
        }
    }

    private final void b() {
        if (isForResult()) {
            BaseFragment.setResult$default(this, 1, (Bundle) null, 2, (Object) null);
            return;
        }
        BaseFragment.finish$default(this, new o.b(false, 1, (DefaultConstructorMarker) null), (Object) null, (Long) null, 6, (Object) null);
    }

    /* access modifiers changed from: private */
    public static final boolean a(a aVar, TextView textView, int i10, KeyEvent keyEvent) {
        if (i10 != 6) {
            return false;
        }
        Button f10 = aVar.f();
        if (f10 != null) {
            f10.setEnabled(false);
        }
        SNSVerificationStepViewModel r10 = aVar.getViewModel();
        TextInputEditText g10 = aVar.g();
        r10.a(String.valueOf(g10 != null ? g10.getText() : null));
        com.sumsub.sns.core.common.h.b((View) textView);
        aVar.e();
        return true;
    }

    private final void a(SNSVerificationStepViewModel.e.C0584e eVar, Bundle bundle) {
        com.sumsub.log.a aVar = com.sumsub.log.a.f32454a;
        String a10 = com.sumsub.log.c.a(this);
        wg.a.d(aVar, a10, "showValidatePhoneForm " + eVar, (Throwable) null, 4, (Object) null);
        com.sumsub.sns.core.common.h.c(q(), p(), m(), h(), f());
        com.sumsub.sns.core.common.h.a(l(), g(), k(), j(), n(), i(), o());
        TextView q10 = q();
        T t10 = null;
        if (q10 != null) {
            CharSequence b10 = eVar.b();
            q10.setText(b10 != null ? com.sumsub.sns.core.common.h.a(b10, requireContext()) : null);
        }
        TextView p10 = p();
        if (p10 != null) {
            CharSequence a11 = eVar.a();
            p10.setText(a11 != null ? com.sumsub.sns.core.common.h.a(a11, requireContext()) : null);
        }
        TextInputLayout l10 = l();
        if (l10 != null) {
            l10.setVisibility(8);
        }
        SNSFlaggedInputLayout m10 = m();
        if (m10 != null) {
            m10.setError(eVar.i());
        }
        TextInputEditText h10 = h();
        if (h10 != null) {
            h10.setOnEditorActionListener(new f(this));
        }
        Button f10 = f();
        if (f10 != null) {
            f10.setText(eVar.j());
        }
        Button f11 = f();
        if (f11 != null) {
            f11.setEnabled(true);
        }
        Button f12 = f();
        if (f12 != null) {
            f12.setOnClickListener(new g(this));
        }
        TextInputEditText h11 = h();
        if (h11 != null) {
            com.sumsub.sns.core.common.h.c((View) h11);
        }
        if (this.f34756o == null) {
            Map<String, String> g10 = eVar.h().g();
            Map<String, com.sumsub.sns.core.data.model.remote.c> k10 = eVar.h().k();
            SNSFlaggedInputLayout m11 = m();
            this.f34756o = new PhoneNumberKit(g10, k10, String.valueOf(m11 != null ? Integer.valueOf(m11.getId()) : null), new d(this));
            SNSFlaggedInputLayout m12 = m();
            if (m12 != null) {
                SNSCountryPicker.CountryItem.Companion companion = SNSCountryPicker.CountryItem.Companion;
                Map<String, String> h12 = eVar.h().h();
                if (h12 == null) {
                    h12 = n0.i();
                }
                List<SNSCountryPicker.CountryItem> fromMap = companion.fromMap(h12);
                Iterator<T> it = fromMap.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    T next = it.next();
                    if (Intrinsics.a(((SNSCountryPicker.CountryItem) next).getCode(), eVar.h().i())) {
                        t10 = next;
                        break;
                    }
                }
                SNSCountryPicker.CountryItem countryItem = (SNSCountryPicker.CountryItem) t10;
                PhoneNumberKit phoneNumberKit = this.f34756o;
                if (phoneNumberKit != null) {
                    phoneNumberKit.attachToInput(m12, fromMap, countryItem, bundle);
                }
            }
        }
    }

    private final void a(SNSVerificationStepViewModel.e.c cVar) {
        SNSPinView k10;
        com.sumsub.log.a aVar = com.sumsub.log.a.f32454a;
        String a10 = com.sumsub.log.c.a(this);
        wg.a.d(aVar, a10, "showVerifyCode " + cVar, (Throwable) null, 4, (Object) null);
        SNSPinView k11 = k();
        if (!(k11 != null && k11.getVisibility() == 0) && (k10 = k()) != null) {
            com.sumsub.sns.core.common.h.c((View) k10);
        }
        com.sumsub.sns.core.common.h.c(q(), p(), k(), j(), n());
        int i10 = 6;
        com.sumsub.sns.core.common.h.a(l(), g(), m(), h(), i(), o(), f());
        TextView q10 = q();
        if (q10 != null) {
            CharSequence b10 = cVar.b();
            q10.setText(b10 != null ? com.sumsub.sns.core.common.h.a(b10, requireContext()) : null);
        }
        TextView p10 = p();
        if (p10 != null) {
            CharSequence a11 = cVar.a();
            p10.setText(a11 != null ? com.sumsub.sns.core.common.h.a(a11, requireContext()) : null);
        }
        SNSPinView k12 = k();
        if (k12 != null) {
            Integer r10 = cVar.r();
            if (r10 != null) {
                i10 = r10.intValue();
            }
            k12.setItemCount(i10);
        }
        SNSPinView k13 = k();
        if (k13 != null) {
            k13.setOnTextCompleteListener(new e(this, cVar));
        }
        TextView j10 = j();
        if (j10 != null) {
            j10.setText(cVar.l());
        }
        SNSPinView k14 = k();
        if (k14 != null) {
            k14.setError(cVar.l() != null);
        }
        if (cVar.l() != null) {
            c();
        }
        if (cVar.q() != null) {
            TextView n10 = n();
            if (n10 != null) {
                n10.setEnabled(false);
            }
            TextView n11 = n();
            if (n11 != null) {
                n11.setText(cVar.q());
            }
            TextView n12 = n();
            if (n12 != null) {
                n12.setOnClickListener((View.OnClickListener) null);
            }
        } else if (cVar.o() != null) {
            TextView n13 = n();
            if (n13 != null) {
                n13.setEnabled(true);
            }
            TextView n14 = n();
            if (n14 != null) {
                n14.setText(cVar.o());
            }
            TextView n15 = n();
            if (n15 != null) {
                n15.setOnClickListener(new e(this, cVar));
            }
        }
        SNSPinView k15 = k();
        if (k15 != null) {
            k15.requestFocus();
        }
    }

    /* access modifiers changed from: private */
    public static final void a(a aVar, SNSVerificationStepViewModel.e.c cVar, View view) {
        com.sumsub.sns.core.analytics.c.a(aVar.getAnalyticsDelegate(), Screen.ConfirmationCodeScreen, Control.RetryButton, (Map) null, 4, (Object) null);
        aVar.getViewModel().a(cVar.n());
        aVar.d();
    }

    private final void a(SNSVerificationStepViewModel.e.b bVar) {
        com.sumsub.log.a aVar = com.sumsub.log.a.f32454a;
        String a10 = com.sumsub.log.c.a(this);
        wg.a.d(aVar, a10, "showStatus " + bVar, (Throwable) null, 4, (Object) null);
        com.sumsub.sns.core.common.h.c(i(), o());
        com.sumsub.sns.core.common.h.a(q(), p(), l(), g(), m(), h(), k(), j(), n(), f());
        if (bVar.e()) {
            c();
        }
        ImageView i10 = i();
        if (i10 != null) {
            SNSStepStateKt.setSnsStepState(i10, bVar.e() ? SNSStepState.REJECTED : SNSStepState.APPROVED);
        }
        ImageView i11 = i();
        if (i11 != null) {
            i11.setImageDrawable(b0.f33428a.getIconHandler().onResolveIcon(requireContext(), bVar.c()));
        }
        TextView o10 = o();
        if (o10 != null) {
            o10.setText(bVar.b());
        }
        if (bVar.d() != null) {
            Button f10 = f();
            if (f10 != null) {
                f10.setVisibility(0);
            }
            Button f11 = f();
            if (f11 != null) {
                f11.setText(bVar.d());
            }
            Button f12 = f();
            if (f12 != null) {
                f12.setVisibility(0);
            }
            Button f13 = f();
            if (f13 != null) {
                f13.setEnabled(true);
            }
            Button f14 = f();
            if (f14 != null) {
                f14.setOnClickListener(new b(this));
            }
        }
    }

    /* access modifiers changed from: private */
    public static final void a(a aVar, View view) {
        aVar.getViewModel().g();
    }

    private final void a() {
        BaseFragment.setResult$default(this, 5, (Bundle) null, 2, (Object) null);
    }
}
