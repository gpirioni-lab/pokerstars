package com.sumsub.sns.geo.presentation;

import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;
import android.os.Build;
import android.os.Bundle;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.s0;
import androidx.fragment.app.x0;
import androidx.fragment.app.z;
import androidx.lifecycle.a1;
import androidx.lifecycle.b1;
import androidx.lifecycle.w;
import androidx.lifecycle.x0;
import com.sumsub.internal.R$id;
import com.sumsub.internal.R$layout;
import com.sumsub.sns.core.analytics.Control;
import com.sumsub.sns.core.analytics.Screen;
import com.sumsub.sns.core.common.b0;
import com.sumsub.sns.core.common.o;
import com.sumsub.sns.core.data.model.Document;
import com.sumsub.sns.core.data.model.DocumentType;
import com.sumsub.sns.core.presentation.BaseFragment;
import com.sumsub.sns.core.presentation.base.SNSViewModel;
import com.sumsub.sns.core.presentation.form.FormFragment;
import com.sumsub.sns.core.presentation.form.FormViewModelProvider;
import com.sumsub.sns.core.presentation.form.HostViewModel;
import com.sumsub.sns.core.widget.SNSImageView;
import com.sumsub.sns.core.widget.SNSStepState;
import com.sumsub.sns.core.widget.SNSStepStateKt;
import com.sumsub.sns.geo.presentation.f;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.l;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.n0;
import kotlin.jvm.internal.t;
import ln.m0;
import ln.o0;
import ln.w0;
import ln.y1;
import org.jetbrains.annotations.NotNull;
import sk.m;
import sk.u;
import sk.y;
import vh.h;
import vh.i;
import vh.j;

@Metadata(bv = {}, d1 = {"\u0000Ä\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 K2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u00020\u0004:\u0001\nB\u0007¢\u0006\u0004\ba\u0010bJ\u001c\u0010\n\u001a\u00020\t2\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005H\u0002J\b\u0010\u000b\u001a\u00020\tH\u0002J\b\u0010\f\u001a\u00020\tH\u0002J\u0010\u0010\n\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\rH\u0002J\b\u0010\u000f\u001a\u00020\tH\u0002J\b\u0010\n\u001a\u00020\tH\u0002J\u0010\u0010\n\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002J\u0010\u0010\n\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u0012H\u0002J\u0010\u0010\n\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\u0013H\u0002J\b\u0010\u0015\u001a\u00020\tH\u0002J\b\u0010\u0016\u001a\u00020\tH\u0002J\b\u0010\u0017\u001a\u00020\tH\u0002J\u0010\u0010\n\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u0018H\u0002J\u0010\u0010\n\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u0019H\u0002J\b\u0010\u001a\u001a\u00020\tH\u0002J\b\u0010\u001c\u001a\u00020\u001bH\u0014J\u001a\u0010!\u001a\u00020\t2\u0006\u0010\u001e\u001a\u00020\u001d2\b\u0010 \u001a\u0004\u0018\u00010\u001fH\u0016J\u0012\u0010\"\u001a\u00020\t2\b\u0010 \u001a\u0004\u0018\u00010\u001fH\u0014J\b\u0010#\u001a\u00020\tH\u0016J\u0010\u0010%\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020$H\u0014J\u001a\u0010\n\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u00022\b\u0010 \u001a\u0004\u0018\u00010\u001fH\u0014R$\u0010)\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060'\u0018\u00010&8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\n\u0010(R\u0016\u0010+\u001a\u00020\u00078\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010*R\u0018\u0010.\u001a\u0004\u0018\u00010,8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010-R\u0014\u00102\u001a\u00020/8\u0002X\u0004¢\u0006\u0006\n\u0004\b0\u00101R\u0014\u00104\u001a\u00020/8\u0002X\u0004¢\u0006\u0006\n\u0004\b3\u00101R\u001b\u00109\u001a\u00020\u00038TX\u0002¢\u0006\f\n\u0004\b5\u00106\u001a\u0004\b7\u00108R\u0016\u0010=\u001a\u00020:8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b;\u0010<R\u0016\u0010@\u001a\u0004\u0018\u00010>8BX\u0004¢\u0006\u0006\u001a\u0004\b0\u0010?R\u0016\u0010D\u001a\u0004\u0018\u00010A8BX\u0004¢\u0006\u0006\u001a\u0004\bB\u0010CR\u0016\u0010F\u001a\u0004\u0018\u00010A8BX\u0004¢\u0006\u0006\u001a\u0004\bE\u0010CR\u0016\u0010J\u001a\u0004\u0018\u00010G8BX\u0004¢\u0006\u0006\u001a\u0004\bH\u0010IR\u0016\u0010L\u001a\u0004\u0018\u00010A8BX\u0004¢\u0006\u0006\u001a\u0004\bK\u0010CR\u0016\u0010P\u001a\u0004\u0018\u00010M8BX\u0004¢\u0006\u0006\u001a\u0004\bN\u0010OR\u0016\u0010R\u001a\u0004\u0018\u00010M8BX\u0004¢\u0006\u0006\u001a\u0004\bQ\u0010OR\u0016\u0010S\u001a\u0004\u0018\u00010>8BX\u0004¢\u0006\u0006\u001a\u0004\b5\u0010?R\u0016\u0010V\u001a\u0004\u0018\u00010T8BX\u0004¢\u0006\u0006\u001a\u0004\b3\u0010UR\u0016\u0010Y\u001a\u0004\u0018\u00010W8BX\u0004¢\u0006\u0006\u001a\u0004\b;\u0010XR\u0014\u0010\\\u001a\u00020:8VX\u0004¢\u0006\u0006\u001a\u0004\bZ\u0010[R\u0014\u0010`\u001a\u00020]8VX\u0004¢\u0006\u0006\u001a\u0004\b^\u0010_¨\u0006c"}, d2 = {"Lcom/sumsub/sns/geo/presentation/c;", "Lcom/sumsub/sns/core/presentation/BaseFragment;", "Lcom/sumsub/sns/geo/presentation/f;", "Lcom/sumsub/sns/geo/presentation/d;", "Lcom/sumsub/sns/core/presentation/form/FormViewModelProvider;", "", "", "", "grantResults", "", "a", "q", "j", "Landroid/location/Location;", "location", "b", "Lcom/sumsub/sns/geo/presentation/f$b;", "state", "Lcom/sumsub/sns/geo/presentation/f$f;", "Lcom/sumsub/sns/core/presentation/base/SNSViewModel$ShowPermissionDialog;", "event", "s", "p", "r", "Lcom/sumsub/sns/geo/presentation/f$d;", "Lcom/sumsub/sns/geo/presentation/f$g;", "c", "", "getLayoutId", "Landroid/view/View;", "view", "Landroid/os/Bundle;", "savedInstanceState", "onViewCreated", "onViewReady", "onStop", "Lcom/sumsub/sns/core/presentation/base/SNSViewModel$SNSViewModelEvent;", "handleEvent", "Landroidx/activity/result/c;", "", "Landroidx/activity/result/c;", "permissionLauncher", "Z", "locationSent", "Lln/y1;", "Lln/y1;", "locationTimeOut", "Landroid/location/LocationListener;", "d", "Landroid/location/LocationListener;", "gpslocationListener", "e", "networklocationListener", "f", "Lsk/m;", "o", "()Lcom/sumsub/sns/geo/presentation/d;", "viewModel", "Lcom/sumsub/sns/core/analytics/Screen;", "g", "Lcom/sumsub/sns/core/analytics/Screen;", "screenInternal", "Landroid/view/ViewGroup;", "()Landroid/view/ViewGroup;", "content", "Landroid/widget/TextView;", "n", "()Landroid/widget/TextView;", "title", "m", "subtitle", "Landroid/widget/ImageView;", "i", "()Landroid/widget/ImageView;", "icon", "h", "hint", "Landroid/widget/Button;", "k", "()Landroid/widget/Button;", "primaryButton", "l", "secondaryButton", "formContainer", "Lcom/sumsub/sns/core/data/model/Document;", "()Lcom/sumsub/sns/core/data/model/Document;", "document", "Lcom/sumsub/sns/core/presentation/form/FormFragment;", "()Lcom/sumsub/sns/core/presentation/form/FormFragment;", "formFragment", "getScreen", "()Lcom/sumsub/sns/core/analytics/Screen;", "screen", "Lcom/sumsub/sns/core/presentation/form/HostViewModel;", "getHostViewModel", "()Lcom/sumsub/sns/core/presentation/form/HostViewModel;", "hostViewModel", "<init>", "()V", "idensic-mobile-sdk-internal_release"}, k = 1, mv = {1, 7, 1})
public final class c extends BaseFragment<f, d> implements FormViewModelProvider {
    @NotNull

    /* renamed from: h  reason: collision with root package name */
    public static final a f35017h = new a((DefaultConstructorMarker) null);

    /* renamed from: m  reason: collision with root package name */
    private static final long f35018m = TimeUnit.MINUTES.toNanos(10);

    /* renamed from: a  reason: collision with root package name */
    private androidx.activity.result.c<String[]> f35019a;

    /* renamed from: b  reason: collision with root package name */
    private boolean f35020b;

    /* renamed from: c  reason: collision with root package name */
    private y1 f35021c;
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private final LocationListener f35022d = new vh.g(this);
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private final LocationListener f35023e = new h(this);
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    private final m f35024f = x0.c(this, n0.b(d.class), new f(new e(this)), new x0.a(this), new g(this));
    @NotNull

    /* renamed from: g  reason: collision with root package name */
    private Screen f35025g = Screen.GeolocationDetectionScreen;

    @Metadata(bv = {}, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0007\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002R\u0014\u0010\u0007\u001a\u00020\u00068\u0002XT¢\u0006\u0006\n\u0004\b\u0007\u0010\bR\u0014\u0010\t\u001a\u00020\u00068\u0006XT¢\u0006\u0006\n\u0004\b\t\u0010\bR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0014\u0010\r\u001a\u00020\u00068\u0006XT¢\u0006\u0006\n\u0004\b\r\u0010\bR\u0014\u0010\u000e\u001a\u00020\u00068\u0006XT¢\u0006\u0006\n\u0004\b\u000e\u0010\b¨\u0006\u0011"}, d2 = {"Lcom/sumsub/sns/geo/presentation/c$a;", "", "Lcom/sumsub/sns/core/data/model/Document;", "document", "Landroidx/fragment/app/Fragment;", "a", "", "ARGS_DOCUMENT", "Ljava/lang/String;", "FALLBACK_DOCUMENT", "", "LAST_KNOWN_EXPIRATION_IN_NANOS", "J", "REQUEST_FALLBACK", "TAG", "<init>", "()V", "idensic-mobile-sdk-internal_release"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final Fragment a(@NotNull Document document) {
            c cVar = new c();
            Bundle bundle = new Bundle();
            bundle.putParcelable("ARGS_DOCUMENT", document);
            cVar.setArguments(bundle);
            return cVar;
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H@"}, d2 = {"Lln/m0;", "", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    @kotlin.coroutines.jvm.internal.f(c = "com.sumsub.sns.geo.presentation.SNSGeoFragment$enableLocationUpdates$1", f = "SNSGeoFragment.kt", l = {206}, m = "invokeSuspend")
    static final class b extends l implements Function2<m0, kotlin.coroutines.d<? super Unit>, Object> {

        /* renamed from: a  reason: collision with root package name */
        int f35026a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ c f35027b;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        b(c cVar, kotlin.coroutines.d<? super b> dVar) {
            super(2, dVar);
            this.f35027b = cVar;
        }

        /* renamed from: a */
        public final Object invoke(@NotNull m0 m0Var, kotlin.coroutines.d<? super Unit> dVar) {
            return ((b) create(m0Var, dVar)).invokeSuspend(Unit.f39065a);
        }

        @NotNull
        public final kotlin.coroutines.d<Unit> create(Object obj, @NotNull kotlin.coroutines.d<?> dVar) {
            return new b(this.f35027b, dVar);
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            Object f10 = d.f();
            int i10 = this.f35026a;
            if (i10 == 0) {
                u.b(obj);
                this.f35026a = 1;
                if (w0.a(30000, this) == f10) {
                    return f10;
                }
            } else if (i10 == 1) {
                u.b(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            this.f35027b.a();
            this.f35027b.getViewModel().e();
            return Unit.f39065a;
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "a", "()V"}, k = 3, mv = {1, 7, 1})
    /* renamed from: com.sumsub.sns.geo.presentation.c$c  reason: collision with other inner class name */
    static final class C0592c extends t implements Function0<Unit> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ c f35028a;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        C0592c(c cVar) {
            super(0);
            this.f35028a = cVar;
        }

        public final void a() {
            BaseFragment.finish$default(this.f35028a, (o) null, (Object) null, (Long) null, 7, (Object) null);
        }

        public /* bridge */ /* synthetic */ Object invoke() {
            a();
            return Unit.f39065a;
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "a", "()V"}, k = 3, mv = {1, 7, 1})
    static final class d extends t implements Function0<Unit> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ c f35029a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ SNSViewModel.ShowPermissionDialog f35030b;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        d(c cVar, SNSViewModel.ShowPermissionDialog showPermissionDialog) {
            super(0);
            this.f35029a = cVar;
            this.f35030b = showPermissionDialog;
        }

        public final void a() {
            this.f35029a.getViewModel().a(this.f35030b.getDialogId());
        }

        public /* bridge */ /* synthetic */ Object invoke() {
            a();
            return Unit.f39065a;
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/lifecycle/u0;", "VM", "Landroidx/fragment/app/Fragment;", "a", "()Landroidx/fragment/app/Fragment;"}, k = 3, mv = {1, 7, 1})
    public static final class e extends t implements Function0<Fragment> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Fragment f35031a;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public e(Fragment fragment) {
            super(0);
            this.f35031a = fragment;
        }

        @NotNull
        /* renamed from: a */
        public final Fragment invoke() {
            return this.f35031a;
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/lifecycle/u0;", "VM", "Landroidx/lifecycle/a1;", "a", "()Landroidx/lifecycle/a1;"}, k = 3, mv = {1, 7, 1})
    public static final class f extends t implements Function0<a1> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Function0 f35032a;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public f(Function0 function0) {
            super(0);
            this.f35032a = function0;
        }

        @NotNull
        /* renamed from: a */
        public final a1 invoke() {
            return ((b1) this.f35032a.invoke()).getViewModelStore();
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Landroidx/lifecycle/x0$b;", "a", "()Landroidx/lifecycle/x0$b;"}, k = 3, mv = {1, 7, 1})
    static final class g extends t implements Function0<x0.b> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ c f35033a;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        g(c cVar) {
            super(0);
            this.f35033a = cVar;
        }

        @NotNull
        /* renamed from: a */
        public final x0.b invoke() {
            c cVar = this.f35033a;
            return new e(cVar, cVar.getServiceLocator(), this.f35033a.getArguments());
        }
    }

    /* access modifiers changed from: private */
    public static final void c(c cVar, View view) {
        cVar.c();
    }

    private final ViewGroup d() {
        View view = getView();
        if (view != null) {
            return (ViewGroup) view.findViewById(R$id.sns_fragment_content);
        }
        return null;
    }

    private final Document e() {
        Object obj;
        Bundle arguments = getArguments();
        if (arguments == null) {
            return null;
        }
        if (Build.VERSION.SDK_INT >= 33) {
            obj = arguments.getParcelable("ARGS_DOCUMENT", Document.class);
        } else {
            obj = (Document) arguments.getParcelable("ARGS_DOCUMENT");
        }
        return (Document) obj;
    }

    private final ViewGroup f() {
        View view = getView();
        if (view != null) {
            return (ViewGroup) view.findViewById(R$id.sns_form_placeholder);
        }
        return null;
    }

    private final FormFragment g() {
        Fragment m02 = getChildFragmentManager().m0(R$id.sns_form_placeholder);
        if (m02 instanceof FormFragment) {
            return (FormFragment) m02;
        }
        return null;
    }

    private final TextView h() {
        View view = getView();
        if (view != null) {
            return (TextView) view.findViewById(R$id.sns_hint);
        }
        return null;
    }

    private final ImageView i() {
        View view = getView();
        if (view != null) {
            return (ImageView) view.findViewById(R$id.sns_icon);
        }
        return null;
    }

    private final void j() {
        LocationManager locationManager;
        this.f35025g = Screen.GeolocationDetectionScreen;
        this.f35020b = false;
        s();
        Object systemService = requireActivity().getSystemService("location");
        if (systemService instanceof LocationManager) {
            locationManager = (LocationManager) systemService;
        } else {
            locationManager = null;
        }
        if (locationManager != null) {
            Location lastKnownLocation = locationManager.getLastKnownLocation("gps");
            if (lastKnownLocation == null) {
                lastKnownLocation = locationManager.getLastKnownLocation("network");
            }
            if (lastKnownLocation == null || SystemClock.elapsedRealtimeNanos() - lastKnownLocation.getElapsedRealtimeNanos() >= f35018m) {
                b();
                return;
            }
            com.sumsub.sns.geo.a aVar = com.sumsub.sns.geo.a.f34974a;
            com.sumsub.sns.geo.a.a(aVar, "SumSubGeo", "Using last known location: " + lastKnownLocation, (Throwable) null, 4, (Object) null);
            a(lastKnownLocation);
        }
    }

    private final Button k() {
        View view = getView();
        if (view != null) {
            return (Button) view.findViewById(R$id.sns_primary_button);
        }
        return null;
    }

    private final Button l() {
        View view = getView();
        if (view != null) {
            return (Button) view.findViewById(R$id.sns_secondary_button);
        }
        return null;
    }

    private final TextView m() {
        View view = getView();
        if (view != null) {
            return (TextView) view.findViewById(R$id.sns_subtitle);
        }
        return null;
    }

    private final TextView n() {
        View view = getView();
        if (view != null) {
            return (TextView) view.findViewById(R$id.sns_title);
        }
        return null;
    }

    private final void p() {
        getViewModel().showProgress(false);
    }

    private final void q() {
        com.sumsub.sns.geo.a.a(com.sumsub.sns.geo.a.f34974a, "SumSubGeo", "Requesting permissions", (Throwable) null, 4, (Object) null);
        androidx.activity.result.c<String[]> cVar = this.f35019a;
        if (cVar != null) {
            cVar.a(getViewModel().c());
        }
    }

    private final void r() {
        this.f35025g = Screen.GeolocationFormScreen;
        ViewGroup d10 = d();
        if (d10 != null) {
            d10.setVisibility(4);
        }
        BaseFragment.finish$default(this, new o.b(false, 1, (DefaultConstructorMarker) null), (Object) null, (Long) null, 6, (Object) null);
    }

    private final void s() {
        TextView n10 = n();
        if (n10 != null) {
            n10.setVisibility(4);
        }
        TextView m10 = m();
        if (m10 != null) {
            m10.setVisibility(4);
        }
        ImageView i10 = i();
        if (i10 != null) {
            i10.setVisibility(4);
        }
        TextView h10 = h();
        if (h10 != null) {
            h10.setVisibility(4);
        }
        Button k10 = k();
        if (k10 != null) {
            k10.setVisibility(8);
        }
        Button l10 = l();
        if (l10 != null) {
            l10.setVisibility(8);
        }
        ViewGroup f10 = f();
        if (f10 != null) {
            f10.setVisibility(4);
        }
        getViewModel().showProgress(true);
    }

    @NotNull
    public HostViewModel getHostViewModel() {
        return getViewModel();
    }

    /* access modifiers changed from: protected */
    public int getLayoutId() {
        return R$layout.sns_fragment_geo;
    }

    @NotNull
    public Screen getScreen() {
        return this.f35025g;
    }

    /* access modifiers changed from: protected */
    public void handleEvent(@NotNull SNSViewModel.SNSViewModelEvent sNSViewModelEvent) {
        super.handleEvent(sNSViewModelEvent);
        if (sNSViewModelEvent instanceof SNSViewModel.ShowPermissionDialog) {
            a((SNSViewModel.ShowPermissionDialog) sNSViewModelEvent);
        }
    }

    /* access modifiers changed from: protected */
    @NotNull
    /* renamed from: o */
    public d getViewModel() {
        return (d) this.f35024f.getValue();
    }

    public void onStop() {
        a();
        super.onStop();
    }

    public void onViewCreated(@NotNull View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        this.f35019a = registerForActivityResult(new b0.f(), new j(this));
    }

    /* access modifiers changed from: protected */
    public void onViewReady(Bundle bundle) {
        DocumentType type;
        String c10;
        super.onViewReady(bundle);
        Document e10 = e();
        if (e10 != null && (type = e10.getType()) != null && (c10 = type.c()) != null) {
            getViewModel().a(c10);
        }
    }

    /* access modifiers changed from: private */
    public static final void a(c cVar, Location location) {
        com.sumsub.sns.geo.a aVar = com.sumsub.sns.geo.a.f34974a;
        com.sumsub.sns.geo.a.a(aVar, "SumSubGeo", "onLocationChanged: location=" + location, (Throwable) null, 4, (Object) null);
        cVar.a(location);
    }

    /* access modifiers changed from: private */
    public static final void b(c cVar, Location location) {
        com.sumsub.sns.geo.a aVar = com.sumsub.sns.geo.a.f34974a;
        com.sumsub.sns.geo.a.a(aVar, "SumSubGeo", "onLocationChanged: location=" + location, (Throwable) null, 4, (Object) null);
        cVar.a(location);
    }

    private final void c() {
        com.sumsub.sns.core.analytics.c.a(getAnalyticsDelegate(), getScreen(), Control.SkipButton, (Map) null, 4, (Object) null);
        Bundle bundle = new Bundle();
        bundle.putParcelable("geo_fallback_document", e());
        Unit unit = Unit.f39065a;
        z.c(this, "geo_request_fallback", bundle);
    }

    /* access modifiers changed from: private */
    public static final void d(c cVar, View view) {
        cVar.getViewModel().f();
    }

    /* access modifiers changed from: private */
    public static final void f(c cVar, View view) {
        cVar.j();
    }

    /* access modifiers changed from: private */
    public static final void g(c cVar, View view) {
        cVar.c();
    }

    /* access modifiers changed from: private */
    public static final void a(c cVar, Map map) {
        cVar.a((Map<String, Boolean>) map);
    }

    private final void b() {
        com.sumsub.sns.geo.a.a(com.sumsub.sns.geo.a.f34974a, "SumSubGeo", "enableLocationUpdates", (Throwable) null, 4, (Object) null);
        Object systemService = requireActivity().getSystemService("location");
        LocationManager locationManager = systemService instanceof LocationManager ? (LocationManager) systemService : null;
        if (locationManager != null) {
            this.f35020b = false;
            boolean isProviderEnabled = locationManager.isProviderEnabled("gps");
            if (isProviderEnabled) {
                locationManager.requestLocationUpdates("gps", TimeUnit.SECONDS.toMillis(5), 0.0f, this.f35022d);
            }
            boolean isProviderEnabled2 = locationManager.isProviderEnabled("network");
            if (isProviderEnabled2) {
                locationManager.requestLocationUpdates("network", TimeUnit.SECONDS.toMillis(5), 0.0f, this.f35023e);
            }
            if (isProviderEnabled || isProviderEnabled2) {
                this.f35021c = k.d(w.a(this), (CoroutineContext) null, (o0) null, new b(this, (kotlin.coroutines.d<? super b>) null), 3, (Object) null);
            } else {
                getViewModel().e();
            }
        }
    }

    private final void a(Map<String, Boolean> map) {
        getViewModel().a(map);
    }

    /* access modifiers changed from: private */
    public static final void e(c cVar, View view) {
        com.sumsub.sns.core.analytics.c.a(cVar.getAnalyticsDelegate(), cVar.getScreen(), Control.ContinueButton, (Map) null, 4, (Object) null);
        cVar.getViewModel().g();
    }

    /* access modifiers changed from: protected */
    /* renamed from: a */
    public void handleState(@NotNull f fVar, Bundle bundle) {
        com.sumsub.sns.geo.a aVar = com.sumsub.sns.geo.a.f34974a;
        com.sumsub.sns.geo.a.a(aVar, "SumSubGeo", "handleViewStateChange: " + fVar, (Throwable) null, 4, (Object) null);
        p();
        if (fVar instanceof f.c) {
            s();
        } else if (fVar instanceof f.b) {
            a((f.b) fVar);
        } else if (fVar instanceof f.C0595f) {
            a((f.C0595f) fVar);
        } else if (fVar instanceof f.d) {
            a((f.d) fVar);
        } else if (fVar instanceof f.e) {
            j();
        } else if (fVar instanceof f.a) {
            r();
        } else if (fVar instanceof f.g) {
            a((f.g) fVar);
        }
    }

    private final void a(Location location) {
        com.sumsub.sns.geo.a aVar = com.sumsub.sns.geo.a.f34974a;
        com.sumsub.sns.geo.a.a(aVar, "SumSubGeo", "Send location: " + location, (Throwable) null, 4, (Object) null);
        if (!this.f35020b) {
            if (e() != null) {
                getViewModel().a(location);
            }
            this.f35020b = true;
            a();
        }
    }

    /* access modifiers changed from: private */
    public static final void b(c cVar, View view) {
        cVar.c();
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v3, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v3, resolved type: android.location.LocationManager} */
    /* access modifiers changed from: private */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void a() {
        /*
            r6 = this;
            com.sumsub.sns.geo.a r0 = com.sumsub.sns.geo.a.f34974a
            java.lang.String r1 = "SumSubGeo"
            java.lang.String r2 = "disableLocationUpdates"
            r3 = 0
            r4 = 4
            r5 = 0
            com.sumsub.sns.geo.a.a(r0, r1, r2, r3, r4, r5)
            ln.y1 r0 = r6.f35021c
            r1 = 0
            if (r0 == 0) goto L_0x0015
            r2 = 1
            ln.y1.a.a(r0, r1, r2, r1)
        L_0x0015:
            r6.f35021c = r1
            androidx.fragment.app.s r0 = r6.requireActivity()
            java.lang.String r2 = "location"
            java.lang.Object r0 = r0.getSystemService(r2)
            boolean r2 = r0 instanceof android.location.LocationManager
            if (r2 == 0) goto L_0x0028
            r1 = r0
            android.location.LocationManager r1 = (android.location.LocationManager) r1
        L_0x0028:
            if (r1 != 0) goto L_0x002b
            return
        L_0x002b:
            android.location.LocationListener r0 = r6.f35022d
            r1.removeUpdates(r0)
            android.location.LocationListener r0 = r6.f35023e
            r1.removeUpdates(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sns.geo.presentation.c.a():void");
    }

    private final void a(f.b bVar) {
        this.f35025g = Screen.GeolocationDetectionScreen;
        getAnalyticsDelegate().b();
        TextView n10 = n();
        if (n10 != null) {
            n10.setText(bVar.d());
        }
        TextView n11 = n();
        if (n11 != null) {
            n11.setVisibility(0);
        }
        TextView m10 = m();
        if (m10 != null) {
            m10.setText(bVar.c());
        }
        TextView m11 = m();
        if (m11 != null) {
            m11.setVisibility(0);
        }
        ViewGroup f10 = f();
        if (f10 != null) {
            f10.setVisibility(8);
        }
        ImageView i10 = i();
        if (i10 != null) {
            i10.setVisibility(0);
        }
        ImageView i11 = i();
        SNSImageView sNSImageView = i11 instanceof SNSImageView ? (SNSImageView) i11 : null;
        if (sNSImageView != null) {
            SNSStepStateKt.setSnsStepState(sNSImageView, SNSStepState.INIT);
        }
        ImageView i12 = i();
        if (i12 != null) {
            i12.setImageDrawable(b0.f33428a.getIconHandler().onResolveIcon(requireContext(), bVar.f()));
        }
        TextView h10 = h();
        if (h10 != null) {
            h10.setText(bVar.e());
        }
        TextView h11 = h();
        if (h11 != null) {
            h11.setVisibility(0);
        }
        Button k10 = k();
        if (k10 != null) {
            k10.setText(bVar.a());
        }
        Button k11 = k();
        if (k11 != null) {
            k11.setVisibility(0);
        }
        Button k12 = k();
        if (k12 != null) {
            k12.setOnClickListener(new vh.c(this));
        }
        Button l10 = l();
        if (l10 != null) {
            l10.setText(bVar.b());
        }
        Button l11 = l();
        if (l11 != null) {
            l11.setVisibility(0);
        }
        Button l12 = l();
        if (l12 != null) {
            l12.setOnClickListener(new vh.d(this));
        }
    }

    /* access modifiers changed from: private */
    public static final void a(c cVar, View view) {
        LocationManager locationManager = (LocationManager) androidx.core.content.a.getSystemService(cVar.requireContext(), LocationManager.class);
        boolean a10 = locationManager != null ? androidx.core.location.d.a(locationManager) : true;
        cVar.getAnalyticsDelegate().a(cVar.getScreen(), Control.StartButton, m0.f(y.a("IS_LOCATION_ENABLED", String.valueOf(a10))));
        if (a10) {
            cVar.q();
            return;
        }
        com.sumsub.sns.geo.a.a(com.sumsub.sns.geo.a.f34974a, "SumSubGeo", "Asking the user to enable location in settings", (Throwable) null, 4, (Object) null);
        cVar.getViewModel().d();
    }

    private final void a(f.C0595f fVar) {
        this.f35025g = Screen.GeolocationDetectionScreen;
        TextView n10 = n();
        if (n10 != null) {
            n10.setText(fVar.d());
        }
        TextView n11 = n();
        if (n11 != null) {
            n11.setVisibility(0);
        }
        TextView m10 = m();
        if (m10 != null) {
            m10.setText(fVar.c());
        }
        TextView m11 = m();
        if (m11 != null) {
            m11.setVisibility(0);
        }
        ViewGroup f10 = f();
        if (f10 != null) {
            f10.setVisibility(8);
        }
        ImageView i10 = i();
        if (i10 != null) {
            i10.setVisibility(0);
        }
        ImageView i11 = i();
        SNSImageView sNSImageView = i11 instanceof SNSImageView ? (SNSImageView) i11 : null;
        if (sNSImageView != null) {
            SNSStepStateKt.setSnsStepState(sNSImageView, SNSStepState.INIT);
        }
        ImageView i12 = i();
        if (i12 != null) {
            i12.setImageDrawable(b0.f33428a.getIconHandler().onResolveIcon(requireContext(), fVar.f()));
        }
        TextView h10 = h();
        if (h10 != null) {
            h10.setText(fVar.e());
        }
        TextView h11 = h();
        if (h11 != null) {
            h11.setVisibility(0);
        }
        Button k10 = k();
        if (k10 != null) {
            k10.setText(fVar.a());
        }
        Button k11 = k();
        if (k11 != null) {
            k11.setVisibility(0);
        }
        Button k12 = k();
        if (k12 != null) {
            k12.setOnClickListener(new vh.a(this));
        }
        Button l10 = l();
        if (l10 != null) {
            l10.setText(fVar.b());
        }
        Button l11 = l();
        if (l11 != null) {
            l11.setVisibility(0);
        }
        Button l12 = l();
        if (l12 != null) {
            l12.setOnClickListener(new vh.b(this));
        }
    }

    private final void a(SNSViewModel.ShowPermissionDialog showPermissionDialog) {
        com.sumsub.sns.core.android.b.f33405a.a(requireActivity(), showPermissionDialog.getMessage(), showPermissionDialog.getPositiveButton(), showPermissionDialog.getNegativeButton(), new C0592c(this), new d(this, showPermissionDialog)).show();
    }

    private final void a(f.d dVar) {
        this.f35025g = Screen.GeolocationFormScreen;
        getAnalyticsDelegate().d();
        TextView n10 = n();
        if (n10 != null) {
            n10.setVisibility(8);
        }
        TextView m10 = m();
        if (m10 != null) {
            m10.setVisibility(8);
        }
        ImageView i10 = i();
        if (i10 != null) {
            i10.setVisibility(8);
        }
        TextView h10 = h();
        if (h10 != null) {
            h10.setVisibility(8);
        }
        Button l10 = l();
        if (l10 != null) {
            l10.setVisibility(8);
        }
        ViewGroup f10 = f();
        if (f10 != null) {
            f10.setVisibility(0);
        }
        if (g() == null) {
            s0 q10 = getChildFragmentManager().q();
            q10.q(R$id.sns_form_placeholder, FormFragment.Companion.newInstance("SumSubGeo"));
            q10.k();
        }
        View currentFocus = requireActivity().getCurrentFocus();
        if (currentFocus != null) {
            com.sumsub.sns.core.common.h.c(currentFocus);
        }
        Button k10 = k();
        if (k10 != null) {
            k10.setText(dVar.a());
        }
        Button k11 = k();
        if (k11 != null) {
            k11.setVisibility(0);
        }
        Button k12 = k();
        if (k12 != null) {
            k12.setOnClickListener(new i(this));
        }
    }

    private final void a(f.g gVar) {
        this.f35025g = Screen.GeolocationUnknownScreen;
        getAnalyticsDelegate().b();
        TextView n10 = n();
        if (n10 != null) {
            n10.setText(gVar.d());
        }
        TextView n11 = n();
        if (n11 != null) {
            n11.setVisibility(0);
        }
        TextView m10 = m();
        if (m10 != null) {
            m10.setText(gVar.c());
        }
        TextView m11 = m();
        if (m11 != null) {
            m11.setVisibility(0);
        }
        ViewGroup f10 = f();
        if (f10 != null) {
            f10.setVisibility(8);
        }
        ImageView i10 = i();
        if (i10 != null) {
            i10.setVisibility(0);
        }
        ImageView i11 = i();
        SNSImageView sNSImageView = i11 instanceof SNSImageView ? (SNSImageView) i11 : null;
        if (sNSImageView != null) {
            SNSStepStateKt.setSnsStepState(sNSImageView, SNSStepState.INIT);
        }
        ImageView i12 = i();
        if (i12 != null) {
            i12.setImageDrawable(b0.f33428a.getIconHandler().onResolveIcon(requireContext(), gVar.e()));
        }
        TextView h10 = h();
        if (h10 != null) {
            h10.setVisibility(8);
        }
        Button k10 = k();
        if (k10 != null) {
            k10.setText(gVar.a());
        }
        Button k11 = k();
        if (k11 != null) {
            k11.setVisibility(0);
        }
        Button k12 = k();
        if (k12 != null) {
            k12.setOnClickListener(new vh.e(this));
        }
        Button l10 = l();
        if (l10 != null) {
            l10.setText(gVar.b());
        }
        Button l11 = l();
        if (l11 != null) {
            l11.setVisibility(0);
        }
        Button l12 = l();
        if (l12 != null) {
            l12.setOnClickListener(new vh.f(this));
        }
    }
}
