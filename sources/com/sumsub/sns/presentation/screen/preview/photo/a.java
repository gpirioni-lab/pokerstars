package com.sumsub.sns.presentation.screen.preview.photo;

import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.TextView;
import android.widget.Toast;
import androidx.constraintlayout.widget.Group;
import androidx.core.view.k0;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.dialog.MaterialAlertDialogBuilder;
import com.pokerstars.mpsrv.mpsrvConstants;
import com.sumsub.internal.R$id;
import com.sumsub.internal.R$layout;
import com.sumsub.ml.core.c;
import com.sumsub.sns.camera.photo.presentation.document.a;
import com.sumsub.sns.camera.photo.presentation.selfie.a;
import com.sumsub.sns.core.analytics.Control;
import com.sumsub.sns.core.common.LifecycleAwareFindView;
import com.sumsub.sns.core.common.c0;
import com.sumsub.sns.core.common.h;
import com.sumsub.sns.core.common.h0;
import com.sumsub.sns.core.common.w;
import com.sumsub.sns.core.data.model.m;
import com.sumsub.sns.core.presentation.BaseFragment;
import com.sumsub.sns.core.presentation.base.SNSViewModel;
import com.sumsub.sns.core.widget.SNSImageView;
import com.sumsub.sns.core.widget.SNSRotationZoomableImageView;
import com.sumsub.sns.presentation.screen.preview.photo.SNSPreviewPhotoDocumentViewModel;
import ei.g;
import java.io.File;
import java.util.Map;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.f;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.e0;
import kotlin.jvm.internal.n0;
import kotlin.reflect.l;
import ln.m0;
import ln.o0;
import ln.w0;
import ln.y1;
import org.jetbrains.annotations.NotNull;
import sk.u;

@Metadata(bv = {}, d1 = {"\u0000²\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\b\b&\u0018\u0000 \f*\b\b\u0000\u0010\u0002*\u00020\u00012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00028\u00000\u0003:\u0001\tB\u0007¢\u0006\u0004\bX\u0010YJ\u0016\u0010\t\u001a\u00020\b2\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u0002J\u0012\u0010\t\u001a\u00020\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0002J\b\u0010\f\u001a\u00020\bH\u0002J\b\u0010\r\u001a\u00020\bH\u0002J\u0010\u0010\t\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002J\b\u0010\u0011\u001a\u00020\u0010H\u0014J\u001a\u0010\u0016\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\u00122\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0016J\u001a\u0010\t\u001a\u00020\b2\u0006\u0010\u0018\u001a\u00020\u00172\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0016J\u0012\u0010\u001b\u001a\u00020\b2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0014J\b\u0010\u001c\u001a\u00020\bH\u0014J\u0010\u0010\u001f\u001a\u00020\b2\u0006\u0010\u001e\u001a\u00020\u001dH\u0014J\u001a\u0010\t\u001a\u00020\b2\u0006\u0010 \u001a\u00020\u00042\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0014J\u0010\u0010\"\u001a\u00020\b2\u0006\u0010!\u001a\u00020\u0017H\u0014J\b\u0010#\u001a\u00020\bH\u0016R\u001d\u0010(\u001a\u0004\u0018\u00010$8BX\u0002¢\u0006\f\n\u0004\b\t\u0010%\u001a\u0004\b&\u0010'R\u001d\u0010-\u001a\u0004\u0018\u00010)8BX\u0002¢\u0006\f\n\u0004\b*\u0010%\u001a\u0004\b+\u0010,R\u001d\u00101\u001a\u0004\u0018\u00010.8BX\u0002¢\u0006\f\n\u0004\b/\u0010%\u001a\u0004\b\t\u00100R\u001d\u00103\u001a\u0004\u0018\u00010.8BX\u0002¢\u0006\f\n\u0004\b2\u0010%\u001a\u0004\b2\u00100R\u001d\u00107\u001a\u0004\u0018\u0001048BX\u0002¢\u0006\f\n\u0004\b&\u0010%\u001a\u0004\b5\u00106R\u001d\u0010;\u001a\u0004\u0018\u0001088BX\u0002¢\u0006\f\n\u0004\b5\u0010%\u001a\u0004\b9\u0010:R\u001d\u0010=\u001a\u0004\u0018\u0001088BX\u0002¢\u0006\f\n\u0004\b+\u0010%\u001a\u0004\b<\u0010:R\u001d\u0010?\u001a\u0004\u0018\u0001088BX\u0002¢\u0006\f\n\u0004\b>\u0010%\u001a\u0004\b>\u0010:R\u001d\u0010C\u001a\u0004\u0018\u00010@8BX\u0002¢\u0006\f\n\u0004\b<\u0010%\u001a\u0004\bA\u0010BR\u001d\u0010F\u001a\u0004\u0018\u00010D8BX\u0002¢\u0006\f\n\u0004\b9\u0010%\u001a\u0004\b/\u0010ER\u001d\u0010G\u001a\u0004\u0018\u00010D8BX\u0002¢\u0006\f\n\u0004\bA\u0010%\u001a\u0004\b*\u0010ER\u001e\u0010J\u001a\n\u0012\u0004\u0012\u00020@\u0018\u00010H8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\r\u0010IR\u0018\u0010M\u001a\u0004\u0018\u00010K8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010LR\u0016\u0010O\u001a\u0004\u0018\u0001088TX\u0004¢\u0006\u0006\u001a\u0004\bN\u0010:R \u0010U\u001a\u000e\u0012\u0004\u0012\u00020Q\u0012\u0004\u0012\u00020R0P8VX\u0004¢\u0006\u0006\u001a\u0004\bS\u0010TR \u0010W\u001a\u000e\u0012\u0004\u0012\u00020Q\u0012\u0004\u0012\u00020R0P8VX\u0004¢\u0006\u0006\u001a\u0004\bV\u0010T¨\u0006Z"}, d2 = {"Lcom/sumsub/sns/presentation/screen/preview/photo/a;", "Lcom/sumsub/sns/presentation/screen/preview/photo/SNSPreviewPhotoDocumentViewModel;", "VM", "Lcom/sumsub/sns/presentation/screen/preview/a;", "Lcom/sumsub/sns/presentation/screen/preview/photo/SNSPreviewPhotoDocumentViewModel$f;", "Lcom/sumsub/ml/core/c$a;", "Lcom/sumsub/ml/badphotos/models/a;", "res", "", "a", "Lcom/sumsub/sns/presentation/screen/preview/photo/SNSPreviewPhotoDocumentViewModel$Content$ButtonAction;", "action", "n", "l", "Lcom/sumsub/sns/presentation/screen/preview/photo/SNSPreviewPhotoDocumentViewModel$j;", "warning", "", "getLayoutId", "Landroid/view/View;", "view", "Landroid/os/Bundle;", "savedInstanceState", "onViewCreated", "", "success", "Landroid/os/Parcelable;", "payload", "onViewReady", "m", "Lcom/sumsub/sns/core/presentation/base/SNSViewModel$SNSViewModelEvent;", "event", "handleEvent", "state", "hideLogo", "updatePoweredByVisibility", "onDestroyView", "Landroidx/constraintlayout/widget/Group;", "Lcom/sumsub/sns/core/common/LifecycleAwareFindView;", "e", "()Landroidx/constraintlayout/widget/Group;", "gContent", "Lcom/sumsub/sns/core/widget/SNSRotationZoomableImageView;", "b", "g", "()Lcom/sumsub/sns/core/widget/SNSRotationZoomableImageView;", "ivPhoto", "Landroid/widget/Button;", "c", "()Landroid/widget/Button;", "btnReadableDocument", "d", "btnTakeAnotherPhoto", "Lcom/sumsub/sns/core/widget/SNSImageView;", "f", "()Lcom/sumsub/sns/core/widget/SNSImageView;", "ivContentIcon", "Landroid/widget/TextView;", "j", "()Landroid/widget/TextView;", "tvTitle", "i", "tvSubtitle", "h", "tvIdDoc", "Landroid/view/ViewGroup;", "k", "()Landroid/view/ViewGroup;", "vgWarning", "Landroid/widget/ImageButton;", "()Landroid/widget/ImageButton;", "btnRotateCW", "btnRotateCCW", "Lcom/google/android/material/bottomsheet/BottomSheetBehavior;", "Lcom/google/android/material/bottomsheet/BottomSheetBehavior;", "bsbWarning", "Lln/y1;", "Lln/y1;", "bottomSheetJob", "getPoweredByText", "poweredByText", "", "", "", "getCancelPayload", "()Ljava/util/Map;", "cancelPayload", "getClosePayload", "closePayload", "<init>", "()V", "idensic-mobile-sdk-internal_release"}, k = 1, mv = {1, 7, 1})
public abstract class a<VM extends SNSPreviewPhotoDocumentViewModel> extends com.sumsub.sns.presentation.screen.preview.a<SNSPreviewPhotoDocumentViewModel.f, VM> {
    @NotNull

    /* renamed from: n  reason: collision with root package name */
    public static final C0619a f35759n = new C0619a((DefaultConstructorMarker) null);

    /* renamed from: o  reason: collision with root package name */
    static final /* synthetic */ l<Object>[] f35760o = {n0.j(new e0(a.class, "gContent", "getGContent()Landroidx/constraintlayout/widget/Group;", 0)), n0.j(new e0(a.class, "ivPhoto", "getIvPhoto()Lcom/sumsub/sns/core/widget/SNSRotationZoomableImageView;", 0)), n0.j(new e0(a.class, "btnReadableDocument", "getBtnReadableDocument()Landroid/widget/Button;", 0)), n0.j(new e0(a.class, "btnTakeAnotherPhoto", "getBtnTakeAnotherPhoto()Landroid/widget/Button;", 0)), n0.j(new e0(a.class, "ivContentIcon", "getIvContentIcon()Lcom/sumsub/sns/core/widget/SNSImageView;", 0)), n0.j(new e0(a.class, "tvTitle", "getTvTitle()Landroid/widget/TextView;", 0)), n0.j(new e0(a.class, "tvSubtitle", "getTvSubtitle()Landroid/widget/TextView;", 0)), n0.j(new e0(a.class, "tvIdDoc", "getTvIdDoc()Landroid/widget/TextView;", 0)), n0.j(new e0(a.class, "vgWarning", "getVgWarning()Landroid/view/ViewGroup;", 0)), n0.j(new e0(a.class, "btnRotateCW", "getBtnRotateCW()Landroid/widget/ImageButton;", 0)), n0.j(new e0(a.class, "btnRotateCCW", "getBtnRotateCCW()Landroid/widget/ImageButton;", 0))};
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final LifecycleAwareFindView f35761a = w.a(this, R$id.sns_content);
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final LifecycleAwareFindView f35762b = w.a(this, R$id.sns_photo);
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final LifecycleAwareFindView f35763c = w.a(this, R$id.sns_primary_button);
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private final LifecycleAwareFindView f35764d = w.a(this, R$id.sns_secondary_button);
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private final LifecycleAwareFindView f35765e = w.a(this, R$id.sns_content_icon);
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    private final LifecycleAwareFindView f35766f = w.a(this, R$id.sns_title);
    @NotNull

    /* renamed from: g  reason: collision with root package name */
    private final LifecycleAwareFindView f35767g = w.a(this, R$id.sns_subtitle);
    @NotNull

    /* renamed from: h  reason: collision with root package name */
    private final LifecycleAwareFindView f35768h = w.a(this, R$id.sns_iddoc);
    @NotNull

    /* renamed from: i  reason: collision with root package name */
    private final LifecycleAwareFindView f35769i = w.a(this, R$id.sns_warning);
    @NotNull

    /* renamed from: j  reason: collision with root package name */
    private final LifecycleAwareFindView f35770j = w.a(this, R$id.sns_rotate_cw);
    @NotNull

    /* renamed from: k  reason: collision with root package name */
    private final LifecycleAwareFindView f35771k = w.a(this, R$id.sns_rotate_ccw);
    /* access modifiers changed from: private */

    /* renamed from: l  reason: collision with root package name */
    public BottomSheetBehavior<ViewGroup> f35772l;

    /* renamed from: m  reason: collision with root package name */
    private y1 f35773m;

    @Metadata(bv = {}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0005\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\u0003\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004R\u0014\u0010\u0006\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0006\u0010\u0004R\u0014\u0010\b\u001a\u00020\u00078\u0002XT¢\u0006\u0006\n\u0004\b\b\u0010\t¨\u0006\f"}, d2 = {"Lcom/sumsub/sns/presentation/screen/preview/photo/a$a;", "", "", "REQUEST_KEY_IMAGE_ROTATION", "Ljava/lang/String;", "REQUEST_PHOTO_PICKER", "TAG", "", "WARNING_EXPAND_DELAY", "J", "<init>", "()V", "idensic-mobile-sdk-internal_release"}, k = 1, mv = {1, 7, 1})
    /* renamed from: com.sumsub.sns.presentation.screen.preview.photo.a$a  reason: collision with other inner class name */
    public static final class C0619a {
        private C0619a() {
        }

        public /* synthetic */ C0619a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public /* synthetic */ class b {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f35774a;

        /* renamed from: b  reason: collision with root package name */
        public static final /* synthetic */ int[] f35775b;

        static {
            int[] iArr = new int[SNSPreviewPhotoDocumentViewModel.Content.Icon.values().length];
            iArr[SNSPreviewPhotoDocumentViewModel.Content.Icon.WARNING.ordinal()] = 1;
            f35774a = iArr;
            int[] iArr2 = new int[SNSPreviewPhotoDocumentViewModel.Content.ButtonAction.values().length];
            iArr2[SNSPreviewPhotoDocumentViewModel.Content.ButtonAction.CONTINUE.ordinal()] = 1;
            iArr2[SNSPreviewPhotoDocumentViewModel.Content.ButtonAction.TRY_AGAIN.ordinal()] = 2;
            f35775b = iArr2;
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0004\u001a\u00020\u0003\"\b\b\u0000\u0010\u0001*\u00020\u0000*\u00020\u0002H@"}, d2 = {"Lcom/sumsub/sns/presentation/screen/preview/photo/SNSPreviewPhotoDocumentViewModel;", "VM", "Lln/m0;", "", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    @f(c = "com.sumsub.sns.presentation.screen.preview.photo.SNSPreviewPhotoDocumentFragment$hideWarning$1", f = "SNSPreviewPhotoDocumentFragment.kt", l = {}, m = "invokeSuspend")
    static final class c extends kotlin.coroutines.jvm.internal.l implements Function2<m0, kotlin.coroutines.d<? super Unit>, Object> {

        /* renamed from: a  reason: collision with root package name */
        int f35776a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ a<VM> f35777b;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        c(a<VM> aVar, kotlin.coroutines.d<? super c> dVar) {
            super(2, dVar);
            this.f35777b = aVar;
        }

        /* renamed from: a */
        public final Object invoke(@NotNull m0 m0Var, kotlin.coroutines.d<? super Unit> dVar) {
            return ((c) create(m0Var, dVar)).invokeSuspend(Unit.f39065a);
        }

        @NotNull
        public final kotlin.coroutines.d<Unit> create(Object obj, @NotNull kotlin.coroutines.d<?> dVar) {
            return new c(this.f35777b, dVar);
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            Object unused = d.f();
            if (this.f35776a == 0) {
                u.b(obj);
                BottomSheetBehavior a10 = this.f35777b.f35772l;
                if (a10 != null) {
                    a10.setHideable(true);
                }
                BottomSheetBehavior a11 = this.f35777b.f35772l;
                if (a11 != null) {
                    a11.setState(5);
                }
                TextView b10 = this.f35777b.h();
                if (b10 != null) {
                    b10.setVisibility(8);
                }
                return Unit.f39065a;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016J\u0018\u0010\n\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\bH\u0016¨\u0006\u000b"}, d2 = {"com/sumsub/sns/presentation/screen/preview/photo/a$d", "Lcom/google/android/material/bottomsheet/BottomSheetBehavior$BottomSheetCallback;", "Landroid/view/View;", "bottomSheet", "", "newState", "", "onStateChanged", "", "slideOffset", "onSlide", "idensic-mobile-sdk-internal_release"}, k = 1, mv = {1, 7, 1})
    public static final class d extends BottomSheetBehavior.BottomSheetCallback {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ a<VM> f35778a;

        d(a<VM> aVar) {
            this.f35778a = aVar;
        }

        public void onSlide(@NotNull View view, float f10) {
        }

        public void onStateChanged(@NotNull View view, int i10) {
            if (i10 == 3) {
                com.sumsub.sns.core.analytics.c.e(this.f35778a.getAnalyticsDelegate(), this.f35778a.getScreen(), (Map) null, 2, (Object) null);
                BottomSheetBehavior a10 = this.f35778a.f35772l;
                if (a10 != null) {
                    a10.setHideable(false);
                }
            } else if (i10 == 4) {
                com.sumsub.sns.core.analytics.c.d(this.f35778a.getAnalyticsDelegate(), this.f35778a.getScreen(), (Map) null, 2, (Object) null);
            }
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0004\u001a\u00020\u0003\"\b\b\u0000\u0010\u0001*\u00020\u0000*\u00020\u0002H@"}, d2 = {"Lcom/sumsub/sns/presentation/screen/preview/photo/SNSPreviewPhotoDocumentViewModel;", "VM", "Lln/m0;", "", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    @f(c = "com.sumsub.sns.presentation.screen.preview.photo.SNSPreviewPhotoDocumentFragment$showWarning$1", f = "SNSPreviewPhotoDocumentFragment.kt", l = {381}, m = "invokeSuspend")
    static final class e extends kotlin.coroutines.jvm.internal.l implements Function2<m0, kotlin.coroutines.d<? super Unit>, Object> {

        /* renamed from: a  reason: collision with root package name */
        int f35779a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ a<VM> f35780b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ SNSPreviewPhotoDocumentViewModel.j f35781c;

        @Metadata(bv = {}, d1 = {"\u0000\u0006\n\u0002\u0010\u0002\n\u0000\u0010\u0001\u001a\u00020\u0000H\n"}, d2 = {"", "<anonymous>"}, k = 3, mv = {1, 7, 1})
        /* renamed from: com.sumsub.sns.presentation.screen.preview.photo.a$e$a  reason: collision with other inner class name */
        public static final class C0620a implements Runnable {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ View f35782a;

            /* renamed from: b  reason: collision with root package name */
            final /* synthetic */ TextView f35783b;

            /* renamed from: c  reason: collision with root package name */
            final /* synthetic */ a f35784c;

            public C0620a(View view, TextView textView, a aVar) {
                this.f35782a = view;
                this.f35783b = textView;
                this.f35784c = aVar;
            }

            public final void run() {
                int i10;
                TextView textView = this.f35783b;
                int i11 = 0;
                if (textView != null) {
                    i10 = textView.getHeight();
                } else {
                    i10 = 0;
                }
                BottomSheetBehavior a10 = this.f35784c.f35772l;
                if (a10 != null) {
                    ViewGroup c10 = this.f35784c.k();
                    if (c10 != null) {
                        i11 = c10.getHeight();
                    }
                    a10.setPeekHeight(i11 - i10);
                }
            }
        }

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        e(a<VM> aVar, SNSPreviewPhotoDocumentViewModel.j jVar, kotlin.coroutines.d<? super e> dVar) {
            super(2, dVar);
            this.f35780b = aVar;
            this.f35781c = jVar;
        }

        /* access modifiers changed from: private */
        public static final void a(a aVar, SNSPreviewPhotoDocumentViewModel.j jVar, View view) {
            aVar.l();
            if (jVar.j()) {
                a.d(aVar).q();
            } else {
                a.d(aVar).r();
            }
        }

        /* access modifiers changed from: private */
        public static final void b(a aVar, SNSPreviewPhotoDocumentViewModel.j jVar, View view) {
            aVar.l();
            if (!jVar.j()) {
                a.d(aVar).q();
            }
        }

        /* renamed from: a */
        public final Object invoke(@NotNull m0 m0Var, kotlin.coroutines.d<? super Unit> dVar) {
            return ((e) create(m0Var, dVar)).invokeSuspend(Unit.f39065a);
        }

        @NotNull
        public final kotlin.coroutines.d<Unit> create(Object obj, @NotNull kotlin.coroutines.d<?> dVar) {
            return new e(this.f35780b, this.f35781c, dVar);
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            TextView textView;
            Button button;
            Button button2;
            Object f10 = d.f();
            int i10 = this.f35779a;
            if (i10 == 0) {
                u.b(obj);
                ViewGroup c10 = this.f35780b.k();
                if (c10 != null) {
                    textView = (TextView) c10.findViewById(R$id.sns_warning_message);
                } else {
                    textView = null;
                }
                if (textView != null) {
                    h.a(textView, this.f35781c.h());
                }
                ViewGroup c11 = this.f35780b.k();
                if (!(c11 == null || (button2 = (Button) c11.findViewById(R$id.sns_warning_primary_button)) == null)) {
                    SNSPreviewPhotoDocumentViewModel.j jVar = this.f35781c;
                    a<VM> aVar = this.f35780b;
                    h.a((TextView) button2, jVar.f());
                    button2.setOnClickListener(new b(aVar, jVar));
                }
                ViewGroup c12 = this.f35780b.k();
                if (!(c12 == null || (button = (Button) c12.findViewById(R$id.sns_warning_secondary_button)) == null)) {
                    SNSPreviewPhotoDocumentViewModel.j jVar2 = this.f35781c;
                    a<VM> aVar2 = this.f35780b;
                    h.a((TextView) button, jVar2.g());
                    button.setOnClickListener(new c(aVar2, jVar2));
                }
                ViewGroup c13 = this.f35780b.k();
                if (c13 != null) {
                    k0.a(c13, new C0620a(c13, textView, this.f35780b));
                }
                this.f35779a = 1;
                if (w0.a(300, this) == f10) {
                    return f10;
                }
            } else if (i10 == 1) {
                u.b(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            BottomSheetBehavior a10 = this.f35780b.f35772l;
            if (a10 != null) {
                a10.setState(3);
            }
            return Unit.f39065a;
        }
    }

    public static final /* synthetic */ SNSPreviewPhotoDocumentViewModel d(a aVar) {
        return (SNSPreviewPhotoDocumentViewModel) aVar.getViewModel();
    }

    private final SNSImageView f() {
        return (SNSImageView) this.f35765e.a(this, f35760o[4]);
    }

    private final SNSRotationZoomableImageView g() {
        return (SNSRotationZoomableImageView) this.f35762b.a(this, f35760o[1]);
    }

    /* access modifiers changed from: private */
    public final TextView h() {
        return (TextView) this.f35768h.a(this, f35760o[7]);
    }

    private final TextView i() {
        return (TextView) this.f35767g.a(this, f35760o[6]);
    }

    private final TextView j() {
        return (TextView) this.f35766f.a(this, f35760o[5]);
    }

    /* access modifiers changed from: private */
    public final ViewGroup k() {
        return (ViewGroup) this.f35769i.a(this, f35760o[8]);
    }

    /* access modifiers changed from: private */
    public final void l() {
        y1 y1Var = this.f35773m;
        if (y1Var != null) {
            y1.a.a(y1Var, (CancellationException) null, 1, (Object) null);
        }
        this.f35773m = k.d(androidx.lifecycle.w.a(this), (CoroutineContext) null, (o0) null, new c(this, (kotlin.coroutines.d<? super c>) null), 3, (Object) null);
    }

    private final void n() {
        ViewGroup k10 = k();
        if (k10 != null) {
            BottomSheetBehavior<ViewGroup> from = BottomSheetBehavior.from(k10);
            from.addBottomSheetCallback(new d(this));
            this.f35772l = from;
            l();
        }
    }

    @NotNull
    public Map<String, Object> getCancelPayload() {
        return ((SNSPreviewPhotoDocumentViewModel) getViewModel()).l();
    }

    @NotNull
    public Map<String, Object> getClosePayload() {
        return ((SNSPreviewPhotoDocumentViewModel) getViewModel()).l();
    }

    /* access modifiers changed from: protected */
    public int getLayoutId() {
        return R$layout.sns_fragment_preview_photo_document;
    }

    /* access modifiers changed from: protected */
    public TextView getPoweredByText() {
        ViewGroup k10 = k();
        if (k10 != null) {
            return (TextView) k10.findViewById(R$id.sns_powered);
        }
        return null;
    }

    /* access modifiers changed from: protected */
    public void handleEvent(@NotNull SNSViewModel.SNSViewModelEvent sNSViewModelEvent) {
        c0 c0Var;
        super.handleEvent(sNSViewModelEvent);
        if (sNSViewModelEvent instanceof SNSPreviewPhotoDocumentViewModel.g) {
            if (isAdded()) {
                SNSPreviewPhotoDocumentViewModel.g gVar = (SNSPreviewPhotoDocumentViewModel.g) sNSViewModelEvent;
                new MaterialAlertDialogBuilder(requireContext()).setMessage(gVar.f()).setPositiveButton(gVar.e(), (DialogInterface.OnClickListener) new ei.f(this)).setNegativeButton(gVar.d(), (DialogInterface.OnClickListener) new g(this)).show();
            }
        } else if (sNSViewModelEvent instanceof SNSPreviewPhotoDocumentViewModel.d.a) {
            a.C0526a aVar = com.sumsub.sns.camera.photo.presentation.document.a.G;
            SNSPreviewPhotoDocumentViewModel.d.a aVar2 = (SNSPreviewPhotoDocumentViewModel.d.a) sNSViewModelEvent;
            navigateTo(aVar.a(aVar2.b().f().getType(), aVar2.b().j(), aVar2.b().g(), aVar2.b().h()).forResult("request_photo_picker"), com.sumsub.log.c.a(aVar));
        } else if (sNSViewModelEvent instanceof SNSPreviewPhotoDocumentViewModel.d.b) {
            a.C0528a aVar3 = com.sumsub.sns.camera.photo.presentation.selfie.a.G;
            SNSPreviewPhotoDocumentViewModel.d.b bVar = (SNSPreviewPhotoDocumentViewModel.d.b) sNSViewModelEvent;
            navigateTo(aVar3.a(bVar.b().f().getType(), bVar.b().g()).forResult("request_photo_picker"), com.sumsub.log.c.a(aVar3));
        } else if (sNSViewModelEvent instanceof SNSPreviewPhotoDocumentViewModel.c) {
            Context context = getContext();
            String str = null;
            if (context != null) {
                c0Var = h.d(context);
            } else {
                c0Var = null;
            }
            com.sumsub.log.a aVar4 = com.sumsub.log.a.f32454a;
            StringBuilder sb2 = new StringBuilder();
            sb2.append("NFC message: ");
            if (c0Var != null) {
                str = c0Var.a();
            }
            sb2.append(str);
            wg.a.b(aVar4, "SumSubNfc", sb2.toString(), (Throwable) null, 4, (Object) null);
            if (c0Var instanceof c0.b) {
                h0 appListener = getAppListener();
                if (appListener != null) {
                    appListener.a(((SNSPreviewPhotoDocumentViewModel.c) sNSViewModelEvent).b());
                    return;
                }
                return;
            }
            h0 appListener2 = getAppListener();
            if (appListener2 != null) {
                appListener2.a(((SNSPreviewPhotoDocumentViewModel.c) sNSViewModelEvent).b().j());
            }
            if (c0Var instanceof c0.c) {
                aVar4.e("SumSubNfc", "NFC Error", ((c0.c) c0Var).b());
            }
        } else if (sNSViewModelEvent instanceof SNSPreviewPhotoDocumentViewModel.i) {
            a(((SNSPreviewPhotoDocumentViewModel.i) sNSViewModelEvent).b());
        } else if (sNSViewModelEvent instanceof SNSPreviewPhotoDocumentViewModel.h) {
            SNSPreviewPhotoDocumentViewModel.h hVar = (SNSPreviewPhotoDocumentViewModel.h) sNSViewModelEvent;
            a(hVar.c(), hVar.d());
        }
    }

    /* access modifiers changed from: protected */
    public void m() {
    }

    public void onDestroyView() {
        super.onDestroyView();
        this.f35772l = null;
    }

    public void onViewCreated(@NotNull View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        ImageButton c10 = c();
        if (c10 != null) {
            c10.setVisibility(4);
        }
        ImageButton b10 = b();
        if (b10 != null) {
            b10.setVisibility(4);
        }
        ImageButton c11 = c();
        if (c11 != null) {
            c11.setOnClickListener(new ei.c(this));
        }
        ImageButton b11 = b();
        if (b11 != null) {
            b11.setOnClickListener(new ei.d(this));
        }
        TextView h10 = h();
        if (h10 != null) {
            h10.setVisibility(8);
        }
        SNSRotationZoomableImageView g10 = g();
        if (g10 != null) {
            g10.setOnClickListener(new ei.e(this));
        }
        n();
    }

    /* access modifiers changed from: protected */
    public void onViewReady(Bundle bundle) {
        super.onViewReady(bundle);
        requireActivity().getSupportFragmentManager().C1("request_image_rotation", this, new ei.a(this));
        requireActivity().getSupportFragmentManager().C1("request_photo_picker", this, new ei.b(this));
    }

    /* access modifiers changed from: protected */
    public void updatePoweredByVisibility(boolean z10) {
        int i10;
        TextView poweredByText = getPoweredByText();
        if (poweredByText != null) {
            if (z10) {
                i10 = 4;
            } else {
                i10 = 0;
            }
            poweredByText.setVisibility(i10);
        }
        View findViewById = requireView().findViewById(R$id.sns_powered);
        if (findViewById != null) {
            h.a(findViewById, z10);
        }
    }

    private final Button a() {
        return (Button) this.f35763c.a(this, f35760o[2]);
    }

    private final ImageButton b() {
        return (ImageButton) this.f35771k.a(this, f35760o[10]);
    }

    private final ImageButton c() {
        return (ImageButton) this.f35770j.a(this, f35760o[9]);
    }

    private final Button d() {
        return (Button) this.f35764d.a(this, f35760o[3]);
    }

    private final Group e() {
        return (Group) this.f35761a.a(this, f35760o[0]);
    }

    /* access modifiers changed from: private */
    public static final void a(a aVar, View view) {
        com.sumsub.sns.core.analytics.c.a(aVar.getAnalyticsDelegate(), aVar.getScreen(), Control.RotateButton, (Map) null, 4, (Object) null);
        SNSRotationZoomableImageView g10 = aVar.g();
        if (g10 != null) {
            g10.rotateCW();
        }
    }

    /* access modifiers changed from: private */
    public static final void b(a aVar, View view) {
        com.sumsub.sns.core.analytics.c.a(aVar.getAnalyticsDelegate(), aVar.getScreen(), Control.RotateButton, (Map) null, 4, (Object) null);
        SNSRotationZoomableImageView g10 = aVar.g();
        if (g10 != null) {
            g10.rotateCCW();
        }
    }

    /* access modifiers changed from: private */
    public static final void c(a aVar, View view) {
        File i10;
        SNSPreviewPhotoDocumentViewModel.f fVar = (SNSPreviewPhotoDocumentViewModel.f) ((SNSPreviewPhotoDocumentViewModel) aVar.getViewModel()).currentState();
        h0 appListener = aVar.getAppListener();
        if (appListener != null && (i10 = fVar.i()) != null) {
            SNSRotationZoomableImageView g10 = aVar.g();
            appListener.a(i10, g10 != null ? g10.getRotation() : 0, view, "request_image_rotation");
        }
    }

    /* access modifiers changed from: private */
    public static final void b(a aVar, String str, Bundle bundle) {
        m mVar = (m) bundle.getParcelable("DOCUMENT_RESULT");
        if (BaseFragment.Companion.isSuccessResult(bundle)) {
            ((SNSPreviewPhotoDocumentViewModel) aVar.getViewModel()).a(mVar);
        } else {
            aVar.m();
        }
    }

    public void a(boolean z10, Parcelable parcelable) {
        if (z10) {
            ((SNSPreviewPhotoDocumentViewModel) getViewModel()).a(parcelable);
        }
    }

    /* access modifiers changed from: private */
    public static final void a(a aVar, String str, Bundle bundle) {
        ((SNSPreviewPhotoDocumentViewModel) aVar.getViewModel()).d(bundle.getInt("rotation", 0));
    }

    /* access modifiers changed from: private */
    public static final void a(a aVar, DialogInterface dialogInterface, int i10) {
        ((SNSPreviewPhotoDocumentViewModel) aVar.getViewModel()).b(true);
    }

    private final void a(c.a<com.sumsub.ml.badphotos.models.a> aVar) {
        String str;
        Context context = getContext();
        if (context != null) {
            if (aVar instanceof c.a.C0507c) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append("\n                        Result: Success in ");
                c.a.C0507c cVar = (c.a.C0507c) aVar;
                sb2.append(((com.sumsub.ml.badphotos.models.a) cVar.c()).a());
                sb2.append(" ms\n                        Raw model output: ");
                sb2.append(((com.sumsub.ml.badphotos.models.a) cVar.c()).c());
                sb2.append("\n                        ");
                str = k.f(sb2.toString());
            } else if (aVar instanceof c.a.C0506a) {
                str = k.f("\n                        Result: Failure\n                        Error: " + ((c.a.C0506a) aVar).c().getMessage() + "                                        \n                        ");
            } else if (aVar instanceof c.a.b) {
                str = "Timeout";
            } else {
                str = aVar instanceof c.a.d ? "Skipped" : mpsrvConstants.PYRStatusUnknown;
            }
            Toast.makeText(context, str, 1).show();
        }
    }

    /* access modifiers changed from: private */
    public static final void b(a aVar, DialogInterface dialogInterface, int i10) {
        ((SNSPreviewPhotoDocumentViewModel) aVar.getViewModel()).b(false);
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Code restructure failed: missing block: B:2:0x0006, code lost:
        r1 = r1.f();
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final void b(com.sumsub.sns.presentation.screen.preview.photo.a r0, com.sumsub.sns.presentation.screen.preview.photo.SNSPreviewPhotoDocumentViewModel.f r1, android.view.View r2) {
        /*
            com.sumsub.sns.presentation.screen.preview.photo.SNSPreviewPhotoDocumentViewModel$Content r1 = r1.j()
            if (r1 == 0) goto L_0x0011
            com.sumsub.sns.presentation.screen.preview.photo.SNSPreviewPhotoDocumentViewModel$Content$a r1 = r1.f()
            if (r1 == 0) goto L_0x0011
            com.sumsub.sns.presentation.screen.preview.photo.SNSPreviewPhotoDocumentViewModel$Content$ButtonAction r1 = r1.c()
            goto L_0x0012
        L_0x0011:
            r1 = 0
        L_0x0012:
            r0.a((com.sumsub.sns.presentation.screen.preview.photo.SNSPreviewPhotoDocumentViewModel.Content.ButtonAction) r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sns.presentation.screen.preview.photo.a.b(com.sumsub.sns.presentation.screen.preview.photo.a, com.sumsub.sns.presentation.screen.preview.photo.SNSPreviewPhotoDocumentViewModel$f, android.view.View):void");
    }

    /* access modifiers changed from: protected */
    /* JADX WARNING: Removed duplicated region for block: B:108:0x01eb  */
    /* JADX WARNING: Removed duplicated region for block: B:109:0x01ed  */
    /* renamed from: a */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void handleState(@org.jetbrains.annotations.NotNull com.sumsub.sns.presentation.screen.preview.photo.SNSPreviewPhotoDocumentViewModel.f r14, android.os.Bundle r15) {
        /*
            r13 = this;
            android.graphics.Bitmap r15 = r14.h()
            r0 = 1
            r1 = 0
            r2 = 0
            if (r15 == 0) goto L_0x0048
            com.sumsub.log.a r3 = com.sumsub.log.a.f32454a
            java.lang.String r4 = com.sumsub.log.c.a(r13)
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            java.lang.String r6 = "onPhoto: viewIsVisible="
            r5.append(r6)
            com.sumsub.sns.core.widget.SNSRotationZoomableImageView r6 = r13.g()
            if (r6 == 0) goto L_0x002d
            int r6 = r6.getVisibility()
            if (r6 != 0) goto L_0x0027
            r6 = 1
            goto L_0x0028
        L_0x0027:
            r6 = 0
        L_0x0028:
            java.lang.Boolean r6 = java.lang.Boolean.valueOf(r6)
            goto L_0x002e
        L_0x002d:
            r6 = r1
        L_0x002e:
            r5.append(r6)
            java.lang.String r5 = r5.toString()
            r6 = 0
            r7 = 4
            r8 = 0
            wg.a.d(r3, r4, r5, r6, r7, r8)
            com.sumsub.sns.core.widget.SNSRotationZoomableImageView r3 = r13.g()
            if (r3 == 0) goto L_0x0048
            int r4 = r14.k()
            r3.setImageBitmapWithRotation(r15, r4)
        L_0x0048:
            com.sumsub.sns.presentation.screen.preview.photo.SNSPreviewPhotoDocumentViewModel$j r15 = r14.n()
            r3 = 3
            r4 = 2
            r5 = 4
            if (r15 == 0) goto L_0x0088
            android.content.Context r6 = r13.getContext()
            if (r6 != 0) goto L_0x0058
            goto L_0x0085
        L_0x0058:
            r13.a((com.sumsub.sns.presentation.screen.preview.photo.SNSPreviewPhotoDocumentViewModel.j) r15)
            android.widget.TextView r6 = r13.h()
            if (r6 == 0) goto L_0x0068
            java.lang.CharSequence r15 = r15.i()
            com.sumsub.sns.core.common.h.a((android.widget.TextView) r6, (java.lang.CharSequence) r15)
        L_0x0068:
            android.view.View[] r15 = new android.view.View[r5]
            android.widget.TextView r6 = r13.j()
            r15[r2] = r6
            android.widget.TextView r6 = r13.i()
            r15[r0] = r6
            android.widget.Button r6 = r13.a()
            r15[r4] = r6
            android.widget.Button r6 = r13.d()
            r15[r3] = r6
            com.sumsub.sns.core.common.h.b((android.view.View[]) r15)
        L_0x0085:
            kotlin.Unit r15 = kotlin.Unit.f39065a
            goto L_0x0089
        L_0x0088:
            r15 = r1
        L_0x0089:
            if (r15 != 0) goto L_0x00ab
            r13.l()
            android.view.View[] r15 = new android.view.View[r5]
            android.widget.TextView r6 = r13.j()
            r15[r2] = r6
            android.widget.TextView r6 = r13.i()
            r15[r0] = r6
            android.widget.Button r6 = r13.a()
            r15[r4] = r6
            android.widget.Button r6 = r13.d()
            r15[r3] = r6
            com.sumsub.sns.core.common.h.c((android.view.View[]) r15)
        L_0x00ab:
            android.widget.ImageButton r15 = r13.c()
            if (r15 != 0) goto L_0x00b2
            goto L_0x00bf
        L_0x00b2:
            boolean r6 = r14.l()
            r6 = r6 ^ r0
            if (r6 == 0) goto L_0x00bb
            r6 = 4
            goto L_0x00bc
        L_0x00bb:
            r6 = 0
        L_0x00bc:
            r15.setVisibility(r6)
        L_0x00bf:
            android.widget.ImageButton r15 = r13.b()
            if (r15 != 0) goto L_0x00c6
            goto L_0x00d3
        L_0x00c6:
            boolean r6 = r14.l()
            r6 = r6 ^ r0
            if (r6 == 0) goto L_0x00cf
            r6 = 4
            goto L_0x00d0
        L_0x00cf:
            r6 = 0
        L_0x00d0:
            r15.setVisibility(r6)
        L_0x00d3:
            com.sumsub.log.a r7 = com.sumsub.log.a.f32454a
            java.lang.String r8 = com.sumsub.log.c.a(r13)
            java.lang.StringBuilder r15 = new java.lang.StringBuilder
            r15.<init>()
            java.lang.String r6 = "showContent: show="
            r15.append(r6)
            r15.append(r14)
            java.lang.String r6 = ".showContent"
            r15.append(r6)
            java.lang.String r9 = r15.toString()
            r10 = 0
            r11 = 4
            r12 = 0
            wg.a.d(r7, r8, r9, r10, r11, r12)
            androidx.constraintlayout.widget.Group r15 = r13.e()
            r6 = 8
            if (r15 != 0) goto L_0x00fe
            goto L_0x010b
        L_0x00fe:
            boolean r7 = r14.m()
            if (r7 == 0) goto L_0x0106
            r7 = 0
            goto L_0x0108
        L_0x0106:
            r7 = 8
        L_0x0108:
            r15.setVisibility(r7)
        L_0x010b:
            com.sumsub.sns.core.presentation.base.SNSViewModel r15 = r13.getViewModel()
            com.sumsub.sns.presentation.screen.preview.photo.SNSPreviewPhotoDocumentViewModel r15 = (com.sumsub.sns.presentation.screen.preview.photo.SNSPreviewPhotoDocumentViewModel) r15
            boolean r15 = r15.shouldHideLogo()
            r13.updatePoweredByVisibility(r15)
            android.widget.TextView r15 = r13.h()
            if (r15 != 0) goto L_0x011f
            goto L_0x0122
        L_0x011f:
            r15.setVisibility(r6)
        L_0x0122:
            boolean r15 = r14.m()
            if (r15 == 0) goto L_0x022c
            android.widget.TextView r15 = r13.j()
            if (r15 == 0) goto L_0x013d
            com.sumsub.sns.presentation.screen.preview.photo.SNSPreviewPhotoDocumentViewModel$Content r3 = r14.j()
            if (r3 == 0) goto L_0x0139
            java.lang.CharSequence r3 = r3.j()
            goto L_0x013a
        L_0x0139:
            r3 = r1
        L_0x013a:
            com.sumsub.sns.core.common.h.a((android.widget.TextView) r15, (java.lang.CharSequence) r3)
        L_0x013d:
            android.widget.TextView r15 = r13.i()
            if (r15 == 0) goto L_0x0152
            com.sumsub.sns.presentation.screen.preview.photo.SNSPreviewPhotoDocumentViewModel$Content r3 = r14.j()
            if (r3 == 0) goto L_0x014e
            java.lang.CharSequence r3 = r3.i()
            goto L_0x014f
        L_0x014e:
            r3 = r1
        L_0x014f:
            com.sumsub.sns.core.common.h.a((android.widget.TextView) r15, (java.lang.CharSequence) r3)
        L_0x0152:
            com.sumsub.sns.presentation.screen.preview.photo.SNSPreviewPhotoDocumentViewModel$Content r15 = r14.j()
            if (r15 == 0) goto L_0x015d
            com.sumsub.sns.presentation.screen.preview.photo.SNSPreviewPhotoDocumentViewModel$Content$Icon r15 = r15.h()
            goto L_0x015e
        L_0x015d:
            r15 = r1
        L_0x015e:
            if (r15 != 0) goto L_0x0177
            com.sumsub.sns.core.widget.SNSImageView r15 = r13.f()
            if (r15 != 0) goto L_0x0167
            goto L_0x016a
        L_0x0167:
            r15.setVisibility(r6)
        L_0x016a:
            android.widget.TextView r15 = r13.i()
            if (r15 != 0) goto L_0x0171
            goto L_0x01af
        L_0x0171:
            r3 = 17
            r15.setGravity(r3)
            goto L_0x01af
        L_0x0177:
            com.sumsub.sns.core.widget.SNSImageView r15 = r13.f()
            if (r15 != 0) goto L_0x017e
            goto L_0x0181
        L_0x017e:
            r15.setVisibility(r2)
        L_0x0181:
            android.widget.TextView r15 = r13.i()
            if (r15 != 0) goto L_0x0188
            goto L_0x018e
        L_0x0188:
            r3 = 8388611(0x800003, float:1.1754948E-38)
            r15.setGravity(r3)
        L_0x018e:
            com.sumsub.sns.presentation.screen.preview.photo.SNSPreviewPhotoDocumentViewModel$Content r15 = r14.j()
            com.sumsub.sns.presentation.screen.preview.photo.SNSPreviewPhotoDocumentViewModel$Content$Icon r15 = r15.h()
            if (r15 != 0) goto L_0x019a
            r15 = -1
            goto L_0x01a2
        L_0x019a:
            int[] r3 = com.sumsub.sns.presentation.screen.preview.photo.a.b.f35774a
            int r15 = r15.ordinal()
            r15 = r3[r15]
        L_0x01a2:
            if (r15 != r0) goto L_0x01af
            com.sumsub.sns.core.widget.SNSImageView r15 = r13.f()
            if (r15 == 0) goto L_0x01af
            int r3 = com.sumsub.internal.R$drawable.sns_ic_warning_triangle
            r15.setImageResource(r3)
        L_0x01af:
            android.widget.Button r15 = r13.a()
            if (r15 == 0) goto L_0x01f2
            com.sumsub.sns.presentation.screen.preview.photo.SNSPreviewPhotoDocumentViewModel$Content r3 = r14.j()
            if (r3 == 0) goto L_0x01c6
            com.sumsub.sns.presentation.screen.preview.photo.SNSPreviewPhotoDocumentViewModel$Content$a r3 = r3.g()
            if (r3 == 0) goto L_0x01c6
            java.lang.CharSequence r3 = r3.d()
            goto L_0x01c7
        L_0x01c6:
            r3 = r1
        L_0x01c7:
            r15.setText(r3)
            ei.h r3 = new ei.h
            r3.<init>(r13, r14)
            r15.setOnClickListener(r3)
            com.sumsub.sns.presentation.screen.preview.photo.SNSPreviewPhotoDocumentViewModel$j r3 = r14.n()
            if (r3 != 0) goto L_0x01e8
            com.sumsub.sns.presentation.screen.preview.photo.SNSPreviewPhotoDocumentViewModel$Content r3 = r14.j()
            if (r3 == 0) goto L_0x01e3
            com.sumsub.sns.presentation.screen.preview.photo.SNSPreviewPhotoDocumentViewModel$Content$a r3 = r3.g()
            goto L_0x01e4
        L_0x01e3:
            r3 = r1
        L_0x01e4:
            if (r3 == 0) goto L_0x01e8
            r3 = 1
            goto L_0x01e9
        L_0x01e8:
            r3 = 0
        L_0x01e9:
            if (r3 == 0) goto L_0x01ed
            r3 = 0
            goto L_0x01ef
        L_0x01ed:
            r3 = 8
        L_0x01ef:
            r15.setVisibility(r3)
        L_0x01f2:
            android.widget.Button r15 = r13.d()
            if (r15 == 0) goto L_0x0259
            com.sumsub.sns.presentation.screen.preview.photo.SNSPreviewPhotoDocumentViewModel$Content r3 = r14.j()
            if (r3 == 0) goto L_0x0209
            com.sumsub.sns.presentation.screen.preview.photo.SNSPreviewPhotoDocumentViewModel$Content$a r3 = r3.f()
            if (r3 == 0) goto L_0x0209
            java.lang.CharSequence r3 = r3.d()
            goto L_0x020a
        L_0x0209:
            r3 = r1
        L_0x020a:
            r15.setText(r3)
            ei.i r3 = new ei.i
            r3.<init>(r13, r14)
            r15.setOnClickListener(r3)
            com.sumsub.sns.presentation.screen.preview.photo.SNSPreviewPhotoDocumentViewModel$Content r14 = r14.j()
            if (r14 == 0) goto L_0x021f
            com.sumsub.sns.presentation.screen.preview.photo.SNSPreviewPhotoDocumentViewModel$Content$a r1 = r14.f()
        L_0x021f:
            if (r1 == 0) goto L_0x0222
            goto L_0x0223
        L_0x0222:
            r0 = 0
        L_0x0223:
            if (r0 == 0) goto L_0x0226
            goto L_0x0228
        L_0x0226:
            r2 = 8
        L_0x0228:
            r15.setVisibility(r2)
            goto L_0x0259
        L_0x022c:
            r14 = 5
            android.view.View[] r14 = new android.view.View[r14]
            android.widget.TextView r15 = r13.j()
            r14[r2] = r15
            android.widget.TextView r15 = r13.i()
            r14[r0] = r15
            android.widget.Button r15 = r13.a()
            r14[r4] = r15
            android.widget.Button r15 = r13.d()
            r14[r3] = r15
            com.sumsub.sns.core.widget.SNSImageView r15 = r13.f()
            r14[r5] = r15
            com.sumsub.sns.core.common.h.a((android.view.View[]) r14)
            com.sumsub.sns.core.widget.SNSRotationZoomableImageView r14 = r13.g()
            if (r14 == 0) goto L_0x0259
            r14.clearImage()
        L_0x0259:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sns.presentation.screen.preview.photo.a.handleState(com.sumsub.sns.presentation.screen.preview.photo.SNSPreviewPhotoDocumentViewModel$f, android.os.Bundle):void");
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Code restructure failed: missing block: B:2:0x0006, code lost:
        r1 = r1.g();
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final void a(com.sumsub.sns.presentation.screen.preview.photo.a r0, com.sumsub.sns.presentation.screen.preview.photo.SNSPreviewPhotoDocumentViewModel.f r1, android.view.View r2) {
        /*
            com.sumsub.sns.presentation.screen.preview.photo.SNSPreviewPhotoDocumentViewModel$Content r1 = r1.j()
            if (r1 == 0) goto L_0x0011
            com.sumsub.sns.presentation.screen.preview.photo.SNSPreviewPhotoDocumentViewModel$Content$a r1 = r1.g()
            if (r1 == 0) goto L_0x0011
            com.sumsub.sns.presentation.screen.preview.photo.SNSPreviewPhotoDocumentViewModel$Content$ButtonAction r1 = r1.c()
            goto L_0x0012
        L_0x0011:
            r1 = 0
        L_0x0012:
            r0.a((com.sumsub.sns.presentation.screen.preview.photo.SNSPreviewPhotoDocumentViewModel.Content.ButtonAction) r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sns.presentation.screen.preview.photo.a.a(com.sumsub.sns.presentation.screen.preview.photo.a, com.sumsub.sns.presentation.screen.preview.photo.SNSPreviewPhotoDocumentViewModel$f, android.view.View):void");
    }

    private final void a(SNSPreviewPhotoDocumentViewModel.Content.ButtonAction buttonAction) {
        int i10 = buttonAction == null ? -1 : b.f35775b[buttonAction.ordinal()];
        if (i10 == 1) {
            getAnalyticsDelegate().a(getScreen(), Control.AcceptButton, ((SNSPreviewPhotoDocumentViewModel) getViewModel()).l());
            SNSRotationZoomableImageView g10 = g();
            if (g10 != null) {
                ((SNSPreviewPhotoDocumentViewModel) getViewModel()).a(g10.getRotation());
            }
        } else if (i10 == 2) {
            getAnalyticsDelegate().a(getScreen(), Control.RetakeButton, ((SNSPreviewPhotoDocumentViewModel) getViewModel()).l());
            ((SNSPreviewPhotoDocumentViewModel) getViewModel()).h();
        }
    }

    private final void a(SNSPreviewPhotoDocumentViewModel.j jVar) {
        y1 y1Var = this.f35773m;
        if (y1Var != null) {
            y1.a.a(y1Var, (CancellationException) null, 1, (Object) null);
        }
        this.f35773m = k.d(androidx.lifecycle.w.a(this), (CoroutineContext) null, (o0) null, new e(this, jVar, (kotlin.coroutines.d<? super e>) null), 3, (Object) null);
    }
}
