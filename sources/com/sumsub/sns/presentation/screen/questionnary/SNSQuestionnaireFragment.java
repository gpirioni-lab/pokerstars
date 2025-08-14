package com.sumsub.sns.presentation.screen.questionnary;

import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.Keep;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.x0;
import androidx.lifecycle.a1;
import androidx.lifecycle.b1;
import androidx.lifecycle.x0;
import com.sumsub.internal.R$id;
import com.sumsub.internal.R$layout;
import com.sumsub.sns.core.analytics.Control;
import com.sumsub.sns.core.common.LifecycleAwareFindView;
import com.sumsub.sns.core.common.h;
import com.sumsub.sns.core.common.o;
import com.sumsub.sns.core.common.w;
import com.sumsub.sns.core.data.source.applicant.remote.r;
import com.sumsub.sns.core.data.source.applicant.remote.t;
import com.sumsub.sns.core.presentation.BaseFragment;
import com.sumsub.sns.core.presentation.base.SNSViewModel;
import com.sumsub.sns.core.presentation.form.FormFragment;
import com.sumsub.sns.core.presentation.form.FormViewModelProvider;
import com.sumsub.sns.core.presentation.form.HostViewModel;
import com.sumsub.sns.core.presentation.form.model.CountriesData;
import com.sumsub.sns.presentation.screen.questionnary.model.d;
import com.sumsub.sns.presentation.screen.questionnary.model.e;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.e0;
import kotlin.jvm.internal.n0;
import kotlin.reflect.l;
import org.jetbrains.annotations.NotNull;
import sk.m;
import sk.y;

@Metadata(bv = {}, d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\b\b\u0018\u0000 <2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u00020\u0004:\u0001=B\u0007¢\u0006\u0004\b:\u0010;J\u001e\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0006\u001a\u00020\u00052\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0002J\b\u0010\f\u001a\u00020\u0005H\u0014J\u0012\u0010\u000f\u001a\u00020\n2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0014J\u0010\u0010\u0012\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\u0010H\u0014J\u001a\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\u00022\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0014J\u0010\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u0014H\u0016R\u001b\u0010\u001b\u001a\u00020\u00038TX\u0002¢\u0006\f\n\u0004\b\u000b\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u001d\u0010!\u001a\u0004\u0018\u00010\u001c8TX\u0002¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u001d\u0010%\u001a\u0004\u0018\u00010\"8BX\u0002¢\u0006\f\n\u0004\b#\u0010\u001e\u001a\u0004\b#\u0010$R\u001d\u0010'\u001a\u0004\u0018\u00010\u001c8BX\u0002¢\u0006\f\n\u0004\b&\u0010\u001e\u001a\u0004\b\u001d\u0010 R\u0016\u0010*\u001a\u0004\u0018\u00010(8BX\u0004¢\u0006\u0006\u001a\u0004\b&\u0010)R\u0014\u0010,\u001a\u00020\u00058BX\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010+R\u0014\u00100\u001a\u00020-8VX\u0004¢\u0006\u0006\u001a\u0004\b.\u0010/R\u0014\u00104\u001a\u0002018VX\u0004¢\u0006\u0006\u001a\u0004\b2\u00103R \u00109\u001a\u000e\u0012\u0004\u0012\u000201\u0012\u0004\u0012\u000206058VX\u0004¢\u0006\u0006\u001a\u0004\b7\u00108¨\u0006>"}, d2 = {"Lcom/sumsub/sns/presentation/screen/questionnary/SNSQuestionnaireFragment;", "Lcom/sumsub/sns/core/presentation/BaseFragment;", "Lcom/sumsub/sns/presentation/screen/questionnary/model/d$d;", "Lcom/sumsub/sns/presentation/screen/questionnary/model/d;", "Lcom/sumsub/sns/core/presentation/form/FormViewModelProvider;", "", "currentPageNumber", "", "Lcom/sumsub/sns/core/presentation/form/HostViewModel$Page;", "pages", "", "a", "getLayoutId", "Landroid/os/Bundle;", "savedInstanceState", "onViewReady", "Lcom/sumsub/sns/core/presentation/base/SNSViewModel$SNSViewModelEvent;", "event", "handleEvent", "state", "Lcom/sumsub/sns/core/common/o;", "finishReason", "", "onFinishCalled", "Lsk/m;", "e", "()Lcom/sumsub/sns/presentation/screen/questionnary/model/d;", "viewModel", "Landroid/widget/TextView;", "b", "Lcom/sumsub/sns/core/common/LifecycleAwareFindView;", "getPoweredByText", "()Landroid/widget/TextView;", "poweredByText", "Landroid/view/ViewGroup;", "c", "()Landroid/view/ViewGroup;", "content", "d", "btContinue", "Lcom/sumsub/sns/core/presentation/form/FormFragment;", "()Lcom/sumsub/sns/core/presentation/form/FormFragment;", "formFragment", "()I", "analyticsPageIndex", "Lcom/sumsub/sns/core/presentation/form/HostViewModel;", "getHostViewModel", "()Lcom/sumsub/sns/core/presentation/form/HostViewModel;", "hostViewModel", "", "getLogTag", "()Ljava/lang/String;", "logTag", "", "", "getOpenPayload", "()Ljava/util/Map;", "openPayload", "<init>", "()V", "f", "Companion", "idensic-mobile-sdk-internal_release"}, k = 1, mv = {1, 7, 1})
public final class SNSQuestionnaireFragment extends BaseFragment<d.C0632d, d> implements FormViewModelProvider {
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    public static final Companion f35973f = new Companion((DefaultConstructorMarker) null);

    /* renamed from: g  reason: collision with root package name */
    static final /* synthetic */ l<Object>[] f35974g = {n0.j(new e0(SNSQuestionnaireFragment.class, "poweredByText", "getPoweredByText()Landroid/widget/TextView;", 0)), n0.j(new e0(SNSQuestionnaireFragment.class, "content", "getContent()Landroid/view/ViewGroup;", 0)), n0.j(new e0(SNSQuestionnaireFragment.class, "btContinue", "getBtContinue()Landroid/widget/TextView;", 0))};
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final m f35975a = x0.c(this, n0.b(d.class), new b(new a(this)), new x0.a(this), new c(this));
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final LifecycleAwareFindView f35976b = w.a(this, R$id.sns_powered);
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final LifecycleAwareFindView f35977c = w.a(this, R$id.sns_content);
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private final LifecycleAwareFindView f35978d = w.a(this, R$id.sns_continue);

    @Keep
    @Metadata(bv = {}, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u000f\u0010\u0010J*\u0010\t\u001a\u00020\b2\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006R\u0014\u0010\u000b\u001a\u00020\n8\u0002XT¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0014\u0010\r\u001a\u00020\n8\u0002XT¢\u0006\u0006\n\u0004\b\r\u0010\fR\u0014\u0010\u000e\u001a\u00020\n8\u0006XT¢\u0006\u0006\n\u0004\b\u000e\u0010\f¨\u0006\u0011"}, d2 = {"Lcom/sumsub/sns/presentation/screen/questionnary/SNSQuestionnaireFragment$Companion;", "", "Lcom/sumsub/sns/core/data/source/applicant/remote/r;", "questionnaire", "Lcom/sumsub/sns/core/data/source/applicant/remote/t;", "questionnaireSummary", "Lcom/sumsub/sns/core/presentation/form/model/CountriesData;", "countriesData", "Landroidx/fragment/app/Fragment;", "newInstance", "", "PAYLOAD_CURRENT_PAGE_INDEX", "Ljava/lang/String;", "PAYLOAD_IS_DATA_VALID", "TAG", "<init>", "()V", "idensic-mobile-sdk-internal_release"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ Fragment newInstance$default(Companion companion, r rVar, t tVar, CountriesData countriesData, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                rVar = null;
            }
            if ((i10 & 2) != 0) {
                tVar = null;
            }
            if ((i10 & 4) != 0) {
                countriesData = null;
            }
            return companion.newInstance(rVar, tVar, countriesData);
        }

        @NotNull
        public final Fragment newInstance(r rVar, t tVar, CountriesData countriesData) {
            SNSQuestionnaireFragment sNSQuestionnaireFragment = new SNSQuestionnaireFragment();
            Bundle bundle = new Bundle();
            bundle.putParcelable("QUESTIONNAIRE", rVar);
            bundle.putParcelable("QUESTIONNAIRE_SUMMARY", tVar);
            bundle.putParcelable("COUNTRIES_DATA", countriesData);
            sNSQuestionnaireFragment.setArguments(bundle);
            return sNSQuestionnaireFragment;
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/lifecycle/u0;", "VM", "Landroidx/fragment/app/Fragment;", "a", "()Landroidx/fragment/app/Fragment;"}, k = 3, mv = {1, 7, 1})
    public static final class a extends kotlin.jvm.internal.t implements Function0<Fragment> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Fragment f35979a;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public a(Fragment fragment) {
            super(0);
            this.f35979a = fragment;
        }

        @NotNull
        /* renamed from: a */
        public final Fragment invoke() {
            return this.f35979a;
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/lifecycle/u0;", "VM", "Landroidx/lifecycle/a1;", "a", "()Landroidx/lifecycle/a1;"}, k = 3, mv = {1, 7, 1})
    public static final class b extends kotlin.jvm.internal.t implements Function0<a1> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Function0 f35980a;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public b(Function0 function0) {
            super(0);
            this.f35980a = function0;
        }

        @NotNull
        /* renamed from: a */
        public final a1 invoke() {
            return ((b1) this.f35980a.invoke()).getViewModelStore();
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Landroidx/lifecycle/x0$b;", "a", "()Landroidx/lifecycle/x0$b;"}, k = 3, mv = {1, 7, 1})
    static final class c extends kotlin.jvm.internal.t implements Function0<x0.b> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ SNSQuestionnaireFragment f35981a;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        c(SNSQuestionnaireFragment sNSQuestionnaireFragment) {
            super(0);
            this.f35981a = sNSQuestionnaireFragment;
        }

        @NotNull
        /* renamed from: a */
        public final x0.b invoke() {
            SNSQuestionnaireFragment sNSQuestionnaireFragment = this.f35981a;
            return new e(sNSQuestionnaireFragment, sNSQuestionnaireFragment.getServiceLocator(), this.f35981a.getArguments());
        }
    }

    private final int a() {
        return 0;
    }

    private final TextView b() {
        return (TextView) this.f35978d.a(this, f35974g[2]);
    }

    private final ViewGroup c() {
        return (ViewGroup) this.f35977c.a(this, f35974g[1]);
    }

    private final FormFragment d() {
        ViewGroup c10 = c();
        if (c10 != null) {
            Fragment m02 = getChildFragmentManager().m0(c10.getId());
            if (m02 instanceof FormFragment) {
                return (FormFragment) m02;
            }
        }
        return null;
    }

    /* access modifiers changed from: protected */
    @NotNull
    /* renamed from: e */
    public d getViewModel() {
        return (d) this.f35975a.getValue();
    }

    @NotNull
    public HostViewModel getHostViewModel() {
        return getViewModel();
    }

    /* access modifiers changed from: protected */
    public int getLayoutId() {
        return R$layout.sns_fragment_questionnarie;
    }

    @NotNull
    public String getLogTag() {
        return "SNSQuestionnaireFragment";
    }

    @NotNull
    public Map<String, Object> getOpenPayload() {
        return m0.f(y.a("pageIndex", Integer.valueOf(a())));
    }

    /* access modifiers changed from: protected */
    public TextView getPoweredByText() {
        return (TextView) this.f35976b.a(this, f35974g[0]);
    }

    /* access modifiers changed from: protected */
    public void handleEvent(@NotNull SNSViewModel.SNSViewModelEvent sNSViewModelEvent) {
        TextView b10;
        if ((sNSViewModelEvent instanceof SNSViewModel.ErrorEvent) && (b10 = b()) != null) {
            b10.setVisibility(0);
        }
        super.handleEvent(sNSViewModelEvent);
    }

    public boolean onFinishCalled(@NotNull o oVar) {
        if (!Intrinsics.a(oVar, o.c.f33521a) || !getViewModel().h()) {
            return super.onFinishCalled(oVar);
        }
        return false;
    }

    /* access modifiers changed from: protected */
    public void onViewReady(Bundle bundle) {
        super.onViewReady(bundle);
        TextView b10 = b();
        if (b10 != null) {
            b10.setOnClickListener(new ii.a(this));
        }
    }

    /* access modifiers changed from: private */
    public static final void a(SNSQuestionnaireFragment sNSQuestionnaireFragment, View view) {
        FormFragment d10 = sNSQuestionnaireFragment.d();
        boolean validateForm = d10 != null ? d10.validateForm() : false;
        sNSQuestionnaireFragment.getAnalyticsDelegate().a(sNSQuestionnaireFragment.getScreen(), Control.ContinueButton, n0.l(y.a("pageIndex", Integer.valueOf(sNSQuestionnaireFragment.a())), y.a("isDataValid", String.valueOf(validateForm))));
        if (validateForm) {
            TextView b10 = sNSQuestionnaireFragment.b();
            if (b10 != null) {
                b10.setVisibility(4);
            }
            TextView b11 = sNSQuestionnaireFragment.b();
            if (b11 != null) {
                h.b((View) b11);
            }
            sNSQuestionnaireFragment.getViewModel().k();
        }
    }

    /* access modifiers changed from: protected */
    /* renamed from: a */
    public void handleState(@NotNull d.C0632d dVar, Bundle bundle) {
        com.sumsub.log.a aVar = com.sumsub.log.a.f32454a;
        wg.a.d(aVar, "Questionnaire", "handleState: " + h.a((Object) dVar), (Throwable) null, 4, (Object) null);
        a(dVar.f(), dVar.h());
        TextView b10 = b();
        if (b10 != null) {
            h.a(b10, dVar.e());
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x001c, code lost:
        r8 = r0.getItems();
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final void a(int r8, java.util.List<com.sumsub.sns.core.presentation.form.HostViewModel.Page> r9) {
        /*
            r7 = this;
            java.lang.Object r0 = kotlin.collections.z.k0(r9, r8)
            com.sumsub.sns.core.presentation.form.HostViewModel$Page r0 = (com.sumsub.sns.core.presentation.form.HostViewModel.Page) r0
            com.sumsub.log.a r1 = com.sumsub.log.a.f32454a
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r3 = "showPage: "
            r2.append(r3)
            r2.append(r8)
            java.lang.String r8 = " has "
            r2.append(r8)
            if (r0 == 0) goto L_0x002b
            java.util.List r8 = r0.getItems()
            if (r8 == 0) goto L_0x002b
            int r8 = r8.size()
            java.lang.Integer r8 = java.lang.Integer.valueOf(r8)
            goto L_0x002c
        L_0x002b:
            r8 = 0
        L_0x002c:
            r2.append(r8)
            java.lang.String r8 = " items"
            r2.append(r8)
            java.lang.String r3 = r2.toString()
            r4 = 0
            r5 = 4
            r6 = 0
            java.lang.String r2 = "Questionnaire"
            wg.a.d(r1, r2, r3, r4, r5, r6)
            boolean r8 = r9.isEmpty()
            if (r8 != 0) goto L_0x0070
            if (r0 != 0) goto L_0x0049
            goto L_0x0070
        L_0x0049:
            android.view.ViewGroup r8 = r7.c()
            if (r8 != 0) goto L_0x0050
            return
        L_0x0050:
            com.sumsub.sns.core.presentation.form.FormFragment r9 = r7.d()
            if (r9 != 0) goto L_0x0070
            androidx.fragment.app.FragmentManager r9 = r7.getChildFragmentManager()
            androidx.fragment.app.s0 r9 = r9.q()
            int r8 = r8.getId()
            com.sumsub.sns.core.presentation.form.FormFragment$Companion r0 = com.sumsub.sns.core.presentation.form.FormFragment.Companion
            java.lang.String r1 = "Questionnaire"
            androidx.fragment.app.Fragment r0 = r0.newInstance(r1)
            r9.q(r8, r0)
            r9.l()
        L_0x0070:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sns.presentation.screen.questionnary.SNSQuestionnaireFragment.a(int, java.util.List):void");
    }
}
