package com.sumsub.sns.presentation.screen.verification;

import android.os.Bundle;
import android.text.Spanned;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.x0;
import androidx.lifecycle.a1;
import androidx.lifecycle.b1;
import androidx.lifecycle.x0;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.sumsub.internal.R$id;
import com.sumsub.internal.R$layout;
import com.sumsub.sns.core.analytics.Control;
import com.sumsub.sns.core.common.ExtensionsKt;
import com.sumsub.sns.core.common.LifecycleAwareFindView;
import com.sumsub.sns.core.common.h;
import com.sumsub.sns.core.common.o;
import com.sumsub.sns.core.common.w;
import com.sumsub.sns.core.data.model.Document;
import com.sumsub.sns.core.data.model.SNSCompletionResult;
import com.sumsub.sns.core.presentation.BaseFragment;
import com.sumsub.sns.core.presentation.base.SNSViewModel;
import com.sumsub.sns.core.presentation.base.adapter.SNSDocumentListAdapter;
import com.sumsub.sns.presentation.screen.verification.b;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.e0;
import kotlin.jvm.internal.n0;
import kotlin.jvm.internal.t;
import kotlin.reflect.l;
import org.jetbrains.annotations.NotNull;
import sk.m;

@Metadata(bv = {}, d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 (2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\rB\u0007¢\u0006\u0004\b&\u0010'J\b\u0010\u0005\u001a\u00020\u0004H\u0014J\u0010\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0014J\u001a\u0010\r\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u00022\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0014J\u0010\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0016R\u001b\u0010\u0015\u001a\u00020\u00038TX\u0002¢\u0006\f\n\u0004\b\r\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u001d\u0010\u001b\u001a\u0004\u0018\u00010\u00168BX\u0002¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u001d\u0010\u001e\u001a\u0004\u0018\u00010\u00168BX\u0002¢\u0006\f\n\u0004\b\u001c\u0010\u0018\u001a\u0004\b\u001d\u0010\u001aR\u001d\u0010\u001f\u001a\u0004\u0018\u00010\u00168BX\u0002¢\u0006\f\n\u0004\b\u001d\u0010\u0018\u001a\u0004\b\u001c\u0010\u001aR\u001d\u0010\"\u001a\u0004\u0018\u00010 8BX\u0002¢\u0006\f\n\u0004\b\u0019\u0010\u0018\u001a\u0004\b\r\u0010!R\u001d\u0010%\u001a\u0004\u0018\u00010#8BX\u0002¢\u0006\f\n\u0004\b\u0013\u0010\u0018\u001a\u0004\b\u0017\u0010$¨\u0006)"}, d2 = {"Lcom/sumsub/sns/presentation/screen/verification/a;", "Lcom/sumsub/sns/core/presentation/BaseFragment;", "Lcom/sumsub/sns/presentation/screen/verification/d;", "Lcom/sumsub/sns/presentation/screen/verification/b;", "", "getLayoutId", "Lcom/sumsub/sns/core/presentation/base/SNSViewModel$SNSViewModelEvent;", "event", "", "handleEvent", "state", "Landroid/os/Bundle;", "savedInstanceState", "a", "Lcom/sumsub/sns/core/common/o;", "finishReason", "", "onFinishCalled", "Lsk/m;", "f", "()Lcom/sumsub/sns/presentation/screen/verification/b;", "viewModel", "Landroid/widget/TextView;", "b", "Lcom/sumsub/sns/core/common/LifecycleAwareFindView;", "e", "()Landroid/widget/TextView;", "tvTitle", "c", "d", "tvSubtitle", "tvFooter", "Landroid/widget/Button;", "()Landroid/widget/Button;", "btnContinue", "Landroidx/recyclerview/widget/RecyclerView;", "()Landroidx/recyclerview/widget/RecyclerView;", "recycler", "<init>", "()V", "g", "idensic-mobile-sdk-internal_release"}, k = 1, mv = {1, 7, 1})
public final class a extends BaseFragment<d, b> {
    @NotNull

    /* renamed from: g  reason: collision with root package name */
    public static final C0633a f36064g = new C0633a((DefaultConstructorMarker) null);

    /* renamed from: h  reason: collision with root package name */
    static final /* synthetic */ l<Object>[] f36065h = {n0.j(new e0(a.class, "tvTitle", "getTvTitle()Landroid/widget/TextView;", 0)), n0.j(new e0(a.class, "tvSubtitle", "getTvSubtitle()Landroid/widget/TextView;", 0)), n0.j(new e0(a.class, "tvFooter", "getTvFooter()Landroid/widget/TextView;", 0)), n0.j(new e0(a.class, "btnContinue", "getBtnContinue()Landroid/widget/Button;", 0)), n0.j(new e0(a.class, "recycler", "getRecycler()Landroidx/recyclerview/widget/RecyclerView;", 0))};
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final m f36066a = x0.c(this, n0.b(b.class), new e(new d(this)), new x0.a(this), new f(this));
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final LifecycleAwareFindView f36067b = w.a(this, R$id.sns_title);
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final LifecycleAwareFindView f36068c = w.a(this, R$id.sns_subtitle);
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private final LifecycleAwareFindView f36069d = w.a(this, R$id.sns_footer);
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private final LifecycleAwareFindView f36070e = w.a(this, R$id.sns_primary_button);
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    private final LifecycleAwareFindView f36071f = w.a(this, R$id.sns_list);

    @Metadata(bv = {}, d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0006\u0010\u0003\u001a\u00020\u0002R\u0014\u0010\u0005\u001a\u00020\u00048\u0006XT¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006¨\u0006\t"}, d2 = {"Lcom/sumsub/sns/presentation/screen/verification/a$a;", "", "Landroidx/fragment/app/Fragment;", "a", "", "TAG", "Ljava/lang/String;", "<init>", "()V", "idensic-mobile-sdk-internal_release"}, k = 1, mv = {1, 7, 1})
    /* renamed from: com.sumsub.sns.presentation.screen.verification.a$a  reason: collision with other inner class name */
    public static final class C0633a {
        private C0633a() {
        }

        public /* synthetic */ C0633a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final Fragment a() {
            return new a();
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\u000e\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"", "url", "", "a", "(Ljava/lang/String;)V"}, k = 3, mv = {1, 7, 1})
    static final class b extends t implements Function1<String, Unit> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ a f36072a;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        b(a aVar) {
            super(1);
            this.f36072a = aVar;
        }

        public final void a(@NotNull String str) {
            this.f36072a.getViewModel().a(str);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((String) obj);
            return Unit.f39065a;
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016J\u0012\u0010\b\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¨\u0006\t"}, d2 = {"com/sumsub/sns/presentation/screen/verification/a$c", "Lcom/sumsub/sns/core/presentation/base/adapter/SNSDocumentListAdapter$Callback;", "Lcom/sumsub/sns/core/data/model/Document;", "document", "", "onDocumentClicked", "", "url", "onLinkClicked", "idensic-mobile-sdk-internal_release"}, k = 1, mv = {1, 7, 1})
    public static final class c implements SNSDocumentListAdapter.Callback {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ a f36073a;

        c(a aVar) {
            this.f36073a = aVar;
        }

        public void onDocumentClicked(Document document) {
            if (document != null) {
                this.f36073a.getViewModel().a(document);
            }
        }

        public void onLinkClicked(String str) {
            if (str != null) {
                this.f36073a.getViewModel().onLinkClicked(str);
            }
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/lifecycle/u0;", "VM", "Landroidx/fragment/app/Fragment;", "a", "()Landroidx/fragment/app/Fragment;"}, k = 3, mv = {1, 7, 1})
    public static final class d extends t implements Function0<Fragment> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Fragment f36074a;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public d(Fragment fragment) {
            super(0);
            this.f36074a = fragment;
        }

        @NotNull
        /* renamed from: a */
        public final Fragment invoke() {
            return this.f36074a;
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/lifecycle/u0;", "VM", "Landroidx/lifecycle/a1;", "a", "()Landroidx/lifecycle/a1;"}, k = 3, mv = {1, 7, 1})
    public static final class e extends t implements Function0<a1> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Function0 f36075a;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public e(Function0 function0) {
            super(0);
            this.f36075a = function0;
        }

        @NotNull
        /* renamed from: a */
        public final a1 invoke() {
            return ((b1) this.f36075a.invoke()).getViewModelStore();
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Landroidx/lifecycle/x0$b;", "a", "()Landroidx/lifecycle/x0$b;"}, k = 3, mv = {1, 7, 1})
    static final class f extends t implements Function0<x0.b> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ a f36076a;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        f(a aVar) {
            super(0);
            this.f36076a = aVar;
        }

        @NotNull
        /* renamed from: a */
        public final x0.b invoke() {
            a aVar = this.f36076a;
            return new c(aVar, aVar.getServiceLocator(), this.f36076a.getArguments());
        }
    }

    private final RecyclerView b() {
        return (RecyclerView) this.f36071f.a(this, f36065h[4]);
    }

    private final TextView c() {
        return (TextView) this.f36069d.a(this, f36065h[2]);
    }

    private final TextView d() {
        return (TextView) this.f36068c.a(this, f36065h[1]);
    }

    private final TextView e() {
        return (TextView) this.f36067b.a(this, f36065h[0]);
    }

    /* access modifiers changed from: protected */
    @NotNull
    /* renamed from: f */
    public b getViewModel() {
        return (b) this.f36066a.getValue();
    }

    /* access modifiers changed from: protected */
    public int getLayoutId() {
        return R$layout.sns_fragment_applicant_status;
    }

    /* access modifiers changed from: protected */
    public void handleEvent(@NotNull SNSViewModel.SNSViewModelEvent sNSViewModelEvent) {
        if (sNSViewModelEvent instanceof b.C0634b) {
            BaseFragment.navigateTo$default(this, com.sumsub.sns.presentation.dialogs.bottomsheet.a.f35218b.a(((b.C0634b) sNSViewModelEvent).b()), (String) null, 2, (Object) null);
        } else {
            super.handleEvent(sNSViewModelEvent);
        }
    }

    public boolean onFinishCalled(@NotNull o oVar) {
        if (!(oVar instanceof o.c)) {
            return super.onFinishCalled(oVar);
        }
        BaseFragment.finish$default(this, new o.d((SNSCompletionResult) null, 1, (DefaultConstructorMarker) null), (Object) null, (Long) null, 6, (Object) null);
        return false;
    }

    private final Button a() {
        return (Button) this.f36070e.a(this, f36065h[3]);
    }

    /* access modifiers changed from: protected */
    /* renamed from: a */
    public void handleState(@NotNull d dVar, Bundle bundle) {
        com.sumsub.log.a aVar = com.sumsub.log.a.f32454a;
        String a10 = com.sumsub.log.c.a(this);
        wg.a.d(aVar, a10, a.class.getSimpleName() + ".updateViewState:", (Throwable) null, 4, (Object) null);
        TextView e10 = e();
        Spanned spanned = null;
        boolean z10 = false;
        if (e10 != null) {
            CharSequence e11 = dVar.e();
            h.a((View) e10, e11 == null || e11.length() == 0);
            CharSequence e12 = dVar.e();
            e10.setText(e12 != null ? h.a(e12, e10.getContext()) : null);
        }
        TextView d10 = d();
        if (d10 != null) {
            CharSequence d11 = dVar.d();
            h.a((View) d10, d11 == null || d11.length() == 0);
            CharSequence d12 = dVar.d();
            d10.setText(d12 != null ? h.a(d12, d10.getContext()) : null);
        }
        TextView c10 = c();
        if (c10 != null) {
            CharSequence c11 = dVar.c();
            h.a((View) c10, c11 == null || c11.length() == 0);
            CharSequence c12 = dVar.c();
            if (c12 != null) {
                spanned = h.a(c12, c10.getContext());
            }
            c10.setText(spanned);
            ExtensionsKt.handleUrlClicks(c10, new b(this));
        }
        Button a11 = a();
        if (a11 != null) {
            CharSequence a12 = dVar.a();
            if (a12 == null || a12.length() == 0) {
                z10 = true;
            }
            h.a((View) a11, z10);
            a11.setText(dVar.a());
            a11.setOnClickListener(new ji.a(this));
        }
        RecyclerView b10 = b();
        if (b10 != null) {
            h.a((View) b10, dVar.b().isEmpty());
            if (!dVar.b().isEmpty()) {
                if (b10.getAdapter() == null) {
                    b10.setLayoutManager(new LinearLayoutManager(b10.getContext()));
                    b10.setAdapter(new SNSDocumentListAdapter(new c(this)));
                }
                RecyclerView.h adapter = b10.getAdapter();
                if (adapter != null) {
                    ((SNSDocumentListAdapter) adapter).setResources(dVar.b());
                    return;
                }
                throw new IllegalStateException("Required value was null.".toString());
            }
        }
    }

    /* access modifiers changed from: private */
    public static final void a(a aVar, View view) {
        com.sumsub.sns.core.analytics.c.a(aVar.getAnalyticsDelegate(), aVar.getScreen(), Control.ContinueButton, (Map) null, 4, (Object) null);
        aVar.getViewModel().b();
    }
}
