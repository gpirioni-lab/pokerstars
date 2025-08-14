package com.sumsub.sns.presentation.screen.preview.ekyc;

import android.annotation.SuppressLint;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebResourceRequest;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.s;
import androidx.fragment.app.s0;
import androidx.fragment.app.x0;
import androidx.lifecycle.a1;
import androidx.lifecycle.b1;
import androidx.lifecycle.x0;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.sumsub.internal.R$id;
import com.sumsub.internal.R$layout;
import com.sumsub.sns.core.analytics.Control;
import com.sumsub.sns.core.analytics.GlobalStatePayload;
import com.sumsub.sns.core.analytics.Screen;
import com.sumsub.sns.core.common.BottomSheetBehaviorExtensionsKt;
import com.sumsub.sns.core.common.LifecycleAwareFindView;
import com.sumsub.sns.core.common.b0;
import com.sumsub.sns.core.common.o;
import com.sumsub.sns.core.common.w;
import com.sumsub.sns.core.data.listener.SNSIconHandler;
import com.sumsub.sns.core.data.model.Document;
import com.sumsub.sns.core.data.source.applicant.remote.n;
import com.sumsub.sns.core.data.source.applicant.remote.y;
import com.sumsub.sns.core.presentation.base.SNSViewModel;
import com.sumsub.sns.core.presentation.form.FormFragment;
import com.sumsub.sns.core.presentation.form.FormViewModelProvider;
import com.sumsub.sns.core.presentation.form.HostViewModel;
import com.sumsub.sns.core.widget.SNSBottomSheetView;
import com.sumsub.sns.core.widget.SNSErrorBottomSheetView;
import com.sumsub.sns.core.widget.SNSStepState;
import com.sumsub.sns.core.widget.SNSStepStateKt;
import com.sumsub.sns.core.widget.SNSTextButton;
import com.sumsub.sns.core.widget.SNSToolbarView;
import com.sumsub.sns.core.widget.pincode.SNSPinView;
import com.sumsub.sns.presentation.screen.preview.ekyc.c;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.e0;
import kotlin.jvm.internal.n0;
import kotlin.jvm.internal.t;
import kotlin.reflect.l;
import org.jetbrains.annotations.NotNull;
import sk.m;

@Metadata(bv = {}, d1 = {"\u0000à\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000f\u0018\u0000 x2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u00020\u0004:\u0001\fB\u0007¢\u0006\u0004\bv\u0010wJ\u0010\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0003J\u001a\u0010\f\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0002H\u0002J\u0010\u0010\f\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\rH\u0002J\u0010\u0010\f\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u0005H\u0002J\u0010\u0010\f\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u000eH\u0002J\u0010\u0010\b\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u0002H\u0002J\b\u0010\u0010\u001a\u00020\u0007H\u0002J\b\u0010\u0012\u001a\u00020\u0011H\u0014J\u001a\u0010\u0017\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u00132\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0016J\b\u0010\u0018\u001a\u00020\u0007H\u0016J\u0010\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001a\u001a\u00020\u0019H\u0016J\u0010\u0010\u001f\u001a\u00020\u00072\u0006\u0010\u001e\u001a\u00020\u001dH\u0014J$\u0010\f\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u00022\b\u0010\u000b\u001a\u0004\u0018\u00010\u00022\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0014R\u001b\u0010#\u001a\u00020\u00038TX\u0002¢\u0006\f\n\u0004\b\f\u0010 \u001a\u0004\b!\u0010\"R\u001d\u0010(\u001a\u0004\u0018\u00010$8BX\u0002¢\u0006\f\n\u0004\b\b\u0010%\u001a\u0004\b&\u0010'R\u001d\u0010*\u001a\u0004\u0018\u00010$8BX\u0002¢\u0006\f\n\u0004\b)\u0010%\u001a\u0004\b)\u0010'R\u001d\u0010/\u001a\u0004\u0018\u00010+8BX\u0002¢\u0006\f\n\u0004\b,\u0010%\u001a\u0004\b-\u0010.R\u001d\u00102\u001a\u0004\u0018\u00010+8BX\u0002¢\u0006\f\n\u0004\b0\u0010%\u001a\u0004\b1\u0010.R\u001d\u00106\u001a\u0004\u0018\u0001038BX\u0002¢\u0006\f\n\u0004\b4\u0010%\u001a\u0004\b4\u00105R\u001d\u0010;\u001a\u0004\u0018\u0001078BX\u0002¢\u0006\f\n\u0004\b8\u0010%\u001a\u0004\b9\u0010:R\u001d\u0010>\u001a\u0004\u0018\u00010+8BX\u0002¢\u0006\f\n\u0004\b<\u0010%\u001a\u0004\b=\u0010.R\u001d\u0010A\u001a\u0004\u0018\u00010?8BX\u0002¢\u0006\f\n\u0004\b=\u0010%\u001a\u0004\b\b\u0010@R\u001d\u0010D\u001a\u0004\u0018\u00010B8BX\u0002¢\u0006\f\n\u0004\b9\u0010%\u001a\u0004\b0\u0010CR\u001d\u0010H\u001a\u0004\u0018\u00010E8BX\u0002¢\u0006\f\n\u0004\b&\u0010%\u001a\u0004\bF\u0010GR\u001d\u0010L\u001a\u0004\u0018\u00010I8BX\u0002¢\u0006\f\n\u0004\bJ\u0010%\u001a\u0004\b\f\u0010KR\u001e\u0010P\u001a\n\u0012\u0004\u0012\u00020I\u0018\u00010M8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bN\u0010OR\u001d\u0010S\u001a\u0004\u0018\u00010Q8BX\u0002¢\u0006\f\n\u0004\b1\u0010%\u001a\u0004\b<\u0010RR\u001d\u0010T\u001a\u0004\u0018\u00010+8BX\u0002¢\u0006\f\n\u0004\b-\u0010%\u001a\u0004\bN\u0010.R\u001d\u0010U\u001a\u0004\u0018\u00010+8BX\u0002¢\u0006\f\n\u0004\b!\u0010%\u001a\u0004\bJ\u0010.R\u0018\u0010X\u001a\u0004\u0018\u00010V8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bF\u0010WR\u0018\u0010[\u001a\u0004\u0018\u00010Y8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010ZR\u0018\u0010]\u001a\u0004\u0018\u00010Y8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\\\u0010ZR\u0016\u0010a\u001a\u00020^8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b_\u0010`R\u0016\u0010d\u001a\u0004\u0018\u00010b8BX\u0004¢\u0006\u0006\u001a\u0004\b8\u0010cR \u0010h\u001a\u000e\u0012\u0004\u0012\u00020Y\u0012\u0004\u0012\u00020f0e8BX\u0004¢\u0006\u0006\u001a\u0004\b,\u0010gR\u0018\u0010a\u001a\u00020^*\u00020\u00028BX\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010iR\u0014\u0010m\u001a\u00020j8VX\u0004¢\u0006\u0006\u001a\u0004\bk\u0010lR \u0010o\u001a\u000e\u0012\u0004\u0012\u00020Y\u0012\u0004\u0012\u00020f0e8VX\u0004¢\u0006\u0006\u001a\u0004\bn\u0010gR \u0010q\u001a\u000e\u0012\u0004\u0012\u00020Y\u0012\u0004\u0012\u00020f0e8VX\u0004¢\u0006\u0006\u001a\u0004\bp\u0010gR \u0010s\u001a\u000e\u0012\u0004\u0012\u00020Y\u0012\u0004\u0012\u00020f0e8VX\u0004¢\u0006\u0006\u001a\u0004\br\u0010gR \u0010u\u001a\u000e\u0012\u0004\u0012\u00020Y\u0012\u0004\u0012\u00020f0e8VX\u0004¢\u0006\u0006\u001a\u0004\bt\u0010g¨\u0006y"}, d2 = {"Lcom/sumsub/sns/presentation/screen/preview/ekyc/b;", "Lcom/sumsub/sns/presentation/screen/preview/a;", "Lcom/sumsub/sns/presentation/screen/preview/ekyc/c$e;", "Lcom/sumsub/sns/presentation/screen/preview/ekyc/c;", "Lcom/sumsub/sns/core/presentation/form/FormViewModelProvider;", "Lcom/sumsub/sns/presentation/screen/preview/ekyc/c$e$d;", "viewState", "", "b", "Lcom/sumsub/sns/presentation/screen/preview/ekyc/c$e$e;", "state", "prevState", "a", "Lcom/sumsub/sns/presentation/screen/preview/ekyc/c$e$a;", "Lcom/sumsub/sns/presentation/screen/preview/ekyc/c$e$f;", "nextViewState", "r", "", "getLayoutId", "Landroid/view/View;", "view", "Landroid/os/Bundle;", "savedInstanceState", "onViewCreated", "onDestroyView", "Lcom/sumsub/sns/core/common/o;", "finishReason", "", "onFinishCalled", "Lcom/sumsub/sns/core/presentation/base/SNSViewModel$SNSViewModelEvent;", "event", "handleEvent", "Lsk/m;", "p", "()Lcom/sumsub/sns/presentation/screen/preview/ekyc/c;", "viewModel", "Landroid/widget/Button;", "Lcom/sumsub/sns/core/common/LifecycleAwareFindView;", "k", "()Landroid/widget/Button;", "primaryButton", "c", "btnSkip", "Landroid/widget/TextView;", "d", "o", "()Landroid/widget/TextView;", "tvTitle", "e", "n", "tvSubtitle", "Landroid/view/ViewGroup;", "f", "()Landroid/view/ViewGroup;", "formContainer", "Lcom/sumsub/sns/core/widget/pincode/SNSPinView;", "g", "j", "()Lcom/sumsub/sns/core/widget/pincode/SNSPinView;", "pinField", "h", "i", "pinError", "Lcom/sumsub/sns/core/widget/SNSTextButton;", "()Lcom/sumsub/sns/core/widget/SNSTextButton;", "btnResendCode", "Lcom/sumsub/sns/core/widget/SNSErrorBottomSheetView;", "()Lcom/sumsub/sns/core/widget/SNSErrorBottomSheetView;", "errorBottomSheet", "Landroid/webkit/WebView;", "q", "()Landroid/webkit/WebView;", "webView", "Lcom/sumsub/sns/core/widget/SNSBottomSheetView;", "l", "()Lcom/sumsub/sns/core/widget/SNSBottomSheetView;", "bottomSheet", "Lcom/google/android/material/bottomsheet/BottomSheetBehavior;", "m", "Lcom/google/android/material/bottomsheet/BottomSheetBehavior;", "bottomSheetBehavior", "Landroid/widget/ImageView;", "()Landroid/widget/ImageView;", "ivIcon", "tvStatusTitle", "tvStatusComment", "Lcom/sumsub/sns/domain/c;", "Lcom/sumsub/sns/domain/c;", "resources", "", "Ljava/lang/String;", "analyticsCountry", "s", "analyticsSourceId", "Lcom/sumsub/sns/core/analytics/Screen;", "t", "Lcom/sumsub/sns/core/analytics/Screen;", "analyticsScreen", "Lcom/sumsub/sns/core/presentation/form/FormFragment;", "()Lcom/sumsub/sns/core/presentation/form/FormFragment;", "formFragment", "", "", "()Ljava/util/Map;", "commonPayload", "(Lcom/sumsub/sns/presentation/screen/preview/ekyc/c$e;)Lcom/sumsub/sns/core/analytics/Screen;", "Lcom/sumsub/sns/core/presentation/form/HostViewModel;", "getHostViewModel", "()Lcom/sumsub/sns/core/presentation/form/HostViewModel;", "hostViewModel", "getOpenPayload", "openPayload", "getAppearPayload", "appearPayload", "getCancelPayload", "cancelPayload", "getClosePayload", "closePayload", "<init>", "()V", "u", "idensic-mobile-sdk-internal_release"}, k = 1, mv = {1, 7, 1})
public final class b extends com.sumsub.sns.presentation.screen.preview.a<c.e, c> implements FormViewModelProvider {
    @NotNull

    /* renamed from: u  reason: collision with root package name */
    public static final a f35413u = new a((DefaultConstructorMarker) null);

    /* renamed from: v  reason: collision with root package name */
    static final /* synthetic */ l<Object>[] f35414v = {n0.j(new e0(b.class, "primaryButton", "getPrimaryButton()Landroid/widget/Button;", 0)), n0.j(new e0(b.class, "btnSkip", "getBtnSkip()Landroid/widget/Button;", 0)), n0.j(new e0(b.class, "tvTitle", "getTvTitle()Landroid/widget/TextView;", 0)), n0.j(new e0(b.class, "tvSubtitle", "getTvSubtitle()Landroid/widget/TextView;", 0)), n0.j(new e0(b.class, "formContainer", "getFormContainer()Landroid/view/ViewGroup;", 0)), n0.j(new e0(b.class, "pinField", "getPinField()Lcom/sumsub/sns/core/widget/pincode/SNSPinView;", 0)), n0.j(new e0(b.class, "pinError", "getPinError()Landroid/widget/TextView;", 0)), n0.j(new e0(b.class, "btnResendCode", "getBtnResendCode()Lcom/sumsub/sns/core/widget/SNSTextButton;", 0)), n0.j(new e0(b.class, "errorBottomSheet", "getErrorBottomSheet()Lcom/sumsub/sns/core/widget/SNSErrorBottomSheetView;", 0)), n0.j(new e0(b.class, "webView", "getWebView()Landroid/webkit/WebView;", 0)), n0.j(new e0(b.class, "bottomSheet", "getBottomSheet()Lcom/sumsub/sns/core/widget/SNSBottomSheetView;", 0)), n0.j(new e0(b.class, "ivIcon", "getIvIcon()Landroid/widget/ImageView;", 0)), n0.j(new e0(b.class, "tvStatusTitle", "getTvStatusTitle()Landroid/widget/TextView;", 0)), n0.j(new e0(b.class, "tvStatusComment", "getTvStatusComment()Landroid/widget/TextView;", 0))};
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final m f35415a = x0.c(this, n0.b(c.class), new g(new f(this)), new x0.a(this), new h(this));
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final LifecycleAwareFindView f35416b = w.a(this, R$id.sns_primary_button);
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final LifecycleAwareFindView f35417c = w.a(this, R$id.sns_secondary_button);
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private final LifecycleAwareFindView f35418d = w.a(this, R$id.sns_title);
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private final LifecycleAwareFindView f35419e = w.a(this, R$id.sns_subtitle);
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    private final LifecycleAwareFindView f35420f = w.a(this, R$id.sns_form_container);
    @NotNull

    /* renamed from: g  reason: collision with root package name */
    private final LifecycleAwareFindView f35421g = w.a(this, R$id.sns_pin_code);
    @NotNull

    /* renamed from: h  reason: collision with root package name */
    private final LifecycleAwareFindView f35422h = w.a(this, R$id.sns_pin_error);
    @NotNull

    /* renamed from: i  reason: collision with root package name */
    private final LifecycleAwareFindView f35423i = w.a(this, R$id.sns_resend_verification_code);
    @NotNull

    /* renamed from: j  reason: collision with root package name */
    private final LifecycleAwareFindView f35424j = w.a(this, R$id.sns_error_bottom_sheet);
    @NotNull

    /* renamed from: k  reason: collision with root package name */
    private final LifecycleAwareFindView f35425k = w.a(this, R$id.sns_webview);
    @NotNull

    /* renamed from: l  reason: collision with root package name */
    private final LifecycleAwareFindView f35426l = w.a(this, R$id.sns_web_view_bottom_sheet);
    /* access modifiers changed from: private */

    /* renamed from: m  reason: collision with root package name */
    public BottomSheetBehavior<SNSBottomSheetView> f35427m;
    @NotNull

    /* renamed from: n  reason: collision with root package name */
    private final LifecycleAwareFindView f35428n = w.a(this, R$id.sns_status_icon);
    @NotNull

    /* renamed from: o  reason: collision with root package name */
    private final LifecycleAwareFindView f35429o = w.a(this, R$id.sns_status_title);
    @NotNull

    /* renamed from: p  reason: collision with root package name */
    private final LifecycleAwareFindView f35430p = w.a(this, R$id.sns_status_comment);

    /* renamed from: q  reason: collision with root package name */
    private com.sumsub.sns.domain.c f35431q;

    /* renamed from: r  reason: collision with root package name */
    private String f35432r;

    /* renamed from: s  reason: collision with root package name */
    private String f35433s;
    @NotNull

    /* renamed from: t  reason: collision with root package name */
    private Screen f35434t = Screen.Other;

    @Metadata(bv = {}, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002R\u0014\u0010\u0007\u001a\u00020\u00068\u0002XT¢\u0006\u0006\n\u0004\b\u0007\u0010\bR\u0014\u0010\t\u001a\u00020\u00068\u0006XT¢\u0006\u0006\n\u0004\b\t\u0010\b¨\u0006\f"}, d2 = {"Lcom/sumsub/sns/presentation/screen/preview/ekyc/b$a;", "", "Lcom/sumsub/sns/core/data/model/Document;", "document", "Landroidx/fragment/app/Fragment;", "a", "", "ARGS_DOCUMENT", "Ljava/lang/String;", "TAG", "<init>", "()V", "idensic-mobile-sdk-internal_release"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final Fragment a(@NotNull Document document) {
            b bVar = new b();
            Bundle bundle = new Bundle();
            bundle.putParcelable("ARGS_DOCUMENT", document);
            bVar.setArguments(bundle);
            return bVar;
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016J*\u0010\f\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\bH\u0016J*\u0010\u000e\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\bH\u0016¨\u0006\u000f"}, d2 = {"androidx/core/widget/TextViewKt$addTextChangedListener$textWatcher$1", "Landroid/text/TextWatcher;", "Landroid/text/Editable;", "s", "", "afterTextChanged", "", "text", "", "start", "count", "after", "beforeTextChanged", "before", "onTextChanged", "core-ktx_release"}, k = 1, mv = {1, 7, 1})
    /* renamed from: com.sumsub.sns.presentation.screen.preview.ekyc.b$b  reason: collision with other inner class name */
    public static final class C0613b implements TextWatcher {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ b f35435a;

        public C0613b(b bVar) {
            this.f35435a = bVar;
        }

        public void afterTextChanged(Editable editable) {
        }

        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }

        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
            this.f35435a.getViewModel().a(charSequence);
            TextView b10 = this.f35435a.i();
            if (b10 != null) {
                b10.setText((CharSequence) null);
            }
            SNSPinView c10 = this.f35435a.j();
            if (c10 != null) {
                c10.setError(false);
            }
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016J\u0018\u0010\n\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\bH\u0016¨\u0006\u000b"}, d2 = {"com/sumsub/sns/presentation/screen/preview/ekyc/b$c", "Lcom/google/android/material/bottomsheet/BottomSheetBehavior$BottomSheetCallback;", "Landroid/view/View;", "bottomSheet", "", "newState", "", "onStateChanged", "", "slideOffset", "onSlide", "idensic-mobile-sdk-internal_release"}, k = 1, mv = {1, 7, 1})
    public static final class c extends BottomSheetBehavior.BottomSheetCallback {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ b f35436a;

        c(b bVar) {
            this.f35436a = bVar;
        }

        public void onSlide(@NotNull View view, float f10) {
            View view2;
            float f11 = 1.0f;
            if (f10 >= 0.7f) {
                f11 = m.i((1.0f - f10) - 0.05f, 0.0f, 1.0f);
            }
            s activity = this.f35436a.getActivity();
            if (activity != null) {
                view2 = activity.findViewById(R$id.sns_toolbar);
            } else {
                view2 = null;
            }
            if (view2 != null) {
                view2.setAlpha(f11);
            }
        }

        public void onStateChanged(@NotNull View view, int i10) {
            boolean z10;
            View findViewById;
            com.sumsub.log.a aVar = com.sumsub.log.a.f32454a;
            StringBuilder sb2 = new StringBuilder();
            sb2.append("webViewSheet hidden=");
            boolean z11 = true;
            if (i10 == 4) {
                z10 = true;
            } else {
                z10 = false;
            }
            sb2.append(z10);
            wg.a.d(aVar, "EKyc", sb2.toString(), (Throwable) null, 4, (Object) null);
            s activity = this.f35436a.getActivity();
            if (activity != null && (findViewById = activity.findViewById(R$id.sns_toolbar)) != null) {
                if (i10 != 4) {
                    z11 = false;
                }
                com.sumsub.sns.core.common.h.b(findViewById, z11);
            }
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\u0006"}, d2 = {"com/sumsub/sns/presentation/screen/preview/ekyc/b$d", "Lcom/sumsub/sns/core/widget/pincode/SNSPinView$OnTextCompleteListener;", "", "enteredText", "", "onTextComplete", "idensic-mobile-sdk-internal_release"}, k = 1, mv = {1, 7, 1})
    public static final class d implements SNSPinView.OnTextCompleteListener {
        d() {
        }

        public boolean onTextComplete(@NotNull String str) {
            return true;
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001c\u0010\u0007\u001a\u00020\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¨\u0006\b"}, d2 = {"com/sumsub/sns/presentation/screen/preview/ekyc/b$e", "Landroid/webkit/WebViewClient;", "Landroid/webkit/WebView;", "view", "Landroid/webkit/WebResourceRequest;", "request", "", "shouldOverrideUrlLoading", "idensic-mobile-sdk-internal_release"}, k = 1, mv = {1, 7, 1})
    public static final class e extends WebViewClient {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ b f35437a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ c.e.d f35438b;

        e(b bVar, c.e.d dVar) {
            this.f35437a = bVar;
            this.f35438b = dVar;
        }

        public boolean shouldOverrideUrlLoading(WebView webView, WebResourceRequest webResourceRequest) {
            boolean z10;
            Uri uri;
            BottomSheetBehavior a10 = this.f35437a.f35427m;
            if (a10 == null || a10.getState() != 3) {
                z10 = false;
            } else {
                z10 = true;
            }
            if (!z10) {
                return false;
            }
            if (webResourceRequest != null) {
                uri = webResourceRequest.getUrl();
            } else {
                uri = null;
            }
            if (uri == null) {
                return false;
            }
            return this.f35437a.getViewModel().a(uri, this.f35438b.c());
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/lifecycle/u0;", "VM", "Landroidx/fragment/app/Fragment;", "a", "()Landroidx/fragment/app/Fragment;"}, k = 3, mv = {1, 7, 1})
    public static final class f extends t implements Function0<Fragment> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Fragment f35439a;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public f(Fragment fragment) {
            super(0);
            this.f35439a = fragment;
        }

        @NotNull
        /* renamed from: a */
        public final Fragment invoke() {
            return this.f35439a;
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/lifecycle/u0;", "VM", "Landroidx/lifecycle/a1;", "a", "()Landroidx/lifecycle/a1;"}, k = 3, mv = {1, 7, 1})
    public static final class g extends t implements Function0<a1> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Function0 f35440a;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public g(Function0 function0) {
            super(0);
            this.f35440a = function0;
        }

        @NotNull
        /* renamed from: a */
        public final a1 invoke() {
            return ((b1) this.f35440a.invoke()).getViewModelStore();
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Landroidx/lifecycle/x0$b;", "a", "()Landroidx/lifecycle/x0$b;"}, k = 3, mv = {1, 7, 1})
    static final class h extends t implements Function0<x0.b> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ b f35441a;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        h(b bVar) {
            super(0);
            this.f35441a = bVar;
        }

        @NotNull
        /* renamed from: a */
        public final x0.b invoke() {
            Document document;
            Object obj;
            Bundle arguments = this.f35441a.getArguments();
            if (arguments != null) {
                if (Build.VERSION.SDK_INT >= 33) {
                    obj = arguments.getParcelable("ARGS_DOCUMENT", Document.class);
                } else {
                    obj = (Document) arguments.getParcelable("ARGS_DOCUMENT");
                }
                document = (Document) obj;
            } else {
                document = null;
            }
            b bVar = this.f35441a;
            return new c.d(document, bVar, bVar.getServiceLocator(), this.f35441a.getArguments());
        }
    }

    private final SNSErrorBottomSheetView e() {
        return (SNSErrorBottomSheetView) this.f35424j.a(this, f35414v[8]);
    }

    private final ViewGroup f() {
        return (ViewGroup) this.f35420f.a(this, f35414v[4]);
    }

    private final FormFragment g() {
        Fragment m02 = getChildFragmentManager().m0(R$id.sns_form_container);
        if (m02 instanceof FormFragment) {
            return (FormFragment) m02;
        }
        return null;
    }

    private final ImageView h() {
        return (ImageView) this.f35428n.a(this, f35414v[11]);
    }

    /* access modifiers changed from: private */
    public final TextView i() {
        return (TextView) this.f35422h.a(this, f35414v[6]);
    }

    /* access modifiers changed from: private */
    public final SNSPinView j() {
        return (SNSPinView) this.f35421g.a(this, f35414v[5]);
    }

    private final Button k() {
        return (Button) this.f35416b.a(this, f35414v[0]);
    }

    private final TextView l() {
        return (TextView) this.f35430p.a(this, f35414v[13]);
    }

    private final TextView m() {
        return (TextView) this.f35429o.a(this, f35414v[12]);
    }

    private final TextView n() {
        return (TextView) this.f35419e.a(this, f35414v[3]);
    }

    private final TextView o() {
        return (TextView) this.f35418d.a(this, f35414v[2]);
    }

    private final WebView q() {
        return (WebView) this.f35425k.a(this, f35414v[9]);
    }

    private final void r() {
        getViewModel().m();
    }

    @NotNull
    public Map<String, Object> getAppearPayload() {
        return d();
    }

    @NotNull
    public Map<String, Object> getCancelPayload() {
        return d();
    }

    @NotNull
    public Map<String, Object> getClosePayload() {
        return d();
    }

    @NotNull
    public HostViewModel getHostViewModel() {
        return getViewModel();
    }

    /* access modifiers changed from: protected */
    public int getLayoutId() {
        return R$layout.sns_fragment_ekyc;
    }

    @NotNull
    public Map<String, Object> getOpenPayload() {
        return d();
    }

    /* access modifiers changed from: protected */
    public void handleEvent(@NotNull SNSViewModel.SNSViewModelEvent sNSViewModelEvent) {
        if (sNSViewModelEvent instanceof c.C0614c) {
            SNSErrorBottomSheetView e10 = e();
            if (e10 != null) {
                c.C0614c cVar = (c.C0614c) sNSViewModelEvent;
                SNSErrorBottomSheetView.show$default(e10, cVar.d(), (CharSequence) null, cVar.c(), (Function0) null, (Function0) null, 26, (Object) null);
                return;
            }
            return;
        }
        super.handleEvent(sNSViewModelEvent);
    }

    public void onDestroyView() {
        WebView q10 = q();
        if (q10 != null) {
            q10.destroy();
        }
        super.onDestroyView();
    }

    public boolean onFinishCalled(@NotNull o oVar) {
        SNSPinView j10 = j();
        if (j10 != null) {
            com.sumsub.sns.core.common.h.b((View) j10);
        }
        if (!getViewModel().i() || !super.onFinishCalled(oVar)) {
            return false;
        }
        return true;
    }

    public void onViewCreated(@NotNull View view, Bundle bundle) {
        SNSToolbarView sNSToolbarView;
        super.onViewCreated(view, bundle);
        SNSBottomSheetView a10 = a();
        if (a10 != null) {
            BottomSheetBehavior<SNSBottomSheetView> from = BottomSheetBehavior.from(a10);
            from.setState(4);
            from.setHideable(false);
            from.setDraggable(false);
            from.setPeekHeight(0);
            from.setFitToContents(false);
            from.setExpandedOffset(0);
            from.addBottomSheetCallback(new c(this));
            from.setState(4);
            this.f35427m = from;
        }
        SNSBottomSheetView a11 = a();
        if (a11 != null) {
            sNSToolbarView = (SNSToolbarView) a11.findViewById(R$id.sns_bottomsheet_toolbar);
        } else {
            sNSToolbarView = null;
        }
        if (sNSToolbarView != null) {
            sNSToolbarView.setCloseButtonDrawable(b0.f33428a.getIconHandler().onResolveIcon(requireContext(), SNSIconHandler.SNSCommonIcons.CLOSE.getImageName()));
        }
        if (sNSToolbarView != null) {
            sNSToolbarView.setOnCloseButtonClickListener(new di.c(this));
        }
        Button c10 = c();
        if (c10 != null) {
            c10.setOnClickListener(new di.d(this));
        }
        SNSPinView j10 = j();
        if (j10 != null) {
            j10.addTextChangedListener(new C0613b(this));
        }
        SNSPinView j11 = j();
        if (j11 != null) {
            j11.setOnTextCompleteListener(new d());
        }
    }

    /* access modifiers changed from: protected */
    @NotNull
    /* renamed from: p */
    public c getViewModel() {
        return (c) this.f35415a.getValue();
    }

    private final SNSBottomSheetView a() {
        return (SNSBottomSheetView) this.f35426l.a(this, f35414v[10]);
    }

    private final SNSTextButton b() {
        return (SNSTextButton) this.f35423i.a(this, f35414v[7]);
    }

    private final Button c() {
        return (Button) this.f35417c.a(this, f35414v[1]);
    }

    private final Map<String, Object> d() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        String str = this.f35432r;
        if (str != null) {
            linkedHashMap.put(GlobalStatePayload.Country.getText(), str);
        }
        String str2 = this.f35433s;
        if (str2 != null) {
            linkedHashMap.put("sourceId", str2);
        }
        if (this.f35434t == Screen.EkycFinishScreen) {
            linkedHashMap.put("result", "failure");
        }
        return linkedHashMap;
    }

    /* access modifiers changed from: private */
    public static final void e(b bVar, View view) {
        bVar.getAnalyticsDelegate().a(bVar.f35434t, Control.SkipButton, bVar.d());
        bVar.getViewModel().p();
    }

    @SuppressLint({"SetJavaScriptEnabled"})
    private final void b(c.e.d dVar) {
        com.sumsub.sns.core.common.h.c(a());
        View view = getView();
        if (view != null) {
            com.sumsub.sns.core.common.h.b(view);
        }
        WebView q10 = q();
        if (q10 != null) {
            com.sumsub.sns.core.common.h.b((View) q10, true);
        }
        WebView q11 = q();
        if (q11 != null) {
            q11.setWebViewClient(new e(this, dVar));
        }
        WebView q12 = q();
        WebSettings settings = q12 != null ? q12.getSettings() : null;
        if (settings != null) {
            settings.setJavaScriptEnabled(true);
        }
        String d10 = dVar.d();
        if (d10 != null) {
            WebView q13 = q();
            if (q13 != null) {
                q13.loadUrl(d10);
            }
            WebView q14 = q();
            if (q14 != null) {
                q14.getUrl();
            }
        }
        BottomSheetBehavior<SNSBottomSheetView> bottomSheetBehavior = this.f35427m;
        if (bottomSheetBehavior != null) {
            bottomSheetBehavior.setState(3);
        }
    }

    /* access modifiers changed from: private */
    public static final void c(b bVar, View view) {
        bVar.getViewModel().n();
    }

    /* access modifiers changed from: protected */
    /* renamed from: a */
    public void handleState(@NotNull c.e eVar, c.e eVar2, Bundle bundle) {
        FormFragment g10;
        BottomSheetBehavior<SNSBottomSheetView> bottomSheetBehavior;
        b(eVar);
        boolean z10 = eVar instanceof c.e.d;
        if (!z10) {
            BottomSheetBehavior<SNSBottomSheetView> bottomSheetBehavior2 = this.f35427m;
            if ((bottomSheetBehavior2 != null && BottomSheetBehaviorExtensionsKt.isExpanded(bottomSheetBehavior2)) && (bottomSheetBehavior = this.f35427m) != null) {
                bottomSheetBehavior.setState(4);
            }
        }
        boolean z11 = eVar instanceof c.e.a;
        if (!z11 && (g10 = g()) != null) {
            s0 q10 = getChildFragmentManager().q();
            q10.p(g10);
            q10.k();
        }
        if (eVar instanceof c.e.C0615c) {
            com.sumsub.sns.core.common.h.a(k(), c(), o(), n(), i(), j(), b(), q(), h(), m(), l(), a());
            View view = getView();
            if (view != null) {
                com.sumsub.sns.core.common.h.b(view);
            }
        } else if (z10) {
            a((c.e.d) eVar);
        } else if (z11) {
            a((c.e.a) eVar);
        } else if (eVar instanceof c.e.C0616e) {
            a((c.e.C0616e) eVar, eVar2);
        } else if (eVar instanceof c.e.f) {
            a((c.e.f) eVar);
        }
    }

    /* access modifiers changed from: private */
    public static final void d(b bVar, View view) {
        bVar.getViewModel().l();
    }

    /* access modifiers changed from: private */
    public static final void b(b bVar, View view) {
        bVar.getAnalyticsDelegate().a(bVar.f35434t, Control.RetryButton, bVar.d());
        bVar.r();
    }

    private final void b(c.e eVar) {
        Screen a10 = a(eVar);
        if (a10 != Screen.Other) {
            com.sumsub.log.a aVar = com.sumsub.log.a.f32454a;
            wg.a.d(aVar, "EKyc", "handleAnalyticsScreenChange: nextScreen=" + a10, (Throwable) null, 4, (Object) null);
            if (eVar instanceof c.e.a) {
                c.e.a aVar2 = (c.e.a) eVar;
                this.f35432r = aVar2.k();
                this.f35433s = aVar2.l();
                wg.a.d(aVar, "EKyc", "handleAnalyticsScreenChange: country=" + this.f35432r + ", sourceId=" + this.f35433s, (Throwable) null, 4, (Object) null);
            }
            if (a10 != this.f35434t) {
                getAnalyticsDelegate().c(this.f35434t, d());
                this.f35434t = a10;
                getAnalyticsDelegate().f(this.f35434t, d());
                getAnalyticsDelegate().a(this.f35434t, d());
            }
        }
    }

    private final void a(c.e.C0616e eVar, c.e eVar2) {
        n o10;
        Integer b10;
        com.sumsub.sns.core.common.h.a(k(), c(), o(), n(), q(), h(), m(), l(), a());
        com.sumsub.sns.core.common.h.c(i(), j());
        TextView o11 = o();
        if (o11 != null) {
            com.sumsub.sns.core.common.h.a(o11, eVar.l());
        }
        TextView n10 = n();
        if (n10 != null) {
            com.sumsub.sns.core.common.h.a(n10, eVar.k());
        }
        if (eVar.i() > 0) {
            SNSTextButton b11 = b();
            if (b11 != null) {
                b11.setEnabled(false);
            }
            SNSTextButton b12 = b();
            if (b12 != null) {
                b12.setOnClickListener((View.OnClickListener) null);
            }
        } else {
            SNSTextButton b13 = b();
            if (b13 != null) {
                b13.setEnabled(true);
            }
            SNSTextButton b14 = b();
            if (b14 != null) {
                b14.setOnClickListener(new di.b(this));
            }
        }
        SNSTextButton b15 = b();
        if (b15 != null) {
            com.sumsub.sns.core.common.h.a((TextView) b15, eVar.g());
        }
        if (!(eVar2 instanceof c.e.C0616e)) {
            SNSPinView j10 = j();
            if (j10 != null) {
                j10.setText((CharSequence) null);
            }
            TextView i10 = i();
            if (i10 != null) {
                i10.setText(eVar.h());
            }
            y j11 = eVar.j();
            if (!(j11 == null || (o10 = j11.o()) == null || (b10 = o10.b()) == null)) {
                int intValue = b10.intValue();
                SNSPinView j12 = j();
                if (j12 != null) {
                    j12.setItemCount(intValue);
                }
            }
            SNSPinView j13 = j();
            if (j13 != null) {
                com.sumsub.sns.core.common.h.c((View) j13);
            }
        }
    }

    private final void a(c.e.a aVar) {
        this.f35431q = aVar.n();
        TextView o10 = o();
        if (o10 != null) {
            o10.setVisibility(8);
        }
        TextView n10 = n();
        if (n10 != null) {
            n10.setVisibility(8);
        }
        Button k10 = k();
        if (k10 != null) {
            com.sumsub.sns.core.common.h.a((TextView) k10, aVar.i());
        }
        Button c10 = c();
        if (c10 != null) {
            com.sumsub.sns.core.common.h.a((TextView) c10, aVar.j());
        }
        if (g() == null) {
            s0 q10 = getChildFragmentManager().q();
            q10.q(R$id.sns_form_container, FormFragment.Companion.newInstance("EKyc"));
            q10.k();
        }
        com.sumsub.sns.core.common.h.c(f());
        com.sumsub.sns.core.common.h.a(i(), j(), b(), q(), h(), m(), l(), a());
        Button k11 = k();
        if (k11 != null) {
            k11.setOnClickListener(new di.a(this));
        }
    }

    /* access modifiers changed from: private */
    public static final void a(b bVar, View view) {
        bVar.getAnalyticsDelegate().a(bVar.f35434t, Control.ContinueButton, bVar.d());
        bVar.r();
    }

    private final void a(c.e.d dVar) {
        com.sumsub.sns.core.common.h.a(k(), c(), o(), n(), i(), j(), b(), h(), m(), l());
        View view = getView();
        if (view != null) {
            com.sumsub.sns.core.common.h.b(view);
        }
        b(dVar);
    }

    private final void a(c.e.f fVar) {
        com.sumsub.sns.core.common.h.a(k(), c(), o(), n(), i(), j(), b(), a());
        View view = getView();
        if (view != null) {
            com.sumsub.sns.core.common.h.b(view);
        }
        ImageView h10 = h();
        if (h10 != null) {
            com.sumsub.sns.core.common.h.b((View) h10, true);
        }
        ImageView h11 = h();
        if (h11 != null) {
            SNSStepStateKt.setSnsStepState(h11, fVar.e() ? SNSStepState.REJECTED : SNSStepState.APPROVED);
        }
        ImageView h12 = h();
        if (h12 != null) {
            h12.setImageDrawable(b0.f33428a.getIconHandler().onResolveIcon(requireContext(), fVar.a()));
        }
        TextView m10 = m();
        if (m10 != null) {
            com.sumsub.sns.core.common.h.a(m10, fVar.d());
        }
        TextView l10 = l();
        if (l10 != null) {
            com.sumsub.sns.core.common.h.a(l10, fVar.c());
        }
        Button k10 = k();
        if (k10 != null) {
            com.sumsub.sns.core.common.h.a((TextView) k10, fVar.b());
        }
        Button k11 = k();
        if (k11 != null) {
            k11.setEnabled(true);
        }
        Button k12 = k();
        if (k12 != null) {
            k12.setOnClickListener(new di.e(this));
        }
    }

    private final Screen a(c.e eVar) {
        boolean z10;
        if (eVar instanceof c.e.b) {
            z10 = true;
        } else {
            z10 = eVar instanceof c.e.a;
        }
        if (z10) {
            return Screen.EkycFormScreen;
        }
        if (eVar instanceof c.e.C0616e) {
            return Screen.EkycOtpConfirmationScreen;
        }
        if (eVar instanceof c.e.d) {
            return Screen.EkycOauthConfirmationScreen;
        }
        if (!(eVar instanceof c.e.f)) {
            return Screen.Other;
        }
        Screen screen = ((c.e.f) eVar).e() ? Screen.EkycFinishScreen : null;
        if (screen == null) {
            return Screen.Other;
        }
        return screen;
    }
}
