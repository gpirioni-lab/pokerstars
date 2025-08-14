package com.sumsub.sns.presentation.screen.preview.applicantdata;

import android.content.DialogInterface;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.s0;
import androidx.fragment.app.x0;
import androidx.lifecycle.a1;
import androidx.lifecycle.b1;
import androidx.lifecycle.x0;
import com.google.android.material.dialog.MaterialAlertDialogBuilder;
import com.sumsub.internal.R$id;
import com.sumsub.internal.R$layout;
import com.sumsub.sns.core.analytics.Control;
import com.sumsub.sns.core.common.LifecycleAwareFindView;
import com.sumsub.sns.core.common.h;
import com.sumsub.sns.core.common.w;
import com.sumsub.sns.core.data.model.Document;
import com.sumsub.sns.core.presentation.base.SNSViewModel;
import com.sumsub.sns.core.presentation.form.FormFragment;
import com.sumsub.sns.core.presentation.form.FormViewModelProvider;
import com.sumsub.sns.core.presentation.form.HostViewModel;
import com.sumsub.sns.core.presentation.helper.ThemeHelper;
import com.sumsub.sns.core.theme.SNSMetricElement;
import com.sumsub.sns.presentation.screen.preview.applicantdata.c;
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

@Metadata(bv = {}, d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 32\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u00020\u0004:\u0001\u0012B\u0007¢\u0006\u0004\b2\u0010\u0017J\b\u0010\u0006\u001a\u00020\u0005H\u0002J\b\u0010\b\u001a\u00020\u0007H\u0014J\u001a\u0010\r\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016J\u0010\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u000eH\u0014J\u001a\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u00022\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0014R!\u0010\u0018\u001a\u00020\u00038TX\u0002¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u0012\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0014\u0010\u0015R\u001d\u0010\u001d\u001a\u0004\u0018\u00010\u00198BX\u0002¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u0012\u0010\u001cR\u001d\u0010\"\u001a\u0004\u0018\u00010\u001e8BX\u0002¢\u0006\f\n\u0004\b\u001f\u0010\u001b\u001a\u0004\b \u0010!R\u001d\u0010#\u001a\u0004\u0018\u00010\u001e8BX\u0002¢\u0006\f\n\u0004\b \u0010\u001b\u001a\u0004\b\u001f\u0010!R\u001d\u0010'\u001a\u0004\u0018\u00010$8BX\u0002¢\u0006\f\n\u0004\b%\u0010\u001b\u001a\u0004\b%\u0010&R\u0018\u0010*\u001a\u0004\u0018\u00010(8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010)R\u0016\u0010-\u001a\u0004\u0018\u00010+8BX\u0004¢\u0006\u0006\u001a\u0004\b\u001a\u0010,R\u0014\u00101\u001a\u00020.8VX\u0004¢\u0006\u0006\u001a\u0004\b/\u00100¨\u00064"}, d2 = {"Lcom/sumsub/sns/presentation/screen/preview/applicantdata/b;", "Lcom/sumsub/sns/presentation/screen/preview/a;", "Lcom/sumsub/sns/presentation/screen/preview/applicantdata/c$d;", "Lcom/sumsub/sns/presentation/screen/preview/applicantdata/c;", "Lcom/sumsub/sns/core/presentation/form/FormViewModelProvider;", "", "h", "", "getLayoutId", "Landroid/view/View;", "view", "Landroid/os/Bundle;", "savedInstanceState", "onViewCreated", "Lcom/sumsub/sns/core/presentation/base/SNSViewModel$SNSViewModelEvent;", "event", "handleEvent", "state", "a", "Lsk/m;", "f", "()Lcom/sumsub/sns/presentation/screen/preview/applicantdata/c;", "getViewModel$annotations", "()V", "viewModel", "Landroid/widget/Button;", "b", "Lcom/sumsub/sns/core/common/LifecycleAwareFindView;", "()Landroid/widget/Button;", "btnContinue", "Landroid/widget/TextView;", "c", "d", "()Landroid/widget/TextView;", "tvTitle", "tvSubtitle", "Landroid/view/ViewGroup;", "e", "()Landroid/view/ViewGroup;", "vgContent", "Lcom/sumsub/sns/domain/c;", "Lcom/sumsub/sns/domain/c;", "resources", "Lcom/sumsub/sns/core/presentation/form/FormFragment;", "()Lcom/sumsub/sns/core/presentation/form/FormFragment;", "formFragment", "Lcom/sumsub/sns/core/presentation/form/HostViewModel;", "getHostViewModel", "()Lcom/sumsub/sns/core/presentation/form/HostViewModel;", "hostViewModel", "<init>", "g", "idensic-mobile-sdk-internal_release"}, k = 1, mv = {1, 7, 1})
public final class b extends com.sumsub.sns.presentation.screen.preview.a<c.d, c> implements FormViewModelProvider {
    @NotNull

    /* renamed from: g  reason: collision with root package name */
    public static final a f35297g = new a((DefaultConstructorMarker) null);

    /* renamed from: h  reason: collision with root package name */
    static final /* synthetic */ l<Object>[] f35298h = {n0.j(new e0(b.class, "btnContinue", "getBtnContinue()Landroid/widget/Button;", 0)), n0.j(new e0(b.class, "tvTitle", "getTvTitle()Landroid/widget/TextView;", 0)), n0.j(new e0(b.class, "tvSubtitle", "getTvSubtitle()Landroid/widget/TextView;", 0)), n0.j(new e0(b.class, "vgContent", "getVgContent()Landroid/view/ViewGroup;", 0))};
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final m f35299a = x0.c(this, n0.b(c.class), new c(new C0607b(this)), new x0.a(this), new d(this));
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final LifecycleAwareFindView f35300b = w.a(this, R$id.sns_primary_button);
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final LifecycleAwareFindView f35301c = w.a(this, R$id.sns_title);
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private final LifecycleAwareFindView f35302d = w.a(this, R$id.sns_subtitle);
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private final LifecycleAwareFindView f35303e = w.a(this, R$id.sns_fragment_content);

    /* renamed from: f  reason: collision with root package name */
    private com.sumsub.sns.domain.c f35304f;

    @Metadata(bv = {}, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002R\u0014\u0010\u0007\u001a\u00020\u00068\u0002XT¢\u0006\u0006\n\u0004\b\u0007\u0010\bR\u0014\u0010\t\u001a\u00020\u00068\u0006XT¢\u0006\u0006\n\u0004\b\t\u0010\b¨\u0006\f"}, d2 = {"Lcom/sumsub/sns/presentation/screen/preview/applicantdata/b$a;", "", "Lcom/sumsub/sns/core/data/model/Document;", "document", "Landroidx/fragment/app/Fragment;", "a", "", "ARGS_DOCUMENT", "Ljava/lang/String;", "TAG", "<init>", "()V", "idensic-mobile-sdk-internal_release"}, k = 1, mv = {1, 7, 1})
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

    @Metadata(bv = {}, d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/lifecycle/u0;", "VM", "Landroidx/fragment/app/Fragment;", "a", "()Landroidx/fragment/app/Fragment;"}, k = 3, mv = {1, 7, 1})
    /* renamed from: com.sumsub.sns.presentation.screen.preview.applicantdata.b$b  reason: collision with other inner class name */
    public static final class C0607b extends t implements Function0<Fragment> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Fragment f35305a;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public C0607b(Fragment fragment) {
            super(0);
            this.f35305a = fragment;
        }

        @NotNull
        /* renamed from: a */
        public final Fragment invoke() {
            return this.f35305a;
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/lifecycle/u0;", "VM", "Landroidx/lifecycle/a1;", "a", "()Landroidx/lifecycle/a1;"}, k = 3, mv = {1, 7, 1})
    public static final class c extends t implements Function0<a1> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Function0 f35306a;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public c(Function0 function0) {
            super(0);
            this.f35306a = function0;
        }

        @NotNull
        /* renamed from: a */
        public final a1 invoke() {
            return ((b1) this.f35306a.invoke()).getViewModelStore();
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Landroidx/lifecycle/x0$b;", "a", "()Landroidx/lifecycle/x0$b;"}, k = 3, mv = {1, 7, 1})
    static final class d extends t implements Function0<x0.b> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ b f35307a;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        d(b bVar) {
            super(0);
            this.f35307a = bVar;
        }

        @NotNull
        /* renamed from: a */
        public final x0.b invoke() {
            Document document;
            Bundle arguments = this.f35307a.getArguments();
            if (arguments != null) {
                document = (Document) arguments.getParcelable("ARGS_DOCUMENT");
            } else {
                document = null;
            }
            b bVar = this.f35307a;
            return new d(document, bVar, bVar.getServiceLocator(), this.f35307a.getArguments());
        }
    }

    private final FormFragment b() {
        Fragment m02 = getChildFragmentManager().m0(R$id.sns_content);
        if (m02 instanceof FormFragment) {
            return (FormFragment) m02;
        }
        return null;
    }

    private final TextView c() {
        return (TextView) this.f35302d.a(this, f35298h[2]);
    }

    private final TextView d() {
        return (TextView) this.f35301c.a(this, f35298h[1]);
    }

    private final ViewGroup e() {
        return (ViewGroup) this.f35303e.a(this, f35298h[3]);
    }

    private final void h() {
        if (b() == null) {
            s0 q10 = getChildFragmentManager().q();
            q10.q(R$id.sns_content, FormFragment.Companion.newInstance("AppData"));
            q10.k();
        }
    }

    /* access modifiers changed from: protected */
    @NotNull
    /* renamed from: f */
    public c getViewModel() {
        return (c) this.f35299a.getValue();
    }

    @NotNull
    public HostViewModel getHostViewModel() {
        return getViewModel();
    }

    /* access modifiers changed from: protected */
    public int getLayoutId() {
        return R$layout.sns_fragment_applicant_data_document;
    }

    /* access modifiers changed from: protected */
    public void handleEvent(@NotNull SNSViewModel.SNSViewModelEvent sNSViewModelEvent) {
        super.handleEvent(sNSViewModelEvent);
        if (sNSViewModelEvent instanceof c.b) {
            c.b bVar = (c.b) sNSViewModelEvent;
            new MaterialAlertDialogBuilder(requireContext()).setMessage(bVar.c()).setPositiveButton(bVar.d(), (DialogInterface.OnClickListener) new ci.a()).create().show();
        }
    }

    public void onViewCreated(@NotNull View view, Bundle bundle) {
        Float metricDimension;
        super.onViewCreated(view, bundle);
        Button a10 = a();
        if (a10 != null) {
            a10.setOnClickListener(new ci.b(this));
        }
        ThemeHelper themeHelper = ThemeHelper.INSTANCE;
        com.sumsub.sns.core.theme.d customTheme = themeHelper.getCustomTheme();
        if (customTheme != null && (metricDimension = themeHelper.getMetricDimension(customTheme, SNSMetricElement.SCREEN_HORIZONTAL_MARGIN)) != null) {
            int floatValue = (int) metricDimension.floatValue();
            h.a(Integer.valueOf(floatValue), Integer.valueOf(floatValue), (Integer) null, (Integer) null, a(), d(), c());
        }
    }

    private final Button a() {
        return (Button) this.f35300b.a(this, f35298h[0]);
    }

    /* access modifiers changed from: private */
    public static final void a(b bVar, View view) {
        com.sumsub.sns.core.analytics.c.a(bVar.getAnalyticsDelegate(), bVar.getScreen(), Control.ContinueButton, (Map) null, 4, (Object) null);
        h.b(view);
        bVar.getViewModel().m();
    }

    /* access modifiers changed from: private */
    public static final void a(DialogInterface dialogInterface, int i10) {
        dialogInterface.dismiss();
    }

    /* access modifiers changed from: protected */
    /* renamed from: a */
    public void handleState(@NotNull c.d dVar, Bundle bundle) {
        this.f35304f = dVar.m();
        h();
        TextView d10 = d();
        if (d10 != null) {
            h.a(d10, dVar.p());
        }
        TextView c10 = c();
        if (c10 != null) {
            h.a(c10, dVar.o());
        }
        Button a10 = a();
        if (a10 != null) {
            h.a((TextView) a10, dVar.i());
        }
        ViewGroup e10 = e();
        if (e10 != null) {
            e10.setVisibility(dVar.n() ^ true ? 4 : 0);
        }
    }
}
