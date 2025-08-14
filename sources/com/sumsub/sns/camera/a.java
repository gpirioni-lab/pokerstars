package com.sumsub.sns.camera;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.camera.core.v;
import androidx.camera.core.v1;
import androidx.camera.view.PreviewView;
import androidx.core.view.k0;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.sumsub.internal.R$dimen;
import com.sumsub.internal.R$id;
import com.sumsub.sns.camera.d;
import com.sumsub.sns.core.analytics.PermissionPayload;
import com.sumsub.sns.core.analytics.Screen;
import com.sumsub.sns.core.common.b0;
import com.sumsub.sns.core.common.i;
import com.sumsub.sns.core.common.k;
import com.sumsub.sns.core.common.o;
import com.sumsub.sns.core.common.p0;
import com.sumsub.sns.core.data.listener.SNSEvent;
import com.sumsub.sns.core.data.listener.SNSEventHandler;
import com.sumsub.sns.core.data.listener.SNSIconHandler;
import com.sumsub.sns.core.data.listener.SNSInstructionsViewHandler;
import com.sumsub.sns.core.data.model.m;
import com.sumsub.sns.core.domain.camera.CameraX;
import com.sumsub.sns.core.presentation.BaseFragment;
import com.sumsub.sns.core.presentation.base.SNSViewModel;
import com.sumsub.sns.core.presentation.helper.ThemeHelper;
import com.sumsub.sns.core.presentation.helper.camera.SNSHelperViewState;
import com.sumsub.sns.core.presentation.intro.SNSIntro;
import com.sumsub.sns.core.presentation.intro.SNSIntroHelper;
import com.sumsub.sns.core.presentation.intro.SNSStepInfo;
import com.sumsub.sns.core.theme.SNSColorElement;
import com.sumsub.sns.core.widget.SNSToolbarView;
import java.io.File;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.t;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000¾\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0002\b\u0003\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\b&\u0018\u0000 _*\b\b\u0000\u0010\u0002*\u00020\u00012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00028\u00000\u00032\u00020\u0005:\u0001\rB\u0007¢\u0006\u0004\bi\u0010jJ\b\u0010\u0007\u001a\u00020\u0006H\u0002J\u001a\u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0002J\u001a\u0010\r\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0002J2\u0010\r\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00102\u0006\u0010\t\u001a\u00020\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0002J\b\u0010\r\u001a\u00020\u0006H\u0002J\u001c\u0010\r\u001a\u00020\u00062\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\f0\u0014H\u0002J\u0010\u0010\r\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u0016H\u0002J\u001a\u0010\u001c\u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\u00182\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0016J\u0012\u0010\u001d\u001a\u00020\u00062\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0014J\u001a\u0010\r\u001a\u00020\u00062\u0006\u0010\u001e\u001a\u00020\u00042\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0014J\u0010\u0010 \u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u001fH\u0015J\u0010\u0010\"\u001a\u00020\u00062\u0006\u0010!\u001a\u00020\fH\u0014J\u0010\u0010%\u001a\u00020\f2\u0006\u0010$\u001a\u00020#H\u0016J\b\u0010&\u001a\u00020\u0006H\u0016J\b\u0010'\u001a\u00020\u0006H\u0016J\b\u0010(\u001a\u00020\u0006H\u0016J#\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010*\u001a\u00020)2\b\u0010\u0017\u001a\u0004\u0018\u00010+H\u0016¢\u0006\u0004\b\r\u0010,R\u001e\u0010/\u001a\n\u0012\u0004\u0012\u00020\u0018\u0018\u00010-8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\r\u0010.R\u0018\u00103\u001a\u0004\u0018\u0001008\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b1\u00102R\u0018\u00107\u001a\u0004\u0018\u0001048\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b5\u00106R\u0018\u0010;\u001a\u0004\u0018\u0001088\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b9\u0010:R$\u0010@\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0=\u0018\u00010<8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b>\u0010?R \u0010D\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020A0\u00148BX\u0004¢\u0006\u0006\u001a\u0004\bB\u0010CR\u0014\u0010E\u001a\u00020\f8VX\u0004¢\u0006\u0006\u001a\u0004\bE\u0010FR\u0014\u0010H\u001a\u00020\f8&X¦\u0004¢\u0006\u0006\u001a\u0004\bG\u0010FR\u0014\u0010J\u001a\u00020\f8&X¦\u0004¢\u0006\u0006\u001a\u0004\bI\u0010FR \u0010L\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020A0\u00148VX\u0004¢\u0006\u0006\u001a\u0004\bK\u0010CR \u0010N\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020A0\u00148VX\u0004¢\u0006\u0006\u001a\u0004\bM\u0010CR \u0010P\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020A0\u00148VX\u0004¢\u0006\u0006\u001a\u0004\bO\u0010CR \u0010R\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020A0\u00148VX\u0004¢\u0006\u0006\u001a\u0004\bQ\u0010CR\u0016\u0010U\u001a\u0004\u0018\u00010\u00188$X¤\u0004¢\u0006\u0006\u001a\u0004\bS\u0010TR\u0016\u0010W\u001a\u0004\u0018\u00010\u00188$X¤\u0004¢\u0006\u0006\u001a\u0004\bV\u0010TR\u0016\u0010[\u001a\u0004\u0018\u00010X8$X¤\u0004¢\u0006\u0006\u001a\u0004\bY\u0010ZR\u0016\u0010]\u001a\u0004\u0018\u00010\u00188$X¤\u0004¢\u0006\u0006\u001a\u0004\b\\\u0010TR\u0016\u0010a\u001a\u0004\u0018\u00010^8$X¤\u0004¢\u0006\u0006\u001a\u0004\b_\u0010`R\u0016\u0010b\u001a\u0004\u0018\u00010^8$X¤\u0004¢\u0006\u0006\u001a\u0004\b5\u0010`R\u0016\u0010c\u001a\u0004\u0018\u00010^8$X¤\u0004¢\u0006\u0006\u001a\u0004\b9\u0010`R\u0016\u0010d\u001a\u0004\u0018\u00010\u00188$X¤\u0004¢\u0006\u0006\u001a\u0004\b1\u0010TR\u0016\u0010h\u001a\u0004\u0018\u00010e8$X¤\u0004¢\u0006\u0006\u001a\u0004\bf\u0010g¨\u0006k"}, d2 = {"Lcom/sumsub/sns/camera/a;", "Lcom/sumsub/sns/camera/d;", "VM", "Lcom/sumsub/sns/core/presentation/BaseFragment;", "Lcom/sumsub/sns/camera/d$b;", "Lcom/sumsub/sns/core/common/p0;", "", "o", "Lcom/sumsub/sns/core/presentation/intro/SNSStepInfo;", "stepInfo", "", "countryCode", "", "a", "Lcom/sumsub/sns/core/presentation/intro/SNSIntro;", "intro", "", "title", "brief", "details", "", "grantResults", "Lcom/sumsub/sns/core/presentation/base/SNSViewModel$ShowPermissionDialog;", "event", "Landroid/view/View;", "view", "Landroid/os/Bundle;", "savedInstanceState", "onViewCreated", "onViewReady", "state", "Lcom/sumsub/sns/core/presentation/base/SNSViewModel$SNSViewModelEvent;", "handleEvent", "showProgress", "updateShowProgress", "Lcom/sumsub/sns/core/common/o;", "finishReason", "onFinishCalled", "onStart", "onStop", "onDestroyView", "", "keyCode", "Landroid/view/KeyEvent;", "(ILandroid/view/KeyEvent;)Ljava/lang/Boolean;", "Lcom/google/android/material/bottomsheet/BottomSheetBehavior;", "Lcom/google/android/material/bottomsheet/BottomSheetBehavior;", "helperViewBehavior", "Landroidx/appcompat/app/c;", "b", "Landroidx/appcompat/app/c;", "lackOfPermissionDialog", "Lcom/sumsub/sns/core/domain/camera/CameraX;", "c", "Lcom/sumsub/sns/core/domain/camera/CameraX;", "cameraX", "Lcom/sumsub/sns/core/presentation/helper/camera/SNSHelperViewState;", "d", "Lcom/sumsub/sns/core/presentation/helper/camera/SNSHelperViewState;", "helperState", "Landroidx/activity/result/c;", "", "e", "Landroidx/activity/result/c;", "permissionLauncher", "", "h", "()Ljava/util/Map;", "permissionsPayload", "isTransparentStatusBar", "()Z", "l", "shouldShowFlash", "p", "isFrontFacingCamera", "getOpenPayload", "openPayload", "getCancelPayload", "cancelPayload", "getClosePayload", "closePayload", "getAppearPayload", "appearPayload", "m", "()Landroid/view/View;", "takePictureView", "j", "progressBar", "Lcom/sumsub/sns/core/widget/SNSToolbarView;", "n", "()Lcom/sumsub/sns/core/widget/SNSToolbarView;", "toolbar", "g", "helperView", "Landroid/widget/TextView;", "f", "()Landroid/widget/TextView;", "helperTitle", "helperBrief", "helperDetails", "darkOverlay", "Landroidx/camera/view/PreviewView;", "i", "()Landroidx/camera/view/PreviewView;", "previewView", "<init>", "()V", "idensic-mobile-sdk-internal_release"}, k = 1, mv = {1, 7, 1})
public abstract class a<VM extends d> extends BaseFragment<d.b, VM> implements p0 {
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    public static final C0516a f33029f = new C0516a((DefaultConstructorMarker) null);
    /* access modifiers changed from: private */

    /* renamed from: a  reason: collision with root package name */
    public BottomSheetBehavior<View> f33030a;

    /* renamed from: b  reason: collision with root package name */
    private androidx.appcompat.app.c f33031b;

    /* renamed from: c  reason: collision with root package name */
    private CameraX f33032c;

    /* renamed from: d  reason: collision with root package name */
    private SNSHelperViewState f33033d;

    /* renamed from: e  reason: collision with root package name */
    private androidx.activity.result.c<String[]> f33034e;

    @Metadata(bv = {}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0005\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\u0003\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004R\u0014\u0010\u0006\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0006\u0010\u0004R\u0014\u0010\b\u001a\u00020\u00078\u0002XT¢\u0006\u0006\n\u0004\b\b\u0010\t¨\u0006\f"}, d2 = {"Lcom/sumsub/sns/camera/a$a;", "", "", "EXTRA_DOCUMENT_SIDE", "Ljava/lang/String;", "EXTRA_DOCUMENT_TYPE", "EXTRA_ONLY_ID_DOC", "", "MAX_OVERLAY_ALPHA", "F", "<init>", "()V", "idensic-mobile-sdk-internal_release"}, k = 1, mv = {1, 7, 1})
    /* renamed from: com.sumsub.sns.camera.a$a  reason: collision with other inner class name */
    public static final class C0516a {
        private C0516a() {
        }

        public /* synthetic */ C0516a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\u0006\n\u0002\u0010\u0002\n\u0000\u0010\u0001\u001a\u00020\u0000H\n"}, d2 = {"", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    public static final class b implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ View f33035a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ a f33036b;

        public b(View view, a aVar) {
            this.f33035a = view;
            this.f33036b = aVar;
        }

        public final void run() {
            int i10;
            int i11;
            int i12;
            int i13;
            View g10 = this.f33036b.g();
            if (g10 != null) {
                i10 = g10.getHeight();
            } else {
                i10 = this.f33036b.getResources().getDimensionPixelSize(R$dimen.sns_collapsed_intro_height);
            }
            View view = this.f33036b.getView();
            boolean z10 = false;
            if (view != null) {
                i11 = view.getHeight();
            } else {
                i11 = 0;
            }
            View m10 = this.f33036b.m();
            if (m10 != null) {
                i12 = m10.getBottom();
            } else {
                i12 = 0;
            }
            Integer valueOf = Integer.valueOf(i11 - i12);
            if (valueOf.intValue() > 0) {
                z10 = true;
            }
            if (!z10) {
                valueOf = null;
            }
            if (valueOf != null) {
                i13 = valueOf.intValue();
            } else {
                i13 = Integer.MAX_VALUE;
            }
            BottomSheetBehavior a10 = this.f33036b.f33030a;
            if (a10 != null) {
                a10.setPeekHeight(Math.min(i10, i13), true);
            }
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016J\u0018\u0010\n\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\bH\u0016¨\u0006\u000b"}, d2 = {"com/sumsub/sns/camera/a$c", "Lcom/google/android/material/bottomsheet/BottomSheetBehavior$BottomSheetCallback;", "Landroid/view/View;", "bottomSheet", "", "slideOffset", "", "onSlide", "", "newState", "onStateChanged", "idensic-mobile-sdk-internal_release"}, k = 1, mv = {1, 7, 1})
    public static final class c extends BottomSheetBehavior.BottomSheetCallback {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ a<VM> f33037a;

        c(a<VM> aVar) {
            this.f33037a = aVar;
        }

        public void onSlide(@NotNull View view, float f10) {
            View b10 = this.f33037a.b();
            if (b10 != null) {
                b10.setAlpha(f10 * 0.7f);
            }
        }

        public void onStateChanged(@NotNull View view, int i10) {
            if (i10 == 4) {
                View b10 = this.f33037a.b();
                if (b10 != null) {
                    b10.setVisibility(8);
                    return;
                }
                return;
            }
            View b11 = this.f33037a.b();
            if (b11 != null) {
                b11.setVisibility(0);
            }
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016J\u0018\u0010\n\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\bH\u0016¨\u0006\u000b"}, d2 = {"com/sumsub/sns/camera/a$d", "Lcom/google/android/material/bottomsheet/BottomSheetBehavior$BottomSheetCallback;", "Landroid/view/View;", "bottomSheet", "", "slideOffset", "", "onSlide", "", "newState", "onStateChanged", "idensic-mobile-sdk-internal_release"}, k = 1, mv = {1, 7, 1})
    public static final class d extends BottomSheetBehavior.BottomSheetCallback {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ a<VM> f33038a;

        d(a<VM> aVar) {
            this.f33038a = aVar;
        }

        public void onSlide(@NotNull View view, float f10) {
        }

        public void onStateChanged(@NotNull View view, int i10) {
            CharSequence charSequence;
            boolean z10;
            TextView d10 = this.f33038a.d();
            if (d10 != null) {
                charSequence = d10.getText();
            } else {
                charSequence = null;
            }
            if (charSequence == null || charSequence.length() == 0) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (!z10) {
                if (i10 == 3) {
                    com.sumsub.sns.core.analytics.c.e(this.f33038a.getAnalyticsDelegate(), Screen.CameraScreen, (Map) null, 2, (Object) null);
                    TextView c10 = this.f33038a.c();
                    if (c10 != null) {
                        c10.setVisibility(4);
                    }
                    TextView d11 = this.f33038a.d();
                    if (d11 != null) {
                        d11.setVisibility(0);
                    }
                    SNSEventHandler eventHandler = b0.f33428a.getEventHandler();
                    if (eventHandler != null) {
                        eventHandler.onEvent(SNSEvent.ShowMoreGuidance.INSTANCE);
                    }
                } else if (i10 == 4) {
                    com.sumsub.sns.core.analytics.c.d(this.f33038a.getAnalyticsDelegate(), Screen.CameraScreen, (Map) null, 2, (Object) null);
                    TextView c11 = this.f33038a.c();
                    if (c11 != null) {
                        c11.setVisibility(0);
                    }
                    TextView d12 = this.f33038a.d();
                    if (d12 != null) {
                        d12.setVisibility(4);
                    }
                }
            }
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\b\b\u0000\u0010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lcom/sumsub/sns/camera/d;", "VM", "", "a", "()V"}, k = 3, mv = {1, 7, 1})
    static final class e extends t implements Function0<Unit> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ a<VM> f33039a;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        e(a<VM> aVar) {
            super(0);
            this.f33039a = aVar;
        }

        public final void a() {
            a.b(this.f33039a).h();
        }

        public /* bridge */ /* synthetic */ Object invoke() {
            a();
            return Unit.f39065a;
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\u0006"}, d2 = {"com/sumsub/sns/camera/a$f", "Lcom/sumsub/sns/core/domain/camera/a;", "Ljava/io/File;", "file", "", "b", "idensic-mobile-sdk-internal_release"}, k = 1, mv = {1, 7, 1})
    public static final class f implements com.sumsub.sns.core.domain.camera.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ a<VM> f33040a;

        f(a<VM> aVar) {
            this.f33040a = aVar;
        }

        public /* synthetic */ void a() {
            kh.e.a(this);
        }

        public /* synthetic */ void a(v1 v1Var, com.sumsub.sns.core.domain.camera.b bVar) {
            kh.e.b(this, v1Var, bVar);
        }

        public /* synthetic */ void a(File file) {
            kh.e.c(this, file);
        }

        public /* synthetic */ void a(Exception exc) {
            kh.e.d(this, exc);
        }

        public void b(@NotNull File file) {
            a.b(this.f33040a).a(file);
        }
    }

    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    /* synthetic */ class g extends kotlin.jvm.internal.a implements Function0<Unit> {
        g(Object obj) {
            super(0, obj, a.class, "finish", "finish(Lcom/sumsub/sns/core/common/FinishReason;Ljava/lang/Object;Ljava/lang/Long;)V", 0);
        }

        public /* bridge */ /* synthetic */ Object invoke() {
            a();
            return Unit.f39065a;
        }

        public final void a() {
            BaseFragment.finish$default((a) this.receiver, (o) null, (Object) null, (Long) null, 7, (Object) null);
        }
    }

    public static final /* synthetic */ d b(a aVar) {
        return (d) aVar.getViewModel();
    }

    /* access modifiers changed from: private */
    public static final void c(a aVar, View view) {
        ((d) aVar.getViewModel()).i();
    }

    private final Map<String, Object> h() {
        Context context = getContext();
        if (context == null) {
            return n0.i();
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put(PermissionPayload.CAMERA_PERMISSION.toString(), Boolean.valueOf(i.a(context, "android.permission.CAMERA")));
        return linkedHashMap;
    }

    private final void o() {
        BottomSheetBehavior<View> bottomSheetBehavior;
        View g10 = g();
        if (g10 != null) {
            bottomSheetBehavior = BottomSheetBehavior.from(g10);
        } else {
            bottomSheetBehavior = null;
        }
        this.f33030a = bottomSheetBehavior;
        View b10 = b();
        if (b10 != null) {
            b10.setOnClickListener(new zg.d(this));
            b10.setAlpha(0.0f);
        }
        BottomSheetBehavior<View> bottomSheetBehavior2 = this.f33030a;
        if (bottomSheetBehavior2 != null) {
            bottomSheetBehavior2.addBottomSheetCallback(new c(this));
        }
    }

    /* access modifiers changed from: protected */
    public abstract View b();

    /* access modifiers changed from: protected */
    public abstract TextView c();

    /* access modifiers changed from: protected */
    public abstract TextView d();

    /* access modifiers changed from: protected */
    public abstract TextView f();

    /* access modifiers changed from: protected */
    public abstract View g();

    @NotNull
    public Map<String, Object> getAppearPayload() {
        return h();
    }

    @NotNull
    public Map<String, Object> getCancelPayload() {
        return h();
    }

    @NotNull
    public Map<String, Object> getClosePayload() {
        return h();
    }

    @NotNull
    public Map<String, Object> getOpenPayload() {
        return h();
    }

    /* access modifiers changed from: protected */
    public void handleEvent(@NotNull SNSViewModel.SNSViewModelEvent sNSViewModelEvent) {
        m mVar;
        if (sNSViewModelEvent instanceof SNSViewModel.ShowPermissionDialog) {
            a((SNSViewModel.ShowPermissionDialog) sNSViewModelEvent);
        } else if (sNSViewModelEvent instanceof d.a.C0519a) {
            CameraX cameraX = this.f33032c;
            if (cameraX != null) {
                CameraX.a(cameraX, (File) null, 1, (Object) null);
            }
        } else if (sNSViewModelEvent instanceof SNSViewModel.FinishEvent) {
            Object payload = ((SNSViewModel.FinishEvent) sNSViewModelEvent).getPayload();
            if (payload instanceof m) {
                mVar = (m) payload;
            } else {
                mVar = null;
            }
            if (mVar == null || mVar.m()) {
                BaseFragment.finish$default(this, (o) null, (Object) null, (Long) null, 7, (Object) null);
                return;
            }
            Bundle bundle = new Bundle();
            bundle.putParcelable("DOCUMENT_RESULT", mVar);
            Unit unit = Unit.f39065a;
            BaseFragment.finishWithResult$default(this, 0, bundle, 1, (Object) null);
        } else {
            super.handleEvent(sNSViewModelEvent);
        }
    }

    /* access modifiers changed from: protected */
    public abstract PreviewView i();

    public boolean isTransparentStatusBar() {
        return com.sumsub.ff.a.f32415a.f().g();
    }

    /* access modifiers changed from: protected */
    public abstract View j();

    public abstract boolean l();

    /* access modifiers changed from: protected */
    public abstract View m();

    /* access modifiers changed from: protected */
    public abstract SNSToolbarView n();

    public void onDestroyView() {
        super.onDestroyView();
        this.f33030a = null;
        CameraX cameraX = this.f33032c;
        if (cameraX != null) {
            cameraX.d();
        }
        this.f33032c = null;
    }

    public boolean onFinishCalled(@NotNull o oVar) {
        BottomSheetBehavior<View> bottomSheetBehavior = this.f33030a;
        if (bottomSheetBehavior == null || bottomSheetBehavior.getState() != 3) {
            return super.onFinishCalled(oVar);
        }
        bottomSheetBehavior.setState(4);
        return false;
    }

    public void onStart() {
        androidx.activity.result.c<String[]> cVar;
        super.onStart();
        if (androidx.core.content.a.checkSelfPermission(requireContext(), "android.permission.CAMERA") == -1 && (cVar = this.f33034e) != null) {
            cVar.a(new String[]{"android.permission.CAMERA"});
        }
    }

    public void onStop() {
        androidx.appcompat.app.c cVar = this.f33031b;
        if (cVar != null) {
            cVar.dismiss();
        }
        this.f33031b = null;
        super.onStop();
    }

    public void onViewCreated(@NotNull View view, Bundle bundle) {
        ImageView imageView;
        Integer color;
        super.onViewCreated(view, bundle);
        SNSToolbarView n10 = n();
        if (n10 != null) {
            n10.setOnCloseButtonClickListener(new zg.a(this));
            n10.setOnOptionButtonClickListener(new zg.b(this));
            n10.setOptionButtonDrawable(b0.f33428a.getIconHandler().onResolveIcon(requireContext(), SNSIconHandler.SNSCommonIcons.TORCH_OFF.getImageName()));
            ThemeHelper themeHelper = ThemeHelper.INSTANCE;
            SNSColorElement sNSColorElement = SNSColorElement.CAMERA_CONTENT;
            com.sumsub.sns.core.theme.d customTheme = themeHelper.getCustomTheme();
            if (!(customTheme == null || (color = themeHelper.getColor(customTheme, sNSColorElement, themeHelper.isDarkTheme(n10))) == null)) {
                n10.setIconTintList(ColorStateList.valueOf(color.intValue()));
            }
        }
        View m10 = m();
        if (m10 != null) {
            k.a(m10, (Function0<Unit>) new e(this));
            if (m10 instanceof ImageView) {
                imageView = (ImageView) m10;
            } else {
                imageView = null;
            }
            if (imageView != null) {
                imageView.setImageDrawable(b0.f33428a.getIconHandler().onResolveIcon(requireContext(), SNSIconHandler.SNSCommonIcons.TAKE_PHOTO.getImageName()));
            }
        }
        o();
        this.f33034e = registerForActivityResult(new b0.f(), new zg.c(this));
    }

    /* access modifiers changed from: protected */
    public void onViewReady(Bundle bundle) {
        v vVar;
        super.onViewReady(bundle);
        CameraX.Mode mode = CameraX.Mode.PHOTO;
        if (p()) {
            vVar = v.f2784b;
        } else {
            vVar = v.f2785c;
        }
        CameraX cameraX = new CameraX(mode, vVar, new f(this));
        this.f33032c = cameraX;
        cameraX.a(getViewLifecycleOwner(), i());
        SNSToolbarView n10 = n();
        if (n10 != null) {
            n10.setOptionButtonVisible(l());
        }
    }

    public abstract boolean p();

    /* access modifiers changed from: protected */
    public void updateShowProgress(boolean z10) {
        int i10;
        View j10 = j();
        if (j10 != null) {
            if (!z10) {
                i10 = 4;
            } else {
                i10 = 0;
            }
            j10.setVisibility(i10);
        }
    }

    /* access modifiers changed from: private */
    public static final void a(a aVar, Map map) {
        aVar.a((Map<String, Boolean>) map);
    }

    /* access modifiers changed from: private */
    public static final void b(a aVar, View view) {
        BaseFragment.finish$default(aVar, (o) null, (Object) null, (Long) null, 7, (Object) null);
    }

    /* access modifiers changed from: protected */
    /* renamed from: a */
    public void handleState(@NotNull d.b bVar, Bundle bundle) {
        String str;
        boolean e10 = bVar.e();
        PreviewView i10 = i();
        if (i10 != null) {
            i10.setVisibility(bVar.g() ? 0 : 8);
        }
        CameraX cameraX = this.f33032c;
        if (cameraX != null) {
            cameraX.a(bVar.e());
        }
        SNSIconHandler iconHandler = b0.f33428a.getIconHandler();
        Context requireContext = requireContext();
        if (!e10) {
            str = SNSIconHandler.SNSCommonIcons.TORCH_OFF.getImageName();
        } else {
            str = SNSIconHandler.SNSCommonIcons.TORCH_ON.getImageName();
        }
        Drawable onResolveIcon = iconHandler.onResolveIcon(requireContext, str);
        SNSToolbarView n10 = n();
        if (n10 != null) {
            n10.setOptionButtonDrawable(onResolveIcon);
        }
        View m10 = m();
        if (m10 != null) {
            m10.setEnabled(bVar.h());
        }
        if (!Intrinsics.a(this.f33033d, bVar.f())) {
            SNSHelperViewState f10 = bVar.f();
            if (f10 instanceof SNSHelperViewState.Intro) {
                a(((SNSHelperViewState.Intro) bVar.f()).getIntro(), ((SNSHelperViewState.Intro) bVar.f()).getCountryCode());
            } else if (f10 instanceof SNSHelperViewState.BriefDetails) {
                a(((SNSHelperViewState.BriefDetails) bVar.f()).getTitle(), ((SNSHelperViewState.BriefDetails) bVar.f()).getBrief(), ((SNSHelperViewState.BriefDetails) bVar.f()).getDetails(), ((SNSHelperViewState.BriefDetails) bVar.f()).getStepInfo(), ((SNSHelperViewState.BriefDetails) bVar.f()).getCountryCode());
            } else {
                boolean z10 = f10 instanceof SNSHelperViewState.InvalidValue;
            }
            this.f33033d = bVar.f();
        }
    }

    /* access modifiers changed from: private */
    public static final void a(a aVar, View view) {
        BottomSheetBehavior<View> bottomSheetBehavior = aVar.f33030a;
        if (bottomSheetBehavior != null && bottomSheetBehavior.getState() == 3) {
            bottomSheetBehavior.setState(4);
        }
    }

    private final boolean a(SNSStepInfo sNSStepInfo, String str) {
        SNSInstructionsViewHandler instructionsViewHandler = b0.f33428a.getInstructionsViewHandler();
        ViewGroup viewGroup = null;
        View onVerificationStep = instructionsViewHandler != null ? instructionsViewHandler.onVerificationStep(requireContext(), sNSStepInfo.getStep(), sNSStepInfo.getDocumentType(), sNSStepInfo.getScene(), SNSInstructionsViewHandler.Position.BOTTOMSHEET.getValue(), str) : null;
        if (onVerificationStep == null) {
            return false;
        }
        View view = getView();
        View findViewById = view != null ? view.findViewById(R$id.sns_brief_details) : null;
        if (findViewById != null) {
            findViewById.setVisibility(8);
        }
        View view2 = getView();
        if (view2 != null) {
            viewGroup = (ViewGroup) view2.findViewById(R$id.sns_intro_content);
        }
        if (viewGroup != null) {
            viewGroup.setVisibility(0);
        }
        if (viewGroup != null) {
            viewGroup.removeAllViews();
        }
        if (viewGroup == null) {
            return true;
        }
        viewGroup.addView(onVerificationStep, new ViewGroup.MarginLayoutParams(-1, -2));
        return true;
    }

    private final void a(SNSIntro sNSIntro, String str) {
        View view = getView();
        View findViewById = view != null ? view.findViewById(R$id.sns_brief_details) : null;
        if (findViewById != null) {
            findViewById.setVisibility(8);
        }
        View view2 = getView();
        ViewGroup viewGroup = view2 != null ? (ViewGroup) view2.findViewById(R$id.sns_intro_content) : null;
        if (viewGroup != null) {
            viewGroup.setVisibility(0);
        }
        if (!a(sNSIntro.getStepInfo(), str)) {
            SNSIntroHelper sNSIntroHelper = new SNSIntroHelper(getServiceLocator().n(), sNSIntro);
            if (viewGroup != null) {
                viewGroup.removeAllViews();
            }
            for (View view3 : SNSIntroHelper.getContent$default(sNSIntroHelper, requireContext(), (List) null, 2, (Object) null)) {
                if (viewGroup != null) {
                    ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(-1, -2);
                    marginLayoutParams.bottomMargin = getResources().getDimensionPixelSize(R$dimen.sns_margin_medium);
                    Unit unit = Unit.f39065a;
                    viewGroup.addView(view3, marginLayoutParams);
                }
            }
        }
        a();
    }

    private final void a(CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, SNSStepInfo sNSStepInfo, String str) {
        if (g() != null) {
            if (!a(sNSStepInfo, str)) {
                View view = getView();
                View view2 = null;
                View findViewById = view != null ? view.findViewById(R$id.sns_brief_details) : null;
                if (findViewById != null) {
                    findViewById.setVisibility(0);
                }
                View view3 = getView();
                if (view3 != null) {
                    view2 = view3.findViewById(R$id.sns_intro_content);
                }
                if (view2 != null) {
                    view2.setVisibility(8);
                }
                TextView f10 = f();
                if (f10 != null) {
                    f10.setText(charSequence);
                }
                TextView c10 = c();
                if (c10 != null) {
                    c10.setText(charSequence2);
                }
                TextView d10 = d();
                if (d10 != null) {
                    d10.setText(charSequence3);
                }
                BottomSheetBehavior<View> bottomSheetBehavior = this.f33030a;
                if (bottomSheetBehavior != null) {
                    bottomSheetBehavior.setHideable(false);
                    bottomSheetBehavior.addBottomSheetCallback(new d(this));
                }
            }
            a();
        }
    }

    private final void a() {
        View g10 = g();
        if (g10 != null) {
            k0.a(g10, new b(g10, this));
        }
    }

    private final void a(Map<String, Boolean> map) {
        if (!Intrinsics.a(map.get("android.permission.CAMERA"), Boolean.TRUE)) {
            ((d) getViewModel()).g();
        }
    }

    private final void a(SNSViewModel.ShowPermissionDialog showPermissionDialog) {
        androidx.appcompat.app.c a10 = com.sumsub.sns.core.android.b.a(com.sumsub.sns.core.android.b.f33405a, requireActivity(), showPermissionDialog.getMessage(), showPermissionDialog.getPositiveButton(), showPermissionDialog.getNegativeButton(), new g(this), (Function0) null, 32, (Object) null);
        this.f33031b = a10;
        if (a10 != null) {
            a10.show();
        }
    }

    public Boolean a(int i10, KeyEvent keyEvent) {
        if (i10 != 24 && i10 != 25) {
            return null;
        }
        ((d) getViewModel()).h();
        return Boolean.TRUE;
    }
}
