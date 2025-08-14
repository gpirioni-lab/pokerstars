package com.sumsub.sns.camera.photo.presentation.document;

import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.camera.view.PreviewView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.x0;
import androidx.lifecycle.a1;
import androidx.lifecycle.b1;
import androidx.lifecycle.x0;
import com.sumsub.internal.R$id;
import com.sumsub.internal.R$layout;
import com.sumsub.sns.core.analytics.Screen;
import com.sumsub.sns.core.common.LifecycleAwareFindView;
import com.sumsub.sns.core.common.w;
import com.sumsub.sns.core.data.model.DocumentType;
import com.sumsub.sns.core.data.model.IdentitySide;
import com.sumsub.sns.core.presentation.SNSAnalyticsScreenMapper;
import com.sumsub.sns.core.widget.SNSToolbarView;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.e0;
import kotlin.jvm.internal.n0;
import kotlin.jvm.internal.t;
import kotlin.reflect.l;
import org.jetbrains.annotations.NotNull;
import sk.m;

@Metadata(bv = {}, d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\r\u0018\u0000 G2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001HB\u0007¢\u0006\u0004\bE\u0010FJ\b\u0010\u0004\u001a\u00020\u0003H\u0014R\u001b\u0010\t\u001a\u00020\u00028TX\u0002¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u001d\u0010\u000f\u001a\u0004\u0018\u00010\n8TX\u0002¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR\u001d\u0010\u0012\u001a\u0004\u0018\u00010\n8TX\u0002¢\u0006\f\n\u0004\b\u0010\u0010\f\u001a\u0004\b\u0011\u0010\u000eR\u001d\u0010\u0014\u001a\u0004\u0018\u00010\n8TX\u0002¢\u0006\f\n\u0004\b\u0013\u0010\f\u001a\u0004\b\u000b\u0010\u000eR\u001d\u0010\u0019\u001a\u0004\u0018\u00010\u00158TX\u0002¢\u0006\f\n\u0004\b\u0016\u0010\f\u001a\u0004\b\u0017\u0010\u0018R\u001d\u0010\u001b\u001a\u0004\u0018\u00010\n8TX\u0002¢\u0006\f\n\u0004\b\u0007\u0010\f\u001a\u0004\b\u001a\u0010\u000eR\u001d\u0010\u001f\u001a\u0004\u0018\u00010\u001c8TX\u0002¢\u0006\f\n\u0004\b\u001d\u0010\f\u001a\u0004\b\u0016\u0010\u001eR\u001d\u0010$\u001a\u0004\u0018\u00010 8TX\u0002¢\u0006\f\n\u0004\b!\u0010\f\u001a\u0004\b\"\u0010#R\u001d\u0010'\u001a\u0004\u0018\u00010 8TX\u0002¢\u0006\f\n\u0004\b%\u0010\f\u001a\u0004\b&\u0010#R\u001d\u0010*\u001a\u0004\u0018\u00010 8TX\u0002¢\u0006\f\n\u0004\b(\u0010\f\u001a\u0004\b)\u0010#R\u001d\u0010-\u001a\u0004\u0018\u00010\u001c8TX\u0002¢\u0006\f\n\u0004\b+\u0010\f\u001a\u0004\b,\u0010\u001eR\u001d\u00100\u001a\u0004\u0018\u00010\n8TX\u0002¢\u0006\f\n\u0004\b.\u0010\f\u001a\u0004\b/\u0010\u000eR\u001d\u00105\u001a\u0004\u0018\u0001018TX\u0002¢\u0006\f\n\u0004\b2\u0010\f\u001a\u0004\b3\u00104R\u001a\u0010;\u001a\u0002068\u0016X\u0004¢\u0006\f\n\u0004\b7\u00108\u001a\u0004\b9\u0010:R\u001a\u0010A\u001a\u00020<8\u0016XD¢\u0006\f\n\u0004\b=\u0010>\u001a\u0004\b?\u0010@R\u001a\u0010D\u001a\u00020<8\u0016XD¢\u0006\f\n\u0004\bB\u0010>\u001a\u0004\bC\u0010@¨\u0006I"}, d2 = {"Lcom/sumsub/sns/camera/photo/presentation/document/a;", "Lcom/sumsub/sns/camera/b;", "Lcom/sumsub/sns/camera/photo/presentation/document/b;", "", "getLayoutId", "q", "Lsk/m;", "v", "()Lcom/sumsub/sns/camera/photo/presentation/document/b;", "viewModel", "Landroid/view/View;", "r", "Lcom/sumsub/sns/core/common/LifecycleAwareFindView;", "k", "()Landroid/view/View;", "rootView", "s", "m", "takePictureView", "t", "takeGalleryView", "Lcom/sumsub/sns/core/widget/SNSToolbarView;", "u", "n", "()Lcom/sumsub/sns/core/widget/SNSToolbarView;", "toolbar", "j", "progressBar", "Landroid/view/ViewGroup;", "w", "()Landroid/view/ViewGroup;", "helperView", "Landroid/widget/TextView;", "x", "f", "()Landroid/widget/TextView;", "helperTitle", "y", "c", "helperBrief", "z", "d", "helperDetails", "A", "e", "helperDetailsFrame", "B", "b", "darkOverlay", "Landroidx/camera/view/PreviewView;", "C", "i", "()Landroidx/camera/view/PreviewView;", "previewView", "Lcom/sumsub/sns/core/analytics/Screen;", "D", "Lcom/sumsub/sns/core/analytics/Screen;", "getScreen", "()Lcom/sumsub/sns/core/analytics/Screen;", "screen", "", "E", "Z", "l", "()Z", "shouldShowFlash", "F", "p", "isFrontFacingCamera", "<init>", "()V", "G", "a", "idensic-mobile-sdk-internal_release"}, k = 1, mv = {1, 7, 1})
public final class a extends com.sumsub.sns.camera.b<b> {
    @NotNull
    public static final C0526a G = new C0526a((DefaultConstructorMarker) null);
    static final /* synthetic */ l<Object>[] H = {n0.j(new e0(a.class, "rootView", "getRootView()Landroid/view/View;", 0)), n0.j(new e0(a.class, "takePictureView", "getTakePictureView()Landroid/view/View;", 0)), n0.j(new e0(a.class, "takeGalleryView", "getTakeGalleryView()Landroid/view/View;", 0)), n0.j(new e0(a.class, "toolbar", "getToolbar()Lcom/sumsub/sns/core/widget/SNSToolbarView;", 0)), n0.j(new e0(a.class, "progressBar", "getProgressBar()Landroid/view/View;", 0)), n0.j(new e0(a.class, "helperView", "getHelperView()Landroid/view/ViewGroup;", 0)), n0.j(new e0(a.class, "helperTitle", "getHelperTitle()Landroid/widget/TextView;", 0)), n0.j(new e0(a.class, "helperBrief", "getHelperBrief()Landroid/widget/TextView;", 0)), n0.j(new e0(a.class, "helperDetails", "getHelperDetails()Landroid/widget/TextView;", 0)), n0.j(new e0(a.class, "helperDetailsFrame", "getHelperDetailsFrame()Landroid/view/ViewGroup;", 0)), n0.j(new e0(a.class, "darkOverlay", "getDarkOverlay()Landroid/view/View;", 0)), n0.j(new e0(a.class, "previewView", "getPreviewView()Landroidx/camera/view/PreviewView;", 0))};
    @NotNull
    private final LifecycleAwareFindView A;
    @NotNull
    private final LifecycleAwareFindView B;
    @NotNull
    private final LifecycleAwareFindView C;
    @NotNull
    private final Screen D;
    private final boolean E;
    private final boolean F;
    @NotNull

    /* renamed from: q  reason: collision with root package name */
    private final m f33197q = x0.c(this, n0.b(b.class), new c(new b(this)), new x0.a(this), new d(this));
    @NotNull

    /* renamed from: r  reason: collision with root package name */
    private final LifecycleAwareFindView f33198r;
    @NotNull

    /* renamed from: s  reason: collision with root package name */
    private final LifecycleAwareFindView f33199s;
    @NotNull

    /* renamed from: t  reason: collision with root package name */
    private final LifecycleAwareFindView f33200t;
    @NotNull

    /* renamed from: u  reason: collision with root package name */
    private final LifecycleAwareFindView f33201u;
    @NotNull

    /* renamed from: v  reason: collision with root package name */
    private final LifecycleAwareFindView f33202v;
    @NotNull

    /* renamed from: w  reason: collision with root package name */
    private final LifecycleAwareFindView f33203w;
    @NotNull

    /* renamed from: x  reason: collision with root package name */
    private final LifecycleAwareFindView f33204x;
    @NotNull

    /* renamed from: y  reason: collision with root package name */
    private final LifecycleAwareFindView f33205y;
    @NotNull

    /* renamed from: z  reason: collision with root package name */
    private final LifecycleAwareFindView f33206z;

    @Metadata(bv = {}, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\f\u0010\rJ*\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\b¨\u0006\u000e"}, d2 = {"Lcom/sumsub/sns/camera/photo/presentation/document/a$a;", "", "Lcom/sumsub/sns/core/data/model/DocumentType;", "type", "Lcom/sumsub/sns/core/data/model/IdentitySide;", "side", "", "gallery", "", "identityType", "Lcom/sumsub/sns/camera/photo/presentation/document/a;", "a", "<init>", "()V", "idensic-mobile-sdk-internal_release"}, k = 1, mv = {1, 7, 1})
    /* renamed from: com.sumsub.sns.camera.photo.presentation.document.a$a  reason: collision with other inner class name */
    public static final class C0526a {
        private C0526a() {
        }

        public /* synthetic */ C0526a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final a a(@NotNull DocumentType documentType, IdentitySide identitySide, boolean z10, String str) {
            String str2;
            a aVar = new a();
            Bundle bundle = new Bundle();
            bundle.putString("EXTRA_DOCUMENT_TYPE", documentType.c());
            if (identitySide != null) {
                str2 = identitySide.getValue();
            } else {
                str2 = null;
            }
            bundle.putString("EXTRA_DOCUMENT_SIDE", str2);
            bundle.putBoolean("EXTRA_GALLERY_AVAILABLE", z10);
            if (str != null) {
                bundle.putString("EXTRA_ONLY_ID_DOC", str);
            }
            aVar.setArguments(bundle);
            return aVar;
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/lifecycle/u0;", "VM", "Landroidx/fragment/app/Fragment;", "a", "()Landroidx/fragment/app/Fragment;"}, k = 3, mv = {1, 7, 1})
    public static final class b extends t implements Function0<Fragment> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Fragment f33207a;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public b(Fragment fragment) {
            super(0);
            this.f33207a = fragment;
        }

        @NotNull
        /* renamed from: a */
        public final Fragment invoke() {
            return this.f33207a;
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/lifecycle/u0;", "VM", "Landroidx/lifecycle/a1;", "a", "()Landroidx/lifecycle/a1;"}, k = 3, mv = {1, 7, 1})
    public static final class c extends t implements Function0<a1> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Function0 f33208a;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public c(Function0 function0) {
            super(0);
            this.f33208a = function0;
        }

        @NotNull
        /* renamed from: a */
        public final a1 invoke() {
            return ((b1) this.f33208a.invoke()).getViewModelStore();
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Landroidx/lifecycle/x0$b;", "a", "()Landroidx/lifecycle/x0$b;"}, k = 3, mv = {1, 7, 1})
    static final class d extends t implements Function0<x0.b> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ a f33209a;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        d(a aVar) {
            super(0);
            this.f33209a = aVar;
        }

        @NotNull
        /* renamed from: a */
        public final x0.b invoke() {
            a aVar = this.f33209a;
            return new c(aVar, aVar.getServiceLocator(), this.f33209a.getArguments());
        }
    }

    public a() {
        int i10 = R$id.sns_progress;
        this.f33198r = w.a(this, i10);
        this.f33199s = w.a(this, R$id.sns_primary_button);
        this.f33200t = w.a(this, R$id.sns_gallery);
        this.f33201u = w.a(this, R$id.sns_toolbar);
        this.f33202v = w.a(this, i10);
        this.f33203w = w.a(this, R$id.sns_helper);
        this.f33204x = w.a(this, R$id.sns_helper_title);
        this.f33205y = w.a(this, R$id.sns_helper_brief);
        this.f33206z = w.a(this, R$id.sns_helper_details);
        this.A = w.a(this, R$id.sns_helper_details_frame);
        this.B = w.a(this, R$id.sns_dark_overlay);
        this.C = w.a(this, R$id.sns_camera_preview);
        this.D = SNSAnalyticsScreenMapper.INSTANCE.getScreenByFragment(this);
        this.E = true;
    }

    /* access modifiers changed from: protected */
    public View b() {
        return this.B.a(this, H[10]);
    }

    /* access modifiers changed from: protected */
    public TextView c() {
        return (TextView) this.f33205y.a(this, H[7]);
    }

    /* access modifiers changed from: protected */
    public TextView d() {
        return (TextView) this.f33206z.a(this, H[8]);
    }

    /* access modifiers changed from: protected */
    public TextView f() {
        return (TextView) this.f33204x.a(this, H[6]);
    }

    /* access modifiers changed from: protected */
    public int getLayoutId() {
        return R$layout.sns_fragment_document_picker;
    }

    @NotNull
    public Screen getScreen() {
        return this.D;
    }

    /* access modifiers changed from: protected */
    public PreviewView i() {
        return (PreviewView) this.C.a(this, H[11]);
    }

    /* access modifiers changed from: protected */
    public View j() {
        return this.f33202v.a(this, H[4]);
    }

    public boolean l() {
        return this.E;
    }

    /* access modifiers changed from: protected */
    public View m() {
        return this.f33199s.a(this, H[1]);
    }

    /* access modifiers changed from: protected */
    public SNSToolbarView n() {
        return (SNSToolbarView) this.f33201u.a(this, H[3]);
    }

    public boolean p() {
        return this.F;
    }

    /* access modifiers changed from: protected */
    public View r() {
        return this.f33200t.a(this, H[2]);
    }

    /* access modifiers changed from: protected */
    /* renamed from: u */
    public ViewGroup g() {
        return (ViewGroup) this.f33203w.a(this, H[5]);
    }

    /* access modifiers changed from: protected */
    @NotNull
    /* renamed from: v */
    public b getViewModel() {
        return (b) this.f33197q.getValue();
    }
}
