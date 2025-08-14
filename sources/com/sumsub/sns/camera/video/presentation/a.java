package com.sumsub.sns.camera.video.presentation;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.View;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.camera.core.v;
import androidx.camera.view.PreviewView;
import androidx.core.content.res.h;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.s;
import androidx.fragment.app.x0;
import androidx.lifecycle.a1;
import androidx.lifecycle.b1;
import androidx.lifecycle.x0;
import b0.f;
import com.google.android.exoplayer2.C;
import com.google.android.material.dialog.MaterialAlertDialogBuilder;
import com.sumsub.internal.R$attr;
import com.sumsub.internal.R$drawable;
import com.sumsub.internal.R$id;
import com.sumsub.internal.R$layout;
import com.sumsub.sns.camera.video.presentation.SNSVideoSelfieViewModel;
import com.sumsub.sns.core.analytics.Control;
import com.sumsub.sns.core.analytics.PermissionPayload;
import com.sumsub.sns.core.analytics.Screen;
import com.sumsub.sns.core.common.LifecycleAwareFindView;
import com.sumsub.sns.core.common.i;
import com.sumsub.sns.core.common.o;
import com.sumsub.sns.core.common.w;
import com.sumsub.sns.core.domain.camera.CameraX;
import com.sumsub.sns.core.presentation.BaseFragment;
import com.sumsub.sns.core.presentation.SNSAnalyticsScreenMapper;
import com.sumsub.sns.core.presentation.base.SNSViewModel;
import com.sumsub.sns.core.presentation.helper.ThemeHelper;
import com.sumsub.sns.core.theme.SNSColorElement;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.e0;
import kotlin.jvm.internal.n0;
import kotlin.jvm.internal.s0;
import kotlin.jvm.internal.t;
import kotlin.reflect.l;
import org.jetbrains.annotations.NotNull;
import sk.m;

@Metadata(bv = {}, d1 = {"\u0000\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u000e\u0018\u0000 _2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\bB\u0007¢\u0006\u0004\b]\u0010^J\u0018\u0010\b\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002J\u0012\u0010\b\u001a\u00020\n2\b\b\u0001\u0010\t\u001a\u00020\u0006H\u0002J\u0012\u0010\f\u001a\u00020\n2\b\b\u0001\u0010\u000b\u001a\u00020\u0006H\u0002J\u001c\u0010\b\u001a\u00020\n2\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f0\rH\u0002J\u001d\u0010\b\u001a\u00020\u000f2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0011H\u0002¢\u0006\u0004\b\b\u0010\u0013J\b\u0010\u0014\u001a\u00020\nH\u0002J\b\u0010\u0015\u001a\u00020\nH\u0002J\b\u0010\u0016\u001a\u00020\u0006H\u0014J\u001a\u0010\u001b\u001a\u00020\n2\u0006\u0010\u0018\u001a\u00020\u00172\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0016J\u0012\u0010\u001c\u001a\u00020\n2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0014J\b\u0010\u001d\u001a\u00020\nH\u0016J\b\u0010\u001e\u001a\u00020\nH\u0016J\u001a\u0010\b\u001a\u00020\n2\u0006\u0010\u001f\u001a\u00020\u00022\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0014J\u0010\u0010\"\u001a\u00020\n2\u0006\u0010!\u001a\u00020 H\u0014J\b\u0010#\u001a\u00020\nH\u0016R\u001b\u0010'\u001a\u00020\u00038TX\u0002¢\u0006\f\n\u0004\b\b\u0010$\u001a\u0004\b%\u0010&R\u001a\u0010,\u001a\u00020(8\u0016X\u0004¢\u0006\f\n\u0004\b\f\u0010)\u001a\u0004\b*\u0010+R\u001d\u00102\u001a\u0004\u0018\u00010-8BX\u0002¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b0\u00101R\u001d\u00105\u001a\u0004\u0018\u0001038BX\u0002¢\u0006\f\n\u0004\b0\u0010/\u001a\u0004\b\b\u00104R\u001d\u0010:\u001a\u0004\u0018\u0001068BX\u0002¢\u0006\f\n\u0004\b7\u0010/\u001a\u0004\b8\u00109R\u001d\u0010<\u001a\u0004\u0018\u00010\u00178BX\u0002¢\u0006\f\n\u0004\b8\u0010/\u001a\u0004\b7\u0010;R\u001d\u0010>\u001a\u0004\u0018\u00010\u00178BX\u0002¢\u0006\f\n\u0004\b=\u0010/\u001a\u0004\b\f\u0010;R\u001d\u0010A\u001a\u0004\u0018\u0001068BX\u0002¢\u0006\f\n\u0004\b?\u0010/\u001a\u0004\b@\u00109R\u001d\u0010B\u001a\u0004\u0018\u0001068BX\u0002¢\u0006\f\n\u0004\b@\u0010/\u001a\u0004\b=\u00109R\u001d\u0010C\u001a\u0004\u0018\u0001068BX\u0002¢\u0006\f\n\u0004\b%\u0010/\u001a\u0004\b?\u00109R\u0018\u0010F\u001a\u0004\u0018\u00010D8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010ER\u0018\u0010I\u001a\u0004\u0018\u00010G8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010HR\u0014\u0010M\u001a\u00020J8\u0002X\u0004¢\u0006\u0006\n\u0004\bK\u0010LR$\u0010Q\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\u0011\u0018\u00010N8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bO\u0010PR \u0010T\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020R0\r8BX\u0004¢\u0006\u0006\u001a\u0004\b.\u0010SR \u0010V\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020R0\r8VX\u0004¢\u0006\u0006\u001a\u0004\bU\u0010SR \u0010X\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020R0\r8VX\u0004¢\u0006\u0006\u001a\u0004\bW\u0010SR \u0010Z\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020R0\r8VX\u0004¢\u0006\u0006\u001a\u0004\bY\u0010SR \u0010\\\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020R0\r8VX\u0004¢\u0006\u0006\u001a\u0004\b[\u0010S¨\u0006`"}, d2 = {"Lcom/sumsub/sns/camera/video/presentation/a;", "Lcom/sumsub/sns/core/presentation/BaseFragment;", "Lcom/sumsub/sns/camera/video/presentation/SNSVideoSelfieViewModel$d;", "Lcom/sumsub/sns/camera/video/presentation/SNSVideoSelfieViewModel;", "Landroid/content/Context;", "context", "", "colorAttr", "a", "drawableRes", "", "color", "b", "", "", "", "grantResults", "", "permissions", "([Ljava/lang/String;)Z", "l", "k", "getLayoutId", "Landroid/view/View;", "view", "Landroid/os/Bundle;", "savedInstanceState", "onViewCreated", "onViewReady", "onStart", "onDestroyView", "state", "Lcom/sumsub/sns/core/presentation/base/SNSViewModel$SNSViewModelEvent;", "event", "handleEvent", "onStop", "Lsk/m;", "j", "()Lcom/sumsub/sns/camera/video/presentation/SNSVideoSelfieViewModel;", "viewModel", "Lcom/sumsub/sns/core/analytics/Screen;", "Lcom/sumsub/sns/core/analytics/Screen;", "getScreen", "()Lcom/sumsub/sns/core/analytics/Screen;", "screen", "Landroidx/camera/view/PreviewView;", "c", "Lcom/sumsub/sns/core/common/LifecycleAwareFindView;", "d", "()Landroidx/camera/view/PreviewView;", "previewView", "Landroid/widget/ProgressBar;", "()Landroid/widget/ProgressBar;", "circleProgressView", "Landroid/widget/TextView;", "e", "f", "()Landroid/widget/TextView;", "tvCounter", "()Landroid/view/View;", "stopView", "g", "doneView", "h", "i", "tvText", "tvDescription1", "tvDescription2", "Landroidx/appcompat/app/c;", "Landroidx/appcompat/app/c;", "lackOfCameraDialog", "Lcom/sumsub/sns/camera/video/presentation/SNSVideoSelfieViewModel$State;", "Lcom/sumsub/sns/camera/video/presentation/SNSVideoSelfieViewModel$State;", "lastState", "Lcom/sumsub/sns/core/domain/camera/CameraX;", "m", "Lcom/sumsub/sns/core/domain/camera/CameraX;", "cameraX", "Landroidx/activity/result/c;", "n", "Landroidx/activity/result/c;", "permissionLauncher", "", "()Ljava/util/Map;", "permissionsPayload", "getOpenPayload", "openPayload", "getCancelPayload", "cancelPayload", "getClosePayload", "closePayload", "getAppearPayload", "appearPayload", "<init>", "()V", "o", "idensic-mobile-sdk-internal_release"}, k = 1, mv = {1, 7, 1})
public final class a extends BaseFragment<SNSVideoSelfieViewModel.d, SNSVideoSelfieViewModel> {
    @NotNull

    /* renamed from: o  reason: collision with root package name */
    public static final C0531a f33280o = new C0531a((DefaultConstructorMarker) null);

    /* renamed from: p  reason: collision with root package name */
    static final /* synthetic */ l<Object>[] f33281p = {n0.j(new e0(a.class, "previewView", "getPreviewView()Landroidx/camera/view/PreviewView;", 0)), n0.j(new e0(a.class, "circleProgressView", "getCircleProgressView()Landroid/widget/ProgressBar;", 0)), n0.j(new e0(a.class, "tvCounter", "getTvCounter()Landroid/widget/TextView;", 0)), n0.j(new e0(a.class, "stopView", "getStopView()Landroid/view/View;", 0)), n0.j(new e0(a.class, "doneView", "getDoneView()Landroid/view/View;", 0)), n0.j(new e0(a.class, "tvText", "getTvText()Landroid/widget/TextView;", 0)), n0.j(new e0(a.class, "tvDescription1", "getTvDescription1()Landroid/widget/TextView;", 0)), n0.j(new e0(a.class, "tvDescription2", "getTvDescription2()Landroid/widget/TextView;", 0))};
    @NotNull

    /* renamed from: u  reason: collision with root package name */
    private static final String[] f33282u = {"android.permission.CAMERA", "android.permission.RECORD_AUDIO"};
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final m f33283a = x0.c(this, n0.b(SNSVideoSelfieViewModel.class), new d(new c(this)), new x0.a(this), new e(this));
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final Screen f33284b = SNSAnalyticsScreenMapper.INSTANCE.getScreenByFragment(this);
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final LifecycleAwareFindView f33285c = w.a(this, R$id.sns_camera);
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private final LifecycleAwareFindView f33286d = w.a(this, R$id.sns_video_circle_progress);
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private final LifecycleAwareFindView f33287e = w.a(this, R$id.sns_counter);
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    private final LifecycleAwareFindView f33288f = w.a(this, R$id.sns_stop);
    @NotNull

    /* renamed from: g  reason: collision with root package name */
    private final LifecycleAwareFindView f33289g = w.a(this, R$id.sns_done);
    @NotNull

    /* renamed from: h  reason: collision with root package name */
    private final LifecycleAwareFindView f33290h = w.a(this, R$id.sns_text);
    @NotNull

    /* renamed from: i  reason: collision with root package name */
    private final LifecycleAwareFindView f33291i = w.a(this, R$id.sns_description_1);
    @NotNull

    /* renamed from: j  reason: collision with root package name */
    private final LifecycleAwareFindView f33292j = w.a(this, R$id.sns_description_2);

    /* renamed from: k  reason: collision with root package name */
    private androidx.appcompat.app.c f33293k;

    /* renamed from: l  reason: collision with root package name */
    private SNSVideoSelfieViewModel.State f33294l;
    @NotNull

    /* renamed from: m  reason: collision with root package name */
    private final CameraX f33295m = new CameraX(CameraX.Mode.VIDEO, v.f2784b, (com.sumsub.sns.core.domain.camera.a) null, 4, (DefaultConstructorMarker) null);

    /* renamed from: n  reason: collision with root package name */
    private androidx.activity.result.c<String[]> f33296n;

    @Metadata(bv = {}, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0011\n\u0002\b\u0005\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0016\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002R\u0014\u0010\u0007\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0007\u0010\bR\u0014\u0010\t\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\t\u0010\bR\u0014\u0010\n\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\n\u0010\bR\u0014\u0010\u000b\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u000b\u0010\bR\u001a\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00020\f8\u0002X\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000e¨\u0006\u0011"}, d2 = {"Lcom/sumsub/sns/camera/video/presentation/a$a;", "", "", "idDocSetType", "type", "Lcom/sumsub/sns/camera/video/presentation/a;", "a", "EXTRA_FILE", "Ljava/lang/String;", "EXTRA_ID_DOC_SET_TYPE", "EXTRA_PHRASE", "EXTRA_TYPE", "", "REQUIRED_PERMISSIONS", "[Ljava/lang/String;", "<init>", "()V", "idensic-mobile-sdk-internal_release"}, k = 1, mv = {1, 7, 1})
    /* renamed from: com.sumsub.sns.camera.video.presentation.a$a  reason: collision with other inner class name */
    public static final class C0531a {
        private C0531a() {
        }

        public /* synthetic */ C0531a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final a a(@NotNull String str, @NotNull String str2) {
            a aVar = new a();
            Bundle bundle = new Bundle();
            bundle.putString("EXTRA_ID_DOC_SET_TYPE", str);
            bundle.putString("EXTRA_TYPE", str2);
            aVar.setArguments(bundle);
            return aVar;
        }
    }

    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public /* synthetic */ class b {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f33297a;

        static {
            int[] iArr = new int[SNSVideoSelfieViewModel.State.values().length];
            iArr[SNSVideoSelfieViewModel.State.Countdown.ordinal()] = 1;
            iArr[SNSVideoSelfieViewModel.State.Recording.ordinal()] = 2;
            iArr[SNSVideoSelfieViewModel.State.Done.ordinal()] = 3;
            f33297a = iArr;
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/lifecycle/u0;", "VM", "Landroidx/fragment/app/Fragment;", "a", "()Landroidx/fragment/app/Fragment;"}, k = 3, mv = {1, 7, 1})
    public static final class c extends t implements Function0<Fragment> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Fragment f33298a;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public c(Fragment fragment) {
            super(0);
            this.f33298a = fragment;
        }

        @NotNull
        /* renamed from: a */
        public final Fragment invoke() {
            return this.f33298a;
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/lifecycle/u0;", "VM", "Landroidx/lifecycle/a1;", "a", "()Landroidx/lifecycle/a1;"}, k = 3, mv = {1, 7, 1})
    public static final class d extends t implements Function0<a1> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Function0 f33299a;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public d(Function0 function0) {
            super(0);
            this.f33299a = function0;
        }

        @NotNull
        /* renamed from: a */
        public final a1 invoke() {
            return ((b1) this.f33299a.invoke()).getViewModelStore();
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Landroidx/lifecycle/x0$b;", "a", "()Landroidx/lifecycle/x0$b;"}, k = 3, mv = {1, 7, 1})
    static final class e extends t implements Function0<x0.b> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ a f33300a;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        e(a aVar) {
            super(0);
            this.f33300a = aVar;
        }

        @NotNull
        /* renamed from: a */
        public final x0.b invoke() {
            a aVar = this.f33300a;
            return new b(aVar, aVar.getServiceLocator(), this.f33300a.getArguments());
        }
    }

    private final View b() {
        return this.f33289g.a(this, f33281p[4]);
    }

    private final Map<String, Object> c() {
        Context context = getContext();
        if (context == null) {
            return n0.i();
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put(PermissionPayload.MICROPHONE_PERMISSION.toString(), Boolean.valueOf(i.a(context, "android.permission.RECORD_AUDIO")));
        linkedHashMap.put(PermissionPayload.CAMERA_PERMISSION.toString(), Boolean.valueOf(i.a(context, "android.permission.CAMERA")));
        return linkedHashMap;
    }

    private final PreviewView d() {
        return (PreviewView) this.f33285c.a(this, f33281p[0]);
    }

    private final View e() {
        return this.f33288f.a(this, f33281p[3]);
    }

    private final TextView f() {
        return (TextView) this.f33287e.a(this, f33281p[2]);
    }

    private final TextView g() {
        return (TextView) this.f33291i.a(this, f33281p[6]);
    }

    private final TextView h() {
        return (TextView) this.f33292j.a(this, f33281p[7]);
    }

    private final TextView i() {
        return (TextView) this.f33290h.a(this, f33281p[5]);
    }

    private final void k() {
        this.f33295m.a(getViewLifecycleOwner(), d());
        this.f33295m.a(this.f33295m.c().e());
    }

    private final void l() {
        SNSVideoSelfieViewModel.e d10;
        if (this.f33293k == null && isPrepared() && (d10 = ((SNSVideoSelfieViewModel.d) getViewModel().currentState()).d()) != null) {
            androidx.appcompat.app.c create = new MaterialAlertDialogBuilder(requireContext()).setMessage(d10.i()).setPositiveButton(d10.k(), (DialogInterface.OnClickListener) new bh.b(this)).setOnCancelListener((DialogInterface.OnCancelListener) new bh.c(this)).setNeutralButton(d10.j(), (DialogInterface.OnClickListener) new bh.d(this)).create();
            this.f33293k = create;
            if (create != null) {
                create.show();
            }
        }
    }

    @NotNull
    public Map<String, Object> getAppearPayload() {
        return c();
    }

    @NotNull
    public Map<String, Object> getCancelPayload() {
        return c();
    }

    @NotNull
    public Map<String, Object> getClosePayload() {
        return c();
    }

    /* access modifiers changed from: protected */
    public int getLayoutId() {
        return R$layout.sns_fragment_video_selfie;
    }

    @NotNull
    public Map<String, Object> getOpenPayload() {
        return c();
    }

    @NotNull
    public Screen getScreen() {
        return this.f33284b;
    }

    /* access modifiers changed from: protected */
    public void handleEvent(@NotNull SNSViewModel.SNSViewModelEvent sNSViewModelEvent) {
        ProgressBar a10;
        if (sNSViewModelEvent instanceof SNSVideoSelfieViewModel.b.C0529b) {
            this.f33295m.b(((SNSVideoSelfieViewModel.b.C0529b) sNSViewModelEvent).b());
        } else if (sNSViewModelEvent instanceof SNSVideoSelfieViewModel.b.c) {
            this.f33295m.e();
        } else if (sNSViewModelEvent instanceof SNSVideoSelfieViewModel.b.a) {
            Bundle bundle = new Bundle();
            SNSVideoSelfieViewModel.b.a aVar = (SNSVideoSelfieViewModel.b.a) sNSViewModelEvent;
            bundle.putString("EXTRA_FILE", aVar.b().c().getAbsolutePath());
            bundle.putString("EXTRA_PHRASE", aVar.b().d());
            Unit unit = Unit.f39065a;
            BaseFragment.finishWithResult$default(this, 0, bundle, 1, (Object) null);
        } else if (sNSViewModelEvent instanceof SNSVideoSelfieViewModel.b.d.C0530b) {
            SNSVideoSelfieViewModel.b.d.C0530b bVar = (SNSVideoSelfieViewModel.b.d.C0530b) sNSViewModelEvent;
            int i10 = b.f33297a[bVar.a().ordinal()];
            if (i10 == 1) {
                ProgressBar a11 = a();
                if (a11 != null) {
                    a11.setProgress((int) (((C.DEFAULT_MAX_SEEK_TO_PREVIOUS_POSITION_MS - bVar.b()) * ((long) 100)) / C.DEFAULT_MAX_SEEK_TO_PREVIOUS_POSITION_MS));
                }
                TextView f10 = f();
                if (f10 != null) {
                    s0 s0Var = s0.f39155a;
                    f10.setText(String.format(TimeModel.NUMBER_FORMAT, Arrays.copyOf(new Object[]{Long.valueOf((bVar.b() / 1000) + 1)}, 1)));
                }
            } else if (i10 == 2 && (a10 = a()) != null) {
                a10.setProgress((int) (((6600 - bVar.b()) * ((long) 100)) / 6600));
            }
        } else if (sNSViewModelEvent instanceof SNSVideoSelfieViewModel.b.d.a) {
            if (b.f33297a[((SNSVideoSelfieViewModel.b.d.a) sNSViewModelEvent).a().ordinal()] == 2) {
                getViewModel().e();
                ProgressBar a12 = a();
                if (a12 != null) {
                    a12.setProgress(0);
                }
            }
        } else {
            super.handleEvent(sNSViewModelEvent);
        }
    }

    /* access modifiers changed from: protected */
    @NotNull
    /* renamed from: j */
    public SNSVideoSelfieViewModel getViewModel() {
        return (SNSVideoSelfieViewModel) this.f33283a.getValue();
    }

    public void onDestroyView() {
        super.onDestroyView();
        this.f33295m.d();
    }

    public void onStart() {
        super.onStart();
        String[] strArr = f33282u;
        if (!a(strArr)) {
            androidx.activity.result.c<String[]> cVar = this.f33296n;
            if (cVar != null) {
                cVar.a(strArr);
                return;
            }
            return;
        }
        getViewModel().f();
    }

    public void onStop() {
        androidx.appcompat.app.c cVar = this.f33293k;
        if (cVar != null) {
            cVar.dismiss();
        }
        this.f33293k = null;
        getViewModel().a();
        this.f33295m.e();
        super.onStop();
    }

    public void onViewCreated(@NotNull View view, Bundle bundle) {
        int i10;
        Drawable background;
        Integer color;
        super.onViewCreated(view, bundle);
        this.f33296n = registerForActivityResult(new f(), new bh.a(this));
        ThemeHelper themeHelper = ThemeHelper.INSTANCE;
        com.sumsub.sns.core.theme.d customTheme = themeHelper.getCustomTheme();
        if (customTheme == null || (color = themeHelper.getColor(customTheme, SNSColorElement.CONTENT_CRITICAL, themeHelper.isDarkTheme(view))) == null) {
            i10 = a(requireContext(), R$attr.sns_colorOnRejected);
        } else {
            i10 = color.intValue();
        }
        View e10 = e();
        if (e10 != null && (background = e10.getBackground()) != null) {
            background.setTint(i10);
        }
    }

    /* access modifiers changed from: protected */
    public void onViewReady(Bundle bundle) {
        String str;
        super.onViewReady(bundle);
        k();
        SNSVideoSelfieViewModel j10 = getViewModel();
        Bundle arguments = getArguments();
        String str2 = null;
        if (arguments != null) {
            str = arguments.getString("EXTRA_ID_DOC_SET_TYPE");
        } else {
            str = null;
        }
        Bundle arguments2 = getArguments();
        if (arguments2 != null) {
            str2 = arguments2.getString("EXTRA_TYPE");
        }
        j10.a(str, str2);
    }

    private final ProgressBar a() {
        return (ProgressBar) this.f33286d.a(this, f33281p[1]);
    }

    private final void b(int i10) {
        ProgressBar a10 = a();
        Drawable indeterminateDrawable = a10 != null ? a10.getIndeterminateDrawable() : null;
        if (indeterminateDrawable != null) {
            indeterminateDrawable.setColorFilter(new PorterDuffColorFilter(i10, PorterDuff.Mode.SRC_IN));
        }
    }

    /* access modifiers changed from: private */
    public static final void a(a aVar, Map map) {
        aVar.a((Map<String, Boolean>) map);
    }

    /* access modifiers changed from: private */
    public static final void b(a aVar, DialogInterface dialogInterface, int i10) {
        dialogInterface.dismiss();
        aVar.f33293k = null;
        BaseFragment.finish$default(aVar, (o) null, (Object) null, (Long) null, 7, (Object) null);
    }

    /* access modifiers changed from: protected */
    /* renamed from: a */
    public void handleState(@NotNull SNSVideoSelfieViewModel.d dVar, Bundle bundle) {
        TextView i10 = i();
        if (i10 != null) {
            i10.setText(dVar.d().l());
        }
        TextView g10 = g();
        if (g10 != null) {
            g10.setText(dVar.d().g());
        }
        TextView h10 = h();
        if (h10 != null) {
            h10.setText(dVar.d().h());
        }
        if (this.f33294l != dVar.c()) {
            this.f33294l = dVar.c();
            SNSVideoSelfieViewModel.State c10 = dVar.c();
            int i11 = c10 == null ? -1 : b.f33297a[c10.ordinal()];
            Drawable drawable = null;
            boolean z10 = false;
            if (i11 == 1) {
                TextView f10 = f();
                if (f10 != null) {
                    f10.setVisibility(0);
                }
                View e10 = e();
                if (e10 != null) {
                    e10.setVisibility(8);
                }
                View b10 = b();
                if (b10 != null) {
                    b10.setVisibility(8);
                }
                a(R$drawable.circular_progress_bar_countdown);
                ThemeHelper themeHelper = ThemeHelper.INSTANCE;
                com.sumsub.sns.core.theme.d customTheme = themeHelper.getCustomTheme();
                if (customTheme != null) {
                    SNSColorElement sNSColorElement = SNSColorElement.CONTENT_WEAK;
                    View view = getView();
                    if (view != null) {
                        z10 = themeHelper.isDarkTheme(view);
                    }
                    Integer color = themeHelper.getColor(customTheme, sNSColorElement, z10);
                    if (color != null) {
                        int intValue = color.intValue();
                        ProgressBar a10 = a();
                        if (a10 != null) {
                            drawable = a10.getProgressDrawable();
                        }
                        if (drawable != null) {
                            drawable.setColorFilter(new PorterDuffColorFilter(intValue, PorterDuff.Mode.SRC_IN));
                        }
                    }
                }
                b(a(requireContext(), R$attr.sns_colorOnProcessing));
            } else if (i11 == 2) {
                TextView f11 = f();
                if (f11 != null) {
                    f11.setVisibility(8);
                }
                View e11 = e();
                if (e11 != null) {
                    e11.setVisibility(0);
                }
                View b11 = b();
                if (b11 != null) {
                    b11.setVisibility(8);
                }
                a(R$drawable.circular_progress_bar_recording);
                ThemeHelper themeHelper2 = ThemeHelper.INSTANCE;
                com.sumsub.sns.core.theme.d customTheme2 = themeHelper2.getCustomTheme();
                if (customTheme2 != null) {
                    SNSColorElement sNSColorElement2 = SNSColorElement.CONTENT_CRITICAL;
                    View view2 = getView();
                    if (view2 != null) {
                        z10 = themeHelper2.isDarkTheme(view2);
                    }
                    Integer color2 = themeHelper2.getColor(customTheme2, sNSColorElement2, z10);
                    if (color2 != null) {
                        int intValue2 = color2.intValue();
                        ProgressBar a11 = a();
                        if (a11 != null) {
                            drawable = a11.getProgressDrawable();
                        }
                        if (drawable != null) {
                            drawable.setColorFilter(new PorterDuffColorFilter(intValue2, PorterDuff.Mode.SRC_IN));
                        }
                    }
                }
                b(a(requireContext(), R$attr.sns_colorOnRejected));
                View e12 = e();
                if (e12 != null) {
                    e12.setOnClickListener(new bh.e(this));
                }
            } else if (i11 == 3) {
                ProgressBar a12 = a();
                if (a12 != null) {
                    a12.setProgress(0);
                }
                TextView f12 = f();
                if (f12 != null) {
                    f12.setVisibility(8);
                }
                View e13 = e();
                if (e13 != null) {
                    e13.setVisibility(8);
                }
                View b12 = b();
                if (b12 != null) {
                    b12.setVisibility(0);
                }
            }
        }
    }

    /* access modifiers changed from: private */
    public static final void a(a aVar, View view) {
        com.sumsub.sns.core.analytics.c.a(aVar.getAnalyticsDelegate(), aVar.getScreen(), Control.DoneButton, (Map) null, 4, (Object) null);
        aVar.getViewModel().e();
        ProgressBar a10 = aVar.a();
        if (a10 != null) {
            a10.setProgress(0);
        }
    }

    private final int a(Context context, int i10) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(new TypedValue().data, new int[]{i10});
        int color = obtainStyledAttributes.getColor(0, 0);
        obtainStyledAttributes.recycle();
        return color;
    }

    private final void a(int i10) {
        ProgressBar a10 = a();
        if (a10 != null) {
            Resources resources = getResources();
            s activity = getActivity();
            a10.setProgressDrawable(h.f(resources, i10, activity != null ? activity.getTheme() : null));
        }
    }

    private final void a(Map<String, Boolean> map) {
        String[] strArr = f33282u;
        int length = strArr.length;
        boolean z10 = false;
        int i10 = 0;
        while (true) {
            if (i10 >= length) {
                z10 = true;
                break;
            } else if (!Intrinsics.a(map.get(strArr[i10]), Boolean.TRUE)) {
                break;
            } else {
                i10++;
            }
        }
        if (z10) {
            getViewModel().f();
        } else {
            l();
        }
    }

    /* access modifiers changed from: private */
    public static final void a(a aVar, DialogInterface dialogInterface) {
        dialogInterface.dismiss();
        aVar.f33293k = null;
        BaseFragment.finish$default(aVar, (o) null, (Object) null, (Long) null, 7, (Object) null);
    }

    /* access modifiers changed from: private */
    public static final void a(a aVar, DialogInterface dialogInterface, int i10) {
        dialogInterface.dismiss();
        aVar.f33293k = null;
        com.sumsub.sns.core.common.h.a((Activity) aVar.requireActivity());
    }

    private final boolean a(String[] strArr) {
        int length = strArr.length;
        int i10 = 0;
        while (true) {
            boolean z10 = true;
            if (i10 >= length) {
                return true;
            }
            if (androidx.core.content.a.checkSelfPermission(requireContext(), strArr[i10]) != 0) {
                z10 = false;
            }
            if (!z10) {
                return false;
            }
            i10++;
        }
    }
}
