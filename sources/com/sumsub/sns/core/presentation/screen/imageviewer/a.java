package com.sumsub.sns.core.presentation.screen.imageviewer;

import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.widget.ImageButton;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.s;
import androidx.fragment.app.x0;
import androidx.lifecycle.a1;
import androidx.lifecycle.b1;
import androidx.lifecycle.x0;
import com.google.android.material.transition.platform.MaterialArcMotion;
import com.google.android.material.transition.platform.MaterialContainerTransform;
import com.sumsub.internal.R$id;
import com.sumsub.internal.R$layout;
import com.sumsub.sns.core.analytics.Screen;
import com.sumsub.sns.core.common.LifecycleAwareFindView;
import com.sumsub.sns.core.common.w;
import com.sumsub.sns.core.presentation.BaseFragment;
import com.sumsub.sns.core.presentation.screen.imageviewer.b;
import com.sumsub.sns.core.widget.SNSRotationZoomableImageView;
import java.io.File;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.e0;
import kotlin.jvm.internal.n0;
import kotlin.jvm.internal.t;
import kotlin.reflect.l;
import org.jetbrains.annotations.NotNull;
import sk.m;

@Metadata(bv = {}, d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u000e\u0018\u0000 /2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u0007B\u0007¢\u0006\u0004\b-\u0010.J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\b\u0010\t\u001a\u00020\u0004H\u0014J\u0012\u0010\f\u001a\u00020\u00062\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016J\u0010\u0010\u000e\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\nH\u0016J\u001a\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016J\u001a\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u00022\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0014J\b\u0010\u0013\u001a\u00020\u0006H\u0016R\u001d\u0010\u0017\u001a\u0004\u0018\u00010\u00148BX\u0002¢\u0006\f\n\u0004\b\u0007\u0010\u0015\u001a\u0004\b\u0007\u0010\u0016R\u001d\u0010\u001c\u001a\u0004\u0018\u00010\u00188BX\u0002¢\u0006\f\n\u0004\b\u0019\u0010\u0015\u001a\u0004\b\u001a\u0010\u001bR\u001d\u0010\u001d\u001a\u0004\u0018\u00010\u00188BX\u0002¢\u0006\f\n\u0004\b\u001a\u0010\u0015\u001a\u0004\b\u0019\u0010\u001bR\u001b\u0010!\u001a\u00020\u00038TX\u0002¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b\u001e\u0010 R\u001a\u0010'\u001a\u00020\"8\u0016X\u0004¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&R\u0016\u0010*\u001a\u00020\u00048\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b(\u0010)R\u0016\u0010,\u001a\u00020\u00048\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b+\u0010)¨\u00060"}, d2 = {"Lcom/sumsub/sns/core/presentation/screen/imageviewer/a;", "Lcom/sumsub/sns/core/presentation/BaseFragment;", "Lcom/sumsub/sns/core/presentation/screen/imageviewer/b$b;", "Lcom/sumsub/sns/core/presentation/screen/imageviewer/b;", "", "rotation", "", "a", "(Ljava/lang/Integer;)V", "getLayoutId", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "outState", "onSaveInstanceState", "Landroid/view/View;", "view", "onViewCreated", "state", "onDestroyView", "Lcom/sumsub/sns/core/widget/SNSRotationZoomableImageView;", "Lcom/sumsub/sns/core/common/LifecycleAwareFindView;", "()Lcom/sumsub/sns/core/widget/SNSRotationZoomableImageView;", "imageView", "Landroid/widget/ImageButton;", "b", "c", "()Landroid/widget/ImageButton;", "rotateCw", "rotateCcw", "d", "Lsk/m;", "()Lcom/sumsub/sns/core/presentation/screen/imageviewer/b;", "viewModel", "Lcom/sumsub/sns/core/analytics/Screen;", "e", "Lcom/sumsub/sns/core/analytics/Screen;", "getScreen", "()Lcom/sumsub/sns/core/analytics/Screen;", "screen", "f", "I", "navigationBarColor", "g", "statusBarColor", "<init>", "()V", "h", "idensic-mobile-sdk-internal_release"}, k = 1, mv = {1, 7, 1})
public final class a extends BaseFragment<b.C0583b, b> {
    @NotNull

    /* renamed from: h  reason: collision with root package name */
    public static final C0582a f34589h = new C0582a((DefaultConstructorMarker) null);

    /* renamed from: i  reason: collision with root package name */
    static final /* synthetic */ l<Object>[] f34590i = {n0.j(new e0(a.class, "imageView", "getImageView()Lcom/sumsub/sns/core/widget/SNSRotationZoomableImageView;", 0)), n0.j(new e0(a.class, "rotateCw", "getRotateCw()Landroid/widget/ImageButton;", 0)), n0.j(new e0(a.class, "rotateCcw", "getRotateCcw()Landroid/widget/ImageButton;", 0))};
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final LifecycleAwareFindView f34591a = w.a(this, R$id.image_view);
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final LifecycleAwareFindView f34592b = w.a(this, R$id.sns_rotate_cw);
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final LifecycleAwareFindView f34593c = w.a(this, R$id.sns_rotate_ccw);
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private final m f34594d = x0.c(this, n0.b(b.class), new c(new b(this)), new x0.a(this), new d(this));
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private final Screen f34595e = Screen.ImageViewer;

    /* renamed from: f  reason: collision with root package name */
    private int f34596f;

    /* renamed from: g  reason: collision with root package name */
    private int f34597g;

    @Metadata(bv = {}, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0016\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004R\u0014\u0010\t\u001a\u00020\b8\u0002XT¢\u0006\u0006\n\u0004\b\t\u0010\nR\u0014\u0010\u000b\u001a\u00020\b8\u0006XT¢\u0006\u0006\n\u0004\b\u000b\u0010\nR\u0014\u0010\f\u001a\u00020\b8\u0002XT¢\u0006\u0006\n\u0004\b\f\u0010\nR\u0014\u0010\r\u001a\u00020\b8\u0006XT¢\u0006\u0006\n\u0004\b\r\u0010\n¨\u0006\u0010"}, d2 = {"Lcom/sumsub/sns/core/presentation/screen/imageviewer/a$a;", "", "Ljava/io/File;", "file", "", "rotation", "Lcom/sumsub/sns/core/presentation/screen/imageviewer/a;", "a", "", "ARG_NAV_BAR_COLOR", "Ljava/lang/String;", "ARG_RESULT_ROTATION", "ARG_STATUS_BAR_COLOR", "TAG", "<init>", "()V", "idensic-mobile-sdk-internal_release"}, k = 1, mv = {1, 7, 1})
    /* renamed from: com.sumsub.sns.core.presentation.screen.imageviewer.a$a  reason: collision with other inner class name */
    public static final class C0582a {
        private C0582a() {
        }

        public /* synthetic */ C0582a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final a a(@NotNull File file, int i10) {
            a aVar = new a();
            Bundle bundle = new Bundle();
            bundle.putSerializable("file", file);
            bundle.putInt("rotation", i10);
            aVar.setArguments(bundle);
            return aVar;
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/lifecycle/u0;", "VM", "Landroidx/fragment/app/Fragment;", "a", "()Landroidx/fragment/app/Fragment;"}, k = 3, mv = {1, 7, 1})
    public static final class b extends t implements Function0<Fragment> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Fragment f34598a;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public b(Fragment fragment) {
            super(0);
            this.f34598a = fragment;
        }

        @NotNull
        /* renamed from: a */
        public final Fragment invoke() {
            return this.f34598a;
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/lifecycle/u0;", "VM", "Landroidx/lifecycle/a1;", "a", "()Landroidx/lifecycle/a1;"}, k = 3, mv = {1, 7, 1})
    public static final class c extends t implements Function0<a1> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Function0 f34599a;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public c(Function0 function0) {
            super(0);
            this.f34599a = function0;
        }

        @NotNull
        /* renamed from: a */
        public final a1 invoke() {
            return ((b1) this.f34599a.invoke()).getViewModelStore();
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Landroidx/lifecycle/x0$b;", "a", "()Landroidx/lifecycle/x0$b;"}, k = 3, mv = {1, 7, 1})
    static final class d extends t implements Function0<x0.b> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ a f34600a;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        d(a aVar) {
            super(0);
            this.f34600a = aVar;
        }

        @NotNull
        /* renamed from: a */
        public final x0.b invoke() {
            a aVar = this.f34600a;
            return new c(aVar, aVar.getArguments(), this.f34600a.getServiceLocator());
        }
    }

    private final ImageButton b() {
        return (ImageButton) this.f34593c.a(this, f34590i[2]);
    }

    private final ImageButton c() {
        return (ImageButton) this.f34592b.a(this, f34590i[1]);
    }

    /* access modifiers changed from: protected */
    @NotNull
    /* renamed from: d */
    public b getViewModel() {
        return (b) this.f34594d.getValue();
    }

    /* access modifiers changed from: protected */
    public int getLayoutId() {
        return R$layout.sns_layout_image_viewer;
    }

    @NotNull
    public Screen getScreen() {
        return this.f34595e;
    }

    public void onCreate(Bundle bundle) {
        Window window;
        super.onCreate(bundle);
        if (bundle == null) {
            s activity = getActivity();
            if (!(activity == null || (window = activity.getWindow()) == null)) {
                this.f34597g = window.getStatusBarColor();
                this.f34596f = window.getNavigationBarColor();
            }
        } else {
            this.f34596f = bundle.getInt("nav_bar_color");
            this.f34597g = bundle.getInt("status_bar_color");
        }
        MaterialContainerTransform materialContainerTransform = new MaterialContainerTransform();
        materialContainerTransform.setPathMotion(new MaterialArcMotion());
        setSharedElementEnterTransition(materialContainerTransform);
    }

    public void onDestroyView() {
        Window window;
        super.onDestroyView();
        s activity = getActivity();
        if (activity != null && (window = activity.getWindow()) != null) {
            window.setStatusBarColor(this.f34597g);
            window.setNavigationBarColor(this.f34596f);
        }
    }

    public void onSaveInstanceState(@NotNull Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putInt("nav_bar_color", this.f34596f);
        bundle.putInt("status_bar_color", this.f34597g);
    }

    public void onViewCreated(@NotNull View view, Bundle bundle) {
        Integer num;
        super.onViewCreated(view, bundle);
        view.setBackgroundColor(this.f34597g);
        postponeEnterTransition();
        ImageButton c10 = c();
        if (c10 != null) {
            c10.setOnClickListener(new qh.a(this));
        }
        ImageButton b10 = b();
        if (b10 != null) {
            b10.setOnClickListener(new qh.b(this));
        }
        Bundle arguments = getArguments();
        if (arguments != null) {
            num = Integer.valueOf(arguments.getInt("rotation"));
        } else {
            num = null;
        }
        a(num);
    }

    private final SNSRotationZoomableImageView a() {
        return (SNSRotationZoomableImageView) this.f34591a.a(this, f34590i[0]);
    }

    /* access modifiers changed from: private */
    public static final void b(a aVar, View view) {
        SNSRotationZoomableImageView a10 = aVar.a();
        if (a10 != null) {
            a10.rotateCCW();
        }
        SNSRotationZoomableImageView a11 = aVar.a();
        aVar.a(a11 != null ? Integer.valueOf(a11.getRotation()) : null);
    }

    /* access modifiers changed from: private */
    public static final void a(a aVar, View view) {
        SNSRotationZoomableImageView a10 = aVar.a();
        if (a10 != null) {
            a10.rotateCW();
        }
        SNSRotationZoomableImageView a11 = aVar.a();
        aVar.a(a11 != null ? Integer.valueOf(a11.getRotation()) : null);
    }

    /* access modifiers changed from: protected */
    /* renamed from: a */
    public void handleState(@NotNull b.C0583b bVar, Bundle bundle) {
        SNSRotationZoomableImageView a10 = a();
        if (a10 != null) {
            a10.setImageBitmapWithRotation(bVar.d(), bVar.f());
        }
        startPostponedEnterTransition();
    }

    private final void a(Integer num) {
        if (num != null) {
            num.intValue();
            Bundle bundle = new Bundle();
            bundle.putInt("rotation", num.intValue());
            Unit unit = Unit.f39065a;
            BaseFragment.setResult$default(this, 0, bundle, 1, (Object) null);
        }
    }
}
