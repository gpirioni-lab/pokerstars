package com.sumsub.sns.camera.photo.presentation;

import android.os.Bundle;
import android.os.Parcelable;
import android.text.method.LinkMovementMethod;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.x0;
import androidx.lifecycle.a1;
import androidx.lifecycle.b1;
import androidx.lifecycle.x0;
import com.sumsub.internal.R$id;
import com.sumsub.internal.R$layout;
import com.sumsub.sns.camera.photo.presentation.b;
import com.sumsub.sns.core.common.ExtensionsKt;
import com.sumsub.sns.core.common.LifecycleAwareFindView;
import com.sumsub.sns.core.common.b0;
import com.sumsub.sns.core.common.h;
import com.sumsub.sns.core.common.w;
import com.sumsub.sns.core.data.listener.SNSCountryPicker;
import com.sumsub.sns.core.data.listener.SNSDefaultCountryPickerKt;
import com.sumsub.sns.core.data.listener.SNSIconHandler;
import com.sumsub.sns.core.presentation.BaseFragment;
import com.sumsub.sns.core.presentation.helper.ThemeHelper;
import com.sumsub.sns.core.theme.SNSMetricElement;
import com.sumsub.sns.core.widget.SNSCountrySelectorView;
import com.sumsub.sns.core.widget.autocompletePhone.bottomsheet.SNSPickerDialog;
import java.util.List;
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

@Metadata(bv = {}, d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\t\u0018\u0000 <2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u0006B\u0007¢\u0006\u0004\b:\u0010;J\u0010\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0002H\u0002J\u0010\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0002J\u0012\u0010\n\u001a\u00020\u00052\b\u0010\t\u001a\u0004\u0018\u00010\u0007H\u0002J \u0010\u0006\u001a\u00020\u00052\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rH\u0002J\b\u0010\u0011\u001a\u00020\u0010H\u0014J\u001a\u0010\u0016\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u00122\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0016J\u001a\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u00022\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0014J\u0010\u0010\u0019\u001a\u00020\u00052\u0006\u0010\u0018\u001a\u00020\u0017H\u0014J\b\u0010\u001a\u001a\u00020\u0005H\u0016R\u001d\u0010\u001f\u001a\u0004\u0018\u00010\u001b8BX\u0002¢\u0006\f\n\u0004\b\u0006\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u001d\u0010\"\u001a\u0004\u0018\u00010 8BX\u0002¢\u0006\f\n\u0004\b\n\u0010\u001c\u001a\u0004\b\n\u0010!R\u001d\u0010$\u001a\u0004\u0018\u00010\u001b8BX\u0002¢\u0006\f\n\u0004\b\u001d\u0010\u001c\u001a\u0004\b#\u0010\u001eR\u001d\u0010&\u001a\u0004\u0018\u00010\u001b8BX\u0002¢\u0006\f\n\u0004\b%\u0010\u001c\u001a\u0004\b%\u0010\u001eR\u001d\u0010*\u001a\u0004\u0018\u00010'8BX\u0002¢\u0006\f\n\u0004\b#\u0010\u001c\u001a\u0004\b(\u0010)R\u001d\u0010,\u001a\u0004\u0018\u00010\u001b8BX\u0002¢\u0006\f\n\u0004\b+\u0010\u001c\u001a\u0004\b+\u0010\u001eR\u001b\u00100\u001a\u00020-8BX\u0002¢\u0006\f\n\u0004\b(\u0010.\u001a\u0004\b\u0006\u0010/R\u001b\u00103\u001a\u00020\u00038TX\u0002¢\u0006\f\n\u0004\b1\u0010.\u001a\u0004\b1\u00102R\u0016\u00107\u001a\u0002048\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b5\u00106R\u001e\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b8\u00109¨\u0006="}, d2 = {"Lcom/sumsub/sns/camera/photo/presentation/a;", "Lcom/sumsub/sns/core/presentation/BaseFragment;", "Lcom/sumsub/sns/camera/photo/presentation/b$e;", "Lcom/sumsub/sns/camera/photo/presentation/b;", "state", "", "a", "Lcom/sumsub/sns/core/data/listener/SNSCountryPicker$CountryItem;", "item", "country", "b", "Lcom/sumsub/sns/camera/photo/presentation/b$f;", "viewText", "", "Lcom/sumsub/sns/camera/photo/presentation/b$b;", "documents", "", "getLayoutId", "Landroid/view/View;", "view", "Landroid/os/Bundle;", "savedInstanceState", "onViewCreated", "Lcom/sumsub/sns/core/presentation/base/SNSViewModel$SNSViewModelEvent;", "event", "handleEvent", "onDestroyView", "Landroid/widget/TextView;", "Lcom/sumsub/sns/core/common/LifecycleAwareFindView;", "c", "()Landroid/widget/TextView;", "tvCountryTitle", "Lcom/sumsub/sns/core/widget/SNSCountrySelectorView;", "()Lcom/sumsub/sns/core/widget/SNSCountrySelectorView;", "snsCountrySelector", "e", "tvDocumentsTitle", "d", "tvDocumentsEmpty", "Landroid/view/ViewGroup;", "g", "()Landroid/view/ViewGroup;", "vgDocuments", "f", "tvFooter", "", "Lsk/m;", "()Ljava/lang/String;", "documentType", "h", "()Lcom/sumsub/sns/camera/photo/presentation/b;", "viewModel", "", "i", "Z", "isPickerShowing", "j", "Ljava/util/List;", "<init>", "()V", "k", "idensic-mobile-sdk-internal_release"}, k = 1, mv = {1, 7, 1})
public final class a extends BaseFragment<b.e, b> {
    @NotNull

    /* renamed from: k  reason: collision with root package name */
    public static final C0521a f33102k = new C0521a((DefaultConstructorMarker) null);

    /* renamed from: l  reason: collision with root package name */
    static final /* synthetic */ l<Object>[] f33103l = {n0.j(new e0(a.class, "tvCountryTitle", "getTvCountryTitle()Landroid/widget/TextView;", 0)), n0.j(new e0(a.class, "snsCountrySelector", "getSnsCountrySelector()Lcom/sumsub/sns/core/widget/SNSCountrySelectorView;", 0)), n0.j(new e0(a.class, "tvDocumentsTitle", "getTvDocumentsTitle()Landroid/widget/TextView;", 0)), n0.j(new e0(a.class, "tvDocumentsEmpty", "getTvDocumentsEmpty()Landroid/widget/TextView;", 0)), n0.j(new e0(a.class, "vgDocuments", "getVgDocuments()Landroid/view/ViewGroup;", 0)), n0.j(new e0(a.class, "tvFooter", "getTvFooter()Landroid/widget/TextView;", 0))};
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final LifecycleAwareFindView f33104a = w.a(this, R$id.sns_country_title);
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final LifecycleAwareFindView f33105b = w.a(this, R$id.sns_country_selector);
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final LifecycleAwareFindView f33106c = w.a(this, R$id.sns_documents_title);
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private final LifecycleAwareFindView f33107d = w.a(this, R$id.sns_documents_empty);
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private final LifecycleAwareFindView f33108e = w.a(this, R$id.sns_list);
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    private final LifecycleAwareFindView f33109f = w.a(this, R$id.sns_footer);
    @NotNull

    /* renamed from: g  reason: collision with root package name */
    private final m f33110g = o.a(new b(this));
    @NotNull

    /* renamed from: h  reason: collision with root package name */
    private final m f33111h = x0.c(this, n0.b(b.class), new f(new e(this)), new x0.a(this), new g(this));

    /* renamed from: i  reason: collision with root package name */
    private boolean f33112i;

    /* renamed from: j  reason: collision with root package name */
    private List<b.C0522b> f33113j;

    @Metadata(bv = {}, d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\f\u0010\rJ\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002R\u0014\u0010\u0006\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\b\u0010\u0007R\u0014\u0010\t\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u0014\u0010\n\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\n\u0010\u0007R\u0014\u0010\u000b\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007¨\u0006\u000e"}, d2 = {"Lcom/sumsub/sns/camera/photo/presentation/a$a;", "", "", "documentType", "Lcom/sumsub/sns/camera/photo/presentation/a;", "a", "COUNTRY_SELECTOR_REQUEST_KEY", "Ljava/lang/String;", "COUNTRY_SELECTOR_RESULT_KEY", "RESULT_SELECTED_COUNTRY", "RESULT_SELECTED_ID_DOC_TYPE", "TAG", "<init>", "()V", "idensic-mobile-sdk-internal_release"}, k = 1, mv = {1, 7, 1})
    /* renamed from: com.sumsub.sns.camera.photo.presentation.a$a  reason: collision with other inner class name */
    public static final class C0521a {
        private C0521a() {
        }

        public /* synthetic */ C0521a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final a a(@NotNull String str) {
            a aVar = new a();
            Bundle bundle = new Bundle();
            bundle.putString("extra_document_type", str);
            aVar.setArguments(bundle);
            return aVar;
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\b\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "a", "()Ljava/lang/String;"}, k = 3, mv = {1, 7, 1})
    static final class b extends t implements Function0<String> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ a f33114a;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        b(a aVar) {
            super(0);
            this.f33114a = aVar;
        }

        /* JADX WARNING: Code restructure failed: missing block: B:2:0x0008, code lost:
            r0 = r0.getString("extra_document_type");
         */
        @org.jetbrains.annotations.NotNull
        /* renamed from: a */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final java.lang.String invoke() {
            /*
                r2 = this;
                com.sumsub.sns.camera.photo.presentation.a r0 = r2.f33114a
                android.os.Bundle r0 = r0.getArguments()
                if (r0 == 0) goto L_0x0010
                java.lang.String r1 = "extra_document_type"
                java.lang.String r0 = r0.getString(r1)
                if (r0 != 0) goto L_0x0012
            L_0x0010:
                java.lang.String r0 = ""
            L_0x0012:
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sns.camera.photo.presentation.a.b.invoke():java.lang.String");
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\b\u0010\u0006\u001a\u00020\u0004H\u0016¨\u0006\u0007"}, d2 = {"com/sumsub/sns/camera/photo/presentation/a$c", "Lcom/sumsub/sns/core/data/listener/SNSCountryPicker$SNSCountryPickerCallBack;", "Lcom/sumsub/sns/core/data/listener/SNSCountryPicker$CountryItem;", "item", "", "onItemSelected", "onDismiss", "idensic-mobile-sdk-internal_release"}, k = 1, mv = {1, 7, 1})
    public static final class c implements SNSCountryPicker.SNSCountryPickerCallBack {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ a f33115a;

        c(a aVar) {
            this.f33115a = aVar;
        }

        public void onDismiss() {
            this.f33115a.getViewModel().h();
        }

        public void onItemSelected(@NotNull SNSCountryPicker.CountryItem countryItem) {
            this.f33115a.a(countryItem);
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\u000e\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"", "it", "", "a", "(Ljava/lang/String;)V"}, k = 3, mv = {1, 7, 1})
    static final class d extends t implements Function1<String, Unit> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ a f33116a;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        d(a aVar) {
            super(1);
            this.f33116a = aVar;
        }

        public final void a(@NotNull String str) {
            this.f33116a.getViewModel().onLinkClicked(str);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((String) obj);
            return Unit.f39065a;
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/lifecycle/u0;", "VM", "Landroidx/fragment/app/Fragment;", "a", "()Landroidx/fragment/app/Fragment;"}, k = 3, mv = {1, 7, 1})
    public static final class e extends t implements Function0<Fragment> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Fragment f33117a;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public e(Fragment fragment) {
            super(0);
            this.f33117a = fragment;
        }

        @NotNull
        /* renamed from: a */
        public final Fragment invoke() {
            return this.f33117a;
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/lifecycle/u0;", "VM", "Landroidx/lifecycle/a1;", "a", "()Landroidx/lifecycle/a1;"}, k = 3, mv = {1, 7, 1})
    public static final class f extends t implements Function0<a1> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Function0 f33118a;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public f(Function0 function0) {
            super(0);
            this.f33118a = function0;
        }

        @NotNull
        /* renamed from: a */
        public final a1 invoke() {
            return ((b1) this.f33118a.invoke()).getViewModelStore();
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Landroidx/lifecycle/x0$b;", "a", "()Landroidx/lifecycle/x0$b;"}, k = 3, mv = {1, 7, 1})
    static final class g extends t implements Function0<x0.b> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ a f33119a;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        g(a aVar) {
            super(0);
            this.f33119a = aVar;
        }

        @NotNull
        /* renamed from: a */
        public final x0.b invoke() {
            a aVar = this.f33119a;
            return new c(aVar, aVar.a(), this.f33119a.getServiceLocator(), this.f33119a.getArguments());
        }
    }

    private final TextView c() {
        return (TextView) this.f33104a.a(this, f33103l[0]);
    }

    private final TextView d() {
        return (TextView) this.f33107d.a(this, f33103l[3]);
    }

    private final TextView e() {
        return (TextView) this.f33106c.a(this, f33103l[2]);
    }

    private final TextView f() {
        return (TextView) this.f33109f.a(this, f33103l[5]);
    }

    private final ViewGroup g() {
        return (ViewGroup) this.f33108e.a(this, f33103l[4]);
    }

    /* access modifiers changed from: protected */
    public int getLayoutId() {
        return R$layout.sns_fragment_document_selector;
    }

    /* access modifiers changed from: protected */
    @NotNull
    /* renamed from: h */
    public b getViewModel() {
        return (b) this.f33111h.getValue();
    }

    /* access modifiers changed from: protected */
    /* JADX WARNING: Code restructure failed: missing block: B:2:0x0007, code lost:
        r4 = (com.sumsub.sns.camera.photo.presentation.b.d) r4;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void handleEvent(@org.jetbrains.annotations.NotNull com.sumsub.sns.core.presentation.base.SNSViewModel.SNSViewModelEvent r4) {
        /*
            r3 = this;
            super.handleEvent(r4)
            boolean r0 = r4 instanceof com.sumsub.sns.camera.photo.presentation.b.d
            if (r0 == 0) goto L_0x002a
            com.sumsub.sns.camera.photo.presentation.b$d r4 = (com.sumsub.sns.camera.photo.presentation.b.d) r4
            java.lang.String r0 = r4.d()
            if (r0 == 0) goto L_0x002a
            android.os.Bundle r1 = new android.os.Bundle
            r1.<init>()
            java.lang.String r4 = r4.c()
            java.lang.String r2 = "result_selected_country"
            r1.putString(r2, r4)
            java.lang.String r4 = "result_selected_id_doc_type"
            r1.putString(r4, r0)
            kotlin.Unit r4 = kotlin.Unit.f39065a
            r4 = 0
            r0 = 1
            r2 = 0
            com.sumsub.sns.core.presentation.BaseFragment.finishWithResult$default(r3, r4, r1, r0, r2)
        L_0x002a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sns.camera.photo.presentation.a.handleEvent(com.sumsub.sns.core.presentation.base.SNSViewModel$SNSViewModelEvent):void");
    }

    public void onDestroyView() {
        super.onDestroyView();
        this.f33113j = null;
    }

    public void onViewCreated(@NotNull View view, Bundle bundle) {
        String metricStyle;
        super.onViewCreated(view, bundle);
        SNSCountrySelectorView b10 = b();
        if (b10 != null) {
            b10.setIconEnd(b0.f33428a.getIconHandler().onResolveIcon(requireContext(), SNSIconHandler.SNSCommonIcons.MORE.getImageName()));
        }
        SNSCountrySelectorView b11 = b();
        if (b11 != null) {
            b11.setOnClickListener(new ah.a(this));
        }
        requireActivity().getSupportFragmentManager().C1("country_selector_request_key", this, new ah.b(this));
        ThemeHelper themeHelper = ThemeHelper.INSTANCE;
        com.sumsub.sns.core.theme.d customTheme = themeHelper.getCustomTheme();
        if (customTheme != null && (metricStyle = themeHelper.getMetricStyle(customTheme, SNSMetricElement.SECTION_HEADER_ALIGNMENT)) != null) {
            TextView c10 = c();
            if (c10 != null) {
                themeHelper.applyThemeGravity(c10, metricStyle);
            }
            TextView e10 = e();
            if (e10 != null) {
                themeHelper.applyThemeGravity(e10, metricStyle);
            }
        }
    }

    private final SNSCountrySelectorView b() {
        return (SNSCountrySelectorView) this.f33105b.a(this, f33103l[1]);
    }

    /* access modifiers changed from: private */
    public final String a() {
        return (String) this.f33110g.getValue();
    }

    private final void b(SNSCountryPicker.CountryItem countryItem) {
        SNSCountrySelectorView b10 = b();
        String str = null;
        if (b10 != null) {
            b10.setIconStart(countryItem != null ? SNSDefaultCountryPickerKt.getFlagDrawable(countryItem, requireContext()) : null);
        }
        SNSCountrySelectorView b11 = b();
        if (b11 != null) {
            if (countryItem != null) {
                str = countryItem.getName();
            }
            b11.setTitle(str);
        }
    }

    /* access modifiers changed from: private */
    public static final void a(a aVar, View view) {
        aVar.getViewModel().i();
    }

    /* access modifiers changed from: private */
    public static final void a(a aVar, String str, Bundle bundle) {
        Parcelable parcelable = bundle.getParcelable("country_selector_result_key");
        SNSPickerDialog.Item item = parcelable instanceof SNSPickerDialog.Item ? (SNSPickerDialog.Item) parcelable : null;
        if (item != null) {
            aVar.a(new SNSCountryPicker.CountryItem(item.getId(), item.getTitle()));
        }
    }

    /* access modifiers changed from: protected */
    /* renamed from: a */
    public void handleState(@NotNull b.e eVar, Bundle bundle) {
        b(eVar.m());
        a(eVar.n(), eVar.l().d());
        a(eVar);
        TextView c10 = c();
        CharSequence charSequence = null;
        if (c10 != null) {
            b.f n10 = eVar.n();
            c10.setText(n10 != null ? n10.g() : null);
        }
        SNSCountrySelectorView b10 = b();
        if (b10 != null) {
            b.f n11 = eVar.n();
            b10.setPlaceholder(n11 != null ? n11.f() : null);
        }
        TextView f10 = f();
        if (f10 != null) {
            b.f n12 = eVar.n();
            if (n12 != null) {
                charSequence = n12.i();
            }
            h.a(f10, charSequence);
        }
        TextView f11 = f();
        if (f11 != null) {
            ExtensionsKt.handleUrlClicks(f11, new d(this));
            f11.setMovementMethod(new LinkMovementMethod());
        }
    }

    private final void a(b.e eVar) {
        List<SNSCountryPicker.CountryItem> j10 = eVar.j();
        if (j10 != null) {
            if (!eVar.k() || this.f33112i) {
                this.f33112i = false;
                return;
            }
            this.f33112i = true;
            b0.f33428a.getCountryPicker().pickCountry(requireContext(), j10, new c(this), "country_selector_request_key", "country_selector_result_key");
        }
    }

    /* access modifiers changed from: private */
    public final void a(SNSCountryPicker.CountryItem countryItem) {
        getViewModel().a(countryItem);
        b(countryItem);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:39:0x00f4, code lost:
        if ((r13.length() > 0) == true) goto L_0x00f8;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final void a(com.sumsub.sns.camera.photo.presentation.b.f r12, java.util.List<com.sumsub.sns.camera.photo.presentation.b.C0522b> r13) {
        /*
            r11 = this;
            java.util.List<com.sumsub.sns.camera.photo.presentation.b$b> r0 = r11.f33113j
            boolean r0 = kotlin.jvm.internal.Intrinsics.a(r0, r13)
            if (r0 == 0) goto L_0x0009
            return
        L_0x0009:
            r11.f33113j = r13
            android.widget.TextView r0 = r11.d()
            if (r0 != 0) goto L_0x0012
            goto L_0x0017
        L_0x0012:
            r1 = 8
            r0.setVisibility(r1)
        L_0x0017:
            boolean r0 = r13.isEmpty()
            r1 = 1
            r0 = r0 ^ r1
            r2 = 0
            r3 = 0
            if (r0 == 0) goto L_0x00c4
            android.widget.TextView r0 = r11.e()
            if (r0 == 0) goto L_0x0030
            if (r12 == 0) goto L_0x002d
            java.lang.CharSequence r2 = r12.h()
        L_0x002d:
            com.sumsub.sns.core.common.h.a((android.widget.TextView) r0, (java.lang.CharSequence) r2)
        L_0x0030:
            android.view.ViewGroup r12 = r11.g()
            if (r12 == 0) goto L_0x0039
            androidx.transition.p.a(r12)
        L_0x0039:
            android.view.ViewGroup r12 = r11.g()
            if (r12 == 0) goto L_0x0042
            r12.removeAllViews()
        L_0x0042:
            java.util.Iterator r12 = r13.iterator()
        L_0x0046:
            boolean r13 = r12.hasNext()
            if (r13 == 0) goto L_0x00b9
            java.lang.Object r13 = r12.next()
            com.sumsub.sns.camera.photo.presentation.b$b r13 = (com.sumsub.sns.camera.photo.presentation.b.C0522b) r13
            com.sumsub.sns.core.widget.SNSSelectorItemView r0 = new com.sumsub.sns.core.widget.SNSSelectorItemView
            android.content.Context r5 = r11.requireContext()
            r6 = 0
            r7 = 0
            r8 = 0
            r9 = 14
            r10 = 0
            r4 = r0
            r4.<init>(r5, r6, r7, r8, r9, r10)
            r0.setTag(r13)
            java.lang.CharSequence r1 = r13.d()
            r0.setTitle(r1)
            com.sumsub.sns.core.common.b0 r1 = com.sumsub.sns.core.common.b0.f33428a
            com.sumsub.sns.core.data.listener.SNSIconHandler r2 = r1.getIconHandler()
            android.content.Context r4 = r11.requireContext()
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            java.lang.String r6 = "IdentityType/"
            r5.append(r6)
            java.lang.String r6 = r13.c()
            r5.append(r6)
            java.lang.String r5 = r5.toString()
            android.graphics.drawable.Drawable r2 = r2.onResolveIcon(r4, r5)
            r0.setIconStart(r2)
            com.sumsub.sns.core.data.listener.SNSIconHandler r1 = r1.getIconHandler()
            android.content.Context r2 = r11.requireContext()
            com.sumsub.sns.core.data.listener.SNSIconHandler$SNSCommonIcons r4 = com.sumsub.sns.core.data.listener.SNSIconHandler.SNSCommonIcons.MORE
            java.lang.String r4 = r4.getImageName()
            android.graphics.drawable.Drawable r1 = r1.onResolveIcon(r2, r4)
            r0.setIconEnd(r1)
            ah.c r1 = new ah.c
            r1.<init>(r11, r13)
            r0.setOnClickListener(r1)
            android.view.ViewGroup r13 = r11.g()
            if (r13 == 0) goto L_0x0046
            r13.addView(r0)
            goto L_0x0046
        L_0x00b9:
            android.view.ViewGroup r12 = r11.g()
            if (r12 != 0) goto L_0x00c0
            goto L_0x0109
        L_0x00c0:
            r12.setVisibility(r3)
            goto L_0x0109
        L_0x00c4:
            android.view.ViewGroup r13 = r11.g()
            if (r13 == 0) goto L_0x00cd
            r13.removeAllViews()
        L_0x00cd:
            r13 = 2
            android.view.View[] r13 = new android.view.View[r13]
            android.widget.TextView r0 = r11.e()
            r13[r3] = r0
            android.view.ViewGroup r0 = r11.g()
            r13[r1] = r0
            com.sumsub.sns.core.common.h.a((android.view.View[]) r13)
            com.sumsub.sns.core.widget.SNSCountrySelectorView r13 = r11.b()
            if (r13 == 0) goto L_0x00f7
            java.lang.CharSequence r13 = r13.getTitle()
            if (r13 == 0) goto L_0x00f7
            int r13 = r13.length()
            if (r13 <= 0) goto L_0x00f3
            r13 = 1
            goto L_0x00f4
        L_0x00f3:
            r13 = 0
        L_0x00f4:
            if (r13 != r1) goto L_0x00f7
            goto L_0x00f8
        L_0x00f7:
            r1 = 0
        L_0x00f8:
            if (r1 == 0) goto L_0x0109
            android.widget.TextView r13 = r11.d()
            if (r13 == 0) goto L_0x0109
            if (r12 == 0) goto L_0x0106
            java.lang.CharSequence r2 = r12.j()
        L_0x0106:
            com.sumsub.sns.core.common.h.a((android.widget.TextView) r13, (java.lang.CharSequence) r2)
        L_0x0109:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sns.camera.photo.presentation.a.a(com.sumsub.sns.camera.photo.presentation.b$f, java.util.List):void");
    }

    /* access modifiers changed from: private */
    public static final void a(a aVar, b.C0522b bVar, View view) {
        aVar.getViewModel().a(bVar.c());
    }
}
