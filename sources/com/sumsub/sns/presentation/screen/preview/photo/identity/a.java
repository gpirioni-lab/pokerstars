package com.sumsub.sns.presentation.screen.preview.photo.identity;

import android.os.Bundle;
import android.os.Parcelable;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.x0;
import androidx.lifecycle.a1;
import androidx.lifecycle.b1;
import androidx.lifecycle.e0;
import androidx.lifecycle.x0;
import com.sumsub.sns.core.common.h0;
import com.sumsub.sns.core.common.o;
import com.sumsub.sns.core.data.model.Document;
import com.sumsub.sns.core.presentation.BaseFragment;
import com.sumsub.sns.core.presentation.base.Event;
import com.sumsub.sns.presentation.screen.preview.photo.identity.b;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.n0;
import kotlin.jvm.internal.t;
import org.jetbrains.annotations.NotNull;
import sk.m;

@Metadata(bv = {}, d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\f\u0018\u0000 \u001e2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u000bB\u0007¢\u0006\u0004\b\u001c\u0010\u001dJ\u0012\u0010\u0006\u001a\u00020\u00052\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003H\u0016J\u001a\u0010\u000b\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016J\u0010\u0010\u000e\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\fH\u0016J\b\u0010\u000f\u001a\u00020\u0005H\u0014J\u001a\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u00102\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003H\u0016R\u0018\u0010\u0016\u001a\u0004\u0018\u00010\u00138\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u001b\u0010\u001b\u001a\u00020\u00028TX\u0002¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001f"}, d2 = {"Lcom/sumsub/sns/presentation/screen/preview/photo/identity/a;", "Lcom/sumsub/sns/presentation/screen/preview/photo/a;", "Lcom/sumsub/sns/presentation/screen/preview/photo/identity/b;", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "", "success", "Landroid/os/Parcelable;", "payload", "a", "Lcom/sumsub/sns/core/common/o;", "finishReason", "onFinishCalled", "m", "Landroid/view/View;", "view", "onViewCreated", "", "t", "Ljava/lang/String;", "idDocType", "u", "Lsk/m;", "o", "()Lcom/sumsub/sns/presentation/screen/preview/photo/identity/b;", "viewModel", "<init>", "()V", "v", "idensic-mobile-sdk-internal_release"}, k = 1, mv = {1, 7, 1})
public final class a extends com.sumsub.sns.presentation.screen.preview.photo.a<b> {
    @NotNull

    /* renamed from: v  reason: collision with root package name */
    public static final C0622a f35796v = new C0622a((DefaultConstructorMarker) null);

    /* renamed from: t  reason: collision with root package name */
    private String f35797t;
    @NotNull

    /* renamed from: u  reason: collision with root package name */
    private final m f35798u = x0.c(this, n0.b(b.class), new d(new c(this)), new x0.a(this), new e(this));

    @Metadata(bv = {}, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002R\u0014\u0010\u0007\u001a\u00020\u00068\u0002XT¢\u0006\u0006\n\u0004\b\u0007\u0010\bR\u0014\u0010\t\u001a\u00020\u00068\u0006XT¢\u0006\u0006\n\u0004\b\t\u0010\bR\u0014\u0010\n\u001a\u00020\u00068\u0006XT¢\u0006\u0006\n\u0004\b\n\u0010\b¨\u0006\r"}, d2 = {"Lcom/sumsub/sns/presentation/screen/preview/photo/identity/a$a;", "", "Lcom/sumsub/sns/core/data/model/Document;", "document", "Landroidx/fragment/app/Fragment;", "a", "", "ARGS_DOCUMENT", "Ljava/lang/String;", "REQUEST_KEY_PICK_DOCUMENT", "TAG", "<init>", "()V", "idensic-mobile-sdk-internal_release"}, k = 1, mv = {1, 7, 1})
    /* renamed from: com.sumsub.sns.presentation.screen.preview.photo.identity.a$a  reason: collision with other inner class name */
    public static final class C0622a {
        private C0622a() {
        }

        public /* synthetic */ C0622a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final Fragment a(@NotNull Document document) {
            a aVar = new a();
            Bundle bundle = new Bundle();
            bundle.putParcelable("ARGS_DOCUMENT", document);
            aVar.setArguments(bundle);
            return aVar;
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u00002\u001a\u0010\u0003\u001a\u0016\u0012\u0004\u0012\u00028\u0000 \u0002*\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u00010\u0001H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"T", "Lcom/sumsub/sns/core/presentation/base/Event;", "kotlin.jvm.PlatformType", "it", "", "a", "(Lcom/sumsub/sns/core/presentation/base/Event;)V"}, k = 3, mv = {1, 7, 1})
    public static final class b<T> implements e0 {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ a f35799a;

        public b(a aVar) {
            this.f35799a = aVar;
        }

        /* renamed from: a */
        public final void onChanged(Event<? extends T> event) {
            Object contentIfNotHandled;
            if (event != null && (contentIfNotHandled = event.getContentIfNotHandled()) != null) {
                b.a aVar = (b.a) contentIfNotHandled;
                h0 a10 = this.f35799a.getAppListener();
                if (a10 != null) {
                    a10.a("pick_document", aVar.b());
                }
            }
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/lifecycle/u0;", "VM", "Landroidx/fragment/app/Fragment;", "a", "()Landroidx/fragment/app/Fragment;"}, k = 3, mv = {1, 7, 1})
    public static final class c extends t implements Function0<Fragment> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Fragment f35800a;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public c(Fragment fragment) {
            super(0);
            this.f35800a = fragment;
        }

        @NotNull
        /* renamed from: a */
        public final Fragment invoke() {
            return this.f35800a;
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/lifecycle/u0;", "VM", "Landroidx/lifecycle/a1;", "a", "()Landroidx/lifecycle/a1;"}, k = 3, mv = {1, 7, 1})
    public static final class d extends t implements Function0<a1> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Function0 f35801a;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public d(Function0 function0) {
            super(0);
            this.f35801a = function0;
        }

        @NotNull
        /* renamed from: a */
        public final a1 invoke() {
            return ((b1) this.f35801a.invoke()).getViewModelStore();
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Landroidx/lifecycle/x0$b;", "a", "()Landroidx/lifecycle/x0$b;"}, k = 3, mv = {1, 7, 1})
    static final class e extends t implements Function0<x0.b> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ a f35802a;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        e(a aVar) {
            super(0);
            this.f35802a = aVar;
        }

        @NotNull
        /* renamed from: a */
        public final x0.b invoke() {
            Bundle arguments = this.f35802a.getArguments();
            Document document = arguments != null ? (Document) arguments.getParcelable("ARGS_DOCUMENT") : null;
            a aVar = this.f35802a;
            return new c(document, aVar, aVar.getServiceLocator(), this.f35802a.getArguments());
        }
    }

    /* access modifiers changed from: protected */
    public void m() {
        if (getViewModel().x() || getViewModel().u()) {
            BaseFragment.finish$default(this, (o) null, (Object) null, (Long) null, 7, (Object) null);
            return;
        }
        getViewModel().y();
        getViewModel().A();
    }

    /* access modifiers changed from: protected */
    @NotNull
    /* renamed from: o */
    public b getViewModel() {
        return (b) this.f35798u.getValue();
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        requireActivity().getSupportFragmentManager().C1("pick_document", this, new fi.a(this));
    }

    public boolean onFinishCalled(@NotNull o oVar) {
        super.onFinishCalled(oVar);
        if (!getViewModel().x()) {
            return true;
        }
        getViewModel().y();
        return false;
    }

    public void onViewCreated(@NotNull View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        getViewModel().v().observe(getViewLifecycleOwner(), new b(this));
    }

    /* access modifiers changed from: private */
    public static final void a(a aVar, String str, Bundle bundle) {
        if (BaseFragment.Companion.isSuccessResult(bundle)) {
            String string = bundle.getString("result_selected_country");
            String string2 = bundle.getString("result_selected_id_doc_type");
            com.sumsub.log.a aVar2 = com.sumsub.log.a.f32454a;
            wg.a.a(aVar2, "SNSPreviewIdentityDocumentFragment", "Document selected: " + string + ' ' + string2, (Throwable) null, 4, (Object) null);
            if (string == null || string2 == null) {
                BaseFragment.finish$default(aVar, (o) null, (Object) null, (Long) null, 7, (Object) null);
                return;
            }
            aVar.f35797t = string2;
            aVar.getViewModel().a(string, string2);
            return;
        }
        BaseFragment.finish$default(aVar, (o) null, (Object) null, (Long) null, 7, (Object) null);
    }

    public void a(boolean z10, Parcelable parcelable) {
        super.a(z10, parcelable);
        if (!z10 && !getViewModel().x()) {
            if (getViewModel().u()) {
                BaseFragment.finish$default(this, (o) null, (Object) null, (Long) null, 7, (Object) null);
            } else {
                getViewModel().z();
            }
        }
    }
}
