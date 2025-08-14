package com.sumsub.sns.presentation.screen.preview.photo.mrtd;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.nfc.tech.IsoDep;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.Group;
import androidx.core.view.k0;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.x0;
import androidx.lifecycle.a1;
import androidx.lifecycle.b1;
import androidx.lifecycle.x0;
import com.google.android.exoplayer2.ExoPlayer;
import com.sumsub.internal.R$id;
import com.sumsub.internal.R$layout;
import com.sumsub.sns.core.analytics.Control;
import com.sumsub.sns.core.common.LifecycleAwareFindView;
import com.sumsub.sns.core.common.b0;
import com.sumsub.sns.core.common.h;
import com.sumsub.sns.core.common.h0;
import com.sumsub.sns.core.common.o;
import com.sumsub.sns.core.common.w;
import com.sumsub.sns.core.data.listener.SNSIconHandler;
import com.sumsub.sns.core.data.listener.SNSInstructionsViewHandler;
import com.sumsub.sns.core.data.model.p;
import com.sumsub.sns.core.presentation.BaseFragment;
import com.sumsub.sns.core.presentation.helper.ThemeHelper;
import com.sumsub.sns.core.presentation.intro.SNSIntroHelper;
import com.sumsub.sns.core.theme.SNSMetricElement;
import com.sumsub.sns.core.widget.SNSDotsProgressView;
import com.sumsub.sns.core.widget.SNSStepState;
import com.sumsub.sns.core.widget.SNSStepStateKt;
import com.sumsub.sns.presentation.screen.preview.photo.mrtd.b;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.e0;
import kotlin.jvm.internal.n0;
import kotlin.jvm.internal.t;
import kotlin.reflect.l;
import org.jetbrains.annotations.NotNull;
import sk.m;

@Metadata(bv = {}, d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 E2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u0007B\u0007¢\u0006\u0004\bC\u0010DJ\u0010\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002J\u0010\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\bH\u0002J\u0010\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\tH\u0002J\u0010\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\nH\u0002J\b\u0010\u000b\u001a\u00020\u0006H\u0002J\b\u0010\r\u001a\u00020\fH\u0014J\u001a\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016J\b\u0010\u0013\u001a\u00020\u0006H\u0016J\u001a\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00022\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0014J\b\u0010\u0014\u001a\u00020\u0006H\u0016R\u001b\u0010\u0018\u001a\u00020\u00038TX\u0002¢\u0006\f\n\u0004\b\u0007\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u001d\u0010\u001e\u001a\u0004\u0018\u00010\u00198BX\u0002¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u001d\u0010!\u001a\u0004\u0018\u00010\u00198BX\u0002¢\u0006\f\n\u0004\b\u001f\u0010\u001b\u001a\u0004\b \u0010\u001dR\u001d\u0010#\u001a\u0004\u0018\u00010\u00198BX\u0002¢\u0006\f\n\u0004\b\"\u0010\u001b\u001a\u0004\b\"\u0010\u001dR\u001d\u0010'\u001a\u0004\u0018\u00010$8BX\u0002¢\u0006\f\n\u0004\b%\u0010\u001b\u001a\u0004\b%\u0010&R\u001d\u0010,\u001a\u0004\u0018\u00010(8BX\u0002¢\u0006\f\n\u0004\b)\u0010\u001b\u001a\u0004\b*\u0010+R\u001d\u0010.\u001a\u0004\u0018\u00010(8BX\u0002¢\u0006\f\n\u0004\b-\u0010\u001b\u001a\u0004\b)\u0010+R\u001d\u00100\u001a\u0004\u0018\u00010(8BX\u0002¢\u0006\f\n\u0004\b/\u0010\u001b\u001a\u0004\b-\u0010+R\u001d\u00102\u001a\u0004\u0018\u00010(8BX\u0002¢\u0006\f\n\u0004\b1\u0010\u001b\u001a\u0004\b\u001a\u0010+R\u001d\u00105\u001a\u0004\u0018\u0001038BX\u0002¢\u0006\f\n\u0004\b*\u0010\u001b\u001a\u0004\b\u001f\u00104R\u001d\u00108\u001a\u0004\u0018\u0001068BX\u0002¢\u0006\f\n\u0004\b \u0010\u001b\u001a\u0004\b/\u00107R\u001d\u00109\u001a\u0004\u0018\u0001068BX\u0002¢\u0006\f\n\u0004\b\u001c\u0010\u001b\u001a\u0004\b1\u00107R\u001d\u0010<\u001a\u0004\u0018\u00010:8BX\u0002¢\u0006\f\n\u0004\b\u0016\u0010\u001b\u001a\u0004\b\u0007\u0010;R\u0018\u0010?\u001a\u0004\u0018\u00010=8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010>R\u0018\u0010B\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b@\u0010A¨\u0006F"}, d2 = {"Lcom/sumsub/sns/presentation/screen/preview/photo/mrtd/a;", "Lcom/sumsub/sns/core/presentation/BaseFragment;", "Lcom/sumsub/sns/presentation/screen/preview/photo/mrtd/b$a$a;", "Lcom/sumsub/sns/presentation/screen/preview/photo/mrtd/b;", "Lcom/sumsub/sns/presentation/screen/preview/photo/mrtd/b$a$a$d;", "state", "", "a", "Lcom/sumsub/sns/presentation/screen/preview/photo/mrtd/b$a$a$e;", "Lcom/sumsub/sns/presentation/screen/preview/photo/mrtd/b$a$a$a;", "Lcom/sumsub/sns/presentation/screen/preview/photo/mrtd/b$a$a$b;", "n", "", "getLayoutId", "Landroid/view/View;", "view", "Landroid/os/Bundle;", "savedInstanceState", "onViewCreated", "onStop", "onDestroy", "Lsk/m;", "m", "()Lcom/sumsub/sns/presentation/screen/preview/photo/mrtd/b;", "viewModel", "Landroid/widget/TextView;", "b", "Lcom/sumsub/sns/core/common/LifecycleAwareFindView;", "l", "()Landroid/widget/TextView;", "title", "c", "k", "subtitle", "d", "hint", "Landroidx/constraintlayout/widget/Group;", "e", "()Landroidx/constraintlayout/widget/Group;", "instructions", "Landroid/widget/ImageView;", "f", "j", "()Landroid/widget/ImageView;", "status", "g", "nfcIcon", "h", "phone", "i", "document", "Lcom/sumsub/sns/core/widget/SNSDotsProgressView;", "()Lcom/sumsub/sns/core/widget/SNSDotsProgressView;", "dotProgress", "Landroid/widget/Button;", "()Landroid/widget/Button;", "primaryButton", "secondaryButton", "Landroid/widget/FrameLayout;", "()Landroid/widget/FrameLayout;", "customViewContainer", "Landroid/animation/Animator;", "Landroid/animation/Animator;", "instructionAnimation", "o", "Lcom/sumsub/sns/presentation/screen/preview/photo/mrtd/b$a$a;", "lastState", "<init>", "()V", "p", "idensic-mobile-sdk-internal_release"}, k = 1, mv = {1, 7, 1})
public final class a extends BaseFragment<b.a.C0625a, b> {
    @NotNull

    /* renamed from: p  reason: collision with root package name */
    public static final C0624a f35839p = new C0624a((DefaultConstructorMarker) null);

    /* renamed from: q  reason: collision with root package name */
    static final /* synthetic */ l<Object>[] f35840q = {n0.j(new e0(a.class, "title", "getTitle()Landroid/widget/TextView;", 0)), n0.j(new e0(a.class, "subtitle", "getSubtitle()Landroid/widget/TextView;", 0)), n0.j(new e0(a.class, "hint", "getHint()Landroid/widget/TextView;", 0)), n0.j(new e0(a.class, "instructions", "getInstructions()Landroidx/constraintlayout/widget/Group;", 0)), n0.j(new e0(a.class, "status", "getStatus()Landroid/widget/ImageView;", 0)), n0.j(new e0(a.class, "nfcIcon", "getNfcIcon()Landroid/widget/ImageView;", 0)), n0.j(new e0(a.class, "phone", "getPhone()Landroid/widget/ImageView;", 0)), n0.j(new e0(a.class, "document", "getDocument()Landroid/widget/ImageView;", 0)), n0.j(new e0(a.class, "dotProgress", "getDotProgress()Lcom/sumsub/sns/core/widget/SNSDotsProgressView;", 0)), n0.j(new e0(a.class, "primaryButton", "getPrimaryButton()Landroid/widget/Button;", 0)), n0.j(new e0(a.class, "secondaryButton", "getSecondaryButton()Landroid/widget/Button;", 0)), n0.j(new e0(a.class, "customViewContainer", "getCustomViewContainer()Landroid/widget/FrameLayout;", 0))};
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final m f35841a = x0.c(this, n0.b(b.class), new c(new b(this)), new x0.a(this), new f(this));
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final LifecycleAwareFindView f35842b = w.a(this, R$id.sns_title);
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final LifecycleAwareFindView f35843c = w.a(this, R$id.sns_subtitle);
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private final LifecycleAwareFindView f35844d = w.a(this, R$id.sns_hint);
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private final LifecycleAwareFindView f35845e = w.a(this, R$id.sns_instructions);
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    private final LifecycleAwareFindView f35846f = w.a(this, R$id.sns_status);
    @NotNull

    /* renamed from: g  reason: collision with root package name */
    private final LifecycleAwareFindView f35847g = w.a(this, R$id.sns_nfc_icon);
    @NotNull

    /* renamed from: h  reason: collision with root package name */
    private final LifecycleAwareFindView f35848h = w.a(this, R$id.sns_phone);
    @NotNull

    /* renamed from: i  reason: collision with root package name */
    private final LifecycleAwareFindView f35849i = w.a(this, R$id.sns_document);
    @NotNull

    /* renamed from: j  reason: collision with root package name */
    private final LifecycleAwareFindView f35850j = w.a(this, R$id.sns_reading_progress);
    @NotNull

    /* renamed from: k  reason: collision with root package name */
    private final LifecycleAwareFindView f35851k = w.a(this, R$id.sns_primary_button);
    @NotNull

    /* renamed from: l  reason: collision with root package name */
    private final LifecycleAwareFindView f35852l = w.a(this, R$id.sns_secondary_button);
    @NotNull

    /* renamed from: m  reason: collision with root package name */
    private final LifecycleAwareFindView f35853m = w.a(this, R$id.sns_custom_view);

    /* renamed from: n  reason: collision with root package name */
    private Animator f35854n;

    /* renamed from: o  reason: collision with root package name */
    private b.a.C0625a f35855o;

    @Metadata(bv = {}, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\t\n\u0002\b\u0006\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0016\u0010\u0017J:\u0010\n\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00022\b\u0010\u0007\u001a\u0004\u0018\u00010\u00022\b\u0010\b\u001a\u0004\u0018\u00010\u0002R\u0014\u0010\u000b\u001a\u00020\u00028\u0000XT¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0014\u0010\r\u001a\u00020\u00028\u0000XT¢\u0006\u0006\n\u0004\b\r\u0010\fR\u0014\u0010\u000e\u001a\u00020\u00028\u0000XT¢\u0006\u0006\n\u0004\b\u000e\u0010\fR\u0014\u0010\u000f\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u000f\u0010\fR\u0014\u0010\u0010\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0010\u0010\fR\u0014\u0010\u0011\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0011\u0010\fR\u0014\u0010\u0013\u001a\u00020\u00128\u0002XT¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0015\u001a\u00020\u00028\u0000XT¢\u0006\u0006\n\u0004\b\u0015\u0010\f¨\u0006\u0018"}, d2 = {"Lcom/sumsub/sns/presentation/screen/preview/photo/mrtd/a$a;", "", "", "applicant", "idDocType", "country", "seed", "mrtdDataFilesToRead", "imageId", "Landroidx/fragment/app/Fragment;", "a", "ARGS_APPLICANT", "Ljava/lang/String;", "ARGS_COUNTRY", "ARGS_IDDOCTYPE", "ARGS_IMAGE_ID", "ARGS_MRTDSEED", "ARGS_MRTD_DATA_FILES_TO_READ", "", "INSTRUCTIONS_ANIMATION_DURATION", "J", "TAG", "<init>", "()V", "idensic-mobile-sdk-internal_release"}, k = 1, mv = {1, 7, 1})
    /* renamed from: com.sumsub.sns.presentation.screen.preview.photo.mrtd.a$a  reason: collision with other inner class name */
    public static final class C0624a {
        private C0624a() {
        }

        public /* synthetic */ C0624a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final Fragment a(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, String str5, String str6) {
            a aVar = new a();
            Bundle bundle = new Bundle();
            bundle.putString("ARGS_MRTDSEED", str4);
            bundle.putString("ARGS_MRTD_DATA_FILES_TO_READ", str5);
            bundle.putString("ARGS_APPLICANT", str);
            bundle.putString("ARGS_IDDOCTYPE", str2);
            bundle.putString("ARGS_COUNTRY", str3);
            bundle.putString("ARGS_IMAGE_ID", str6);
            aVar.setArguments(bundle);
            return aVar;
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/lifecycle/u0;", "VM", "Landroidx/fragment/app/Fragment;", "a", "()Landroidx/fragment/app/Fragment;"}, k = 3, mv = {1, 7, 1})
    public static final class b extends t implements Function0<Fragment> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Fragment f35856a;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public b(Fragment fragment) {
            super(0);
            this.f35856a = fragment;
        }

        @NotNull
        /* renamed from: a */
        public final Fragment invoke() {
            return this.f35856a;
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/lifecycle/u0;", "VM", "Landroidx/lifecycle/a1;", "a", "()Landroidx/lifecycle/a1;"}, k = 3, mv = {1, 7, 1})
    public static final class c extends t implements Function0<a1> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Function0 f35857a;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public c(Function0 function0) {
            super(0);
            this.f35857a = function0;
        }

        @NotNull
        /* renamed from: a */
        public final a1 invoke() {
            return ((b1) this.f35857a.invoke()).getViewModelStore();
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\u0006\n\u0002\u0010\u0002\n\u0000\u0010\u0001\u001a\u00020\u0000H\n"}, d2 = {"", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    public static final class d implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ View f35858a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ a f35859b;

        public d(View view, a aVar) {
            this.f35858a = view;
            this.f35859b = aVar;
        }

        public final void run() {
            this.f35859b.n();
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroid/nfc/tech/IsoDep;", "isoDep", "", "a", "(Landroid/nfc/tech/IsoDep;)V"}, k = 3, mv = {1, 7, 1})
    static final class e extends t implements Function1<IsoDep, Unit> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ a f35860a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ String f35861b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ String f35862c;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        e(a aVar, String str, String str2) {
            super(1);
            this.f35860a = aVar;
            this.f35861b = str;
            this.f35862c = str2;
        }

        public final void a(@NotNull IsoDep isoDep) {
            String string;
            Bundle arguments;
            String string2;
            String str;
            String string3;
            Bundle arguments2 = this.f35860a.getArguments();
            if (arguments2 != null && (string = arguments2.getString("ARGS_APPLICANT")) != null && (arguments = this.f35860a.getArguments()) != null && (string2 = arguments.getString("ARGS_MRTDSEED")) != null) {
                Bundle arguments3 = this.f35860a.getArguments();
                if (arguments3 != null) {
                    str = arguments3.getString("ARGS_MRTD_DATA_FILES_TO_READ");
                } else {
                    str = null;
                }
                String str2 = str;
                Bundle arguments4 = this.f35860a.getArguments();
                if (arguments4 != null && (string3 = arguments4.getString("ARGS_IMAGE_ID")) != null) {
                    this.f35860a.getViewModel().a(string, this.f35861b, this.f35862c, isoDep, string2, str2, string3);
                }
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((IsoDep) obj);
            return Unit.f39065a;
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Landroidx/lifecycle/x0$b;", "a", "()Landroidx/lifecycle/x0$b;"}, k = 3, mv = {1, 7, 1})
    static final class f extends t implements Function0<x0.b> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ a f35863a;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        f(a aVar) {
            super(0);
            this.f35863a = aVar;
        }

        @NotNull
        /* renamed from: a */
        public final x0.b invoke() {
            a aVar = this.f35863a;
            return new c(aVar, aVar.getServiceLocator(), this.f35863a.getArguments());
        }
    }

    private final SNSDotsProgressView c() {
        return (SNSDotsProgressView) this.f35850j.a(this, f35840q[8]);
    }

    private final TextView d() {
        return (TextView) this.f35844d.a(this, f35840q[2]);
    }

    private final Group e() {
        return (Group) this.f35845e.a(this, f35840q[3]);
    }

    private final ImageView f() {
        return (ImageView) this.f35847g.a(this, f35840q[5]);
    }

    private final ImageView g() {
        return (ImageView) this.f35848h.a(this, f35840q[6]);
    }

    private final Button h() {
        return (Button) this.f35851k.a(this, f35840q[9]);
    }

    private final Button i() {
        return (Button) this.f35852l.a(this, f35840q[10]);
    }

    private final ImageView j() {
        return (ImageView) this.f35846f.a(this, f35840q[4]);
    }

    private final TextView k() {
        return (TextView) this.f35843c.a(this, f35840q[1]);
    }

    private final TextView l() {
        return (TextView) this.f35842b.a(this, f35840q[0]);
    }

    /* access modifiers changed from: private */
    public final void n() {
        int i10;
        ImageView g10 = g();
        float[] fArr = new float[2];
        int i11 = 0;
        fArr[0] = 0.0f;
        ImageView g11 = g();
        if (g11 != null) {
            i10 = g11.getWidth();
        } else {
            i10 = 0;
        }
        fArr[1] = ((float) i10) / 3.0f;
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(g10, "translationX", fArr);
        ofFloat.setDuration(ExoPlayer.DEFAULT_DETACH_SURFACE_TIMEOUT_MS);
        ofFloat.setRepeatCount(-1);
        ofFloat.setRepeatMode(2);
        ofFloat.addUpdateListener(new gi.f(this));
        ImageView g12 = g();
        float[] fArr2 = new float[2];
        fArr2[0] = 0.0f;
        ImageView g13 = g();
        if (g13 != null) {
            i11 = g13.getHeight();
        }
        fArr2[1] = ((float) i11) / 7.0f;
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(g12, "translationY", fArr2);
        ofFloat2.setDuration(ExoPlayer.DEFAULT_DETACH_SURFACE_TIMEOUT_MS);
        ofFloat2.setRepeatCount(-1);
        ofFloat2.setRepeatMode(2);
        ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(g(), "rotation", new float[]{0.0f, 27.0f});
        ofFloat3.setDuration(ExoPlayer.DEFAULT_DETACH_SURFACE_TIMEOUT_MS);
        ofFloat3.setRepeatCount(-1);
        ofFloat3.setRepeatMode(2);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.play(ofFloat).with(ofFloat2).with(ofFloat3);
        animatorSet.start();
        this.f35854n = animatorSet;
    }

    /* access modifiers changed from: protected */
    public int getLayoutId() {
        return R$layout.sns_fragment_mrtd_read;
    }

    /* access modifiers changed from: protected */
    @NotNull
    /* renamed from: m */
    public b getViewModel() {
        return (b) this.f35841a.getValue();
    }

    public void onDestroy() {
        super.onDestroy();
        Animator animator = this.f35854n;
        if (animator != null) {
            animator.cancel();
        }
        this.f35854n = null;
    }

    public void onStop() {
        h0 appListener = getAppListener();
        if (appListener != null) {
            appListener.a();
        }
        this.f35855o = null;
        super.onStop();
    }

    public void onViewCreated(@NotNull View view, Bundle bundle) {
        Float metricDimension;
        super.onViewCreated(view, bundle);
        com.sumsub.sns.core.analytics.c.f(getAnalyticsDelegate(), getScreen(), (Map) null, 2, (Object) null);
        ThemeHelper themeHelper = ThemeHelper.INSTANCE;
        com.sumsub.sns.core.theme.d customTheme = themeHelper.getCustomTheme();
        if (customTheme != null && (metricDimension = themeHelper.getMetricDimension(customTheme, SNSMetricElement.SCREEN_HORIZONTAL_MARGIN)) != null) {
            int floatValue = (int) metricDimension.floatValue();
            h.a(Integer.valueOf(floatValue), Integer.valueOf(floatValue), (Integer) null, (Integer) null, l(), k(), h(), i());
        }
    }

    private final FrameLayout a() {
        return (FrameLayout) this.f35853m.a(this, f35840q[11]);
    }

    private final ImageView b() {
        return (ImageView) this.f35849i.a(this, f35840q[7]);
    }

    /* access modifiers changed from: private */
    public static final void c(a aVar, View view) {
        h0 appListener = aVar.getAppListener();
        if (appListener != null) {
            appListener.a();
        }
        BaseFragment.finish$default(aVar, new o.b(false, 1, (DefaultConstructorMarker) null), (Object) null, (Long) null, 6, (Object) null);
    }

    /* access modifiers changed from: private */
    public static final void d(a aVar, View view) {
        com.sumsub.sns.core.analytics.c.a(aVar.getAnalyticsDelegate(), aVar.getScreen(), Control.SkipButton, (Map) null, 4, (Object) null);
        h0 appListener = aVar.getAppListener();
        if (appListener != null) {
            appListener.a();
        }
        BaseFragment.finish$default(aVar, new o.b(false, 1, (DefaultConstructorMarker) null), (Object) null, (Long) null, 6, (Object) null);
    }

    /* access modifiers changed from: private */
    public static final void b(a aVar, View view) {
        h0 appListener = aVar.getAppListener();
        if (appListener != null) {
            appListener.a();
            aVar.getAnalyticsDelegate().c();
        }
        BaseFragment.finish$default(aVar, new o.b(false, 1, (DefaultConstructorMarker) null), (Object) null, (Long) null, 6, (Object) null);
    }

    /* access modifiers changed from: protected */
    /* renamed from: a */
    public void handleState(@NotNull b.a.C0625a aVar, Bundle bundle) {
        com.sumsub.log.a aVar2 = com.sumsub.log.a.f32454a;
        wg.a.a(aVar2, "SNSMRTDReadFragment", "MRTD screen: state=" + aVar, (Throwable) null, 4, (Object) null);
        if (Intrinsics.a(this.f35855o, aVar)) {
            wg.a.a(aVar2, "SNSMRTDReadFragment", "MRTD screen: drop duplicate state=" + aVar, (Throwable) null, 4, (Object) null);
            return;
        }
        Animator animator = this.f35854n;
        if (animator != null) {
            animator.cancel();
        }
        if (!(aVar instanceof b.a.C0625a.c)) {
            if (aVar instanceof b.a.C0625a.d) {
                a((b.a.C0625a.d) aVar);
            } else if (aVar instanceof b.a.C0625a.e) {
                a((b.a.C0625a.e) aVar);
            } else if (aVar instanceof b.a.C0625a.C0626a) {
                a((b.a.C0625a.C0626a) aVar);
            } else if (aVar instanceof b.a.C0625a.C0627b) {
                a((b.a.C0625a.C0627b) aVar);
            }
        }
        this.f35855o = aVar;
    }

    /* access modifiers changed from: private */
    public static final void c(a aVar) {
        BaseFragment.finish$default(aVar, new o.b(false, 1, (DefaultConstructorMarker) null), (Object) null, (Long) null, 6, (Object) null);
    }

    private final void a(b.a.C0625a.d dVar) {
        String str;
        View view;
        String str2;
        String string;
        TextView l10 = l();
        if (l10 != null) {
            l10.setVisibility(0);
        }
        TextView l11 = l();
        if (l11 != null) {
            l11.setText(dVar.j());
        }
        TextView k10 = k();
        if (k10 != null) {
            k10.setVisibility(0);
        }
        TextView k11 = k();
        if (k11 != null) {
            k11.setText(dVar.i());
        }
        TextView d10 = d();
        if (d10 != null) {
            d10.setVisibility(0);
        }
        TextView d11 = d();
        if (d11 != null) {
            d11.setText(dVar.f());
        }
        Button h10 = h();
        if (h10 != null) {
            h10.setVisibility(4);
        }
        Button i10 = i();
        if (i10 != null) {
            i10.setVisibility(0);
        }
        Button i11 = i();
        if (i11 != null) {
            i11.setText(dVar.h());
        }
        Button i12 = i();
        if (i12 != null) {
            i12.setOnClickListener(new gi.a(this));
        }
        Bundle arguments = getArguments();
        String str3 = "";
        if (arguments == null || (str = arguments.getString("ARGS_IDDOCTYPE")) == null) {
            str = str3;
        }
        Bundle arguments2 = getArguments();
        if (!(arguments2 == null || (string = arguments2.getString("ARGS_COUNTRY")) == null)) {
            str3 = string;
        }
        b0 b0Var = b0.f33428a;
        SNSInstructionsViewHandler instructionsViewHandler = b0Var.getInstructionsViewHandler();
        String str4 = null;
        if (instructionsViewHandler != null) {
            view = instructionsViewHandler.onVerificationStep(requireContext(), "IDENTITY", str, SNSIntroHelper.Companion.IntroScene.MRTD_PREPARING.getSceneName(), SNSInstructionsViewHandler.Position.FULLSCREEN.getValue(), str3);
        } else {
            view = null;
        }
        if (view != null) {
            FrameLayout a10 = a();
            if (a10 != null) {
                a10.removeAllViews();
            }
            FrameLayout a11 = a();
            if (a11 != null) {
                a11.addView(view, new FrameLayout.LayoutParams(-1, -1));
            }
            FrameLayout a12 = a();
            if (a12 != null) {
                a12.setVisibility(0);
            }
            Group e10 = e();
            if (e10 != null) {
                e10.setVisibility(4);
            }
        } else {
            Bundle arguments3 = getArguments();
            if (arguments3 != null) {
                str4 = arguments3.getString("ARGS_IDDOCTYPE");
            }
            p.a aVar = p.f33888b;
            if (Intrinsics.a(str4, aVar.b())) {
                str2 = SNSIconHandler.SNSCommonIcons.MRTD_IDCARD.getImageName();
            } else if (Intrinsics.a(str4, aVar.e())) {
                str2 = SNSIconHandler.SNSCommonIcons.MRTD_IDCARD.getImageName();
            } else {
                str2 = SNSIconHandler.SNSCommonIcons.MRTD_PASSPORT.getImageName();
            }
            FrameLayout a13 = a();
            if (a13 != null) {
                a13.setVisibility(4);
            }
            ImageView b10 = b();
            if (b10 != null) {
                b10.setImageDrawable(b0Var.getIconHandler().onResolveIcon(requireContext(), str2));
            }
            ImageView g10 = g();
            if (g10 != null) {
                g10.setImageDrawable(b0Var.getIconHandler().onResolveIcon(requireContext(), SNSIconHandler.SNSCommonIcons.MRTD_PHONE.getImageName()));
            }
            Group e11 = e();
            if (e11 != null) {
                e11.setVisibility(0);
            }
            ImageView g11 = g();
            if (g11 != null) {
                k0.a(g11, new d(g11, this));
            }
        }
        ImageView j10 = j();
        if (j10 != null) {
            j10.setVisibility(4);
        }
        ImageView f10 = f();
        if (f10 != null) {
            f10.setVisibility(4);
        }
        SNSDotsProgressView c10 = c();
        if (c10 != null) {
            c10.setVisibility(4);
        }
        h0 appListener = getAppListener();
        if (appListener != null) {
            appListener.a((Function1<? super IsoDep, Unit>) new e(this, str3, str));
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:38:0x0096, code lost:
        r0 = r0.getString("ARGS_IDDOCTYPE");
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final void a(com.sumsub.sns.presentation.screen.preview.photo.mrtd.b.a.C0625a.e r12) {
        /*
            r11 = this;
            android.widget.TextView r0 = r11.l()
            r1 = 0
            if (r0 != 0) goto L_0x0008
            goto L_0x000b
        L_0x0008:
            r0.setVisibility(r1)
        L_0x000b:
            android.widget.TextView r0 = r11.l()
            if (r0 != 0) goto L_0x0012
            goto L_0x0019
        L_0x0012:
            java.lang.CharSequence r2 = r12.l()
            r0.setText(r2)
        L_0x0019:
            android.widget.TextView r0 = r11.k()
            if (r0 != 0) goto L_0x0020
            goto L_0x0023
        L_0x0020:
            r0.setVisibility(r1)
        L_0x0023:
            android.widget.TextView r0 = r11.k()
            if (r0 != 0) goto L_0x002a
            goto L_0x0031
        L_0x002a:
            java.lang.CharSequence r2 = r12.k()
            r0.setText(r2)
        L_0x0031:
            android.widget.TextView r0 = r11.d()
            if (r0 != 0) goto L_0x0038
            goto L_0x003b
        L_0x0038:
            r0.setVisibility(r1)
        L_0x003b:
            android.widget.TextView r0 = r11.d()
            if (r0 != 0) goto L_0x0042
            goto L_0x0049
        L_0x0042:
            java.lang.CharSequence r2 = r12.g()
            r0.setText(r2)
        L_0x0049:
            android.widget.Button r0 = r11.h()
            r2 = 4
            if (r0 != 0) goto L_0x0051
            goto L_0x0054
        L_0x0051:
            r0.setVisibility(r2)
        L_0x0054:
            android.widget.Button r0 = r11.i()
            if (r0 != 0) goto L_0x005b
            goto L_0x005e
        L_0x005b:
            r0.setVisibility(r1)
        L_0x005e:
            android.widget.Button r0 = r11.i()
            if (r0 != 0) goto L_0x0065
            goto L_0x006c
        L_0x0065:
            java.lang.CharSequence r3 = r12.j()
            r0.setText(r3)
        L_0x006c:
            android.widget.Button r0 = r11.i()
            if (r0 == 0) goto L_0x007a
            gi.d r3 = new gi.d
            r3.<init>(r11)
            r0.setOnClickListener(r3)
        L_0x007a:
            androidx.constraintlayout.widget.Group r0 = r11.e()
            if (r0 != 0) goto L_0x0081
            goto L_0x0084
        L_0x0081:
            r0.setVisibility(r2)
        L_0x0084:
            android.widget.ImageView r0 = r11.j()
            if (r0 != 0) goto L_0x008b
            goto L_0x008e
        L_0x008b:
            r0.setVisibility(r2)
        L_0x008e:
            android.os.Bundle r0 = r11.getArguments()
            java.lang.String r3 = ""
            if (r0 == 0) goto L_0x00a1
            java.lang.String r4 = "ARGS_IDDOCTYPE"
            java.lang.String r0 = r0.getString(r4)
            if (r0 != 0) goto L_0x009f
            goto L_0x00a1
        L_0x009f:
            r7 = r0
            goto L_0x00a2
        L_0x00a1:
            r7 = r3
        L_0x00a2:
            android.os.Bundle r0 = r11.getArguments()
            if (r0 == 0) goto L_0x00b3
            java.lang.String r4 = "ARGS_COUNTRY"
            java.lang.String r0 = r0.getString(r4)
            if (r0 != 0) goto L_0x00b1
            goto L_0x00b3
        L_0x00b1:
            r10 = r0
            goto L_0x00b4
        L_0x00b3:
            r10 = r3
        L_0x00b4:
            com.sumsub.sns.core.common.b0 r0 = com.sumsub.sns.core.common.b0.f33428a
            com.sumsub.sns.core.data.listener.SNSInstructionsViewHandler r4 = r0.getInstructionsViewHandler()
            if (r4 == 0) goto L_0x00d3
            android.content.Context r5 = r11.requireContext()
            com.sumsub.sns.core.presentation.intro.SNSIntroHelper$Companion$IntroScene r3 = com.sumsub.sns.core.presentation.intro.SNSIntroHelper.Companion.IntroScene.MRTD_SCANNING
            java.lang.String r8 = r3.getSceneName()
            com.sumsub.sns.core.data.listener.SNSInstructionsViewHandler$Position r3 = com.sumsub.sns.core.data.listener.SNSInstructionsViewHandler.Position.FULLSCREEN
            java.lang.String r9 = r3.getValue()
            java.lang.String r6 = "IDENTITY"
            android.view.View r3 = r4.onVerificationStep(r5, r6, r7, r8, r9, r10)
            goto L_0x00d4
        L_0x00d3:
            r3 = 0
        L_0x00d4:
            if (r3 == 0) goto L_0x010d
            android.widget.FrameLayout r12 = r11.a()
            if (r12 == 0) goto L_0x00df
            r12.removeAllViews()
        L_0x00df:
            android.widget.FrameLayout r12 = r11.a()
            if (r12 == 0) goto L_0x00ee
            android.widget.FrameLayout$LayoutParams r0 = new android.widget.FrameLayout$LayoutParams
            r4 = -1
            r0.<init>(r4, r4)
            r12.addView(r3, r0)
        L_0x00ee:
            android.widget.FrameLayout r12 = r11.a()
            if (r12 != 0) goto L_0x00f5
            goto L_0x00f8
        L_0x00f5:
            r12.setVisibility(r1)
        L_0x00f8:
            android.widget.ImageView r12 = r11.f()
            if (r12 != 0) goto L_0x00ff
            goto L_0x0102
        L_0x00ff:
            r12.setVisibility(r2)
        L_0x0102:
            com.sumsub.sns.core.widget.SNSDotsProgressView r12 = r11.c()
            if (r12 != 0) goto L_0x0109
            goto L_0x014a
        L_0x0109:
            r12.setVisibility(r2)
            goto L_0x014a
        L_0x010d:
            android.widget.ImageView r2 = r11.f()
            if (r2 != 0) goto L_0x0114
            goto L_0x0117
        L_0x0114:
            r2.setVisibility(r1)
        L_0x0117:
            android.widget.ImageView r2 = r11.f()
            if (r2 == 0) goto L_0x0132
            com.sumsub.sns.core.data.listener.SNSIconHandler r0 = r0.getIconHandler()
            android.content.Context r3 = r11.requireContext()
            com.sumsub.sns.core.data.listener.SNSIconHandler$SNSCommonIcons r4 = com.sumsub.sns.core.data.listener.SNSIconHandler.SNSCommonIcons.NFC
            java.lang.String r4 = r4.getImageName()
            android.graphics.drawable.Drawable r0 = r0.onResolveIcon(r3, r4)
            r2.setImageDrawable(r0)
        L_0x0132:
            com.sumsub.sns.core.widget.SNSDotsProgressView r0 = r11.c()
            if (r0 != 0) goto L_0x0139
            goto L_0x013c
        L_0x0139:
            r0.setVisibility(r1)
        L_0x013c:
            com.sumsub.sns.core.widget.SNSDotsProgressView r0 = r11.c()
            if (r0 != 0) goto L_0x0143
            goto L_0x014a
        L_0x0143:
            int r12 = r12.i()
            r0.setProgress(r12)
        L_0x014a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sns.presentation.screen.preview.photo.mrtd.a.a(com.sumsub.sns.presentation.screen.preview.photo.mrtd.b$a$a$e):void");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:32:0x0071, code lost:
        r11 = r11.getString("ARGS_IDDOCTYPE");
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final void a(com.sumsub.sns.presentation.screen.preview.photo.mrtd.b.a.C0625a.C0626a r11) {
        /*
            r10 = this;
            com.sumsub.sns.core.common.h0 r0 = r10.getAppListener()
            if (r0 == 0) goto L_0x0009
            r0.a()
        L_0x0009:
            android.widget.TextView r0 = r10.l()
            r1 = 4
            if (r0 != 0) goto L_0x0011
            goto L_0x0014
        L_0x0011:
            r0.setVisibility(r1)
        L_0x0014:
            android.widget.TextView r0 = r10.k()
            if (r0 != 0) goto L_0x001b
            goto L_0x001e
        L_0x001b:
            r0.setVisibility(r1)
        L_0x001e:
            android.widget.TextView r0 = r10.d()
            r2 = 0
            if (r0 != 0) goto L_0x0026
            goto L_0x0029
        L_0x0026:
            r0.setVisibility(r2)
        L_0x0029:
            android.widget.TextView r0 = r10.d()
            if (r0 != 0) goto L_0x0030
            goto L_0x0037
        L_0x0030:
            java.lang.CharSequence r11 = r11.b()
            r0.setText(r11)
        L_0x0037:
            android.widget.Button r11 = r10.h()
            if (r11 != 0) goto L_0x003e
            goto L_0x0041
        L_0x003e:
            r11.setVisibility(r1)
        L_0x0041:
            android.widget.Button r11 = r10.i()
            if (r11 != 0) goto L_0x0048
            goto L_0x004b
        L_0x0048:
            r11.setVisibility(r1)
        L_0x004b:
            androidx.constraintlayout.widget.Group r11 = r10.e()
            if (r11 != 0) goto L_0x0052
            goto L_0x0055
        L_0x0052:
            r11.setVisibility(r1)
        L_0x0055:
            android.widget.ImageView r11 = r10.f()
            if (r11 != 0) goto L_0x005c
            goto L_0x005f
        L_0x005c:
            r11.setVisibility(r1)
        L_0x005f:
            com.sumsub.sns.core.widget.SNSDotsProgressView r11 = r10.c()
            if (r11 != 0) goto L_0x0066
            goto L_0x0069
        L_0x0066:
            r11.setVisibility(r1)
        L_0x0069:
            android.os.Bundle r11 = r10.getArguments()
            java.lang.String r0 = ""
            if (r11 == 0) goto L_0x007c
            java.lang.String r3 = "ARGS_IDDOCTYPE"
            java.lang.String r11 = r11.getString(r3)
            if (r11 != 0) goto L_0x007a
            goto L_0x007c
        L_0x007a:
            r6 = r11
            goto L_0x007d
        L_0x007c:
            r6 = r0
        L_0x007d:
            android.os.Bundle r11 = r10.getArguments()
            if (r11 == 0) goto L_0x008e
            java.lang.String r3 = "ARGS_COUNTRY"
            java.lang.String r11 = r11.getString(r3)
            if (r11 != 0) goto L_0x008c
            goto L_0x008e
        L_0x008c:
            r9 = r11
            goto L_0x008f
        L_0x008e:
            r9 = r0
        L_0x008f:
            com.sumsub.sns.core.common.b0 r11 = com.sumsub.sns.core.common.b0.f33428a
            com.sumsub.sns.core.data.listener.SNSInstructionsViewHandler r3 = r11.getInstructionsViewHandler()
            if (r3 == 0) goto L_0x00ae
            android.content.Context r4 = r10.requireContext()
            com.sumsub.sns.core.presentation.intro.SNSIntroHelper$Companion$IntroScene r0 = com.sumsub.sns.core.presentation.intro.SNSIntroHelper.Companion.IntroScene.MRTD_SCANNED
            java.lang.String r7 = r0.getSceneName()
            com.sumsub.sns.core.data.listener.SNSInstructionsViewHandler$Position r0 = com.sumsub.sns.core.data.listener.SNSInstructionsViewHandler.Position.FULLSCREEN
            java.lang.String r8 = r0.getValue()
            java.lang.String r5 = "IDENTITY"
            android.view.View r0 = r3.onVerificationStep(r4, r5, r6, r7, r8, r9)
            goto L_0x00af
        L_0x00ae:
            r0 = 0
        L_0x00af:
            if (r0 == 0) goto L_0x00de
            android.widget.FrameLayout r11 = r10.a()
            if (r11 == 0) goto L_0x00ba
            r11.removeAllViews()
        L_0x00ba:
            android.widget.FrameLayout r11 = r10.a()
            if (r11 == 0) goto L_0x00c9
            android.widget.FrameLayout$LayoutParams r3 = new android.widget.FrameLayout$LayoutParams
            r4 = -1
            r3.<init>(r4, r4)
            r11.addView(r0, r3)
        L_0x00c9:
            android.widget.FrameLayout r11 = r10.a()
            if (r11 != 0) goto L_0x00d0
            goto L_0x00d3
        L_0x00d0:
            r11.setVisibility(r2)
        L_0x00d3:
            android.widget.ImageView r11 = r10.j()
            if (r11 != 0) goto L_0x00da
            goto L_0x010f
        L_0x00da:
            r11.setVisibility(r1)
            goto L_0x010f
        L_0x00de:
            android.widget.ImageView r0 = r10.j()
            if (r0 != 0) goto L_0x00e5
            goto L_0x00e8
        L_0x00e5:
            r0.setVisibility(r2)
        L_0x00e8:
            android.widget.ImageView r0 = r10.j()
            if (r0 != 0) goto L_0x00ef
            goto L_0x00f4
        L_0x00ef:
            com.sumsub.sns.core.widget.SNSStepState r1 = com.sumsub.sns.core.widget.SNSStepState.APPROVED
            com.sumsub.sns.core.widget.SNSStepStateKt.setSnsStepState(r0, r1)
        L_0x00f4:
            android.widget.ImageView r0 = r10.j()
            if (r0 == 0) goto L_0x010f
            com.sumsub.sns.core.data.listener.SNSIconHandler r11 = r11.getIconHandler()
            android.content.Context r1 = r10.requireContext()
            com.sumsub.sns.core.data.listener.SNSIconHandler$SNSResultIcons r2 = com.sumsub.sns.core.data.listener.SNSIconHandler.SNSResultIcons.SUCCESS
            java.lang.String r2 = r2.getImageName()
            android.graphics.drawable.Drawable r11 = r11.onResolveIcon(r1, r2)
            r0.setImageDrawable(r11)
        L_0x010f:
            android.view.View r11 = r10.getView()
            if (r11 == 0) goto L_0x0125
            gi.e r0 = new gi.e
            r0.<init>(r10)
            java.util.concurrent.TimeUnit r1 = java.util.concurrent.TimeUnit.SECONDS
            r2 = 2
            long r1 = r1.toMillis(r2)
            r11.postDelayed(r0, r1)
        L_0x0125:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sns.presentation.screen.preview.photo.mrtd.a.a(com.sumsub.sns.presentation.screen.preview.photo.mrtd.b$a$a$a):void");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:53:0x00dc, code lost:
        r11 = r11.getString("ARGS_IDDOCTYPE");
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final void a(com.sumsub.sns.presentation.screen.preview.photo.mrtd.b.a.C0625a.C0627b r11) {
        /*
            r10 = this;
            com.sumsub.sns.core.common.h0 r0 = r10.getAppListener()
            if (r0 == 0) goto L_0x0009
            r0.a()
        L_0x0009:
            android.widget.TextView r0 = r10.l()
            r1 = 4
            if (r0 != 0) goto L_0x0011
            goto L_0x0014
        L_0x0011:
            r0.setVisibility(r1)
        L_0x0014:
            android.widget.TextView r0 = r10.k()
            if (r0 != 0) goto L_0x001b
            goto L_0x001e
        L_0x001b:
            r0.setVisibility(r1)
        L_0x001e:
            android.widget.TextView r0 = r10.d()
            r2 = 0
            if (r0 != 0) goto L_0x0026
            goto L_0x0029
        L_0x0026:
            r0.setVisibility(r2)
        L_0x0029:
            android.widget.TextView r0 = r10.d()
            if (r0 != 0) goto L_0x0030
            goto L_0x0037
        L_0x0030:
            java.lang.CharSequence r3 = r11.d()
            r0.setText(r3)
        L_0x0037:
            android.widget.Button r0 = r10.h()
            if (r0 != 0) goto L_0x003e
            goto L_0x0041
        L_0x003e:
            r0.setVisibility(r2)
        L_0x0041:
            android.widget.Button r0 = r10.h()
            if (r0 != 0) goto L_0x0048
            goto L_0x004f
        L_0x0048:
            java.lang.CharSequence r3 = r11.e()
            r0.setText(r3)
        L_0x004f:
            android.widget.Button r0 = r10.h()
            if (r0 == 0) goto L_0x005d
            gi.b r3 = new gi.b
            r3.<init>(r10)
            r0.setOnClickListener(r3)
        L_0x005d:
            android.widget.Button r0 = r10.i()
            if (r0 != 0) goto L_0x0064
            goto L_0x0067
        L_0x0064:
            r0.setVisibility(r2)
        L_0x0067:
            android.widget.Button r0 = r10.i()
            if (r0 != 0) goto L_0x006e
            goto L_0x0075
        L_0x006e:
            java.lang.CharSequence r11 = r11.f()
            r0.setText(r11)
        L_0x0075:
            android.widget.Button r11 = r10.i()
            if (r11 == 0) goto L_0x0083
            gi.c r0 = new gi.c
            r0.<init>(r10)
            r11.setOnClickListener(r0)
        L_0x0083:
            androidx.constraintlayout.widget.Group r11 = r10.e()
            if (r11 != 0) goto L_0x008a
            goto L_0x008d
        L_0x008a:
            r11.setVisibility(r1)
        L_0x008d:
            android.widget.ImageView r11 = r10.f()
            if (r11 != 0) goto L_0x0094
            goto L_0x0097
        L_0x0094:
            r11.setVisibility(r1)
        L_0x0097:
            com.sumsub.sns.core.widget.SNSDotsProgressView r11 = r10.c()
            if (r11 != 0) goto L_0x009e
            goto L_0x00a1
        L_0x009e:
            r11.setVisibility(r1)
        L_0x00a1:
            android.widget.ImageView r11 = r10.j()
            if (r11 != 0) goto L_0x00a8
            goto L_0x00ab
        L_0x00a8:
            r11.setVisibility(r2)
        L_0x00ab:
            android.widget.ImageView r11 = r10.j()
            if (r11 != 0) goto L_0x00b2
            goto L_0x00b7
        L_0x00b2:
            com.sumsub.sns.core.widget.SNSStepState r0 = com.sumsub.sns.core.widget.SNSStepState.REJECTED
            com.sumsub.sns.core.widget.SNSStepStateKt.setSnsStepState(r11, r0)
        L_0x00b7:
            android.widget.ImageView r11 = r10.j()
            if (r11 == 0) goto L_0x00d4
            com.sumsub.sns.core.common.b0 r0 = com.sumsub.sns.core.common.b0.f33428a
            com.sumsub.sns.core.data.listener.SNSIconHandler r0 = r0.getIconHandler()
            android.content.Context r3 = r10.requireContext()
            com.sumsub.sns.core.data.listener.SNSIconHandler$SNSResultIcons r4 = com.sumsub.sns.core.data.listener.SNSIconHandler.SNSResultIcons.FAILURE
            java.lang.String r4 = r4.getImageName()
            android.graphics.drawable.Drawable r0 = r0.onResolveIcon(r3, r4)
            r11.setImageDrawable(r0)
        L_0x00d4:
            android.os.Bundle r11 = r10.getArguments()
            java.lang.String r0 = ""
            if (r11 == 0) goto L_0x00e7
            java.lang.String r3 = "ARGS_IDDOCTYPE"
            java.lang.String r11 = r11.getString(r3)
            if (r11 != 0) goto L_0x00e5
            goto L_0x00e7
        L_0x00e5:
            r6 = r11
            goto L_0x00e8
        L_0x00e7:
            r6 = r0
        L_0x00e8:
            android.os.Bundle r11 = r10.getArguments()
            if (r11 == 0) goto L_0x00f9
            java.lang.String r3 = "ARGS_COUNTRY"
            java.lang.String r11 = r11.getString(r3)
            if (r11 != 0) goto L_0x00f7
            goto L_0x00f9
        L_0x00f7:
            r9 = r11
            goto L_0x00fa
        L_0x00f9:
            r9 = r0
        L_0x00fa:
            com.sumsub.sns.core.common.b0 r11 = com.sumsub.sns.core.common.b0.f33428a
            com.sumsub.sns.core.data.listener.SNSInstructionsViewHandler r3 = r11.getInstructionsViewHandler()
            if (r3 == 0) goto L_0x0119
            android.content.Context r4 = r10.requireContext()
            com.sumsub.sns.core.presentation.intro.SNSIntroHelper$Companion$IntroScene r0 = com.sumsub.sns.core.presentation.intro.SNSIntroHelper.Companion.IntroScene.MRTD_FAILED
            java.lang.String r7 = r0.getSceneName()
            com.sumsub.sns.core.data.listener.SNSInstructionsViewHandler$Position r0 = com.sumsub.sns.core.data.listener.SNSInstructionsViewHandler.Position.FULLSCREEN
            java.lang.String r8 = r0.getValue()
            java.lang.String r5 = "IDENTITY"
            android.view.View r0 = r3.onVerificationStep(r4, r5, r6, r7, r8, r9)
            goto L_0x011a
        L_0x0119:
            r0 = 0
        L_0x011a:
            r3 = -1
            if (r0 == 0) goto L_0x0149
            android.widget.FrameLayout r4 = r10.a()
            if (r4 == 0) goto L_0x0126
            r4.removeAllViews()
        L_0x0126:
            android.widget.FrameLayout r4 = r10.a()
            if (r4 == 0) goto L_0x0134
            android.widget.FrameLayout$LayoutParams r5 = new android.widget.FrameLayout$LayoutParams
            r5.<init>(r3, r3)
            r4.addView(r0, r5)
        L_0x0134:
            android.widget.FrameLayout r4 = r10.a()
            if (r4 != 0) goto L_0x013b
            goto L_0x013e
        L_0x013b:
            r4.setVisibility(r2)
        L_0x013e:
            android.widget.ImageView r4 = r10.j()
            if (r4 != 0) goto L_0x0145
            goto L_0x017a
        L_0x0145:
            r4.setVisibility(r1)
            goto L_0x017a
        L_0x0149:
            android.widget.ImageView r4 = r10.j()
            if (r4 != 0) goto L_0x0150
            goto L_0x0153
        L_0x0150:
            r4.setVisibility(r2)
        L_0x0153:
            android.widget.ImageView r4 = r10.j()
            if (r4 != 0) goto L_0x015a
            goto L_0x015f
        L_0x015a:
            com.sumsub.sns.core.widget.SNSStepState r5 = com.sumsub.sns.core.widget.SNSStepState.REJECTED
            com.sumsub.sns.core.widget.SNSStepStateKt.setSnsStepState(r4, r5)
        L_0x015f:
            android.widget.ImageView r4 = r10.j()
            if (r4 == 0) goto L_0x017a
            com.sumsub.sns.core.data.listener.SNSIconHandler r5 = r11.getIconHandler()
            android.content.Context r6 = r10.requireContext()
            com.sumsub.sns.core.data.listener.SNSIconHandler$SNSResultIcons r7 = com.sumsub.sns.core.data.listener.SNSIconHandler.SNSResultIcons.FAILURE
            java.lang.String r7 = r7.getImageName()
            android.graphics.drawable.Drawable r5 = r5.onResolveIcon(r6, r7)
            r4.setImageDrawable(r5)
        L_0x017a:
            if (r0 == 0) goto L_0x01a8
            android.widget.FrameLayout r11 = r10.a()
            if (r11 == 0) goto L_0x0185
            r11.removeAllViews()
        L_0x0185:
            android.widget.FrameLayout r11 = r10.a()
            if (r11 == 0) goto L_0x0193
            android.widget.FrameLayout$LayoutParams r4 = new android.widget.FrameLayout$LayoutParams
            r4.<init>(r3, r3)
            r11.addView(r0, r4)
        L_0x0193:
            android.widget.FrameLayout r11 = r10.a()
            if (r11 != 0) goto L_0x019a
            goto L_0x019d
        L_0x019a:
            r11.setVisibility(r2)
        L_0x019d:
            android.widget.ImageView r11 = r10.j()
            if (r11 != 0) goto L_0x01a4
            goto L_0x01d9
        L_0x01a4:
            r11.setVisibility(r1)
            goto L_0x01d9
        L_0x01a8:
            android.widget.ImageView r0 = r10.j()
            if (r0 != 0) goto L_0x01af
            goto L_0x01b2
        L_0x01af:
            r0.setVisibility(r2)
        L_0x01b2:
            android.widget.ImageView r0 = r10.j()
            if (r0 != 0) goto L_0x01b9
            goto L_0x01be
        L_0x01b9:
            com.sumsub.sns.core.widget.SNSStepState r1 = com.sumsub.sns.core.widget.SNSStepState.REJECTED
            com.sumsub.sns.core.widget.SNSStepStateKt.setSnsStepState(r0, r1)
        L_0x01be:
            android.widget.ImageView r0 = r10.j()
            if (r0 == 0) goto L_0x01d9
            com.sumsub.sns.core.data.listener.SNSIconHandler r11 = r11.getIconHandler()
            android.content.Context r1 = r10.requireContext()
            com.sumsub.sns.core.data.listener.SNSIconHandler$SNSResultIcons r2 = com.sumsub.sns.core.data.listener.SNSIconHandler.SNSResultIcons.FAILURE
            java.lang.String r2 = r2.getImageName()
            android.graphics.drawable.Drawable r11 = r11.onResolveIcon(r1, r2)
            r0.setImageDrawable(r11)
        L_0x01d9:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sns.presentation.screen.preview.photo.mrtd.a.a(com.sumsub.sns.presentation.screen.preview.photo.mrtd.b$a$a$b):void");
    }

    /* access modifiers changed from: private */
    public static final void a(a aVar, View view) {
        com.sumsub.sns.core.analytics.c.a(aVar.getAnalyticsDelegate(), aVar.getScreen(), Control.RetryButton, (Map) null, 4, (Object) null);
        aVar.getViewModel().c();
    }

    /* access modifiers changed from: private */
    public static final void a(a aVar, ValueAnimator valueAnimator) {
        ImageView g10 = aVar.g();
        if (g10 != null) {
            SNSStepStateKt.setSnsStepState(g10, ((double) valueAnimator.getAnimatedFraction()) < 0.2d ? SNSStepState.PROCESSING : SNSStepState.INIT);
        }
    }
}
